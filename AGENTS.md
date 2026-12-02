# Java-DSA Automatic LeetCode-to-GitHub Workflow

## Trigger

Execute this workflow **automatically** (with zero manual Git steps from the user) whenever the user provides:
1. A LeetCode problem statement or LeetCode problem link, **and**
2. A Java solution in the chat.

## Automatic Workflow

1. **Identify Problem Metadata**:
   - Determine the LeetCode problem number, title, slug, difficulty (`Easy`, `Medium`, or `Hard`), and primary DSA topic (e.g., `Arrays`, `Strings`, `LinkedList`, `Trees`, `Graphs`, `DynamicProgramming`, `BinarySearch`, `TwoPointers`, `SlidingWindow`, `Stack`, `Queue`, `Heap`, `Hashing`, `Recursion`, `Backtracking`, `Greedy`, `BitManipulation`, `Math`, `Tries`).
2. **Analyze Solution**:
   - Review the submitted Java code for correctness, edge cases, and readability.
3. **Check Syntax & Logic Errors**:
   - Check for syntax errors and logical/edge-case bugs. If `javac` is available, compile-check or verify cleanly; report any issues clearly to the user.
4. **Calculate Complexity**:
   - Compute exact **Time Complexity** and **Auxiliary Space Complexity** with brief justification.
5. **Save Solution Safely**:
   - Save the Java file at `<Topic>/<Number>_<PascalCaseTitle>.java` (e.g., `Arrays/1480_RunningSumOf1dArray.java`), including a header comment with problem number, title, link, difficulty, status, time/space complexity, and date.
   - **Backup Rule**: If the target `.java` file already exists, **never** overwrite it without first copying the existing file to `.backups/<Topic>/<Filename>.<yyyyMMdd-HHmmss>.bak`.
6. **Update `progress.json`**:
   - Maintain `progress.json` at the repo root with summary stats (`total`, `solved`, `pendingVerification`, `byDifficulty`, `byTopic`) and a `problems` array.
   - **No Duplicates**: Match by problem `number` (or `slug`). If an entry already exists, update it in place rather than adding a duplicate.
7. **Update `README.md`**:
   - Update the summary statistics (Total, Solved, Pending Verification, Easy/Medium/Hard counts, topic breakdown) and the problems table in `README.md`.
8. **Generate Commit Message**:
   - Create a descriptive conventional commit message, e.g.:
     `feat(arrays): add 1480. Running Sum of 1d Array [Solved]`
9. **Automatic Git Add, Commit, and Push**:
   - Check `git status` first to handle any existing uncommitted changes safely (never discard unrelated changes).
   - Stage the updated files (`git add <files>`), commit (`git commit -m "..."`), and push directly to `origin main` (`git push origin main`).
   - **Safety Rules**:
     - Never force-push (`--force` / `-f` is strictly forbidden).
     - Never expose credentials, tokens, or secrets in files, commit messages, or chat output.
     - If push fails due to non-fast-forward remote changes, run `git pull --rebase origin main` only if safe, then retry `git push origin main`. Otherwise explain the exact error.
10. **Confirm Push & Report**:
    - Report the analysis, complexities, file path, acceptance status, whether `git push origin main` succeeded, and the resulting commit hash (`git rev-parse --short HEAD`).

## Acceptance Status Rules

- **Do NOT falsely mark a problem as LeetCode Accepted.**
- Mark status as **`Solved`** **only** if the user provides an Accepted submission (screenshot or output) or explicitly confirms that it passed on LeetCode.
- Otherwise, save the problem with status **`Pending Verification`**.
