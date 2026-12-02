package com.huylq.fundamentals.primitive;

import java.math.BigDecimal;

public class Primitive {

  public static void main(String[] args) {
    // 1. Integer types
    integerTypes();
    // 2. Floating-point types
    floatingPointTypes();
    // 3. Character type
    characterType();
    // 4. Boolean type
    booleanType();
    // 5. Default values
    defaultValues();
    // 6. Type casting
    typeCasting();
    // 7. Overflow and remainder
    overflow();
    // 8. Wrapper classes
    wrapperClasses();
    // 9. Integer cache (autoboxing)
    integerCache();
    // 10. Numeric promotion in expressions
    numericPromotion();
    // 11. Pass-by-value
    passByValue();
  }

  // ==========================================
  // 1. INTEGER TYPES
  // ==========================================
  private static void integerTypes() {
    System.out.println("\n===== INTEGER TYPES =====");

    byte byteValue = 127;
    short shortValue = 32_767;
    int intValue = 2_147_483_647;
    long longValue = 9_223_372_036_854_775_807L;

    System.out.println("byte: " + byteValue);
    System.out.println("short: " + shortValue);
    System.out.println("int: " + intValue);
    System.out.println("long: " + longValue);

    System.out.println("byte size: " + Byte.BYTES + " bytes");
    System.out.println("short size: " + Short.BYTES + " bytes");
    System.out.println("int size: " + Integer.BYTES + " bytes");
    System.out.println("long size: " + Long.BYTES + " bytes");
  }

  // ==========================================
  // 2. FLOATING-POINT TYPES
  // ==========================================
  private static void floatingPointTypes() {
    System.out.println("\n===== FLOATING-POINT TYPES =====");

    float floatValue = 3.14F;
    double doubleValue = 3.141592653589793;

    System.out.println("float: " + floatValue);
    System.out.println("double: " + doubleValue);

    // Floating-point precision issue: 0.1 and 0.2 are not exactly representable
    // in binary, so the sum is off by a tiny amount and != 1.0.
    System.out.println("0.1 + 0.2 = " + (0.1 + 0.2));

    double sum = 0.0;
    for (int i = 0; i < 10; i++) {
      sum += 0.1;
    }
    System.out.println("0.1 x 10 = " + sum + ", equal to 1.0? " + (sum == 1.0));
    // Compare floating point with a tolerance, not with ==.
    System.out.println("abs(diff) < 1e-9: " + (Math.abs(sum - 1.0) < 1e-9));

    // Special values.
    System.out.println("NaN == NaN: " + (Double.NaN == Double.NaN) + " (NaN is never equal to itself)");
    System.out.println("1.0 / 0.0 = " + (1.0 / 0.0));
    System.out.println("0.0 / 0.0 = " + (0.0 / 0.0));

    // Money: use BigDecimal, not double.
    // new BigDecimal(0.1) keeps the double's error; the String form is exact.
    System.out.println("new BigDecimal(0.1) = " + new BigDecimal(0.1));
    System.out.println("BigDecimal 0.1 + 0.2 = " + new BigDecimal("0.1").add(new BigDecimal("0.2")));
  }

  // ==========================================
  // 3. CHARACTER TYPE
  // ==========================================
  private static void characterType() {
    System.out.println("\n===== CHARACTER TYPE =====");

    char character = 'A';
    char unicode = '\u0041';
    char number = 65;

    System.out.println("Character: " + character);
    System.out.println("Unicode: " + unicode);
    System.out.println("ASCII/Unicode value: " + (int) character);
    System.out.println("Character from number: " + number);

    // char is an unsigned 16-bit value (0..65535), not an 8-bit char.
    System.out.println("char max: " + Character.MAX_VALUE);

    // A char in an arithmetic expression is promoted to int, so "ch + 1"
    // adds 1 (66) instead of producing 'B'. String + char, however, concatenates.
    System.out.println("'A' + 1 (arithmetic): " + ('A' + 1));
    System.out.println("'A' + 1 (string):     " + ("A" + 1));
  }

