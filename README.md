# Longest Valid Parentheses

Finds the length of the longest valid (well-formed) parentheses substring in a string containing only `'('` and `')'`.

## Problem Statement
Given a string `s` containing just the characters `'('` and `')'`, return the length of the longest valid (well-formed) parentheses substring.

### Examples
- **Input:** `s = "(()"` → **Output:** `2` (longest valid substring is `"()"`)
- **Input:** `s = ")()())"` → **Output:** `4` (longest valid substring is `"()()"`)
- **Input:** `s = ""` → **Output:** `0`

### Constraints
- `0 <= s.length <= 3 * 10^4`
- `s[i]` is `'('` or `')'`.

## Approach: Two-Pass Counter Scan
1. **Left-to-right pass:** Count opening parentheses in `left` and closing parentheses in `right`. Whenever `left == right`, update `maxLength` with `2 * right`. If `right > left`, reset both counters to `0` because an extra `')'` breaks validity.
2. **Right-to-left pass:** Scan from the end of the string (`'('` increments `left`, `')'` increments `right`), updating `maxLength` when `left == right` and resetting when `left > right`. This handles extra leading `'('` characters (such as `"(()"`).

## Complexity Analysis
- **Time Complexity:** $O(n)$, where $n$ is the length of `s` (two linear scans).
- **Space Complexity:** $O(1)$ auxiliary space.

## Project Structure & Usage
- `Main.java` — Contains the `Parenthesis` implementation and a `Main` driver method with sample test cases.

### Compile and Run
```bash
javac Main.java
java Main
