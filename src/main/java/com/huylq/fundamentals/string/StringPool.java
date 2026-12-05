package com.huylq.fundamentals.string;

/**
 * String Pool and Memory.
 *
 * A string literal is interned: one copy lives in the pool and every
 * occurrence of that literal in the program refers to it. new String(...)
 * does not. The pool has lived on the heap since Java 7, so interned
 * strings can be collected once nothing, including the pool, refers to them.
 */
public class StringPool {

  public static void main(String[] args) {
    // 1. Literals share one object
    literals();
    // 2. new String bypasses the pool
    explicitCopy();
    // 3. intern()
    intern();
    // 4. Constant expressions are folded into the pool
    constantExpressions();
    // 5. What one String object holds
    memoryLayout();
    // 6. When interning helps and when it pins memory
    whenToIntern();
  }

  // ==========================================
  // 1. LITERALS
  // ==========================================
  private static void literals() {
    System.out.println("\n===== LITERALS SHARE ONE OBJECT =====");

    String a = "hello";
    String b = "hello";

    System.out.println("a == b:        " + (a == b)); //true
    System.out.println("a.equals(b):   " + a.equals(b)); //true
    System.out.println("identity hash: " + System.identityHashCode(a)
        + " and " + System.identityHashCode(b)); //same
  }

  // ==========================================
  // 2. new String
  // ==========================================
  private static void explicitCopy() {
    System.out.println("\n===== new String IS A DIFFERENT OBJECT =====");

    String literal = "hello";
    String created = new String(literal);

    // The copy constructor shares the internal byte array and copies the
    // cached hash. It still returns a distinct object, so == is false.
    // Content comparison does not care.
    System.out.println("literal == new String(literal): " + (literal == created)); //false
    System.out.println("equals:                         " + literal.equals(created)); //true

    // Input that was not a literal is not pooled just because the characters match.
    String fromChars = new String(new char[] {'h', 'e', 'l', 'l', 'o'});
    System.out.println("literal == new String(char[]):  " + (literal == fromChars)); //false
  }

  // ==========================================
  // 3. intern()
  // ==========================================
  private static void intern() {
    System.out.println("\n===== intern() =====");

    String literal = "hello";
    String created = new String(literal);

    // intern() returns the pooled instance for these characters (bring the value to find in pool), adding one
    // if the pool does not already have it.
    String pooled = created.intern();

    System.out.println("literal == created:         " + (literal == created)); //false
    System.out.println("literal == created.intern(): " + (literal == pooled)); //true

    String first = new String(new char[] {'p', 'o', 'o', 'l'}).intern();
    String second = new String(new char[] {'p', 'o', 'o', 'l'}).intern();
    System.out.println("two intern() results == :   " + (first == second)); //true
  }

  // ==========================================
  // 4. CONSTANT EXPRESSIONS
  // ==========================================
  private static void constantExpressions() {
    System.out.println("\n===== CONSTANT EXPRESSIONS =====");

    String literal = "hello";

    // Both operands are compile-time constants, so this is one pooled literal.
    String folded = "hel" + "lo";
    System.out.println("\"hel\" + \"lo\" == literal: " + (folded == literal)); //true

    // A final variable initialized with a constant is itself a constant.
    final String prefix = "hel";
    String alsoFolded = prefix + "lo";
    System.out.println("final + \"lo\" == literal:  " + (alsoFolded == literal)); //true

    // A non-final variable is read at runtime. The result is a new String.
    String runtimePrefix = "hel";
    String computed = runtimePrefix + "lo";
    System.out.println("variable + \"lo\" == literal: " + (computed == literal));
    System.out.println("computed.equals(literal):    " + computed.equals(literal));
  }

  // ==========================================
  // 5. MEMORY LAYOUT
  // ==========================================
  private static void memoryLayout() {
    System.out.println("\n===== MEMORY LAYOUT =====");

    // Since Java 9 a String stores bytes, not a char[]. The coder is LATIN1
    // (1 byte per char) when every character is <= U+00FF, and UTF16
    // (2 bytes per char) otherwise. This is compact strings.
    String latin = "java";
    String beyondLatin1 = "ư";

    System.out.println("\"java\" length: " + latin.length());
    System.out.println("\"ư\" code point: U+" + Integer.toHexString("ư".codePointAt(0)));
    System.out.println("\"ư\" fits in Latin-1 (U+00FF)? " + ("ư".codePointAt(0) <= 0xFF));

    // à is U+00E0, so it fits in one Latin-1 byte inside the String.
    // UTF-8 on the wire still uses two bytes. In-memory coder and file
    // encoding are different questions. See StringEncoding.
    String aGrave = "à";
    System.out.println("\"à\" is Latin-1? " + (aGrave.codePointAt(0) <= 0xFF));
    System.out.println("\"à\" UTF-8 byte count: " + aGrave.getBytes(java.nio.charset.StandardCharsets.UTF_8).length);

    System.out.println("A String object is the header, coder, cached hash, and the byte array.");
    System.out.println("length() is the number of chars, not the size of that array on the heap.");
  }

  // ==========================================
  // 6. WHEN TO INTERN
  // ==========================================
  private static void whenToIntern() {
    System.out.println("\n===== WHEN intern() IS A BAD DEFAULT =====");

    // The pool is a JVM-wide table. intern() of a unique string per request
    // (a user id, a full URL, a document) keeps each one reachable for as
    // long as the pool entry lives. That is a memory leak with extra steps.
    //
    // intern() pays off only for a small set of values that repeat a lot
    // and that you would otherwise keep many copies of. G1 string
    // deduplication (-XX:+UseStringDeduplication) can share the byte array
    // of equal strings without making == true, and without a manual intern().
    String requestId = new String("req-1842");
    System.out.println("unique value, leave it unpooled: " + requestId);
    System.out.println("equals a fresh copy? " + requestId.equals(new String("req-1842")));
    System.out.println("== a fresh copy?     " + (requestId == new String("req-1842")));
  }
}
