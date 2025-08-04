//
//  Created by Mike Griebling on 2022-12-31.
//  Translated from an Objective-C implementation by Kostub Deshmukh.
//  Converted from Swift to Kotlin for Kotlin Multiplatform compatibility.
//
//  This software may be modified and distributed under the terms of the
//  MIT license. See the LICENSE file for details.
//

/** A factory to create commonly used MTMathAtoms. */
object MTMathAtomFactory {
    
    val aliases = mapOf(
        "lnot" to "neg",
        "land" to "wedge",
        "lor" to "vee",
        "ne" to "neq",
        "le" to "leq",
        "ge" to "geq",
        "lbrace" to "{",
        "rbrace" to "}",
        "Vert" to "|",
        "gets" to "leftarrow",
        "to" to "rightarrow",
        "iff" to "Longleftrightarrow",
        "AA" to "angstrom"
    )
    
    val delimiters = mapOf(
        "." to "", // . means no delimiter
        "(" to "(",
        ")" to ")",
        "[" to "[",
        "]" to "]",
        "<" to "\u2329",
        ">" to "\u232A",
        "/" to "/",
        "\\" to "\\",
        "|" to "|",
        "lgroup" to "\u27EE",
        "rgroup" to "\u27EF",
        "||" to "\u2016",
        "Vert" to "\u2016",
        "vert" to "|",
        "uparrow" to "\u2191",
        "downarrow" to "\u2193",
        "updownarrow" to "\u2195",
        "Uparrow" to "\u21D1",
        "Downarrow" to "\u21D3",
        "Updownarrow" to "\u21D5",
        "backslash" to "\\",
        "rangle" to "\u232A",
        "langle" to "\u2329",
        "rbrace" to "}",
        "}" to "}",
        "{" to "{",
        "lbrace" to "{",
        "lceil" to "\u2308",
        "rceil" to "\u2309",
        "lfloor" to "\u230A",
        "rfloor" to "\u230B"
    )
    
    private val delimValueLock = Any()
    private var _delimValueToName = mutableMapOf<String, String>()
    val delimValueToName: Map<String, String>
        get() {
            if (_delimValueToName.isEmpty()) {
                val output = mutableMapOf<String, String>()
                for ((key, value) in delimiters) {
                    val existingValue = output[value]
                    if (existingValue != null) {
                        if (key.length > existingValue.length) {
                            continue
                        } else if (key.length == existingValue.length) {
                            if (key > existingValue) {
                                continue
                            }
                        }
                    }
                    output[value] = key
                }
                // protect lazily loading table in a multi-thread concurrent environment
                synchronized(delimValueLock) {
                    if (_delimValueToName.isEmpty()) {
                        _delimValueToName = output
                    }
                }
            }
            return _delimValueToName
        }
    
    val accents = mapOf(
        "grave" to "\u0300",
        "acute" to "\u0301",
        "hat" to "\u0302",  // In our implementation hat and widehat behave the same.
        "tilde" to "\u0303", // In our implementation tilde and widetilde behave the same.
        "bar" to "\u0304",
        "breve" to "\u0306",
        "dot" to "\u0307",
        "ddot" to "\u0308",
        "check" to "\u030C",
        "vec" to "\u20D7",
        "widehat" to "\u0302",
        "widetilde" to "\u0303"
    )
    
    private val accentValueLock = Any()
    private var _accentValueToName: Map<String, String>? = null
    val accentValueToName: Map<String, String>
        get() {
            if (_accentValueToName == null) {
                val output = mutableMapOf<String, String>()

                for ((key, value) in accents) {
                    val existingValue = output[value]
                    if (existingValue != null) {
                        if (key.length > existingValue.length) {
                            continue
                        } else if (key.length == existingValue.length) {
                            if (key > existingValue) {
                                continue
                            }
                        }
                    }
                    output[value] = key
                }
                // protect lazily loading table in a multi-thread concurrent environment
                synchronized(accentValueLock) {
                    if (_accentValueToName == null) {
                        _accentValueToName = output
                    }
                }
            }
            return _accentValueToName!!
        }
    
    val supportedLatexSymbolNames: List<String>
        get() = supportedLatexSymbols.keys.toList()
    