  // ==========================================
  // 4. BOOLEAN TYPE
  // ==========================================
  private static void booleanType() {
    System.out.println("\n===== BOOLEAN TYPE =====");

    boolean isJavaFun = true;
    boolean isCompleted = false;

    System.out.println("isJavaFun: " + isJavaFun);
    System.out.println("isCompleted: " + isCompleted);

    System.out.println("AND: " + (true && false));
    System.out.println("OR: " + (true || false));
    System.out.println("NOT: " + (!true));
  }

  // ==========================================
  // 5. DEFAULT VALUES
  // ==========================================
  private static void defaultValues() {
    System.out.println("\n===== DEFAULT VALUES =====");

    // Instance variables receive default values.
    DefaultValueExample example = new DefaultValueExample();

    System.out.println("byte: " + example.byteValue);
    System.out.println("short: " + example.shortValue);
    System.out.println("int: " + example.intValue);
    System.out.println("long: " + example.longValue);
    System.out.println("float: " + example.floatValue);
    System.out.println("double: " + example.doubleValue);
    System.out.println("char: " + (int) example.charValue);
    System.out.println("boolean: " + example.booleanValue);
    System.out.println("String: " + example.stringValue);
  }

  // ==========================================
  // 6. TYPE CASTING
  // ==========================================
  private static void typeCasting() {
    System.out.println("\n===== TYPE CASTING =====");

    // Widening: smaller -> larger. implicit casting
    int intValue = 100;
    long longValue = intValue;
    double doubleValue = intValue;

    System.out.println("Widening int -> long: " + longValue);
    System.out.println("Widening int -> double: " + doubleValue);

    // Narrowing: larger -> smaller. explicit casting
    double original = 99.99;
    int converted = (int) original;

    System.out.println("Narrowing double -> int: " + converted);

    // long -> int is NOT implicit; it must be cast even when the value fits.
    long big = 1_000_000_000L;
    int castInt = (int) big;

    System.out.println("long -> int (explicit cast): " + castInt);

    // Data loss on narrowing to a smaller integer type.
    int largeValue = 130;
    byte smallValue = (byte) largeValue;

    System.out.println("130 -> byte: " + smallValue);
  }

  // ==========================================
  // 7. OVERFLOW AND REMAINDER
  // ==========================================
  private static void overflow() {
    System.out.println("\n===== OVERFLOW AND REMAINDER =====");

    int maxInt = Integer.MAX_VALUE;

    System.out.println("Max int: " + maxInt);
    System.out.println("Max int + 1: " + (maxInt + 1));

    byte maxByte = Byte.MAX_VALUE;

    System.out.println("Max byte: " + maxByte);
    System.out.println("Max byte + 1: " + (byte) (maxByte + 1));

    // % is a remainder, not a mathematical modulo: the result keeps the sign
    // of the dividend. Use Math.floorMod for a true modulo.
    System.out.println("-7 % 3: " + (-7 % 3));
    System.out.println("Math.floorMod(-7, 3): " + Math.floorMod(-7, 3));
  }

  // ==========================================
  // 8. WRAPPER CLASSES
  // ==========================================
  private static void wrapperClasses() {
    System.out.println("\n===== WRAPPER CLASSES =====");

    int primitive = 100;

    // Autoboxing
    Integer wrapper = primitive;

    // Unboxing
    int unboxed = wrapper;

    System.out.println("Primitive: " + primitive);
    System.out.println("Wrapper: " + wrapper);
    System.out.println("Unboxed: " + unboxed);

    // Wrapper can be null.
    Integer nullableValue = null;

    System.out.println("Nullable Integer: " + nullableValue);

    // == compares object identity; .equals() compares value.
    Integer x = 128;
    Integer y = 128;
    System.out.println("128 == 128 (identity): " + (x == y));
    System.out.println("128 .equals(128):     " + x.equals(y));

    // Unboxing a null throws NullPointerException.
    Integer maybe = null;
    try {
      int n = maybe;
      System.out.println(n);
    } catch (NullPointerException e) {
      System.out.println("Unboxing null threw: " + e.getClass().getSimpleName());
    }
  }

