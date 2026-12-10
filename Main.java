import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Case Study No. 107 - Dictionary Word Validation using a Trie (CO4)
 *
 * Represents a single node in a lowercase English alphabet (a-z) Trie.
 * Each node holds up to 26 child references and a flag indicating whether
 * a complete dictionary word ends at this node.
 */
class TrieNode {
    /** Fixed-size array of child pointers corresponding to letters 'a' through 'z'. */
    TrieNode[] children = new TrieNode[26];

    /** True if a complete dictionary word terminates at this node; false otherwise. */
    boolean isEndOfWord;

    /**
     * Initializes an empty TrieNode with no children and isEndOfWord set to false.
     */
    TrieNode() {
        this.isEndOfWord = false;
    }
}

/**
 * Implements a Prefix Tree (Trie) for validating complete dictionary words
 * versus incomplete prefixes over lowercase English letters ('a'-'z').
 */
class Trie {
    /** Root node representing the empty prefix. */
    private final TrieNode root;

    /**
     * Constructs an empty Trie with an initialized root node.
     */
    public Trie() {
        this.root = new TrieNode();
    }

    /**
     * Validates that the given string is non-null, non-empty, and consists
     * strictly of lowercase English letters ('a' to 'z').
     * Rejects null, empty strings, uppercase letters, digits, spaces, and symbols
     * with a clear diagnostic message instead of throwing an exception.
     *
     * @param input the word or prefix string to validate
     * @return true if valid; false otherwise
     */
    public boolean validateWord(String input) {
        if (input == null || input.isEmpty()) {
            System.out.println("[Validation Error] Input cannot be null or empty. "
                    + "Only lowercase letters (a-z) are allowed.");
            return false;
        }

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            if (ch < 'a' || ch > 'z') {
                String charType;
                if (ch >= 'A' && ch <= 'Z') {
                    charType = "uppercase letter";
                } else if (ch >= '0' && ch <= '9') {
                    charType = "digit";
                } else if (Character.isWhitespace(ch)) {
                    charType = "whitespace";
                } else {
                    charType = "symbol";
                }
                System.out.println("[Validation Error] Invalid input \"" + input + "\": contains "
                        + charType + " '" + ch + "' at index " + i
                        + ". Only lowercase letters (a-z) are allowed.");
                return false;
            }
        }
        return true;
    }

    /**
     * Inserts a complete dictionary word into the Trie.
     * Creates missing character nodes along the path and marks the final node
     * with isEndOfWord = true. Duplicate insertions reuse existing nodes safely.
     *
     * @param word the lowercase word to insert
     * @return true if the word was valid and inserted; false if validation failed
     */
    public boolean insert(String word) {
        if (!validateWord(word)) {
            return false;
        }

        TrieNode current = root;
        for (int i = 0; i < word.length(); i++) {
            int index = word.charAt(i) - 'a';
            if (current.children[index] == null) {
                current.children[index] = new TrieNode();
            }
            current = current.children[index];
        }
        current.isEndOfWord = true;
        return true;
    }

    /**
     * Traverses the Trie along the characters of the given string.
     * Shared helper used by both search() and startsWith() to avoid duplicate logic.
     *
     * @param text the validated lowercase string to trace
     * @return the final TrieNode if the full path exists, or null if any character is missing
     */
    private TrieNode findNode(String text) {
        TrieNode current = root;
        for (int i = 0; i < text.length(); i++) {
            int index = text.charAt(i) - 'a';
            if (current.children[index] == null) {
                return null;
            }
            current = current.children[index];
        }
        return current;
    }

    /**
     * Checks whether the exact word was previously inserted into the Trie.
     * Returns false for incomplete prefixes that were not explicitly inserted.
     *
     * @param word the word to search for
     * @return true only if the exact word exists and ends at an end-of-word node
     */
    public boolean search(String word) {
        if (!validateWord(word)) {
            return false;
        }
        TrieNode node = findNode(word);
        return node != null && node.isEndOfWord;
    }

    /**
     * Checks whether any inserted word in the Trie starts with the given prefix.
     * Returns true for both incomplete prefixes and complete words present in the Trie.
     *
     * @param prefix the prefix to verify
     * @return true if at least one stored word begins with this prefix; false otherwise
     */
    public boolean startsWith(String prefix) {
        if (!validateWord(prefix)) {
            return false;
        }
        return findNode(prefix) != null;
    }
}

/**
 * Console application driver for Dictionary Word Validation using a Trie.
 * Provides an interactive menu for inserting words, checking exact words,
 * checking prefixes, batch insertion, and running the built-in test suite.
 */
public class Main {

    /**
     * Stores the outcome of a single automated test case for formatted reporting.
     */
    private static class TestResult {
        final String queryLabel;
        final boolean expected;
        final boolean actual;