    val supportedLatexSymbols = mutableMapOf<String, MTMathAtom>(
        "square" to placeholder(),
        
        // Greek characters
        "alpha" to MTMathAtom(MTMathAtomType.VARIABLE, "\u03B1"),
        "beta" to MTMathAtom(MTMathAtomType.VARIABLE, "\u03B2"),
        "gamma" to MTMathAtom(MTMathAtomType.VARIABLE, "\u03B3"),
        "delta" to MTMathAtom(MTMathAtomType.VARIABLE, "\u03B4"),
        "varepsilon" to MTMathAtom(MTMathAtomType.VARIABLE, "\u03B5"),
        "zeta" to MTMathAtom(MTMathAtomType.VARIABLE, "\u03B6"),
        "eta" to MTMathAtom(MTMathAtomType.VARIABLE, "\u03B7"),
        "theta" to MTMathAtom(MTMathAtomType.VARIABLE, "\u03B8"),
        "iota" to MTMathAtom(MTMathAtomType.VARIABLE, "\u03B9"),
        "kappa" to MTMathAtom(MTMathAtomType.VARIABLE, "\u03BA"),
        "lambda" to MTMathAtom(MTMathAtomType.VARIABLE, "\u03BB"),
        "mu" to MTMathAtom(MTMathAtomType.VARIABLE, "\u03BC"),
        "nu" to MTMathAtom(MTMathAtomType.VARIABLE, "\u03BD"),
        "xi" to MTMathAtom(MTMathAtomType.VARIABLE, "\u03BE"),
        "omicron" to MTMathAtom(MTMathAtomType.VARIABLE, "\u03BF"),
        "pi" to MTMathAtom(MTMathAtomType.VARIABLE, "\u03C0"),
        "rho" to MTMathAtom(MTMathAtomType.VARIABLE, "\u03C1"),
        "varsigma" to MTMathAtom(MTMathAtomType.VARIABLE, "\u03C1"),
        "sigma" to MTMathAtom(MTMathAtomType.VARIABLE, "\u03C3"),
        "tau" to MTMathAtom(MTMathAtomType.VARIABLE, "\u03C4"),
        "upsilon" to MTMathAtom(MTMathAtomType.VARIABLE, "\u03C5"),
        "varphi" to MTMathAtom(MTMathAtomType.VARIABLE, "\u03C6"),
        "chi" to MTMathAtom(MTMathAtomType.VARIABLE, "\u03C7"),
        "psi" to MTMathAtom(MTMathAtomType.VARIABLE, "\u03C8"),
        "omega" to MTMathAtom(MTMathAtomType.VARIABLE, "\u03C9"),
        // We mark the following greek chars as ordinary so that we don't try
        // to automatically italicize them as we do with variables.
        // These characters fall outside the rules of italicization that we have defined.
        "epsilon" to MTMathAtom(MTMathAtomType.ORDINARY, "\uD835\uDF16"),
        "vartheta" to MTMathAtom(MTMathAtomType.ORDINARY, "\uD835\uDF17"),
        "phi" to MTMathAtom(MTMathAtomType.ORDINARY, "\uD835\uDF19"),
        "varrho" to MTMathAtom(MTMathAtomType.ORDINARY, "\uD835\uDF1A"),
        "varpi" to MTMathAtom(MTMathAtomType.ORDINARY, "\uD835\uDF1B"),

        // Capital greek characters
        "Gamma" to MTMathAtom(MTMathAtomType.VARIABLE, "\u0393"),
        "Delta" to MTMathAtom(MTMathAtomType.VARIABLE, "\u0394"),
        "Theta" to MTMathAtom(MTMathAtomType.VARIABLE, "\u0398"),
        "Lambda" to MTMathAtom(MTMathAtomType.VARIABLE, "\u039B"),
        "Xi" to MTMathAtom(MTMathAtomType.VARIABLE, "\u039E"),
        "Pi" to MTMathAtom(MTMathAtomType.VARIABLE, "\u03A0"),
        "Sigma" to MTMathAtom(MTMathAtomType.VARIABLE, "\u03A3"),
        "Upsilon" to MTMathAtom(MTMathAtomType.VARIABLE, "\u03A5"),
        "Phi" to MTMathAtom(MTMathAtomType.VARIABLE, "\u03A6"),
        "Psi" to MTMathAtom(MTMathAtomType.VARIABLE, "\u03A8"),
        "Omega" to MTMathAtom(MTMathAtomType.VARIABLE, "\u03A9"),

        // Open
        "lceil" to MTMathAtom(MTMathAtomType.OPEN, "\u2308"),
        "lfloor" to MTMathAtom(MTMathAtomType.OPEN, "\u230A"),
        "langle" to MTMathAtom(MTMathAtomType.OPEN, "\u27E8"),
        "lgroup" to MTMathAtom(MTMathAtomType.OPEN, "\u27EE"),

        // Close
        "rceil" to MTMathAtom(MTMathAtomType.CLOSE, "\u2309"),
        "rfloor" to MTMathAtom(MTMathAtomType.CLOSE, "\u230B"),
        "rangle" to MTMathAtom(MTMathAtomType.CLOSE, "\u27E9"),
        "rgroup" to MTMathAtom(MTMathAtomType.CLOSE, "\u27EF"),

        // Arrows
        "leftarrow" to MTMathAtom(MTMathAtomType.RELATION, "\u2190"),
        "uparrow" to MTMathAtom(MTMathAtomType.RELATION, "\u2191"),
        "rightarrow" to MTMathAtom(MTMathAtomType.RELATION, "\u2192"),
        "downarrow" to MTMathAtom(MTMathAtomType.RELATION, "\u2193"),
        "leftrightarrow" to MTMathAtom(MTMathAtomType.RELATION, "\u2194"),
        "updownarrow" to MTMathAtom(MTMathAtomType.RELATION, "\u2195"),
        "nwarrow" to MTMathAtom(MTMathAtomType.RELATION, "\u2196"),
        "nearrow" to MTMathAtom(MTMathAtomType.RELATION, "\u2197"),
        "searrow" to MTMathAtom(MTMathAtomType.RELATION, "\u2198"),
        "swarrow" to MTMathAtom(MTMathAtomType.RELATION, "\u2199"),
        "mapsto" to MTMathAtom(MTMathAtomType.RELATION, "\u21A6"),
        "Leftarrow" to MTMathAtom(MTMathAtomType.RELATION, "\u21D0"),
        "Uparrow" to MTMathAtom(MTMathAtomType.RELATION, "\u21D1"),
        "Rightarrow" to MTMathAtom(MTMathAtomType.RELATION, "\u21D2"),
        "Downarrow" to MTMathAtom(MTMathAtomType.RELATION, "\u21D3"),
        "Leftrightarrow" to MTMathAtom(MTMathAtomType.RELATION, "\u21D4"),
        "Updownarrow" to MTMathAtom(MTMathAtomType.RELATION, "\u21D5"),
        "longleftarrow" to MTMathAtom(MTMathAtomType.RELATION, "\u27F5"),
        "longrightarrow" to MTMathAtom(MTMathAtomType.RELATION, "\u27F6"),
        "longleftrightarrow" to MTMathAtom(MTMathAtomType.RELATION, "\u27F7"),
        "Longleftarrow" to MTMathAtom(MTMathAtomType.RELATION, "\u27F8"),
        "Longrightarrow" to MTMathAtom(MTMathAtomType.RELATION, "\u27F9"),
        "Longleftrightarrow" to MTMathAtom(MTMathAtomType.RELATION, "\u27FA"),

        // Relations
        "leq" to MTMathAtom(MTMathAtomType.RELATION, UnicodeSymbol.lessEqual),
        "geq" to MTMathAtom(MTMathAtomType.RELATION, UnicodeSymbol.greaterEqual),
        "neq" to MTMathAtom(MTMathAtomType.RELATION, UnicodeSymbol.notEqual),
        "in" to MTMathAtom(MTMathAtomType.RELATION, "\u2208"),
        "notin" to MTMathAtom(MTMathAtomType.RELATION, "\u2209"),
        "ni" to MTMathAtom(MTMathAtomType.RELATION, "\u220B"),
        "propto" to MTMathAtom(MTMathAtomType.RELATION, "\u221D"),
        "mid" to MTMathAtom(MTMathAtomType.RELATION, "\u2223"),
        "parallel" to MTMathAtom(MTMathAtomType.RELATION, "\u2225"),
        "sim" to MTMathAtom(MTMathAtomType.RELATION, "\u223C"),
        "simeq" to MTMathAtom(MTMathAtomType.RELATION, "\u2243"),
        "cong" to MTMathAtom(MTMathAtomType.RELATION, "\u2245"),
        "approx" to MTMathAtom(MTMathAtomType.RELATION, "\u2248"),
        "asymp" to MTMathAtom(MTMathAtomType.RELATION, "\u224D"),
        "doteq" to MTMathAtom(MTMathAtomType.RELATION, "\u2250"),
        "equiv" to MTMathAtom(MTMathAtomType.RELATION, "\u2261"),
        "gg" to MTMathAtom(MTMathAtomType.RELATION, "\u226B"),
        "ll" to MTMathAtom(MTMathAtomType.RELATION, "\u226A"),
        "prec" to MTMathAtom(MTMathAtomType.RELATION, "\u227A"),
        "succ" to MTMathAtom(MTMathAtomType.RELATION, "\u227B"),
        "subset" to MTMathAtom(MTMathAtomType.RELATION, "\u2282"),
        "supset" to MTMathAtom(MTMathAtomType.RELATION, "\u2283"),
        "subseteq" to MTMathAtom(MTMathAtomType.RELATION, "\u2286"),
        "supseteq" to MTMathAtom(MTMathAtomType.RELATION, "\u2287"),
        "sqsubset" to MTMathAtom(MTMathAtomType.RELATION, "\u228F"),
        "sqsupset" to MTMathAtom(MTMathAtomType.RELATION, "\u2290"),
        "sqsubseteq" to MTMathAtom(MTMathAtomType.RELATION, "\u2291"),
        "sqsupseteq" to MTMathAtom(MTMathAtomType.RELATION, "\u2292"),
        "models" to MTMathAtom(MTMathAtomType.RELATION, "\u22A7"),
        "perp" to MTMathAtom(MTMathAtomType.RELATION, "\u27C2"),

        // operators
        "times" to times(),
        "div" to divide(),
        "pm" to MTMathAtom(MTMathAtomType.BINARY_OPERATOR, "\u00B1"),
        "dagger" to MTMathAtom(MTMathAtomType.BINARY_OPERATOR, "\u2020"),
        "ddagger" to MTMathAtom(MTMathAtomType.BINARY_OPERATOR, "\u2021"),
        "mp" to MTMathAtom(MTMathAtomType.BINARY_OPERATOR, "\u2213"),
        "setminus" to MTMathAtom(MTMathAtomType.BINARY_OPERATOR, "\u2216"),
        "ast" to MTMathAtom(MTMathAtomType.BINARY_OPERATOR, "\u2217"),
        "circ" to MTMathAtom(MTMathAtomType.BINARY_OPERATOR, "\u2218"),
        "bullet" to MTMathAtom(MTMathAtomType.BINARY_OPERATOR, "\u2219"),
        "wedge" to MTMathAtom(MTMathAtomType.BINARY_OPERATOR, "\u2227"),
        "vee" to MTMathAtom(MTMathAtomType.BINARY_OPERATOR, "\u2228"),
        "cap" to MTMathAtom(MTMathAtomType.BINARY_OPERATOR, "\u2229"),
        "cup" to MTMathAtom(MTMathAtomType.BINARY_OPERATOR, "\u222A"),
        "wr" to MTMathAtom(MTMathAtomType.BINARY_OPERATOR, "\u2240"),
        "uplus" to MTMathAtom(MTMathAtomType.BINARY_OPERATOR, "\u228E"),
        "sqcap" to MTMathAtom(MTMathAtomType.BINARY_OPERATOR, "\u2293"),
        "sqcup" to MTMathAtom(MTMathAtomType.BINARY_OPERATOR, "\u2294"),
        "oplus" to MTMathAtom(MTMathAtomType.BINARY_OPERATOR, "\u2295"),
        "ominus" to MTMathAtom(MTMathAtomType.BINARY_OPERATOR, "\u2296"),
        "otimes" to MTMathAtom(MTMathAtomType.BINARY_OPERATOR, "\u2297"),
        "oslash" to MTMathAtom(MTMathAtomType.BINARY_OPERATOR, "\u2298"),
        "odot" to MTMathAtom(MTMathAtomType.BINARY_OPERATOR, "\u2299"),
        "star" to MTMathAtom(MTMathAtomType.BINARY_OPERATOR, "\u22C6"),
        "cdot" to MTMathAtom(MTMathAtomType.BINARY_OPERATOR, "\u22C5"),
        "amalg" to MTMathAtom(MTMathAtomType.BINARY_OPERATOR, "\u2A3F"),

        // No limit operators
        "log" to operatorWithName("log", limits = false),
        "lg" to operatorWithName("lg", limits = false),
        "ln" to operatorWithName("ln", limits = false),
        "sin" to operatorWithName("sin", limits = false),
        "arcsin" to operatorWithName("arcsin", limits = false),
        "sinh" to operatorWithName("sinh", limits = false),
        "cos" to operatorWithName("cos", limits = false),
        "arccos" to operatorWithName("arccos", limits = false),
        "cosh" to operatorWithName("cosh", limits = false),
        "tan" to operatorWithName("tan", limits = false),
        "arctan" to operatorWithName("arctan", limits = false),
        "tanh" to operatorWithName("tanh", limits = false),
        "cot" to operatorWithName("cot", limits = false),
        "coth" to operatorWithName("coth", limits = false),
        "sec" to operatorWithName("sec", limits = false),
        "csc" to operatorWithName("csc", limits = false),
        "arg" to operatorWithName("arg", limits = false),
        "ker" to operatorWithName("ker", limits = false),
        "dim" to operatorWithName("dim", limits = false),
        "hom" to operatorWithName("hom", limits = false),
        "exp" to operatorWithName("exp", limits = false),
        "deg" to operatorWithName("deg", limits = false),

        // Limit operators
        "lim" to operatorWithName("lim", limits = true),
        "limsup" to operatorWithName("lim sup", limits = true),
        "liminf" to operatorWithName("lim inf", limits = true),
        "max" to operatorWithName("max", limits = true),
        "min" to operatorWithName("min", limits = true),
        "sup" to operatorWithName("sup", limits = true),
        "inf" to operatorWithName("inf", limits = true),
        "det" to operatorWithName("det", limits = true),
        "Pr" to operatorWithName("Pr", limits = true),
        "gcd" to operatorWithName("gcd", limits = true),

        // Large operators
        "prod" to operatorWithName("\u220F", limits = true),
        "coprod" to operatorWithName("\u2210", limits = true),
        "sum" to operatorWithName("\u2211", limits = true),
        "int" to operatorWithName("\u222B", limits = false),
        "oint" to operatorWithName("\u222E", limits = false),
        "bigwedge" to operatorWithName("\u22C0", limits = true),
        "bigvee" to operatorWithName("\u22C1", limits = true),
        "bigcap" to operatorWithName("\u22C2", limits = true),
        "bigcup" to operatorWithName("\u22C3", limits = true),
        "bigodot" to operatorWithName("\u2A00", limits = true),
        "bigoplus" to operatorWithName("\u2A01", limits = true),
        "bigotimes" to operatorWithName("\u2A02", limits = true),
        "biguplus" to operatorWithName("\u2A04", limits = true),
        "bigsqcup" to operatorWithName("\u2A06", limits = true),

        // Latex command characters
        "{" to MTMathAtom(MTMathAtomType.OPEN, "{"),
        "}" to MTMathAtom(MTMathAtomType.CLOSE, "}"),
        "$" to MTMathAtom(MTMathAtomType.ORDINARY, "$"),
        "&" to MTMathAtom(MTMathAtomType.ORDINARY, "&"),
        "#" to MTMathAtom(MTMathAtomType.ORDINARY, "#"),
        "%" to MTMathAtom(MTMathAtomType.ORDINARY, "%"),
        "_" to MTMathAtom(MTMathAtomType.ORDINARY, "_"),
        " " to MTMathAtom(MTMathAtomType.ORDINARY, " "),
        "backslash" to MTMathAtom(MTMathAtomType.ORDINARY, "\\"),

        // Punctuation
        // Note: \colon is different from : which is a relation
        "colon" to MTMathAtom(MTMathAtomType.PUNCTUATION, ":"),
        "cdotp" to MTMathAtom(MTMathAtomType.PUNCTUATION, "\u00B7"),

        // Other symbols
        "degree" to MTMathAtom(MTMathAtomType.ORDINARY, "\u00B0"),
        "neg" to MTMathAtom(MTMathAtomType.ORDINARY, "\u00AC"),
        "angstrom" to MTMathAtom(MTMathAtomType.ORDINARY, "\u00C5"),
        "aa" to MTMathAtom(MTMathAtomType.ORDINARY, "\u00E5"),    // NEW å
        "ae" to MTMathAtom(MTMathAtomType.ORDINARY, "\u00E6"),   // NEW æ
        "o" to MTMathAtom(MTMathAtomType.ORDINARY, "\u00F8"),    // NEW ø
        "oe" to MTMathAtom(MTMathAtomType.ORDINARY, "\u0153"),   // NEW œ
        "ss" to MTMathAtom(MTMathAtomType.ORDINARY, "\u00DF"),   // NEW ß
        "cc" to MTMathAtom(MTMathAtomType.ORDINARY, "\u00E7"),   // NEW ç
        "CC" to MTMathAtom(MTMathAtomType.ORDINARY, "\u00C7"),   // NEW Ç
        "O" to MTMathAtom(MTMathAtomType.ORDINARY, "\u00D8"),    // NEW Ø
        "AE" to MTMathAtom(MTMathAtomType.ORDINARY, "\u00C6"),   // NEW Æ
        "OE" to MTMathAtom(MTMathAtomType.ORDINARY, "\u0152"),   // NEW Œ
        "|" to MTMathAtom(MTMathAtomType.ORDINARY, "\u2016"),
        "vert" to MTMathAtom(MTMathAtomType.ORDINARY, "|"),
        "ldots" to MTMathAtom(MTMathAtomType.ORDINARY, "\u2026"),
        "prime" to MTMathAtom(MTMathAtomType.ORDINARY, "\u2032"),
        "hbar" to MTMathAtom(MTMathAtomType.ORDINARY, "\u210F"),
        "lbar" to MTMathAtom(MTMathAtomType.ORDINARY, "\u019B"),  // NEW ƛ
        "Im" to MTMathAtom(MTMathAtomType.ORDINARY, "\u2111"),
        "ell" to MTMathAtom(MTMathAtomType.ORDINARY, "\u2113"),
        "wp" to MTMathAtom(MTMathAtomType.ORDINARY, "\u2118"),
        "Re" to MTMathAtom(MTMathAtomType.ORDINARY, "\u211C"),
        "mho" to MTMathAtom(MTMathAtomType.ORDINARY, "\u2127"),
        "aleph" to MTMathAtom(MTMathAtomType.ORDINARY, "\u2135"),
        "forall" to MTMathAtom(MTMathAtomType.ORDINARY, "\u2200"),
        "exists" to MTMathAtom(MTMathAtomType.ORDINARY, "\u2203"),
        "emptyset" to MTMathAtom(MTMathAtomType.ORDINARY, "\u2205"),
        "nabla" to MTMathAtom(MTMathAtomType.ORDINARY, "\u2207"),
        "infty" to MTMathAtom(MTMathAtomType.ORDINARY, "\u221E"),
        "angle" to MTMathAtom(MTMathAtomType.ORDINARY, "\u2220"),
        "top" to MTMathAtom(MTMathAtomType.ORDINARY, "\u22A4"),
        "bot" to MTMathAtom(MTMathAtomType.ORDINARY, "\u22A5"),
        "vdots" to MTMathAtom(MTMathAtomType.ORDINARY, "\u22EE"),
        "cdots" to MTMathAtom(MTMathAtomType.ORDINARY, "\u22EF"),
        "ddots" to MTMathAtom(MTMathAtomType.ORDINARY, "\u22F1"),
        "triangle" to MTMathAtom(MTMathAtomType.ORDINARY, "\u25B3"),
        "imath" to MTMathAtom(MTMathAtomType.ORDINARY, "\uD835\uDEA4"),
        "jmath" to MTMathAtom(MTMathAtomType.ORDINARY, "\uD835\uDEA5"),
        "upquote" to MTMathAtom(MTMathAtomType.ORDINARY, "\u0027"),
        "partial" to MTMathAtom(MTMathAtomType.ORDINARY, "\uD835\uDF15"),

        // Spacing
        "," to MTMathSpace(3.0),
        ">" to MTMathSpace(4.0),
        ";" to MTMathSpace(5.0),
        "!" to MTMathSpace(-3.0),
        "quad" to MTMathSpace(18.0),  // quad = 1em = 18mu
        "qquad" to MTMathSpace(36.0), // qquad = 2em

        // Style
        "displaystyle" to MTMathStyle(MTLineStyle.DISPLAY),
        "textstyle" to MTMathStyle(MTLineStyle.TEXT),
        "scriptstyle" to MTMathStyle(MTLineStyle.SCRIPT),
        "scriptscriptstyle" to MTMathStyle(MTLineStyle.SCRIPT_OF_SCRIPT)
    )
    
