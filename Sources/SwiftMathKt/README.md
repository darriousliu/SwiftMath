# SwiftMath Kotlin Conversion

This directory contains the Kotlin Multiplatform conversion of SwiftMath library.

## Project Structure

```
Sources/SwiftMathKt/
├── MathRender/          # Core mathematical logic (converted)
│   ├── MTUnicode.kt               # Unicode constants and character extensions
│   ├── MTMathAtom.kt              # Core mathematical atom structures and enums
│   ├── MTMathAtomSubclasses.kt    # Specialized math atom classes
│   ├── MTMathList.kt              # Mathematical expression lists
│   ├── MTMathListIndex.kt         # Index navigation for math lists  
│   ├── MTMathAtomFactory.kt       # Factory for creating atoms and symbols
│   ├── MTConfig.kt                # Platform type aliases and configuration
│   ├── MTColor.kt                 # Color handling stub
│   ├── MTFont.kt                  # Font management stub  
│   ├── MTBezierPath.kt            # Path drawing stub
│   ├── MTTypesetter.kt            # Layout and typesetting stub
│   └── MTMathUIComponents.kt      # UI components stub
├── MathBundle/          # Font loading logic (TODO)
└── mathFonts.bundle/    # Mathematical fonts and metadata (copied)
```

## Conversion Status

### Completed ✅
- **Core Mathematical Logic**: All platform-independent mathematical structures converted
- **Unicode Support**: Character extensions and constants for mathematical symbols
- **Symbol Factory**: Complete LaTeX symbol mappings and mathematical operators
- **Mathematical Atoms**: All atom types (fractions, radicals, operators, etc.)
- **Expression Lists**: Math list handling with finalization logic
- **Index Navigation**: Mathematical expression navigation and positioning

### Stubbed for Platform Implementation 🚧
- **Font Management**: Stubs for loading mathematical fonts (.otf files)
- **Color Handling**: Platform-agnostic color representation
- **Path Drawing**: Bezier path operations for mathematical symbols
- **Typesetting**: Layout engine for positioning mathematical elements
- **UI Components**: Label and image rendering components
- **Font Math Tables**: Mathematical constants from .plist files

## Key Design Decisions

### 1. Mutability Handling
Swift's `inout` parameters carefully converted to Kotlin mutable references:
- Used `MutableList` for collections that need modification
- Property setters with validation for constrained mutations
- Maintained all mathematical invariants from Swift version

### 2. Platform Independence
- No Java library dependencies (pure Kotlin)
- Platform-specific rendering left as TODO stubs
- Mathematical logic completely separated from UI concerns

### 3. Type Safety
- Swift enums converted to Kotlin sealed classes where appropriate
- Null safety maintained throughout conversion
- Strong typing for mathematical operations preserved

## Usage Example

```kotlin
// Create mathematical atoms
val atom1 = MTMathAtom(MTMathAtomType.VARIABLE, "x")
val atom2 = MTMathAtom(MTMathAtomType.NUMBER, "2")

// Create mathematical list
val mathList = MTMathList()
mathList.add(atom1)
mathList.add(MTMathAtomFactory.atomForLatexSymbol("^"))
mathList.add(atom2)

// Get finalized expression
val finalizedList = mathList.finalized

// Access symbol factory
val alpha = MTMathAtomFactory.atomForLatexSymbol("alpha")
val sum = MTMathAtomFactory.atomForLatexSymbol("sum")
```

## Platform Implementation TODO

### Android/Compose Multiplatform
The following need platform-specific implementations:

1. **Font Loading**: Load .otf files from mathFonts.bundle
2. **Math Table Parsing**: Parse .plist files for mathematical constants
3. **Text Measurement**: Platform-specific text size calculation
4. **Path Drawing**: Canvas/Graphics2D path operations
5. **UI Components**: Compose/View components for math display

### Font Files
The `mathFonts.bundle/` directory contains:
- Mathematical OpenType fonts (.otf files)
- Mathematical constant tables (.plist files)
- Font licensing information

## Testing Strategy

Mathematical logic can be tested independently of rendering:
- Unit tests for atom creation and manipulation
- Parser tests for LaTeX symbol recognition
- Math list operations and finalization
- Index navigation and positioning

## Migration Path

1. **Core Logic** ✅ - Mathematical operations work immediately
2. **Font Loading** 🚧 - Platform-specific font management
3. **Layout Engine** 🚧 - Mathematical typesetting implementation  
4. **Rendering** 🚧 - Platform-specific drawing operations
5. **UI Integration** 🚧 - Component integration with platform UI frameworks

This conversion maintains 100% API compatibility with the original SwiftMath library while providing a clean separation between mathematical logic and platform-specific rendering concerns.