        TestResult(String queryLabel, boolean expected, boolean actual) {
            this.queryLabel = queryLabel;
            this.expected = expected;
            this.actual = actual;
        }

        boolean isPassed() {
            return expected == actual;
        }
    }

    /**
     * Prints the interactive console menu options.
     */
    private static void printMenu() {
        System.out.println("\n============================================================");
        System.out.println("  Case Study 107: Dictionary Word Validation using a Trie");
        System.out.println("============================================================");
        System.out.println("  1. Insert word");
        System.out.println("  2. Search exact word");
        System.out.println("  3. Check prefix");
        System.out.println("  4. Check both (exact word + valid prefix)");
        System.out.println("  5. Insert multiple words (space-separated)");
        System.out.println("  6. Run built-in demo / test suite");
        System.out.println("  7. Exit");
        System.out.print("Enter your choice (1-7): ");
    }

    /**
     * Handles Option 1: inserts a single user-provided word into the Trie.
     */
    private static void handleInsertSingle(Trie trie, Scanner scanner) {
        System.out.print("Enter a lowercase word to insert: ");
        if (!scanner.hasNextLine()) {
            return;
        }
        String word = scanner.nextLine();
        if (trie.insert(word)) {
            System.out.println("Inserted \"" + word + "\" into the dictionary.");
        }
    }

    /**
     * Handles Option 2: checks if an exact word exists in the Trie.
     */
    private static void handleSearchExact(Trie trie, Scanner scanner) {
        System.out.print("Enter exact word to search: ");
        if (!scanner.hasNextLine()) {
            return;
        }
        String word = scanner.nextLine();
        if (!trie.validateWord(word)) {
            return;
        }
        boolean found = trie.search(word);
        System.out.println("Word: \"" + word + "\" -> Exact word: " + found);
    }

    /**
     * Handles Option 3: checks if any stored word starts with the given prefix.
     */
    private static void handleCheckPrefix(Trie trie, Scanner scanner) {
        System.out.print("Enter prefix to check: ");
        if (!scanner.hasNextLine()) {
            return;
        }
        String prefix = scanner.nextLine();
        if (!trie.validateWord(prefix)) {
            return;
        }
        boolean validPrefix = trie.startsWith(prefix);
        System.out.println("Prefix: \"" + prefix + "\" -> Valid prefix: " + validPrefix);
    }

    /**
     * Handles Option 4: prints both exact-word and valid-prefix results together.
     */
    private static void handleCheckBoth(Trie trie, Scanner scanner) {
        System.out.print("Enter word/prefix to check: ");
        if (!scanner.hasNextLine()) {
            return;
        }
        String query = scanner.nextLine();
        if (!trie.validateWord(query)) {
            return;
        }
        boolean exactWord = trie.search(query);
        boolean validPrefix = trie.startsWith(query);
        System.out.println("Word: \"" + query + "\" -> Exact word: " + exactWord
                + " | Valid prefix: " + validPrefix);
    }

    /**
     * Handles Option 5: inserts multiple space-separated words in one line.
     * Valid tokens are inserted while invalid tokens are rejected individually.
     */
    private static void handleInsertMultiple(Trie trie, Scanner scanner) {
        System.out.print("Enter space-separated lowercase words: ");
        if (!scanner.hasNextLine()) {
            return;
        }
        String line = scanner.nextLine().trim();
        if (line.isEmpty()) {
            System.out.println("[Validation Error] No words entered. "
                    + "Please provide space-separated lowercase words.");
            return;
        }

        String[] tokens = line.split("\\s+");
        int insertedCount = 0;
        int rejectedCount = 0;

        for (String token : tokens) {
            if (trie.insert(token)) {
                insertedCount++;
            } else {
                rejectedCount++;
            }
        }
        System.out.println("Batch summary -> Inserted: " + insertedCount
                + " | Rejected: " + rejectedCount);
    }