    val supportedAccentedCharacters = mapOf(
        // Acute accents
        'á' to ("acute" to "a"), 'é' to ("acute" to "e"), 'í' to ("acute" to "i"),
        'ó' to ("acute" to "o"), 'ú' to ("acute" to "u"), 'ý' to ("acute" to "y"),
        
        // Grave accents
        'à' to ("grave" to "a"), 'è' to ("grave" to "e"), 'ì' to ("grave" to "i"),
        'ò' to ("grave" to "o"), 'ù' to ("grave" to "u"),
        
        // Circumflex
        'â' to ("hat" to "a"), 'ê' to ("hat" to "e"), 'î' to ("hat" to "i"),
        'ô' to ("hat" to "o"), 'û' to ("hat" to "u"),
        
        // Umlaut/dieresis
        'ä' to ("ddot" to "a"), 'ë' to ("ddot" to "e"), 'ï' to ("ddot" to "i"),
        'ö' to ("ddot" to "o"), 'ü' to ("ddot" to "u"), 'ÿ' to ("ddot" to "y"),
        
        // Tilde
        'ã' to ("tilde" to "a"), 'ñ' to ("tilde" to "n"), 'õ' to ("tilde" to "o"),
        
        // Special characters
        'ç' to ("cc" to ""), 'ø' to ("o" to ""), 'å' to ("aa" to ""), 'æ' to ("ae" to ""),
        'œ' to ("oe" to ""), 'ß' to ("ss" to ""),
        '\'' to ("upquote" to ""),  // this may be dangerous in math mode
        
        // Upper case variants
        'Á' to ("acute" to "A"), 'É' to ("acute" to "E"), 'Í' to ("acute" to "I"),
        'Ó' to ("acute" to "O"), 'Ú' to ("acute" to "U"), 'Ý' to ("acute" to "Y"),
        'À' to ("grave" to "A"), 'È' to ("grave" to "E"), 'Ì' to ("grave" to "I"),
        'Ò' to ("grave" to "O"), 'Ù' to ("grave" to "U"),
        'Â' to ("hat" to "A"), 'Ê' to ("hat" to "E"), 'Î' to ("hat" to "I"),
        'Ô' to ("hat" to "O"), 'Û' to ("hat" to "U"),
        'Ä' to ("ddot" to "A"), 'Ë' to ("ddot" to "E"), 'Ï' to ("ddot" to "I"),
        'Ö' to ("ddot" to "O"), 'Ü' to ("ddot" to "U"),
        'Ã' to ("tilde" to "A"), 'Ñ' to ("tilde" to "N"), 'Õ' to ("tilde" to "O"),
        'Ç' to ("CC" to ""),
        'Ø' to ("O" to ""),
        'Å' to ("AA" to ""),
        'Æ' to ("AE" to ""),
        'Œ' to ("OE" to "")
    )
    
