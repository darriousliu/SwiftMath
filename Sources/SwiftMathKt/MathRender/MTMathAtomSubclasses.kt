//
//  Created by Mike Griebling on 2022-12-31.
//  Translated from an Objective-C implementation by Kostub Deshmukh.
//  Converted from Swift to Kotlin for Kotlin Multiplatform compatibility.
//
//  This software may be modified and distributed under the terms of the
//  MIT license. See the LICENSE file for details.
//

// MARK: - MTFraction

class MTFraction : MTMathAtom {
    var hasRule: Boolean = true
    var leftDelimiter = ""
    var rightDelimiter = ""
    var numerator: MTMathList? = null
    var denominator: MTMathList? = null
    
    constructor(frac: MTFraction?) : super(frac) {
        this.type = MTMathAtomType.FRACTION
        frac?.let { f ->
            this.numerator = f.numerator?.copy()
            this.denominator = f.denominator?.copy()
            this.hasRule = f.hasRule
            this.leftDelimiter = f.leftDelimiter
            this.rightDelimiter = f.rightDelimiter
        }
    }
    
    constructor(hasRule: Boolean = true) : super() {
        this.type = MTMathAtomType.FRACTION
        this.hasRule = hasRule
    }
    
    override fun toString(): String {
        var string = if (this.hasRule) "\\frac" else "\\atop"
        if (this.leftDelimiter.isNotEmpty()) {
            string += "[${this.leftDelimiter}]"
        }
        if (this.rightDelimiter.isNotEmpty()) {
            string += "[${this.rightDelimiter}]"
        }
        string += "{${this.numerator?.toString() ?: "placeholder"}}{${this.denominator?.toString() ?: "placeholder"}}"
        this.superScript?.let {
            string += "^{${it}}"
        }
        this.subScript?.let {
            string += "_{${it}}"
        }
        return string
    }
    
    override val finalized: MTMathAtom
        get() {
            val newFrac = super.finalized as MTFraction
            newFrac.numerator = newFrac.numerator?.finalized
            newFrac.denominator = newFrac.denominator?.finalized
            return newFrac
        }
}

// MARK: - MTRadical
/** An atom of type radical (square root). */
class MTRadical : MTMathAtom {
    /** Denotes the term under the square root sign */
    var radicand: MTMathList? = null
    
    /** Denotes the degree of the radical, i.e. the value to the top left of the radical sign
     * This can be null if there is no degree. */
    var degree: MTMathList? = null
    
    constructor(rad: MTRadical?) : super(rad) {
        this.type = MTMathAtomType.RADICAL
        this.radicand = rad?.radicand?.copy()
        this.degree = rad?.degree?.copy()
        this.nucleus = ""
    }
    
    constructor() : super() {
        this.type = MTMathAtomType.RADICAL
        this.nucleus = ""
    }
    
    override fun toString(): String {
        var string = "\\sqrt"
        this.degree?.let {
            string += "[${it}]"
        }
        this.radicand?.let {
            string += "{${it}}"
        }
        this.superScript?.let {
            string += "^{${it}}"
        }
        this.subScript?.let {
            string += "_{${it}}"
        }
        return string
    }
    
    override val finalized: MTMathAtom
        get() {
            val newRad = super.finalized as MTRadical
            newRad.radicand = newRad.radicand?.finalized
            newRad.degree = newRad.degree?.finalized
            return newRad
        }
}

// MARK: - MTLargeOperator
/** A `MTMathAtom` of type `LARGE_OPERATOR`. */
class MTLargeOperator : MTMathAtom {
    
    /** Indicates whether the limits (if present) should be displayed
     * above and below the operator in display mode.  If limits is false
     * then the limits (if present) are displayed like a regular subscript/superscript.
     */
    var limits: Boolean = false
    
    constructor(op: MTLargeOperator?) : super(op) {
        this.type = MTMathAtomType.LARGE_OPERATOR
        this.limits = op?.limits ?: false
    }
    
    constructor(value: String, limits: Boolean) : super(MTMathAtomType.LARGE_OPERATOR, value) {
        this.limits = limits
    }
}

// MARK: - MTInner
/** An inner atom. This denotes an atom which contains a math list inside it. An inner atom
 * has optional boundaries. Note: Only one boundary may be present, it is not required to have
 * both. */
