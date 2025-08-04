//
//  Created by Mike Griebling on 2022-12-31.
//  Translated from an Objective-C implementation by Kostub Deshmukh.
//  Converted from Swift to Kotlin for Kotlin Multiplatform compatibility.
//
//  This software may be modified and distributed under the terms of the
//  MIT license. See the LICENSE file for details.
//

object UnicodeSymbol {
    const val multiplication = "\u00D7"
    const val division = "\u00F7"
    const val fractionSlash = "\u2044"
    const val whiteSquare = "\u25A1"
    const val blackSquare = "\u25A0"
    const val lessEqual = "\u2264"
    const val greaterEqual = "\u2265"
    const val notEqual = "\u2260"
    const val squareRoot = "\u221A" // \sqrt
    const val cubeRoot = "\u221B"
    const val infinity = "\u221E" // \infty
    const val angle = "\u2220" // \angle
    const val degree = "\u00B0" // \circ
    
    const val capitalGreekStart = 0x0391u
    const val capitalGreekEnd = 0x03A9u
    const val lowerGreekStart = 0x03B1u
    const val lowerGreekEnd = 0x03C9u
    const val planksConstant = 0x210eu
    const val lowerItalicStart = 0x1D44Eu
    const val capitalItalicStart = 0x1D434u
    const val greekLowerItalicStart = 0x1D6FCu
    const val greekCapitalItalicStart = 0x1D6E2u
    const val greekSymbolItalicStart = 0x1D716u
    
    const val mathCapitalBoldStart = 0x1D400u
    const val mathLowerBoldStart = 0x1D41Au
    const val greekCapitalBoldStart = 0x1D6A8u
    const val greekLowerBoldStart = 0x1D6C2u
    const val greekSymbolBoldStart = 0x1D6DCu
    const val numberBoldStart = 0x1D7CEu
    
    const val mathCapitalBoldItalicStart = 0x1D468u
    const val mathLowerBoldItalicStart = 0x1D482u
    const val greekCapitalBoldItalicStart = 0x1D71Cu
    const val greekLowerBoldItalicStart = 0x1D736u
    const val greekSymbolBoldItalicStart = 0x1D750u
    
    const val mathCapitalScriptStart = 0x1D49Cu
    const val mathCapitalTTStart = 0x1D670u
    const val mathLowerTTStart = 0x1D68Au
    const val numberTTStart = 0x1D7F6u
    const val mathCapitalSansSerifStart = 0x1D5A0u
    const val mathLowerSansSerifStart = 0x1D5BAu
    const val numberSansSerifStart = 0x1D7E2u
    const val mathCapitalFrakturStart = 0x1D504u
    const val mathLowerFrakturStart = 0x1D51Eu
    const val mathCapitalBlackboardStart = 0x1D538u
    const val mathLowerBlackboardStart = 0x1D552u
    const val numberBlackboardStart = 0x1D7D8u
}

/**
 * Extension functions for Char to provide Unicode and math-related functionality
 */
val Char.utf32Char: UInt
    get() = this.code.toUInt()

val Char.isLowerEnglish: Boolean
    get() = this >= 'a' && this <= 'z'

val Char.isUpperEnglish: Boolean
    get() = this >= 'A' && this <= 'Z'

val Char.isNumber: Boolean
    get() = this >= '0' && this <= '9'

val Char.isLowerGreek: Boolean
    get() {
        val uch = this.utf32Char
        return uch >= UnicodeSymbol.lowerGreekStart && uch <= UnicodeSymbol.lowerGreekEnd
    }

val Char.isCapitalGreek: Boolean
    get() {
        val uch = this.utf32Char
        return uch >= UnicodeSymbol.capitalGreekStart && uch <= UnicodeSymbol.capitalGreekEnd
    }

val Char.greekSymbolOrder: UInt?
    get() {
        val greekSymbols = listOf<UInt>(0x03F5u, 0x03D1u, 0x03F0u, 0x03D5u, 0x03F1u, 0x03D6u)
        val index = greekSymbols.indexOf(this.utf32Char)
        return if (index != -1) index.toUInt() else null
    }

val Char.isGreekSymbol: Boolean
    get() = this.greekSymbolOrder != null