    private val textToLatexLock = Any()
    private var _textToLatexSymbolName: Map<String, String>? = null
    val textToLatexSymbolName: Map<String, String>
        get() {
            if (_textToLatexSymbolName == null) {
                val output = mutableMapOf<String, String>()
                for ((key, atom) in supportedLatexSymbols) {
                    if (atom.nucleus.isEmpty()) {
                        continue
                    }
                    val existingText = output[atom.nucleus]
                    if (existingText != null) {
                        // If there are 2 key for the same symbol, choose one deterministically.
                        if (key.length > existingText.length) {
                            // Keep the shorter command
                            continue
                        } else if (key.length == existingText.length) {
                            // If the length is the same, keep the alphabetically first
                            if (key > existingText) {
                                continue
                            }
                        }
                    }
                    output[atom.nucleus] = key
                }
                // protect lazily loading table in a multi-thread concurrent environment
                synchronized(textToLatexLock) {
                    if (_textToLatexSymbolName == null) {
                        _textToLatexSymbolName = output
                    }
                }
            }
            return _textToLatexSymbolName!!
        }
    
    val fontStyles = mapOf(
        "mathnormal" to MTFontStyle.DEFAULT_STYLE,
        "mathrm" to MTFontStyle.ROMAN,
        "textrm" to MTFontStyle.ROMAN,
        "rm" to MTFontStyle.ROMAN,
        "mathbf" to MTFontStyle.BOLD,
        "bf" to MTFontStyle.BOLD,
        "textbf" to MTFontStyle.BOLD,
        "mathcal" to MTFontStyle.CALIGRAPHIC,
        "cal" to MTFontStyle.CALIGRAPHIC,
        "mathtt" to MTFontStyle.TYPEWRITER,
        "texttt" to MTFontStyle.TYPEWRITER,
        "mathit" to MTFontStyle.ITALIC,
        "textit" to MTFontStyle.ITALIC,
        "mit" to MTFontStyle.ITALIC,
        "mathsf" to MTFontStyle.SANS_SERIF,
        "textsf" to MTFontStyle.SANS_SERIF,
        "mathfrak" to MTFontStyle.FRAKTUR,
        "frak" to MTFontStyle.FRAKTUR,
        "mathbb" to MTFontStyle.BLACKBOARD,
        "mathbfit" to MTFontStyle.BOLD_ITALIC,
        "bm" to MTFontStyle.BOLD_ITALIC,
        "text" to MTFontStyle.ROMAN
    )
    