class MTInner : MTMathAtom {
    /** The inner math list */
    var innerList: MTMathList? = null
    
    /** The left boundary atom. This must be a node of type BOUNDARY */
    var leftBoundary: MTMathAtom? = null
        set(value) {
            if (value != null && value.type != MTMathAtomType.BOUNDARY) {
                field = null
                throw IllegalArgumentException("Left boundary must be of type .boundary")
            } else {
                field = value
            }
        }
    
    /** The right boundary atom. This must be a node of type BOUNDARY */
    var rightBoundary: MTMathAtom? = null
        set(value) {
            if (value != null && value.type != MTMathAtomType.BOUNDARY) {
                field = null
                throw IllegalArgumentException("Right boundary must be of type .boundary")
            } else {
                field = value
            }
        }
    
    constructor(inner: MTInner?) : super(inner) {
        this.type = MTMathAtomType.INNER
        this.innerList = inner?.innerList?.copy()
        this.leftBoundary = inner?.leftBoundary?.let { MTMathAtom(it) }
        this.rightBoundary = inner?.rightBoundary?.let { MTMathAtom(it) }
    }
    
    constructor() : super() {
        this.type = MTMathAtomType.INNER
    }
    
    override fun toString(): String {
        var string = "\\inner"
        this.leftBoundary?.let {
            string += "[${it.nucleus}]"
        }
        string += "{${this.innerList}}"
        this.rightBoundary?.let {
            string += "[${it.nucleus}]"
        }
        this.superScript?.let {
            string += "^{${it}}"
        }
        this.subScript?.let {
            string += "_{${it}}"
        }
        return string
    }
    
    override val finalized: MTMathAtom
        get() {
            val newInner = super.finalized as MTInner
            newInner.innerList = newInner.innerList?.finalized
            return newInner
        }
}

// MARK: - MTOverLine
/** An atom with a line over the contained math list. */
class MTOverLine : MTMathAtom {
    var innerList: MTMathList? = null
    
    override val finalized: MTMathAtom
        get() {
            val newOverline = MTOverLine(this)
            newOverline.innerList = newOverline.innerList?.finalized
            return newOverline
        }
    
    constructor(over: MTOverLine?) : super(over) {
        this.type = MTMathAtomType.OVERLINE
        this.innerList = over?.innerList?.copy()
    }
    
    constructor() : super() {
        this.type = MTMathAtomType.OVERLINE
    }
}

// MARK: - MTUnderLine
/** An atom with a line under the contained math list. */
class MTUnderLine : MTMathAtom {
    var innerList: MTMathList? = null
    
    override val finalized: MTMathAtom
        get() {
            val newUnderline = super.finalized as MTUnderLine
            newUnderline.innerList = newUnderline.innerList?.finalized
            return newUnderline
        }
    
    constructor(under: MTUnderLine?) : super(under) {
        this.type = MTMathAtomType.UNDERLINE
        this.innerList = under?.innerList?.copy()
    }
    
    constructor() : super() {
        this.type = MTMathAtomType.UNDERLINE
    }
}

// MARK: - MTAccent

class MTAccent : MTMathAtom {
    var innerList: MTMathList? = null
    
    override val finalized: MTMathAtom
        get() {
            val newAccent = super.finalized as MTAccent
            newAccent.innerList = newAccent.innerList?.finalized
            return newAccent
        }
    
    constructor(accent: MTAccent?) : super(accent) {
        this.type = MTMathAtomType.ACCENT
        this.innerList = accent?.innerList?.copy()
    }
    
    constructor(value: String) : super() {
        this.type = MTMathAtomType.ACCENT
        this.nucleus = value
    }
}

// MARK: - MTMathSpace
/** An atom representing space.
 * Note: None of the usual fields of the `MTMathAtom` apply even though this
 * class inherits from `MTMathAtom`. i.e. it is meaningless to have a value
 * in the nucleus, subscript or superscript fields. */
class MTMathSpace : MTMathAtom {
    /** The amount of space represented by this object in mu units. */
    var space: Double = 0.0
    
    /** Creates a new `MTMathSpace` with the given spacing.
     * @param space The amount of space in mu units.
     */
    constructor(space: MTMathSpace?) : super(space) {
        this.type = MTMathAtomType.SPACE
        this.space = space?.space ?: 0.0
    }
    
