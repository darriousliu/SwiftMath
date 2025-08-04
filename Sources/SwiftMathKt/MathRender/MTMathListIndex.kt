//
//  Created by Mike Griebling on 2022-12-31.
//  Translated from an Objective-C implementation by Kostub Deshmukh.
//  Converted from Swift to Kotlin for Kotlin Multiplatform compatibility.
//
//  This software may be modified and distributed under the terms of the
//  MIT license. See the LICENSE file for details.
//

/**
 * An index that points to a particular character in the MTMathList. The index is a LinkedList that represents
 * a path from the beginning of the MTMathList to reach a particular atom in the list. The next node of the path
 * is represented by the subIndex. The path terminates when the subIndex is null.
 *
 * If there is a subIndex, the subIndexType denotes what branch the path takes (i.e. superscript, subscript,
 * numerator, denominator etc.).
 * e.g in the expression 25^{2/4} the index of the character 4 is represented as:
 * (1, superscript) -> (0, denominator) -> (0, none)
 * This can be interpreted as start at index 1 (i.e. the 5) go up to the superscript.
 * Then look at index 0 (i.e. 2/4) and go to the denominator. Then look up index 0 (i.e. the 4) which this final
 * index.
 *
 * The level of an index is the number of nodes in the LinkedList to get to the final path.
 */
class MTMathListIndex(
    /** The index of the associated atom. */
    var atomIndex: Int
) {
    
    /**
     * The type of the subindex.
     * 
     * The type of the subindex denotes what branch the path to the atom that this index points to takes.
     */
    enum class MTMathListSubIndexType(val rawValue: Int) {
        /** The index denotes the whole atom, subIndex is null. */
        NONE(0),
        /** The position in the subindex is an index into the nucleus */
        NUCLEUS(1),
        /** The subindex indexes into the superscript. */
        SUPERSCRIPT(2),
        /** The subindex indexes into the subscript */
        SUBSCRIPT(3),
        /** The subindex indexes into the numerator (only valid for fractions) */
        NUMERATOR(4),
        /** The subindex indexes into the denominator (only valid for fractions) */
        DENOMINATOR(5),
        /** The subindex indexes into the radicand (only valid for radicals) */
        RADICAND(6),
        /** The subindex indexes into the degree (only valid for radicals) */
        DEGREE(7)
    }
    
    /** The type of subindex, e.g. superscript, numerator etc. */
    var subIndexType: MTMathListSubIndexType = MTMathListSubIndexType.NONE
    
    /** The index into the sublist. */
    var subIndex: MTMathListIndex? = null
    
    val finalIndex: Int
        get() = if (this.subIndexType == MTMathListSubIndexType.NONE) {
            this.atomIndex
        } else {
            this.subIndex?.finalIndex ?: 0
        }
    
    /** Returns the previous index if present. Returns `null` if there is no previous index. */
    fun prevIndex(): MTMathListIndex? {
        return if (this.subIndexType == MTMathListSubIndexType.NONE) {
            if (this.atomIndex > 0) {
                MTMathListIndex(this.atomIndex - 1)
            } else null
        } else {
            val prevSubIndex = this.subIndex?.prevIndex()
            if (prevSubIndex != null) {
                MTMathListIndex(this.atomIndex, prevSubIndex, this.subIndexType)
            } else null
        }
    }
    
    /** Returns the next index. */
    fun nextIndex(): MTMathListIndex {
        return if (this.subIndexType == MTMathListSubIndexType.NONE) {
            MTMathListIndex(this.atomIndex + 1)
        } else if (this.subIndexType == MTMathListSubIndexType.NUCLEUS) {
            MTMathListIndex(this.atomIndex + 1, this.subIndex, this.subIndexType)
        } else {
            MTMathListIndex(this.atomIndex, this.subIndex?.nextIndex(), this.subIndexType)
        }
    }
    
    /**
     * Returns true if this index represents the beginning of a line. Note there may be multiple lines in a MTMathList,
     * e.g. a superscript or a fraction numerator. This returns true if the innermost subindex points to the beginning of a
     * line.
     */
    fun isBeginningOfLine(): Boolean = this.finalIndex == 0
    
    fun isAtSameLevel(index: MTMathListIndex?): Boolean {
        return if (this.subIndexType != index?.subIndexType) {
            false
        } else if (this.subIndexType == MTMathListSubIndexType.NONE) {
            // No subindexes, they are at the same level.
            true
        } else if (this.atomIndex != index?.atomIndex) {
            false
        } else {
            this.subIndex?.isAtSameLevel(index?.subIndex) ?: false
        }
    }
    
    /** Returns the type of the innermost sub index. */
    fun finalSubIndexType(): MTMathListSubIndexType {
        return if (this.subIndex?.subIndex != null) {
            this.subIndex!!.finalSubIndexType()
        } else {
            this.subIndexType
        }
    }
    
    /** Returns true if any of the subIndexes of this index have the given type. */
    fun hasSubIndex(ofType: MTMathListSubIndexType): Boolean {
        return if (this.subIndexType == ofType) {
            true
        } else {
            this.subIndex?.hasSubIndex(ofType) ?: false
        }
    }
    
    fun levelUp(subIndex: MTMathListIndex?, type: MTMathListSubIndexType): MTMathListIndex {
        return if (this.subIndexType == MTMathListSubIndexType.NONE) {
            MTMathListIndex(this.atomIndex, subIndex, type)
        } else {
            MTMathListIndex(this.atomIndex, this.subIndex?.levelUp(subIndex, type), this.subIndexType)
        }
    }
    
    fun levelDown(): MTMathListIndex? {
        if (this.subIndexType == MTMathListSubIndexType.NONE) {
            return null
        }
        
        val subIndexDown = this.subIndex?.levelDown()
        return if (subIndexDown != null) {
            MTMathListIndex(this.atomIndex, subIndexDown, this.subIndexType)
        } else {
            MTMathListIndex(this.atomIndex)
        }
    }
    
    /** Factory constructor to create a `MTMathListIndex` with the given sub-index and type. */
    constructor(atomIndex: Int, subIndex: MTMathListIndex?, type: MTMathListSubIndexType) : this(atomIndex) {
        this.subIndexType = type
        this.subIndex = subIndex
    }
    
    override fun toString(): String {
        return if (this.subIndex != null) {
            "[${this.atomIndex}, ${this.subIndexType.rawValue}:${this.subIndex}]"
        } else {
            "[${this.atomIndex}]"
        }
    }
    
    override fun hashCode(): Int {
        var result = atomIndex.hashCode()
        result = 31 * result + subIndexType.hashCode()
        result = 31 * result + (subIndex?.hashCode() ?: 0)
        return result
    }
    
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is MTMathListIndex) return false
        
        if (atomIndex != other.atomIndex || subIndexType != other.subIndexType) {
            return false
        }
        
        return if (other.subIndex != null) {
            other.subIndex == this.subIndex
        } else {
            this.subIndex == null
        }
    }
}