    fun fontStyleWithName(fontName: String): MTFontStyle? = fontStyles[fontName]
    
    fun fontNameForStyle(fontStyle: MTFontStyle): String {
        return when (fontStyle) {
            MTFontStyle.DEFAULT_STYLE -> "mathnormal"
            MTFontStyle.ROMAN -> "mathrm"
            MTFontStyle.BOLD -> "mathbf"
            MTFontStyle.FRAKTUR -> "mathfrak"
            MTFontStyle.CALIGRAPHIC -> "mathcal"
            MTFontStyle.ITALIC -> "mathit"
            MTFontStyle.SANS_SERIF -> "mathsf"
            MTFontStyle.BLACKBOARD -> "mathbb"
            MTFontStyle.TYPEWRITER -> "mathtt"
            MTFontStyle.BOLD_ITALIC -> "bm"
        }
    }
    
    /** Returns an atom for the multiplication sign (i.e., \times or "*") */
    fun times(): MTMathAtom = MTMathAtom(MTMathAtomType.BINARY_OPERATOR, UnicodeSymbol.multiplication)
    
    /** Returns an atom for the division sign (i.e., \div or "/") */
    fun divide(): MTMathAtom = MTMathAtom(MTMathAtomType.BINARY_OPERATOR, UnicodeSymbol.division)
    