    constructor(space: Double) : super() {
        this.type = MTMathAtomType.SPACE
        this.space = space
    }
}

/**
 * Styling of a line of math
 */
enum class MTLineStyle(val rawValue: Int) {
    /** Display style */
    DISPLAY(0),
    /** Text style (inline) */
    TEXT(1),
    /** Script style (for sub/super scripts) */
    SCRIPT(2),
    /** Script script style (for scripts of scripts) */
    SCRIPT_OF_SCRIPT(3);
    
    fun inc(): MTLineStyle {
        val newValue = this.rawValue + 1
        return values().find { it.rawValue == newValue } ?: DISPLAY
    }
    
    val isNotScript: Boolean
        get() = this.rawValue < SCRIPT.rawValue
}

// MARK: - MTMathStyle
/** An atom representing a style change.
 * Note: None of the usual fields of the `MTMathAtom` apply even though this
 * class inherits from `MTMathAtom`. i.e. it is meaningless to have a value
 * in the nucleus, subscript or superscript fields. */
class MTMathStyle : MTMathAtom {
    var style: MTLineStyle = MTLineStyle.DISPLAY
    
    constructor(styleAtom: MTMathStyle?) : super(styleAtom) {
        this.type = MTMathAtomType.STYLE
        this.style = styleAtom?.style ?: MTLineStyle.DISPLAY
    }
    
    constructor(style: MTLineStyle) : super() {
        this.type = MTMathAtomType.STYLE
        this.style = style
    }
}

// MARK: - MTMathColor
/** An atom representing a color element.
 * Note: None of the usual fields of the `MTMathAtom` apply even though this
 * class inherits from `MTMathAtom`. i.e. it is meaningless to have a value
 * in the nucleus, subscript or superscript fields. */
class MTMathColor : MTMathAtom {
    var colorString: String = ""
    var innerList: MTMathList? = null
    
    constructor(color: MTMathColor?) : super(color) {
        this.type = MTMathAtomType.COLOR
        this.colorString = color?.colorString ?: ""
        this.innerList = color?.innerList?.copy()
    }
    
    constructor() : super() {
        this.type = MTMathAtomType.COLOR
    }
    
    override val string: String
        get() = "\\color{${this.colorString}}{${this.innerList?.string ?: ""}}"
    
    override val finalized: MTMathAtom
        get() {
            val newColor = super.finalized as MTMathColor
            newColor.innerList = newColor.innerList?.finalized
            return newColor
        }
}

// MARK: - MTMathTextColor
/** An atom representing a textcolor element.
 * Note: None of the usual fields of the `MTMathAtom` apply even though this
 * class inherits from `MTMathAtom`. i.e. it is meaningless to have a value
 * in the nucleus, subscript or superscript fields. */
class MTMathTextColor : MTMathAtom {
    var colorString: String = ""
    var innerList: MTMathList? = null

    constructor(color: MTMathTextColor?) : super(color) {
        this.type = MTMathAtomType.TEXTCOLOR
        this.colorString = color?.colorString ?: ""
        this.innerList = color?.innerList?.copy()
    }

    constructor() : super() {
        this.type = MTMathAtomType.TEXTCOLOR
    }

    override val string: String
        get() = "\\textcolor{${this.colorString}}{${this.innerList?.string ?: ""}}"

    override val finalized: MTMathAtom
        get() {
            val newColor = super.finalized as MTMathTextColor
            newColor.innerList = newColor.innerList?.finalized
            return newColor
        }
}

// MARK: - MTMathColorbox
/** An atom representing a colorbox element.
 * Note: None of the usual fields of the `MTMathAtom` apply even though this
 * class inherits from `MTMathAtom`. i.e. it is meaningless to have a value
 * in the nucleus, subscript or superscript fields. */
class MTMathColorbox : MTMathAtom {
    var colorString = ""
    var innerList: MTMathList? = null
    
    constructor(cbox: MTMathColorbox?) : super(cbox) {
        this.type = MTMathAtomType.COLORBOX
        this.colorString = cbox?.colorString ?: ""
        this.innerList = cbox?.innerList?.copy()
    }
    
    constructor() : super() {
        this.type = MTMathAtomType.COLORBOX
    }
    
