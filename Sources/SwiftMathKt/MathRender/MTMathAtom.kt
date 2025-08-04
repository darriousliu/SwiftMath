//
//  Created by Mike Griebling on 2022-12-31.
//  Translated from an Objective-C implementation by Kostub Deshmukh.
//  Converted from Swift to Kotlin for Kotlin Multiplatform compatibility.
//
//  This software may be modified and distributed under the terms of the
//  MIT license. See the LICENSE file for details.
//

/**
 * The type of atom in a `MTMathList`.
 * 
 * The type of the atom determines how it is rendered, and spacing between the atoms.
 */
enum class MTMathAtomType(val rawValue: Int) {
    /** A number or text in ordinary format - Ord in TeX */
    ORDINARY(1),
    /** A number - Does not exist in TeX */
    NUMBER(2),
    /** A variable (i.e. text in italic format) - Does not exist in TeX */
    VARIABLE(3),
    /** A large operator such as (sin/cos, integral etc.) - Op in TeX */
    LARGE_OPERATOR(4),
    /** A binary operator - Bin in TeX */
    BINARY_OPERATOR(5),
    /** A unary operator - Does not exist in TeX. */
    UNARY_OPERATOR(6),
    /** A relation, e.g. = > < etc. - Rel in TeX */
    RELATION(7),
    /** Open brackets - Open in TeX */
    OPEN(8),
    /** Close brackets - Close in TeX */
    CLOSE(9),
    /** A fraction e.g 1/2 - generalized fraction node in TeX */
    FRACTION(10),
    /** A radical operator e.g. sqrt(2) */
    RADICAL(11),
    /** Punctuation such as , - Punct in TeX */
    PUNCTUATION(12),
    /** A placeholder square for future input. Does not exist in TeX */
    PLACEHOLDER(13),
    /** An inner atom, i.e. an embedded math list - Inner in TeX */
    INNER(14),
    /** An underlined atom - Under in TeX */
    UNDERLINE(15),
    /** An overlined atom - Over in TeX */
    OVERLINE(16),
    /** An accented atom - Accent in TeX */
    ACCENT(17),
    
    // Atoms after this point do not support subscripts or superscripts
    
    /** A left atom - Left & Right in TeX. We don't need two since we track boundaries separately. */
    BOUNDARY(101),
    
    // Atoms after this are non-math TeX nodes that are still useful in math mode. They do not have
    // the usual structure.
    
    /** Spacing between math atoms. This denotes both glue and kern for TeX. We do not
     * distinguish between glue and kern. */
    SPACE(201),
    
    /** Denotes style changes during rendering. */
    STYLE(202),
    COLOR(203),
    TEXTCOLOR(204),
    COLORBOX(205),
    
    // Atoms after this point are not part of TeX and do not have the usual structure.
    
    /** An table atom. This atom does not exist in TeX. It is equivalent to the TeX command
     * halign which is handled outside of the TeX math rendering engine. We bring it into our
     * math typesetting to handle matrices and other tables. */
    TABLE(1001);
    
    fun isNotBinaryOperator(): Boolean {
        return when (this) {
            BINARY_OPERATOR, RELATION, OPEN, PUNCTUATION, LARGE_OPERATOR -> true
            else -> false
        }
    }
    
    fun isScriptAllowed(): Boolean = this.rawValue < BOUNDARY.rawValue
    
    override fun toString(): String {
        return when (this) {
            ORDINARY -> "Ordinary"
            NUMBER -> "Number"
            VARIABLE -> "Variable"
            LARGE_OPERATOR -> "Large Operator"
            BINARY_OPERATOR -> "Binary Operator"
            UNARY_OPERATOR -> "Unary Operator"
            RELATION -> "Relation"
            OPEN -> "Open"
            CLOSE -> "Close"
            FRACTION -> "Fraction"
            RADICAL -> "Radical"
            PUNCTUATION -> "Punctuation"
            PLACEHOLDER -> "Placeholder"
            INNER -> "Inner"
            UNDERLINE -> "Underline"
            OVERLINE -> "Overline"
            ACCENT -> "Accent"
            BOUNDARY -> "Boundary"
            SPACE -> "Space"
            STYLE -> "Style"
            COLOR -> "Color"
            TEXTCOLOR -> "TextColor"
            COLORBOX -> "Colorbox"
            TABLE -> "Table"
        }
    }
}