    /** Returns an atom which is a placeholder square */
    fun placeholder(): MTMathAtom = MTMathAtom(MTMathAtomType.PLACEHOLDER, UnicodeSymbol.whiteSquare)
    
    /** Returns a fraction with a placeholder for the numerator and denominator */
    fun placeholderFraction(): MTFraction {
        val frac = MTFraction()
        frac.numerator = MTMathList()
        frac.numerator?.add(placeholder())
        frac.denominator = MTMathList()
        frac.denominator?.add(placeholder())
        return frac
    }
    
    /** Returns a square root with a placeholder as the radicand. */
    fun placeholderSquareRoot(): MTRadical {
        val rad = MTRadical()
        rad.radicand = MTMathList()
        rad.radicand?.add(placeholder())
        return rad
    }
    
    /** Returns a radical with a placeholder as the radicand. */
    fun placeholderRadical(): MTRadical {
        val rad = MTRadical()
        rad.radicand = MTMathList()
        rad.degree = MTMathList()
        rad.radicand?.add(placeholder())
        rad.degree?.add(placeholder())
        return rad
    }

    fun atomFromAccentedCharacter(ch: Char): MTMathAtom? {
        val symbol = supportedAccentedCharacters[ch] ?: return null
        
        // first handle any special characters
        atomForLatexSymbol(symbol.first)?.let { return it }
        
        accentWithName(symbol.first)?.let { accent ->
            // The command is an accent
            val list = MTMathList()
            if (symbol.second.isNotEmpty()) {
                val char = symbol.second.first()
                list.add(atomForCharacter(char))
            }
            accent.innerList = list
            return accent
        }
        
        return null
    }
    
