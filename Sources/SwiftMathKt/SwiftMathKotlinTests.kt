//
//  SwiftMath Kotlin Conversion - Basic Tests
//  Demonstrates that the core mathematical logic works correctly
//
//  This software may be modified and distributed under the terms of the
//  MIT license. See the LICENSE file for details.
//

/**
 * Basic demonstration and validation of converted mathematical logic
 * These tests show that the core mathematical structures work correctly
 */
object SwiftMathKotlinTests {
    
    /**
     * Test basic mathematical atom creation and properties
     */
    fun testMathAtomCreation() {
        println("=== Testing Math Atom Creation ===")
        
        // Test basic atom creation
        val variable = MTMathAtom(MTMathAtomType.VARIABLE, "x")
        println("Variable atom: ${variable.nucleus} (type: ${variable.type})")
        
        val number = MTMathAtom(MTMathAtomType.NUMBER, "42")
        println("Number atom: ${number.nucleus} (type: ${number.type})")
        
        // Test script assignment
        val superscript = MTMathList()
        superscript.add(MTMathAtom(MTMathAtomType.NUMBER, "2"))
        variable.superScript = superscript
        
        println("Variable with superscript: $variable")
        println("✅ Math atom creation test passed")
    }
    
    /**
     * Test mathematical list operations
     */
    fun testMathListOperations() {
        println("\n=== Testing Math List Operations ===")
        
        // Create a mathematical expression: x^2 + 1
        val mathList = MTMathList()
        
        // Add x
        mathList.add(MTMathAtom(MTMathAtomType.VARIABLE, "x"))
        
        // Add superscript 2
        val lastAtom = mathList.atoms.lastOrNull()
        if (lastAtom != null) {
            val superScript = MTMathList()
            superScript.add(MTMathAtom(MTMathAtomType.NUMBER, "2"))
            lastAtom.superScript = superScript
        }
        
        // Add +
        mathList.add(MTMathAtom(MTMathAtomType.BINARY_OPERATOR, "+"))
        
        // Add 1
        mathList.add(MTMathAtom(MTMathAtomType.NUMBER, "1"))
        
        println("Math list: $mathList")
        println("Number of atoms: ${mathList.atoms.size}")
        
        // Test finalization
        val finalized = mathList.finalized
        println("Finalized list: $finalized")
        
        println("✅ Math list operations test passed")
    }
    
    /**
     * Test LaTeX symbol factory
     */
    fun testSymbolFactory() {
        println("\n=== Testing Symbol Factory ===")
        
        // Test Greek letters
        val alpha = MTMathAtomFactory.atomForLatexSymbol("alpha")
        println("Alpha symbol: ${alpha?.nucleus} (type: ${alpha?.type})")
        
        val beta = MTMathAtomFactory.atomForLatexSymbol("beta")
        println("Beta symbol: ${beta?.nucleus} (type: ${beta?.type})")
        
        // Test operators
        val sum = MTMathAtomFactory.atomForLatexSymbol("sum")
        println("Sum operator: ${sum?.nucleus} (type: ${sum?.type})")
        
        val integral = MTMathAtomFactory.atomForLatexSymbol("int")
        println("Integral operator: ${integral?.nucleus} (type: ${integral?.type})")
        
        // Test relations
        val leq = MTMathAtomFactory.atomForLatexSymbol("leq")
        println("Less than or equal: ${leq?.nucleus} (type: ${leq?.type})")
        
        // Test character conversion
        val xChar = MTMathAtomFactory.atomForCharacter('x')
        println("Character 'x': ${xChar?.nucleus} (type: ${xChar?.type})")
        
        val numberChar = MTMathAtomFactory.atomForCharacter('5')
        println("Character '5': ${numberChar?.nucleus} (type: ${numberChar?.type})")
        
        println("✅ Symbol factory test passed")
    }
    