  // ==========================================
  // 9. INTEGER CACHE (AUTOBOXING)
  // ==========================================
  private static void integerCache() {
    System.out.println("\n===== INTEGER CACHE (AUTOBOXING) =====");

    // Autoboxing calls Integer.valueOf, which returns a CACHED instance for the
    // range -128..127. Inside that range two autoboxed values are the SAME
    // object, so == is true -- but that is an accident, not a value comparison.
    Integer a = 127;
    Integer b = 127;
    System.out.println("127 == 127 (autoboxed, cached): " + (a == b) + "  (same object)");

    // Outside the cached range, each autoboxing allocates a new object, so
    // == is false even though the values are equal.
    Integer c = 128;
    Integer d = 128;
    System.out.println("128 == 128 (autoboxed, not cached): " + (c == d) + "  (different objects)");

    // Compare wrapper values with .equals(), never with ==.
    System.out.println("128 .equals(128): " + c.equals(d));

    // The cache range is -128..127 by default; the upper bound can be raised
    // with -Djava.lang.IntegerCache.high=<n>. The same caching applies to
    // Byte, Short and Long (-128..127) and to Character (0..127).
    System.out.println("Byte/Short/Long cache hit for 10: "
        + (Byte.valueOf((byte) 10) == Byte.valueOf((byte) 10)) + ", "
        + (Short.valueOf((short) 10) == Short.valueOf((short) 10)) + ", "
        + (Long.valueOf(10) == Long.valueOf(10)));
  }

  // ==========================================
  // 10. NUMERIC PROMOTION IN EXPRESSIONS
  // ==========================================
  private static void numericPromotion() {
    System.out.println("\n===== NUMERIC PROMOTION =====");

    // Every binary arithmetic operator promotes its operands to at least int.
    // So byte + byte yields an int; storing it back in a byte needs a cast.
    byte x = 100;
    byte y = 100;
    int sum = x + y;
    System.out.println("byte + byte is int: " + sum);
    // byte z = x + y;            // compile error: int cannot convert to byte
    byte z = (byte) (x + y);     // cast back; 200 overflows byte -> -56
    System.out.println("(byte)(100 + 100): " + z);
  }

  // ==========================================
  // 11. PASS-BY-VALUE
  // ==========================================
  private static void passByValue() {
    System.out.println("\n===== PASS-BY-VALUE =====");

    // Java always passes arguments BY VALUE.
    int[] ints = {1, 2, 3};
    tryToSwap(ints[0], ints[1]);
    System.out.println("After trySwap(int, int): " + ints[0] + ", " + ints[1]);

    // For objects, the value that is copied is the REFERENCE. Reassigning the
    // parameter changes only the local copy, so the caller is unaffected.
    String[] strings = {"a", "b"};
    tryToSwapRefs(strings[0], strings[1]);
    System.out.println("After trySwapRefs: " + strings[0] + ", " + strings[1]);

    // But mutating what the reference points to does affect the caller,
    // because both the caller and callee see the same object.
    int[] holder = {10, 20};
    swapInPlace(holder);
    System.out.println("After swapInPlace: " + holder[0] + ", " + holder[1]);
  }

  private static void tryToSwap(int a, int b) {
    int t = a;
    a = b;
    b = t; // affects only the local copies
  }

  private static void tryToSwapRefs(String a, String b) {
    String t = a;
    a = b;
    b = t; // affects only the local copies of the reference
  }

  private static void swapInPlace(int[] array) {
    int t = array[0];
    array[0] = array[1];
    array[1] = t; // mutates the shared object
  }

  // ==========================================
  // HELPER CLASS
  // ==========================================
  static class DefaultValueExample {
    byte byteValue;
    short shortValue;
    int intValue;
    long longValue;
    float floatValue;
    double doubleValue;
    char charValue;
    boolean booleanValue;
    String stringValue;
  }
}