    // MARK: -
    /** Gets the atom with the right type for the given character. If an atom
     * cannot be determined for a given character this returns null.
     * This function follows latex conventions for assigning types to the atoms.
     * The following characters are not supported and will return null:
     * - Any non-ascii character.
     * - Any control character or spaces (< 0x21)
     * - Latex control chars: $ % # & ~ '
     * - Chars with special meaning in latex: ^ _ { } \
     * All other characters, including those with accents, will have a non-null atom returned.
     */
    fun atomForCharacter(ch: Char): MTMathAtom? {
        val chStr = ch.toString()
        return when {
            ch.code in 0x0410..0x044F -> {
                // Cyrillic alphabet
                MTMathAtom(MTMathAtomType.ORDINARY, chStr)
            }
            supportedAccentedCharacters.containsKey(ch) -> {
                // support for áéíóúýàèìòùâêîôûäëïöüÿãñõçøåæœß'ÁÉÍÓÚÝÀÈÌÒÙÂÊÎÔÛÄËÏÖÜÃÑÕÇØÅÆŒ
                atomFromAccentedCharacter(ch)
            }
            ch.code < 0x0021 || ch.code > 0x007E -> null
            ch in "$%#&~'^_{}\\" -> null
            ch in "([" -> MTMathAtom(MTMathAtomType.OPEN, chStr)
            ch in ")]!?" -> MTMathAtom(MTMathAtomType.CLOSE, chStr)
            ch in ",;" -> MTMathAtom(MTMathAtomType.PUNCTUATION, chStr)
            ch in "=><" -> MTMathAtom(MTMathAtomType.RELATION, chStr)
            ch == ':' -> {
                // Math colon is ratio. Regular colon is \colon
                MTMathAtom(MTMathAtomType.RELATION, "\u2236")
            }
            ch == '-' -> MTMathAtom(MTMathAtomType.BINARY_OPERATOR, "\u2212")
            ch in "+*" -> MTMathAtom(MTMathAtomType.BINARY_OPERATOR, chStr)
            ch == '.' || ch in '0'..'9' -> MTMathAtom(MTMathAtomType.NUMBER, chStr)
            ch in 'a'..'z' || ch in 'A'..'Z' -> MTMathAtom(MTMathAtomType.VARIABLE, chStr)
            ch in "\"/`|" -> MTMathAtom(MTMathAtomType.ORDINARY, chStr)
            else -> {
                println("Unknown ASCII character '$ch'. Should have been handled earlier.")
                null
            }
        }
    }
    
