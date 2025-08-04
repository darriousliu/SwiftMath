//
//  Created by Mike Griebling on 2022-12-31.
//  Translated from an Objective-C implementation by 安志钢.
//  Converted from Swift to Kotlin for Kotlin Multiplatform compatibility.
//
//  This software may be modified and distributed under the terms of the
//  MIT license. See the LICENSE file for details.
//

/**
 * Platform-agnostic configuration and type aliases for Kotlin Multiplatform
 * This file provides stubs for platform-specific types that will be implemented
 * in the actual platform-specific rendering layers (Android/Compose Multiplatform)
 */

// TODO: Platform-specific rendering types - to be implemented in platform layers
typealias MTView = Any // Placeholder for platform-specific view type
typealias MTColor = String // Using string representation for colors (e.g., "#FF0000")
typealias MTBezierPath = Any // Placeholder for platform-specific path type
typealias MTLabel = Any // Placeholder for platform-specific label type
typealias MTRect = MTRectangle // Using our own rectangle type
typealias MTImage = Any // Placeholder for platform-specific image type

/**
 * Platform-agnostic rectangle representation
 */
data class MTRectangle(
    val x: Double,
    val y: Double, 
    val width: Double,
    val height: Double
) {
    companion object {
        val ZERO = MTRectangle(0.0, 0.0, 0.0, 0.0)
    }
}

/**
 * Platform-agnostic edge insets representation
 */
data class MTEdgeInsets(
    val top: Double,
    val left: Double,
    val bottom: Double,
    val right: Double
) {
    companion object {
        val ZERO = MTEdgeInsets(0.0, 0.0, 0.0, 0.0)
    }
}

val MTEdgeInsetsZero = MTEdgeInsets.ZERO

/**
 * TODO: Platform-specific graphics context - to be implemented in platform layers
 */
fun MTGraphicsGetCurrentContext(): Any? {
    // TODO: Return platform-specific graphics context
    println("TODO: MTGraphicsGetCurrentContext - implement in platform-specific layer")
    return null
}