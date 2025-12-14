import functions.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Laboratory Work #5 ===");
        System.out.println("Testing overridden Object methods\n");
        
        testFunctionPoint();
        testArrayTabulatedFunction();
        testLinkedListTabulatedFunction();
        testCrossClassComparisons();
        testCloning();
    }
    
    private static void testFunctionPoint() {
        System.out.println("1. Testing FunctionPoint:");
        
        FunctionPoint p1 = new FunctionPoint(1.0, 2.0);
        FunctionPoint p2 = new FunctionPoint(1.0, 2.0);
        FunctionPoint p3 = new FunctionPoint(1.0, 2.001);
        FunctionPoint p4 = new FunctionPoint(2.0, 2.0);
        
        System.out.println("  toString():");
        System.out.println("    p1 = " + p1);
        System.out.println("    p2 = " + p2);
        System.out.println("    p3 = " + p3);
        
        System.out.println("  equals():");
        System.out.println("    p1.equals(p2): " + p1.equals(p2) + " (expected true)");
        System.out.println("    p1.equals(p3): " + p1.equals(p3) + " (expected false)");
        System.out.println("    p1.equals(p4): " + p1.equals(p4) + " (expected false)");
        System.out.println("    p1.equals(null): " + p1.equals(null) + " (expected false)");
        System.out.println("    p1.equals(\"string\"): " + p1.equals("string") + " (expected false)");
        
        System.out.println("  hashCode():");
        System.out.println("    p1.hashCode(): " + p1.hashCode());
        System.out.println("    p2.hashCode(): " + p2.hashCode());
        System.out.println("    p3.hashCode(): " + p3.hashCode());
        System.out.println("    hashCode match for equal objects: " + 
                         (p1.hashCode() == p2.hashCode()));
        
        System.out.println("  clone():");
        FunctionPoint p1Clone = (FunctionPoint) p1.clone();
        System.out.println("    p1.clone().equals(p1): " + p1Clone.equals(p1));
        System.out.println("    p1 == p1.clone(): " + (p1 == p1Clone) + " (expected false)");
        
        System.out.println();
    }
    
    private static void testArrayTabulatedFunction() {
        System.out.println("2. Testing ArrayTabulatedFunction:");
        
        TabulatedFunction func1 = new ArrayTabulatedFunction(0, 4, 3);
        TabulatedFunction func2 = new ArrayTabulatedFunction(0, 4, 3);
        TabulatedFunction func3 = new ArrayTabulatedFunction(0, 2, 2);
        
        System.out.println("  toString():");
        System.out.println("    func1: " + func1);
        System.out.println("    func2: " + func2);
        System.out.println("    func3: " + func3);
        
        System.out.println("  equals():");
        System.out.println("    func1.equals(func2): " + func1.equals(func2) + " (expected true)");
        System.out.println("    func1.equals(func3): " + func1.equals(func3) + " (expected false)");
        System.out.println("    func1.equals(null): " + func1.equals(null) + " (expected false)");
        
        try {
            func2.setPointY(1, func2.getPointY(1) + 0.001);
            System.out.println("    After changing func2[1].y: func1.equals(func2): " + 
                             func1.equals(func2) + " (expected false)");
        } catch (Exception e) {
            System.out.println("    Error while changing point: " + e.getMessage());
        }
        
        System.out.println("  hashCode():");
        System.out.println("    func1.hashCode(): " + func1.hashCode());
        System.out.println("    func2.hashCode(): " + func2.hashCode());
        System.out.println("    func3.hashCode(): " + func3.hashCode());
        
        System.out.println();
    }
    
    private static void testLinkedListTabulatedFunction() {
        System.out.println("3. Testing LinkedListTabulatedFunction:");
        
        TabulatedFunction func1 = new LinkedListTabulatedFunction(0, 4, 3);
        TabulatedFunction func2 = new LinkedListTabulatedFunction(0, 4, 3);
        
        System.out.println("  toString():");
        System.out.println("    func1: " + func1);
        System.out.println("    func2: " + func2);
        
        System.out.println("  equals():");
        System.out.println("    func1.equals(func2): " + func1.equals(func2) + " (expected true)");
        System.out.println("    func1.equals(null): " + func1.equals(null) + " (expected false)");
        
        System.out.println("  hashCode():");
        System.out.println("    func1.hashCode(): " + func1.hashCode());
        System.out.println("    func2.hashCode(): " + func2.hashCode());
        
        System.out.println();
    }
    
    private static void testCrossClassComparisons() {
        System.out.println("4. Cross-class comparisons:");
        
        double[] xValues = {0.0, 1.0, 2.0, 3.0, 4.0};
        double[] yValues = {0.0, 1.0, 4.0, 9.0, 16.0};
        
        TabulatedFunction arrayFunc = new ArrayTabulatedFunction(xValues, yValues);
        TabulatedFunction listFunc = new LinkedListTabulatedFunction(xValues, yValues);
        
        System.out.println("  arrayFunc: " + arrayFunc);
        System.out.println("  listFunc: " + listFunc);
        
        System.out.println("  equals():");
        System.out.println("    arrayFunc.equals(listFunc): " + arrayFunc.equals(listFunc));
        System.out.println("    listFunc.equals(arrayFunc): " + listFunc.equals(arrayFunc));
        
        try {
            listFunc.setPointY(2, 4.001);
            System.out.println("    After changing listFunc[2].y: arrayFunc.equals(listFunc): " + 
                             arrayFunc.equals(listFunc) + " (expected false)");
        } catch (Exception e) {
            System.out.println("    Error while changing point: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    private static void testCloning() {
        System.out.println("5. Testing cloning (deep copy):");
        
        System.out.println("  a) ArrayTabulatedFunction:");
        ArrayTabulatedFunction arrayOriginal = new ArrayTabulatedFunction(0, 4, 3);
        System.out.println("    Original: " + arrayOriginal);
        
        try {
            ArrayTabulatedFunction arrayClone = (ArrayTabulatedFunction) arrayOriginal.clone();
            System.out.println("    Clone: " + arrayClone);
            System.out.println("    arrayOriginal.equals(arrayClone): " + 
                             arrayOriginal.equals(arrayClone) + " (expected true)");
            
            arrayOriginal.setPointY(1, 100.0);
            System.out.println("    After modifying original:");
            System.out.println("      Original: " + arrayOriginal);
            System.out.println("      Clone: " + arrayClone);
            System.out.println("      arrayOriginal.equals(arrayClone): " + 
                             arrayOriginal.equals(arrayClone) + " (expected false)");
            
        } catch (CloneNotSupportedException e) {
            System.out.println("    Clone error: " + e.getMessage());
        }
        
        System.out.println("  b) LinkedListTabulatedFunction:");
        LinkedListTabulatedFunction listOriginal = new LinkedListTabulatedFunction(0, 4, 3);
        System.out.println("    Original: " + listOriginal);
        
        try {
            LinkedListTabulatedFunction listClone = (LinkedListTabulatedFunction) listOriginal.clone();
            System.out.println("    Clone: " + listClone);
            System.out.println("    listOriginal.equals(listClone): " + 
                             listOriginal.equals(listClone) + " (expected true)");
            
            listOriginal.setPointY(1, 200.0);
            System.out.println("    After modifying original:");
            System.out.println("      Original: " + listOriginal);
            System.out.println("      Clone: " + listClone);
            System.out.println("      listOriginal.equals(listClone): " + 
                             listOriginal.equals(listClone) + " (expected false)");
            
        } catch (CloneNotSupportedException e) {
            System.out.println("    Clone error: " + e.getMessage());
        }
        
        System.out.println();
    }
}
