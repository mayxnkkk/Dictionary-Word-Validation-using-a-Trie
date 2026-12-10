# Case Study No. 107 – Dictionary Word Validation using a Trie (CO4)

A Java 8+ console application implementing a 26-way **Trie (Prefix Tree)** to distinguish complete dictionary words from incomplete prefixes in `O(L)` time.

## Problem Statement
Given a dictionary, the application must distinguish complete words from incomplete valid prefixes.  
For example, if only `"apple"` is stored, `"app"` is a **valid prefix** (`startsWith("app") = true`) but **not a complete word** (`search("app") = false`).

## Project Files
- `Main.java` – Complete single-file Java implementation (`TrieNode`, `Trie`, interactive menu, input validation, and 15-case built-in test suite)
- `Case_Study_107_Trie_Documentation.pdf` – Full project documentation including pseudocode, Trie structure diagram, state-representation table, manual dry run, complexity analysis, and source listing

## Features
- Lowercase `a–z` validation (`validateWord`) rejecting null, empty strings, uppercase letters, digits, whitespace, and symbols without crashing
- Interactive 7-option console menu:
  1. Insert word
  2. Search exact word
  3. Check prefix
  4. Check both (exact word + valid prefix)
  5. Insert multiple words (space-separated)
  6. Run built-in demo / test suite (15 test cases)
  7. Exit

## How to Compile & Run
```bash
javac Main.java
java Main
```

## Complexity
- **Time Complexity (`insert`, `search`, `startsWith`):** `O(L)` where `L` is word/prefix length
- **Space Complexity:** `O(N * L * 26)` worst case (reduced in practice via prefix sharing)