    /**
     * Handles Option 6: runs the built-in test suite on an isolated Trie preloaded with
     * "app", "apple", "apt", "bat", "bath", "a", prints the PASS/FAIL report table,
     * and displays a side-by-side exact-word vs. prefix summary.
     */
    private static void runBuiltInTestSuite() {
        System.out.println("\n--- Running Built-In Test Suite ---");
        Trie testTrie = new Trie();
        String[] preloadWords = {"app", "apple", "apt", "bat", "bath", "a"};

        System.out.print("Preloading dictionary words: ");
        for (int i = 0; i < preloadWords.length; i++) {
            testTrie.insert(preloadWords[i]);
            System.out.print(preloadWords[i] + (i < preloadWords.length - 1 ? ", " : "\n"));
        }

        System.out.println("\nExecuting test cases (validation logs for invalid inputs appear below):");
        List<TestResult> results = new ArrayList<TestResult>();

        // 1. Normal exact-word match
        results.add(new TestResult("search(\"apple\")", true, testTrie.search("apple")));

        // 2 & 3. Prefix-only case: incomplete prefix is not a complete word
        results.add(new TestResult("search(\"appl\")", false, testTrie.search("appl")));
        results.add(new TestResult("startsWith(\"appl\")", true, testTrie.startsWith("appl")));

        // 4 & 5. Word that is also a prefix of a longer word ("app" vs "apple")
        results.add(new TestResult("search(\"app\")", true, testTrie.search("app")));
        results.add(new TestResult("startsWith(\"app\")", true, testTrie.startsWith("app")));

        // 6. Boundary: single-letter stored word
        results.add(new TestResult("search(\"a\")", true, testTrie.search("a")));

        // 7 & 8. Boundary: empty string rejected safely
        results.add(new TestResult("search(\"\")", false, testTrie.search("")));
        results.add(new TestResult("startsWith(\"\")", false, testTrie.startsWith("")));

        // 9 & 10. Boundary: query longer than any stored word
        results.add(new TestResult("search(\"applesauce\")", false, testTrie.search("applesauce")));
        results.add(new TestResult("startsWith(\"applesauce\")", false, testTrie.startsWith("applesauce")));

        // 11. Query completely absent from Trie
        results.add(new TestResult("search(\"cat\")", false, testTrie.search("cat")));

        // 12 & 13. Boundary: uppercase and digit invalid inputs
        results.add(new TestResult("search(\"Apple\")", false, testTrie.search("Apple")));
        results.add(new TestResult("startsWith(\"app1\")", false, testTrie.startsWith("app1")));

        // 14 & 15. Duplicate insertion of an already-present word ("apple")
        testTrie.insert("apple");
        results.add(new TestResult("dup insert(\"apple\") -> search(\"apple\")",
                true, testTrie.search("apple")));
        results.add(new TestResult("dup insert(\"apple\") -> search(\"appl\")",
                false, testTrie.search("appl")));

        // Print formatted test result table
        System.out.println("\n+----------------------------------------+----------+----------+-----------+");
        System.out.printf("| %-38s | %-8s | %-8s | %-9s |%n",
                "Query", "Expected", "Actual", "PASS/FAIL");
        System.out.println("+----------------------------------------+----------+----------+-----------+");

        int passed = 0;
        for (TestResult r : results) {
            String status = r.isPassed() ? "PASS" : "FAIL";
            if (r.isPassed()) {
                passed++;
            }
            System.out.printf("| %-38s | %-8s | %-8s | %-9s |%n",
                    r.queryLabel, r.expected, r.actual, status);
        }
        System.out.println("+----------------------------------------+----------+----------+-----------+");
        System.out.println("Test Summary: " + passed + "/" + results.size() + " passed, "
                + (results.size() - passed) + " failed.");

        // Side-by-side demonstration of Exact Word vs Valid Prefix
        String[] sampleQueries = {"a", "app", "appl", "apple", "applesauce", "bat", "bath", "ba", "cat"};
        System.out.println("\n--- Side-by-Side Query Results (Exact Word vs. Valid Prefix) ---");
        for (String q : sampleQueries) {
            System.out.printf("Word: %-14s -> Exact word: %-5s | Valid prefix: %-5s%n",
                    "\"" + q + "\"", testTrie.search(q), testTrie.startsWith(q));
        }
    }

    /**
     * Application entry point. Runs the interactive console menu loop until the user exits.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Trie dictionaryTrie = new Trie();
        boolean running = true;

        System.out.println("Dictionary Word Validation System initialized.");

        while (running) {
            printMenu();
            if (!scanner.hasNextLine()) {
                System.out.println("\nInput stream closed. Exiting.");
                break;
            }

            String rawChoice = scanner.nextLine().trim();
            int choice;
            try {
                choice = Integer.parseInt(rawChoice);
            } catch (NumberFormatException e) {
                System.out.println("[Input Error] Invalid menu option \"" + rawChoice
                        + "\". Please enter a number between 1 and 7.");
                continue;
            }

            switch (choice) {
                case 1:
                    handleInsertSingle(dictionaryTrie, scanner);
                    break;
                case 2:
                    handleSearchExact(dictionaryTrie, scanner);
                    break;
                case 3:
                    handleCheckPrefix(dictionaryTrie, scanner);
                    break;
                case 4:
                    handleCheckBoth(dictionaryTrie, scanner);
                    break;
                case 5:
                    handleInsertMultiple(dictionaryTrie, scanner);
                    break;
                case 6:
                    runBuiltInTestSuite();
                    break;
                case 7:
                    System.out.println("Exiting Dictionary Word Validation System. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("[Input Error] Choice out of range (" + choice
                            + "). Please enter a number between 1 and 7.");
                    break;
            }
        }

        scanner.close();
    }
}