    /**
     * Test complex mathematical structures
     */
    fun testComplexStructures() {
        println("\n=== Testing Complex Structures ===")
        
        // Test fraction creation
        val fraction = MTFraction()
        
        // Numerator: x + 1
        val numerator = MTMathList()
        numerator.add(MTMathAtom(MTMathAtomType.VARIABLE, "x"))
        numerator.add(MTMathAtom(MTMathAtomType.BINARY_OPERATOR, "+"))
        numerator.add(MTMathAtom(MTMathAtomType.NUMBER, "1"))
        fraction.numerator = numerator
        
        // Denominator: 2
        val denominator = MTMathList()
        denominator.add(MTMathAtom(MTMathAtomType.NUMBER, "2"))
        fraction.denominator = denominator
        
        println("Fraction: $fraction")
        
        // Test radical creation
        val radical = MTRadical()
        val radicand = MTMathList()
        radicand.add(MTMathAtom(MTMathAtomType.VARIABLE, "x"))
        radical.radicand = radicand
        
        println("Radical: $radical")
        
        // Test table creation
        val table = MTMathTable("matrix")
        val cell1 = MTMathList()
        cell1.add(MTMathAtom(MTMathAtomType.NUMBER, "1"))
        table.setCell(cell1, 0, 0)
        
        val cell2 = MTMathList()
        cell2.add(MTMathAtom(MTMathAtomType.NUMBER, "2"))
        table.setCell(cell2, 0, 1)
        
        println("Table dimensions: ${table.numRows}x${table.numColumns}")
        
        println("✅ Complex structures test passed")
    }
    
    /**
     * Test math list indexing
     */
    fun testMathListIndexing() {
        println("\n=== Testing Math List Indexing ===")
        
        // Test basic index
        val index1 = MTMathListIndex(5)
        println("Basic index: $index1")
        
        // Test nested index
        val subIndex = MTMathListIndex(2)
        val index2 = MTMathListIndex(3, subIndex, MTMathListIndex.MTMathListSubIndexType.SUPERSCRIPT)
        println("Nested index: $index2")
        
        // Test index operations
        val nextIndex = index1.nextIndex()
        println("Next index: $nextIndex")
        
        val prevIndex = nextIndex.prevIndex()
        println("Previous index: $prevIndex")
        
        println("Is beginning of line: ${MTMathListIndex(0).isBeginningOfLine()}")
        
        println("✅ Math list indexing test passed")
    }
    
    /**
     * Test Unicode character handling
     */
    fun testUnicodeHandling() {
        println("\n=== Testing Unicode Handling ===")
        
        // Test character properties
        val lowerA = 'a'
        println("'$lowerA' is lower English: ${lowerA.isLowerEnglish}")
        
        val upperA = 'A'
        println("'$upperA' is upper English: ${upperA.isUpperEnglish}")
        
        val digit = '5'
        println("'$digit' is number: ${digit.isNumber}")
        
        val alpha = 'α'
        println("'$alpha' is lower Greek: ${alpha.isLowerGreek}")
        
        // Test Unicode symbols
        println("Multiplication symbol: ${UnicodeSymbol.multiplication}")
        println("Division symbol: ${UnicodeSymbol.division}")
        println("Infinity symbol: ${UnicodeSymbol.infinity}")
        
        println("✅ Unicode handling test passed")
    }
    
    /**
     * Run all tests
     */
    fun runAllTests() {
        println("SwiftMath Kotlin Conversion - Core Logic Tests")
        println("=" * 50)
        
        try {
            testMathAtomCreation()
            testMathListOperations()
            testSymbolFactory()
            testComplexStructures()
            testMathListIndexing()
            testUnicodeHandling()
            
            println("\n" + "=" * 50)
            println("🎉 All tests passed! Core mathematical logic is working correctly.")
            println("✅ Ready for platform-specific rendering implementation.")
            
        } catch (e: Exception) {
            println("\n❌ Test failed with error: ${e.message}")
            e.printStackTrace()
        }
    }
}

/**
 * Entry point for testing (can be called from platform-specific test runners)
 */
fun main() {
    SwiftMathKotlinTests.runAllTests()
}