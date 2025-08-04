//
//  Created by Mike Griebling on 2022-12-31.
//  Translated from an Objective-C implementation by Kostub Deshmukh.
//  Converted from Swift to Kotlin for Kotlin Multiplatform compatibility.
//
//  This software may be modified and distributed under the terms of the
//  MIT license. See the LICENSE file for details.
//

/** A representation of a list of math objects.
 *
 * This list can be constructed directly or built with
 * the help of the MTMathListBuilder. It is not required that the mathematics represented make sense
 * (i.e. this can represent something like "x 2 = +". This list can be used for display using MTLine
 * or can be a list of tokens to be used by a parser after finalizedMathList is called.
 * 
 * Note: This class is for **advanced** usage only.
 */
class MTMathList {
    
    /** A list of MathAtoms */
    val atoms = mutableListOf<MTMathAtom>()
    
    constructor()
    
    constructor(list: MTMathList?) {
        list?.let {
            for (atom in it.atoms) {
                this.atoms.add(atom.copy())
            }
        }
    }
    
    constructor(atoms: List<MTMathAtom>) {
        this.atoms.addAll(atoms)
    }
    
    constructor(atom: MTMathAtom) {
        this.atoms.add(atom)
    }
    
    /** Create a new math list as a final expression and update atoms
     * by combining like atoms that occur together and converting unary operators to binary operators.
     * This function does not modify the current MTMathList */
    val finalized: MTMathList
        get() {
            val finalizedList = MTMathList()
            val zeroRange = MTRange.ZERO
            
            var prevNode: MTMathAtom? = null
            for (atom in this.atoms) {
                val newNode = atom.finalized
                
                if (zeroRange.equals(atom.indexRange)) {
                    val index = prevNode?.let { it.indexRange.location + it.indexRange.length } ?: 0
                    newNode.indexRange = MTRange.make(index, 1)
                }
                
                when (newNode.type) {
                    MTMathAtomType.BINARY_OPERATOR -> {
                        if (isNotBinaryOperator(prevNode)) {
                            newNode.type = MTMathAtomType.UNARY_OPERATOR
                        }
                    }
                    MTMathAtomType.RELATION, MTMathAtomType.PUNCTUATION, MTMathAtomType.CLOSE -> {
                        if (prevNode != null && prevNode.type == MTMathAtomType.BINARY_OPERATOR) {
                            prevNode.type = MTMathAtomType.UNARY_OPERATOR
                        }
                    }
                    MTMathAtomType.NUMBER -> {
                        if (prevNode != null && prevNode.type == MTMathAtomType.NUMBER && 
                            prevNode.subScript == null && prevNode.superScript == null) {
                            prevNode.fuse(newNode)
                            continue // skip the current node, we are done here.
                        }
                    }
                    else -> { /* do nothing */ }
                }
                finalizedList.add(newNode)
                prevNode = newNode
            }
            if (prevNode != null && prevNode.type == MTMathAtomType.BINARY_OPERATOR) {
                prevNode.type = MTMathAtomType.UNARY_OPERATOR
            }
            return finalizedList
        }
    
    override fun toString(): String = this.atoms.toString()
    
    /** converts the MTMathList to a string form. Note: This is not the LaTeX form. */
    val string: String
        get() = this.toString()
    
    private fun throwParameterException(param: Any?) {
        if (param == null) {
            throw IllegalArgumentException("Parameter cannot be null")
        }
    }
    
    private fun throwIndexException(array: List<Any>, index: Int) {
        if (index !in array.indices) {
            throw IndexOutOfBoundsException("Index $index out of bounds")
        }
    }
    
    /** Add an atom to the end of the list.
     * @param atom The atom to be inserted. This cannot be `null` and cannot have the type `BOUNDARY`.
     * @throws IllegalArgumentException if the atom is of type `BOUNDARY`
     */
    fun add(atom: MTMathAtom?) {
        atom?.let {
            if (this.isAtomAllowed(it)) {
                this.atoms.add(it)
            } else {
                throw IllegalArgumentException("Cannot add atom of type ${it.type.rawValue} into mathlist")
            }
        }
    }
    
    /** Inserts an atom at the given index. If index is already occupied, the objects at index and beyond are
     * shifted by adding 1 to their indices to make room. An insert to an `index` greater than the number of atoms
     * is ignored.  Insertions of null atoms is ignored.
     * @param atom The atom to be inserted. This cannot be `null` and cannot have the type `BOUNDARY`.
     * @param index The index where the atom is to be inserted. The index should be less than or equal to the
     *  number of elements in the math list.
     * @throws IllegalArgumentException if the atom is of type BOUNDARY
     */
    fun insert(atom: MTMathAtom?, at: Int) {
        atom?.let {
            if (at !in this.atoms.indices && at != this.atoms.size) return
            if (this.isAtomAllowed(it)) {
                this.atoms.add(at, it)
            } else {
                throw IllegalArgumentException("Cannot add atom of type ${it.type.rawValue} into mathlist")
            }
        }
    }
    
    /** Append the given list to the end of the current list.
     * @param list The list to append.
     */
    fun append(list: MTMathList?) {
        list?.let {
            this.atoms.addAll(it.atoms)
        }
    }
    
    /** Removes the last atom from the math list. If there are no atoms in the list this does nothing. */
    fun removeLastAtom() {
        if (this.atoms.isNotEmpty()) {
            this.atoms.removeLastOrNull()
        }
    }
    
    /** Removes the atom at the given index.
     * @param index The index at which to remove the atom. Must be less than the number of atoms
     * in the list.
     */
    fun removeAtom(at: Int) {
        throwIndexException(this.atoms, at)
        this.atoms.removeAt(at)
    }
    
    /** Removes all the atoms within the given range. */
    fun removeAtoms(range: IntRange) {
        throwIndexException(this.atoms, range.first)
        throwIndexException(this.atoms, range.last)
        // Convert range to indices and remove from end to start to avoid index shifting
        for (i in range.last downTo range.first) {
            this.atoms.removeAt(i)
        }
    }
    
    private fun isAtomAllowed(atom: MTMathAtom?): Boolean = atom?.type != MTMathAtomType.BOUNDARY
    
    /** Creates a copy of this MTMathList */
    fun copy(): MTMathList {
        return MTMathList(this)
    }
}