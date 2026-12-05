package com.huylq.fundamentals.string;

/**
 * String Immutability.
 *
 * No method of String changes the characters of an existing instance.
 * Methods that look like edits return a new String. That is what makes
 * the string pool, the cached hash, and unlocked sharing safe.
 */
public class StringImmutability {

  public static void main(String[] args) {
    // 1. Reassignment is not mutation
    reassignment();
    // 2. Methods return a new string
    methodsReturnNewStrings();
    // 3. Constructors and toCharArray copy
    defensiveCopy();
    // 4. substring copies, except the whole string
    substringCopies();
    // 5. Why the design is safe to share
    whyItMatters();
  }

  // ==========================================
  // 1. REASSIGNMENT IS NOT MUTATION
  // ==========================================
  private static void reassignment() {
    System.out.println("\n===== REASSIGNMENT IS NOT MUTATION =====");

    String original = "java";
    String alias = original;

    // This binds the variable to a different object. `alias` still
    // refers to the first one, whose characters are untouched.
    original = original.concat(" core");

    System.out.println("original: " + original);
    System.out.println("alias:    " + alias);
  }

  // ==========================================
  // 2. METHODS RETURN A NEW STRING
  // ==========================================
  private static void methodsReturnNewStrings() {
    System.out.println("\n===== METHODS RETURN A NEW STRING =====");

    String word = "Java";

    String upper = word.toUpperCase();
    String replaced = word.replace('J', 'L');
    String concatenated = word.concat("!");

    System.out.println("word:        " + word);
    System.out.println("upper:       " + upper + ", same object? " + (word == upper));
    System.out.println("replaced:    " + replaced);
    System.out.println("concatenated:" + concatenated);

    // A transformation that changes nothing can return the same instance.
    // concat("") is specified to return this. Do not depend on that for
    // other methods: toUpperCase of an already-upper string often does,
    // but that is an optimization, not the way to compare text.
    System.out.println("concat(\"\") == word: " + (word.concat("") == word));
    System.out.println("toUpperCase of JAVA == itself: " + ("JAVA".toUpperCase() == "JAVA"));
  }

  // ==========================================
  // 3. CONSTRUCTORS AND toCharArray COPY
  // ==========================================
  private static void defensiveCopy() {
    System.out.println("\n===== THE CHAR ARRAY IS COPIED =====");

    // new String(char[]) copies. Later writes to the array do not leak in.
    char[] data = {'a', 'b'};
    String fromArray = new String(data);
    data[0] = 'z';
    System.out.println("after editing the source array: " + fromArray);

    // toCharArray copies the other way. Editing the result does not leak out.
    char[] copy = fromArray.toCharArray();
    copy[0] = 'q';
    System.out.println("after editing toCharArray():    " + fromArray);

    // There is no setCharAt on String. The mutable types are StringBuilder
    // and StringBuffer, and they are different objects.
    StringBuilder builder = new StringBuilder(fromArray);
    builder.setCharAt(0, 'z');
    System.out.println("builder: " + builder + ", string: " + fromArray);
  }

  // ==========================================
  // 4. SUBSTRING COPIES
  // ==========================================
  private static void substringCopies() {
    System.out.println("\n===== SUBSTRING =====");

    String word = "hello";

    // end index is exclusive. "hello".substring(1, 4) is "ell".
    String middle = word.substring(1, 4);
    System.out.println("substring(1, 4): " + middle);
    System.out.println("same object as word? " + (middle == word));

    // A substring of the entire string returns this. A partial substring
    // allocates its own array. Very old JDKs shared the array, which kept
    // a large source alive through a small substring. That is gone.
    String whole = word.substring(0, word.length());
    System.out.println("substring of the whole string == word: " + (whole == word));
    System.out.println("substring(0, 0) is the shared empty string: " + (word.substring(0, 0) == ""));
  }

  // ==========================================
  // 5. WHY IT MATTERS
  // ==========================================
  private static void whyItMatters() {
    System.out.println("\n===== WHY IMMUTABILITY MATTERS =====");

    // The class is final, so a subclass cannot override a method and make
    // a String appear to change. The character storage is private and final.
    //
    // The hash field is not final: hashCode() fills it in on first use.
    // That write only goes from "not computed" to "computed", and the
    // result comes entirely from the characters, so the object still
    // behaves as immutable. Callers can share it without locks.
    String shared = "cache-me";
    int first = shared.hashCode();
    int second = shared.hashCode();
    System.out.println("hash is stable: " + first + " == " + second + " ? " + (first == second));

    // Because the characters never change, a String is a safe map key and
    // a safe value to publish to other threads. A StringBuilder is not.
    System.out.println("class is final: " + java.lang.reflect.Modifier.isFinal(String.class.getModifiers()));

    /*
     * We usually use String to store env datalike url, connection, username, password
     * String need to be immutable to ensure security
     */

    // Environment configuration
    String dbUrl = "jdbc:postgresql://localhost:5432/payment_db";
    String username = "admin";
    String password = "SuperSecret123";

    System.out.println("=== Original Configuration ===");
    System.out.println("URL: " + dbUrl);
    System.out.println("Username: " + username);

    // Attempt to modify the password
    String modifiedPassword = password.concat("_HACKED");

    System.out.println("\n=== After Modification Attempt ===");
    System.out.println("Original password: " + password);
    System.out.println("Modified password: " + modifiedPassword);

    // Original String remains unchanged
    System.out.println("\n=== Immutability Verification ===");
    System.out.println("Same reference: " + (password == modifiedPassword));
    System.out.println("Original password unchanged: "
        + password.equals("SuperSecret123"));

  }
}
