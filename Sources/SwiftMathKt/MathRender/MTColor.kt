//
//  Created by Mike Griebling on 2022-12-31.
//  Translated from an Objective-C implementation by Markus Sähn.
//  Converted from Swift to Kotlin for Kotlin Multiplatform compatibility.
//
//  This software may be modified and distributed under the terms of the
//  MIT license. See the LICENSE file for details.
//

/**
 * Platform-agnostic color handling stub for Kotlin Multiplatform
 * TODO: This will be implemented in platform-specific rendering layers
 */

/**
 * Color representation using hex strings for platform independence
 */
data class MTColorStub(val hexString: String) {
    
    companion object {
        val RED = MTColorStub("#FF0000")
        val GREEN = MTColorStub("#00FF00") 
        val BLUE = MTColorStub("#0000FF")
        val BLACK = MTColorStub("#000000")
        val WHITE = MTColorStub("#FFFFFF")
        val CLEAR = MTColorStub("#00000000") // Transparent
        
        /**
         * Creates a color from a hex string
         * @param hexString Hex color string like "#FF0000" or "#AARRGGBB"
         */
        fun fromHexString(hexString: String): MTColorStub? {
            if (hexString.isEmpty()) return null
            if (!hexString.startsWith("#")) return null
            
            // Basic validation - should be 7 chars (#RRGGBB) or 9 chars (#AARRGGBB)
            if (hexString.length != 7 && hexString.length != 9) return null
            
            return try {
                // Simple validation by parsing the hex value
                val hexValue = hexString.substring(1).toLong(16)
                MTColorStub(hexString)
            } catch (e: NumberFormatException) {
                null
            }
        }
        
        /**
         * Creates a color from RGB components
         * @param red Red component (0.0 to 1.0)
         * @param green Green component (0.0 to 1.0) 
         * @param blue Blue component (0.0 to 1.0)
         * @param alpha Alpha component (0.0 to 1.0)
         */
        fun fromRGBA(red: Double, green: Double, blue: Double, alpha: Double = 1.0): MTColorStub {
            val r = (red.coerceIn(0.0, 1.0) * 255).toInt()
            val g = (green.coerceIn(0.0, 1.0) * 255).toInt()
            val b = (blue.coerceIn(0.0, 1.0) * 255).toInt()
            val a = (alpha.coerceIn(0.0, 1.0) * 255).toInt()
            
            return if (alpha < 1.0) {
                MTColorStub("#${a.toString(16).padStart(2, '0')}${r.toString(16).padStart(2, '0')}${g.toString(16).padStart(2, '0')}${b.toString(16).padStart(2, '0')}")
            } else {
                MTColorStub("#${r.toString(16).padStart(2, '0')}${g.toString(16).padStart(2, '0')}${b.toString(16).padStart(2, '0')}")
            }
        }
    }
    
    /**
     * Extract RGB components from hex string
     * TODO: To be used by platform-specific implementations
     */
    fun getRGBComponents(): Triple<Double, Double, Double> {
        val hex = hexString.removePrefix("#")
        val hasAlpha = hex.length == 8
        
        val r = if (hasAlpha) hex.substring(2, 4) else hex.substring(0, 2)
        val g = if (hasAlpha) hex.substring(4, 6) else hex.substring(2, 4)
        val b = if (hasAlpha) hex.substring(6, 8) else hex.substring(4, 6)
        
        return Triple(
            r.toInt(16) / 255.0,
            g.toInt(16) / 255.0, 
            b.toInt(16) / 255.0
        )
    }
    
    /**
     * Extract alpha component from hex string
     */
    fun getAlpha(): Double {
        val hex = hexString.removePrefix("#")
        return if (hex.length == 8) {
            hex.substring(0, 2).toInt(16) / 255.0
        } else {
            1.0
        }
    }
}

/**
 * Extension function to create colors from hex strings (Swift-style convenience)
 */
fun MTColorFromHex(hexString: String): MTColorStub? = MTColorStub.fromHexString(hexString)

// TODO: Platform-specific color implementations will replace these stubs
// in Android and Compose Multiplatform versions