/**
 * The font style of a character.
 *
 * The fontstyle of the atom determines what style the character is rendered in. This only applies to atoms
 * of type VARIABLE and NUMBER. None of the other atom types change their font style.
 */
enum class MTFontStyle(val rawValue: Int) {
    /** The default latex rendering style. i.e. variables are italic and numbers are roman. */
    DEFAULT_STYLE(0),
    /** Roman font style i.e. \mathrm */
    ROMAN(1),
    /** Bold font style i.e. \mathbf */
    BOLD(2),
    /** Caligraphic font style i.e. \mathcal */
    CALIGRAPHIC(3),
    /** Typewriter (monospace) style i.e. \mathtt */
    TYPEWRITER(4),
    /** Italic style i.e. \mathit */
    ITALIC(5),
    /** San-serif font i.e. \mathss */
    SANS_SERIF(6),
    /** Fractur font i.e \mathfrak */
    FRAKTUR(7),
    /** Blackboard font i.e. \mathbb */
    BLACKBOARD(8),
    /** Bold italic */
    BOLD_ITALIC(9)
}

/**
 * Represents a range similar to NSRange in Swift/Objective-C
 */
data class MTRange(val location: Int, val length: Int) {
    companion object {
        fun make(location: Int, length: Int) = MTRange(location, length)
        val ZERO = MTRange(0, 0)
    }
    
    fun equals(other: MTRange): Boolean = location == other.location && length == other.length
}

// MARK: - MTMathAtom

/** A `MTMathAtom` is the basic unit of a math list. Each atom represents a single character
 * or mathematical operator in a list. However certain atoms can represent more complex structures
 * such as fractions and radicals. Each atom has a type which determines how the atom is rendered and
 * a nucleus. The nucleus contains the character(s) that need to be rendered. However the nucleus may
 * be empty for certain types of atoms. An atom has an optional subscript or superscript which represents
 * the subscript or superscript that is to be rendered.
 * 
 * Certain types of atoms inherit from `MTMathAtom` and may have additional fields.
 */
open class MTMathAtom {
    /** The type of the atom. */
    var type = MTMathAtomType.ORDINARY
    
    /** An optional subscript. */
    var subScript: MTMathList? = null
        set(value) {
            if (value != null && !this.isScriptAllowed()) {
                field = null
                throw IllegalArgumentException("Subscripts not allowed for atom of type ${this.type}")
            } else {
                field = value
            }
        }
    
    /** An optional superscript. */
    var superScript: MTMathList? = null
        set(value) {
            if (value != null && !this.isScriptAllowed()) {
                field = null
                throw IllegalArgumentException("Superscripts not allowed for atom of type ${this.type}")
            } else {
                field = value
            }
        }
    
    /** The nucleus of the atom. */
    var nucleus: String = ""
    
    /** The index range in the MTMathList this MTMathAtom tracks. This is used by the finalizing and preprocessing steps
     * which fuse MTMathAtoms to track the position of the current MTMathAtom in the original list. */
    var indexRange = MTRange(0, 0)
    
    /** The font style to be used for the atom. */
    var fontStyle: MTFontStyle = MTFontStyle.DEFAULT_STYLE
    
    /** If this atom was formed by fusion of multiple atoms, then this stores the list of atoms that were fused to create this one.
     * This is used in the finalizing and preprocessing steps. */
    var fusedAtoms = mutableListOf<MTMathAtom>()
    
    constructor()
    
    constructor(atom: MTMathAtom?) {
        atom?.let { a ->
            this.type = a.type
            this.nucleus = a.nucleus
            this.subScript = a.subScript?.copy()
            this.superScript = a.superScript?.copy()
            this.indexRange = a.indexRange
            this.fontStyle = a.fontStyle
            this.fusedAtoms = a.fusedAtoms.toMutableList()
        }
    }
    