    override val string: String
        get() = "\\colorbox{${this.colorString}}{${this.innerList?.string ?: ""}}"
    
    override val finalized: MTMathAtom
        get() {
            val newColor = super.finalized as MTMathColorbox
            newColor.innerList = newColor.innerList?.finalized
            return newColor
        }
}

/**
 * Alignment for a column of MTMathTable
 */
enum class MTColumnAlignment {
    LEFT,
    CENTER,
    RIGHT
}

// MARK: - MTMathTable
/** An atom representing a table element. This atom is not like other
 * atoms and is not present in TeX. We use it to represent the `\halign` command
 * in TeX with some simplifications. This is used for matrices, equation
 * alignments and other uses of multiline environments.
 * 
 * The cells in the table are represented as a two dimensional array of
 * `MTMathList` objects. The `MTMathList`s could be empty to denote a missing
 * value in the cell. Additionally an array of alignments indicates how each
 * column will be aligned.
 */
class MTMathTable : MTMathAtom {
    /** The alignment for each column (left, right, center). The default alignment
     * for a column (if not set) is center. */
    var alignments = mutableListOf<MTColumnAlignment>()
    
    /** The cells in the table as a two dimensional array. */
    var cells = mutableListOf<MutableList<MTMathList>>()
    
    /** The name of the environment that this table denotes. */
    var environment = ""
    
    /** Spacing between each column in mu units. */
    var interColumnSpacing: Double = 0.0
    
    /** Additional spacing between rows in jots (one jot is 0.3 times font size).
     * If the additional spacing is 0, then normal row spacing is used. */
    var interRowAdditionalSpacing: Double = 0.0
    
    override val finalized: MTMathAtom
        get() {
            val table = super.finalized as MTMathTable
            for (row in table.cells) {
                for (i in 0 until row.size) {
                    row[i] = row[i].finalized
                }
            }
            return table
        }
    
    constructor(environment: String?) : super() {
        this.type = MTMathAtomType.TABLE
        this.environment = environment ?: ""
    }
    
    constructor(table: MTMathTable) : super(table) {
        this.type = MTMathAtomType.TABLE
        this.alignments = table.alignments.toMutableList()
        this.interRowAdditionalSpacing = table.interRowAdditionalSpacing
        this.interColumnSpacing = table.interColumnSpacing
        this.environment = table.environment
        val cellCopy = mutableListOf<MutableList<MTMathList>>()
        for (row in table.cells) {
            val newRow = mutableListOf<MTMathList>()
            for (col in row) {
                newRow.add(col.copy())
            }
            cellCopy.add(newRow)
        }
        this.cells = cellCopy
    }
    
    constructor() : super() {
        this.type = MTMathAtomType.TABLE
    }
    
    /** Set the value of a given cell. The table is automatically resized to contain this cell. */
    fun setCell(list: MTMathList, forRow: Int, column: Int) {
        if (this.cells.size <= forRow) {
            for (i in this.cells.size..forRow) {
                this.cells.add(mutableListOf())
            }
        }
        val rows = this.cells[forRow].size
        if (rows <= column) {
            for (i in rows..column) {
                this.cells[forRow].add(MTMathList())
            }
        }
        this.cells[forRow][column] = list
    }
    
    /** Set the alignment of a particular column. The table is automatically resized to
     * contain this column and any new columns added have their alignment set to center. */
    fun setAlignment(alignment: MTColumnAlignment, forColumn: Int) {
        if (this.alignments.size <= forColumn) {
            for (i in this.alignments.size..forColumn) {
                this.alignments.add(MTColumnAlignment.CENTER)
            }
        }
        this.alignments[forColumn] = alignment
    }
    
    /** Gets the alignment for a given column. If the alignment is not specified it defaults
     * to center. */
    fun getAlignmentForColumn(col: Int): MTColumnAlignment {
        return if (this.alignments.size <= col) {
            MTColumnAlignment.CENTER
        } else {
            this.alignments[col]
        }
    }
    
    val numColumns: Int
        get() {
            var numberOfCols = 0
            for (row in this.cells) {
                numberOfCols = maxOf(numberOfCols, row.size)
            }
            return numberOfCols
        }
    
    val numRows: Int
        get() = this.cells.size
}