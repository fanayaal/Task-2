# NumberGuessing – Branch Guide (Task 2 Docs)

## Branch Structure (at start of project)
- **main**: Stable production branch.
- **dev**: Integration branch for features.
- **feature1**: Adds quit with negative input and play-again loop; improves messages.
- **feature2**: Additional feature work; to be rebased onto `dev`.
- **feature3**: Hint system over several commits (to be squashed).
- **hotfix**: One-commit urgent change intended for `main`.

## What each branch changes (initial snapshot)
- `main`: Base guessing game.
- `feature1`: Quit-on-negative, play-again loop, clearer messages.
- `feature2`: (Review commits before rebase to understand exact diffs.)
- `feature3`: Hint after 3 attempts (will be squashed to a single commit).
- `hotfix`: Small urgent fix to cherry-pick into `main` then merge back to `dev`.

> I will update this doc again in **Step 8** with a learning summary:
> - merge vs rebase vs squash vs cherry-pick
> - observations about history for feature1/2/3
> - when to use each strategy
