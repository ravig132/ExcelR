
# Day 03 - Git Branching and Fetching

## Overview
On Day 03 of my ExcelR training, I learned about Git branching and fetching. The session focused on managing multiple development branches, working with remote repositories, and understanding how developers collaborate without directly affecting the main project code.

## Topics Covered

### 1. Introduction to Git Branching

- A branch is an independent line of development.
- Branches allow developers to work on different features separately.
- They help avoid directly modifying the main branch.
- Changes can later be integrated using merging.

### 2. Important Branching Commands

| Command | Description |
|---|---|
| `git branch` | Lists available branches |
| `git branch branch-name` | Creates a new branch |
| `git checkout branch-name` | Switches to another branch |
| `git switch branch-name` | Switches branches |
| `git switch -c branch-name` | Creates and switches to a new branch |
| `git merge branch-name` | Merges another branch into the current branch |
| `git branch -d branch-name` | Deletes a merged local branch |

### 3. Understanding Git Fetch

Git fetch downloads the latest information and commits from a remote repository without automatically merging those changes into the current local branch.

Command:

`git fetch origin`

Important points:
- Fetch retrieves updates from the remote repository.
- It updates remote-tracking branches.
- It does not automatically modify the current working files.
- It allows developers to inspect remote changes before integrating them.

### 4. Git Fetch vs Git Pull

| Git Fetch | Git Pull |
|---|---|
| Downloads remote updates | Downloads and integrates updates |
| Does not automatically merge changes | Integrates changes into current branch |
| Allows inspection before integration | Updates the current branch |
| Safer for reviewing remote changes | Useful for synchronizing local work |

### 5. Working with Remote Branches

Commands practiced:

- `git remote -v` - Displays remote repository URLs.
- `git fetch origin` - Fetches updates from origin.
- `git branch -r` - Lists remote branches.
- `git branch -a` - Lists local and remote branches.
- `git switch branch-name` - Switches to a branch.
- `git merge branch-name` - Integrates branch changes.

## Practical Learning

- Learned how to create new branches.
- Practiced switching between branches.
- Understood the purpose of branching in collaborative development.
- Learned how to fetch updates from remote repositories.
- Explored local and remote branch management.
- Understood the difference between Git Fetch and Git Pull.

## Key Learnings

- Branching supports parallel development.
- Developers can work on different features independently.
- Git Fetch retrieves remote updates without integrating them.
- Git Merge combines changes from different branches.
- Remote branches help developers track work stored on GitHub.

## Outcome
Developed an understanding of Git branching, remote repositories, and fetching operations. Learned how these features support organized development and collaboration in software projects.

## Status
Completed
