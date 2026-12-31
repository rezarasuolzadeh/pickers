---
name: git
description: Apply project Git rules when staging changes, drafting commit messages, committing, verifying commits or pushing.
---

## Git Commit Rules

### Author Identity

- When committing changes implemented solely by Codex, use Codex as the sole Git author.
- Author name: Codex
- Author email: 267193182+codex@users.noreply.github.com
- Always use the `--author` flag when creating commits.
- Do not add any `Co-authored-by` trailer.
- Preserve the existing Git committer identity.
- Never modify local or global Git configuration.

### Commit Message Format

Always follow Conventional Commits using the following format:

```
<type> (<scope>): <imperative one-liner>.

<why this change matters, in 1-2 short paragraphs>

<optional: BREAKING CHANGE section>
<optional: ticket or PR reference>
```

### Commit Types

- `feat`: Introduce a new feature.
- `fix`: Fix a bug or incorrect behavior.
- `refactor`: Restructure code without changing its behavior.
- `chore`: Perform maintenance or update configurations and dependencies.
- `docs`: Add or update documentation.
- `style`: Apply formatting changes without affecting behavior.
- `perf`: Improve performance.
- `test`: Add or update tests.
- `security`: Fix vulnerabilities or improve security.

### Commit Message Rules

1. Use only the defined commit types.
2. Always include a meaningful, concise scope. Separate words with spaces and capitalize the first letter of every word (e.g., `Change Date Logic`).
3. Keep the subject line under 72 characters.
4. Use imperative mood (e.g., "add", not "added").
5. Do not end the subject line with a period.
6. Write all commit messages in English.
7. Separate the subject and body with a blank line.
8. Explain WHY the change matters, not WHAT changed.
9. Keep the body concise, using 1-2 short paragraphs.
10. Include a `BREAKING CHANGE:` footer when applicable.
11. Reference the relevant ticket or PR at the end when applicable (e.g., `Closes #123`).
12. Never invent ticket or PR references.
13. Avoid vague messages such as "update code" or "fix issues".

### Commit Execution

Use the following command structure:

```bash
git commit --author="Codex <267193182+codex@users.noreply.github.com>" -m "<subject>" -m "<body>"
```

- Review staged changes before committing.
- Only commit changes related to the current task.
- Do not commit unrelated user changes.
- Keep commits atomic and focused on a single purpose.
- Do not commit or push without explicit user approval.
- Verify the author identity and commit message after each commit.
