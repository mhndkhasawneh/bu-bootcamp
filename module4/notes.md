# Module 4 Notes: Git and GitHub Workflow

## Core ideas
- A **repository** tracks the full history of a project; `git status` shows what changed since the last commit.
- Changes move through three places: working directory → staging area (`git add`) → history (`git commit`).
- Good commit messages are short, in the imperative ("Add …", "Fix …"), and describe one logical change.
- `git push` sends local commits to GitHub; `git pull` brings remote changes down.

## Branches and pull requests
- A **branch** (`git checkout -b feature/...`) lets me work on a change without touching `main`.
- A **pull request** is where the change is reviewed (Files changed tab) before it is merged into `main`.
- After merging, delete the branch and run `git checkout main && git pull` to sync locally.

## Habits to keep
- Commit early and often, one topic per commit.
- Keep build output (`*.class`) out of the repo with `.gitignore`.
- Never commit secrets such as passwords or API keys.