    /** Factory function to create an atom with a given type and value.
     * @param type The type of the atom to instantiate.
     * @param value The value of the atoms nucleus. The value is ignored for fractions and radicals.
     */
    constructor(type: MTMathAtomType, value: String) {
        this.type = type
        this.nucleus = if (type == MTMathAtomType.RADICAL) "" else value
    }
    
    /** Returns a copy of `this`. */
    open fun copy(): MTMathAtom {
        return when (this.type) {
            MTMathAtomType.LARGE_OPERATOR -> MTLargeOperator(this as? MTLargeOperator)
            MTMathAtomType.FRACTION -> MTFraction(this as? MTFraction)
            MTMathAtomType.RADICAL -> MTRadical(this as? MTRadical)
            MTMathAtomType.STYLE -> MTMathStyle(this as? MTMathStyle)
            MTMathAtomType.INNER -> MTInner(this as? MTInner)
            MTMathAtomType.UNDERLINE -> MTUnderLine(this as? MTUnderLine)
            MTMathAtomType.OVERLINE -> MTOverLine(this as? MTOverLine)
            MTMathAtomType.ACCENT -> MTAccent(this as? MTAccent)
            MTMathAtomType.SPACE -> MTMathSpace(this as? MTMathSpace)
            MTMathAtomType.COLOR -> MTMathColor(this as? MTMathColor)
            MTMathAtomType.TEXTCOLOR -> MTMathTextColor(this as? MTMathTextColor)
            MTMathAtomType.COLORBOX -> MTMathColorbox(this as? MTMathColorbox)
            MTMathAtomType.TABLE -> MTMathTable(this as MTMathTable)
            else -> MTMathAtom(this)
        }
    }
    
    override fun toString(): String {
        var string = ""
        string += this.nucleus
        this.superScript?.let {
            string += "^{${it}}"
        }
        this.subScript?.let {
            string += "_{${it}}"
        }
        return string
    }
    
    /** Returns a finalized copy of the atom */
    val finalized: MTMathAtom
        get() {
            val finalized = this.copy()
            finalized.superScript = finalized.superScript?.finalized
            finalized.subScript = finalized.subScript?.finalized
            return finalized
        }
    
    val string: String
        get() {
            var str = this.nucleus
            this.superScript?.let {
                str += "^{${it.string}}"
            }
            this.subScript?.let {
                str += "_{${it.string}}"
            }
            return str
        }
    
    /** Fuse the given atom with this one by combining their nucleii. */
    fun fuse(atom: MTMathAtom) {
        require(this.subScript == null) { "Cannot fuse into an atom which has a subscript: $this" }
        require(this.superScript == null) { "Cannot fuse into an atom which has a superscript: $this" }
        require(atom.type == this.type) { "Only atoms of the same type can be fused. $this, $atom" }
        
        // Update the fused atoms list
        if (this.fusedAtoms.isEmpty()) {
            this.fusedAtoms.add(MTMathAtom(this))
        }
        if (atom.fusedAtoms.isNotEmpty()) {
            this.fusedAtoms.addAll(atom.fusedAtoms)
        } else {
            this.fusedAtoms.add(atom)
        }
        
        // Update nucleus:
        this.nucleus += atom.nucleus
        
        // Update range:
        this.indexRange = MTRange(this.indexRange.location, this.indexRange.length + atom.indexRange.length)
        
        // Update super/subscript:
        this.superScript = atom.superScript
        this.subScript = atom.subScript
    }
    
    /** Returns true if this atom allows scripts (sub or super). */
    fun isScriptAllowed(): Boolean = this.type.isScriptAllowed()
    
    fun isNotBinaryOperator(): Boolean = this.type.isNotBinaryOperator()
}

fun isNotBinaryOperator(prevNode: MTMathAtom?): Boolean {
    return prevNode?.type?.isNotBinaryOperator() ?: true
}