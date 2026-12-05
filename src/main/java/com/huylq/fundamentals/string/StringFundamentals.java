package com.huylq.fundamentals.string;

import java.util.IllegalFormatException;
import java.util.Locale;

/**
 * String Fundamentals.
 *
 * A String is a final object: a sequence of UTF-16 code units, not a primitive
 * and not a resizable char array. This class is the entry point. The other
 * classes in this package each take one topic further.
 */
public class StringFundamentals {

  public static void main(String[] args) {
    // 1. What a String is
    whatAStringIs();
    // 2. Ways to create one
    waysToCreate();
    // 3. Indexing
    indexing();
    // 4. null, empty, blank
    nullEmptyBlank();
    // 5. Text blocks
    textBlocks();
    // 6. Formatting
    formatting();
  }

  // ==========================================
  // 1. WHAT A STRING IS
  // ==========================================
  private static void whatAStringIs() {
    System.out.println("\n===== WHAT A STRING IS =====");

    String text = "java";

    // String is a class. The variable holds a reference, not the characters.
    System.out.println("class: " + text.getClass().getName());
    System.out.println("is a CharSequence: " + (text instanceof CharSequence));
    System.out.println("is Comparable: " + (text instanceof Comparable));

    // Two variables can name the same object. Reassigning one does not
    // edit the object the other still points at. -> IMMUTABLE
    String alias = text;
    text = text + " core";
    System.out.println("alias still: " + alias);
    System.out.println("text now:    " + text);
  }

  // ==========================================
  // 2. WAYS TO CREATE ONE
  // ==========================================
  private static void waysToCreate() {
    System.out.println("\n===== WAYS TO CREATE A STRING =====");

    /*
     * This is the most common way to create a String
     * It finds string pool to see if there is existing value. If YES -> return ref, if NO -> create new and return ref
     */
    String literal = "hello";

    /*
     * These way create new String object stored in Heap (not String pool)
     */
    String copy = new String(literal);
    String fromChars = new String(new char[] {'h', 'i'});
    String fromCodePoint = new String(Character.toChars(0x1F600));
    String fromNumber = String.valueOf(42);
    String fromNullObject = String.valueOf((Object) null);

    System.out.println("literal:        " + literal);
    System.out.println("new String:     " + copy);
    System.out.println("from char[]:    " + fromChars);
    System.out.println("from code point:" + fromCodePoint);
    System.out.println("valueOf(42):    " + fromNumber);

    // valueOf(Object) turns a null reference into the four characters n-u-l-l.
    // valueOf(null) does not compile: the call is ambiguous.
    System.out.println("valueOf(null object): [" + fromNullObject + "]");

    // A literal and a copy have the same characters and are different objects.
    // Identity versus content is the subject of StringEquality and StringPool.
    System.out.println("literal == copy:    " + (literal == copy));
    System.out.println("literal.equals(copy): " + literal.equals(copy));
  }

  // ==========================================
  // 3. INDEXING
  // ==========================================
  private static void indexing() {
    System.out.println("\n===== INDEXING =====");

    String word = "hello";

    // Indexes start at 0. charAt returns one UTF-16 code unit, a char.
    System.out.println("length: " + word.length());
    System.out.println("charAt(0): " + word.charAt(0));
    System.out.println("charAt(4): " + word.charAt(4));

    try {
      word.charAt(5);
    } catch (StringIndexOutOfBoundsException e) {
      System.out.println("charAt(5): " + e.getClass().getSimpleName());
    }

    // length() counts code units, not user-perceived characters.
    // This emoji is one code point stored as two chars. StringEncoding covers why.
    String emoji = "😀";
    System.out.println("emoji length (code units): " + emoji.length());
    System.out.println("emoji code points:         " + emoji.codePointCount(0, emoji.length()));
  }

  // ==========================================
  // 4. NULL, EMPTY, BLANK
  // ==========================================
  private static void nullEmptyBlank() {
    System.out.println("\n===== NULL, EMPTY, BLANK =====");

    String empty = "";
    String spaces = "  \n\t";
    String word = "a";

    System.out.println("\"\".isEmpty: " + empty.isEmpty() + ", isBlank: " + empty.isBlank());
    System.out.println("spaces.isEmpty: " + spaces.isEmpty() + ", isBlank: " + spaces.isBlank());
    System.out.println("\"a\".isBlank: " + word.isBlank());

    // A null reference has no object to call. Check null before isEmpty/isBlank.
    String missing = null;
    try {
      System.out.println(missing.isEmpty());
    } catch (NullPointerException e) {
      System.out.println("null.isEmpty: " + e.getClass().getSimpleName());
    }

    System.out.println("blankToNull(\"  \"): " + blankToNull("  "));
    System.out.println("blankToNull(\" a \"): [" + blankToNull(" a ") + "]");
  }

  private static String blankToNull(String raw) {
    if (raw == null || raw.isBlank()) {
      return null;
    }
    return raw.strip();
  }

  // ==========================================
  // 5. TEXT BLOCKS
  // ==========================================
  private static void textBlocks() {
    System.out.println("\n===== TEXT BLOCKS =====");

    // A text block is still a String. The compiler strips the incidental
    // indent shared with the closing delimiter, and keeps a trailing newline
    // when the closing """ sits on its own line.
    String json = """
        {
          "lang": "java"
        }
        """;

    System.out.println("--- text block ---");
    System.out.println(json);
    System.out.println("--- end, length " + json.length() + " ---");

    // A backslash at the end of a line continues it, so this is one line.
    String single = """
        hello \
        world""";
    System.out.println("continued: [" + single + "]");
  }

  // ==========================================
  // 6. FORMATTING
  // ==========================================
  private static void formatting() {
    System.out.println("\n===== FORMATTING =====");

    String greeting = "Hello, %s".formatted("Ada");
    String same = String.format("Hello, %s", "Ada");
    System.out.println(greeting);
    System.out.println("same text: " + greeting.equals(same));

    // The locale chooses separators. Do not rely on the machine default when
    // the result is stored, compared, or sent to another system.
    double amount = 1234.5;
    System.out.println("US: " + String.format(Locale.US, "%,.2f", amount));
    System.out.println("DE: " + String.format(Locale.GERMANY, "%,.2f", amount));

    // A missing argument or a bad specifier fails at runtime, not at compile time.
    try {
      String.format("%d", "nope");
    } catch (IllegalFormatException e) {
      System.out.println("bad format: " + e.getClass().getSimpleName());
    }
  }
}
