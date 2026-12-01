# DSA Practice (Java)

Data structures & algorithms practice for entry-level SWE interviews. Java 21, Maven, JUnit 5.

## Layout
- `src/main/java/dsa/<pattern>/` — solutions, one class per problem. The header comment holds the approach and complexity.
- `src/test/java/dsa/<pattern>/` — one JUnit test class per solution.
- `templates/ProblemTemplate.java` — copy this for every new problem.

## Run
```bash
mvn test                              # everything
mvn test -Dtest=TwoSumTest            # one problem
mvn test -Dtest='dsa.trees.*Test'     # one pattern
```
Works in IntelliJ: open the folder as a Maven project.

## Rules
1. Timer: 20 min easy / 30 min medium. No peeking at solutions before it ends.
2. Write the approach and complexity in the header *before* coding.
3. Every solution gets tests, including edge cases.
4. Redo anything you missed after 3 days, then 7.
5. Commit every problem: `git commit -m "Add <Problem Name>"`.

## Progress
| # | Problem | Difficulty | Pattern | Date | Redo? |
|---|---------|-----------|---------|------|-------|
| 1 | Two Sum | Easy | Hash map | | |
| 125 | Valid Palindrome | Easy | Two pointers | | |

**Totals:** Easy 2 · Medium 0 · Hard 0