    /** Returns a `MTMathList` with one atom per character in the given string. This function
     * does not do any LaTeX conversion or interpretation. It simply uses `atomForCharacter` to
     * convert the characters to atoms. Any character that cannot be converted is ignored. */
    fun atomListForString(string: String): MTMathList {
        val list = MTMathList()
        for (character in string) {
            atomForCharacter(character)?.let { newAtom ->
                list.add(newAtom)
            }
        }
        return list
    }
    
    /** Returns an atom with the right type for a given latex symbol (e.g. theta)
     * If the latex symbol is unknown this will return null. This supports LaTeX aliases as well.
     */
    fun atomForLatexSymbol(name: String): MTMathAtom? {
        val actualName = aliases[name] ?: name
        return supportedLatexSymbols[actualName]?.copy()
    }
    
    /** Finds the name of the LaTeX symbol name for the given atom. This function is a reverse
     * of the above function. If no latex symbol name corresponds to the atom, then this returns `null`
     * If nucleus of the atom is empty, then this will return `null`.
     * Note: This is not an exact reverse of the above in the case of aliases. If an LaTeX alias
     * points to a given symbol, then this function will return the original symbol name and not the
     * alias.
     * Note: This function does not convert MathSpaces to latex command names either.
     */
    fun latexSymbolNameForAtom(atom: MTMathAtom): String? {
        if (atom.nucleus.isEmpty()) return null
        return textToLatexSymbolName[atom.nucleus]
    }
    
    /** Define a latex symbol for rendering. This function allows defining custom symbols that are
     * not already present in the default set, or override existing symbols with new meaning.
     * e.g. to define a symbol for "lcm" one can call:
     * `MTMathAtomFactory.addLatexSymbol("lcm", operatorWithName("lcm", limits = false))` */
    fun addLatexSymbol(name: String, value: MTMathAtom) {
        val _ = textToLatexSymbolName
        // above force textToLatexSymbolName to initialise first, _textToLatexSymbolName also initialized.
        // protect lazily loading table in a multi-thread concurrent environment
        synchronized(textToLatexLock) {
            supportedLatexSymbols[name] = value
            (_textToLatexSymbolName as? MutableMap)?.set(value.nucleus, name)
        }
    }
    
    /** Returns a large operator for the given name. If limits is true, limits are set up on
     * the operator and displayed differently. */
    fun operatorWithName(name: String, limits: Boolean): MTLargeOperator =
        MTLargeOperator(name, limits)
    
    /** Returns an accent with the given name. The name of the accent is the LaTeX name
     * such as `grave`, `hat` etc. If the name is not a recognized accent name, this
     * returns null. The `innerList` of the returned `MTAccent` is null.
     */
    fun accentWithName(name: String): MTAccent? {
        val accentValue = accents[name] ?: return null
        return MTAccent(accentValue)
    }
    
    /** Returns the accent name for the given accent. This is the reverse of the above
     * function. */
    fun accentName(accent: MTAccent): String? = accentValueToName[accent.nucleus]
    
    /** Creates a new boundary atom for the given delimiter name. If the delimiter name
     * is not recognized it returns null. A delimiter name can be a single character such
     * as '(' or a latex command such as 'uparrow'.
     * @note In order to distinguish between the delimiter '|' and the delimiter '\|' the delimiter '\|'
     * the has been renamed to '||'.
     */
    fun boundaryForDelimiter(name: String): MTMathAtom? {
        val delimValue = delimiters[name] ?: return null
        return MTMathAtom(MTMathAtomType.BOUNDARY, delimValue)
    }
    
    /** Returns the delimiter name for a boundary atom. This is a reverse of the above function.
     * If the atom is not a boundary atom or if the delimiter value is unknown this returns `null`.
     * @note This is not an exact reverse of the above function. Some delimiters have two names (e.g.
     * `<` and `langle`) and this function always returns the shorter name.
     */
    fun getDelimiterName(boundary: MTMathAtom): String? {
        if (boundary.type != MTMathAtomType.BOUNDARY) return null
        return delimValueToName[boundary.nucleus]
    }
    
    /** Returns a fraction with the given numerator and denominator. */
    fun fractionWithNumeratorAndDenominator(num: MTMathList, denom: MTMathList): MTFraction {
        val frac = MTFraction()
        frac.numerator = num
        frac.denominator = denom
        return frac
    }
    
    fun mathListForCharacters(chars: String): MTMathList {
        val list = MTMathList()
        for (ch in chars) {
            atomForCharacter(ch)?.let { atom ->
                list.add(atom)
            }
        }
        return list
    }
    
    /** Simplification of above function when numerator and denominator are simple strings.
     * This function converts the strings to a `MTFraction`. */
    fun fractionWithNumeratorAndDenominatorStrings(numStr: String, denomStr: String): MTFraction {
        val num = atomListForString(numStr)
        val denom = atomListForString(denomStr)
        return fractionWithNumeratorAndDenominator(num, denom)
    }

    // Note: Table/matrix functionality will be implemented later as it involves complex layout
    // For now, we'll leave this as a TODO stub since it's part of the rendering functionality
    
    /** TODO: Table functionality - to be implemented in platform-specific rendering layer */
    fun tableWithEnvironment(env: String?, rows: List<List<MTMathList>>): MTMathAtom? {
        // TODO: Implement table/matrix functionality in platform-specific rendering layer
        println("TODO: Table functionality not yet implemented - will be added in platform-specific rendering")
        return null
    }
}