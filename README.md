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

## 1) Merge vs Rebase vs Squash vs Cherry-pick (What they do, when to use)

- **Merge**  
  - *What it does:* Creates a merge commit that joins histories while preserving
     both branches’ original commits.  
  - *Use when:* You want to keep full context of parallel work
     (e.g., integrating a feature or bringing `main` into a long-lived branch). 
     Low risk; history may look branched.

- **Rebase**  
  - *What it does:* Rewrites a branch so its commits replay on top of 
     another base (linearizes history).  
  - *Use when:* You want a clean, linear history on an integration branch 
     (e.g., rebase `feature2` onto latest `dev` before merging). Requires 
     resolving conflicts once per commit being replayed.

- **Squash (interactive rebase with `squash/fixup`)**  
  - *What it does:* Combines several WIP commits into one meaningful 
     commit with a clean message.  
  - *Use when:* A feature branch has noisy commits (“fix typo”, “oops”) and 
     you want a single, reviewable commit before merging (e.g., what we did on `feature3`).

- **Cherry-pick**  
  - *What it does:* Applies a single commit (or range) from one branch onto another branch.  
  - *Use when:* You need an urgent fix on `main` without pulling 
     in the rest of `dev` (e.g., hotfixes). Then merge `main` back into `dev` 
     to keep them consistent.

### 2) What I observed in history (feature1 vs feature2 vs feature3)

- **feature1 (plain merge)**  
  - Merged into `dev` without rewriting. History shows a merge commit; individual 
    WIP commits remain visible. Good for preserving raw timeline, but history is 
    a bit branched.

- **feature2 (rebased onto dev, then merged)**  
  - I rebased `feature2` on top of the latest `dev`, resolved conflicts, then merged.
    `dev` history remained **linear** (cleaner to read). Rebase made conflicts 
     happen at once during replay; final merge into `dev` was fast-forward or a 
     very small merge.

- **feature3 (squashed, then rebased/merged)**  
  - I squashed 4 noisy commits into **one**: “Add hint system to show proximity 
    after 3 attempts”. Then rebased onto `dev` and merged. Result: `dev` history 
    has a single, meaningful feature commit—very readable.

- **Hotfixes**  
  - I cherry-picked hotfix commits onto `main`, then merged `main` back 
    into `dev`. Now both branches share the same fix.

### 3) When I’d choose each strategy on a real team

- **Merge:** Fast, safe integration; use for frequent syncs from 
    `dev` → feature, or when preserving exact history matters.  
- **Rebase:** Before opening a PR, to present a clean story; also to keep 
    `dev` linear. Avoid rebasing shared public branches.  
- **Squash:** Before merging a feature with lots of small commits; improves 
    code review and `git blame` signal.  
- **Cherry-pick:** For targeted fixes (security/urgent bug) to `main` without 
    backporting full feature sets; always follow with `main` → `dev` merge 
    to avoid divergence.


> I will update this doc again in **Step 8** with a learning summary:
> - merge vs rebase vs squash vs cherry-pick
> - observations about history for feature1/2/3
> - when to use each strategy
