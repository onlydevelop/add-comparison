# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## What This Repository Is

This is a **Modular Software Constitution Framework** — a prompt-driven engineering control system for AI-assisted development. It consists entirely of Markdown policy documents; there is no application code to build or run. The framework enforces strict TDD discipline and minimal-change philosophy through structured, token-efficient prompt assembly.

## Repository Architecture

The framework is organized into three layers:

### 1. Core Layer — `constitutions/CORE_CONSTITUTION.md`
Always loaded. Contains the minimal mandatory ruleset: TDD cycle enforcement, commit discipline, file-scope isolation, and the refactoring gate. All other policies are fetched on-demand.

### 2. Policy Layer — `constitutions/`
Six specialized policy documents loaded based on task context:

| Policy | Loaded when |
|--------|------------|
| `TDD_POLICY.md` | Writing or modifying code |
| `WORKFLOW_POLICY.md` | Development lifecycle / process questions |
| `REFACTORING_POLICY.md` | Improving existing code |
| `ARCHITECTURE_POLICY.md` | Design or architecture decisions |
| `CODE_QUALITY_POLICY.md` | Code review or validation |
| `MEMORY_STRATEGY.md` | Long or iterative sessions |

### 3. Prompt Control Plane — `prompts/`
Three files that govern how policies are selected and assembled:
- **`POLICY_INDEX.md`** — unique IDs and tags for each policy (enables intent → policy mapping)
- **`AUTO_RETRIEVAL_RULES.md`** — keyword-to-policy mapping rules (e.g. "implement" → TDD + WORKFLOW)
- **`PROMPT_ASSEMBLER.md`** — decision tree for assembling the minimal effective prompt

## How to Assemble a Prompt

Always start with `CORE_CONSTITUTION`, then follow the decision tree in `PROMPT_ASSEMBLER.md` to select only the policies relevant to the task. The assembled prompt format is:

```
[CORE_CONSTITUTION content]

Task: <describe the task>

Include:
- <selected policy content(s)>
```

Do not include policies that don't apply — keeping prompts minimal is a core design goal.

## Key Engineering Rules (from CORE_CONSTITUTION)

- **TDD cycle:** RED (test files only) → GREEN (production code only) → PAUSE → REFACTOR (only with explicit approval)
- **Commit tags:** `[RED]`, `[GREEN]`, `[REFACTOR]` are mandatory on every commit
- **Smallest possible changes:** No opportunistic improvements or unrelated cleanup
- **Refactoring gate:** Never auto-refactor; always ask whether scope is Local or Global

## Extending the Framework

Add new policies under `constitutions/` (e.g. `SECURITY_POLICY.md`, `PERFORMANCE_POLICY.md`). Rules:
- Each policy must be small and focused on a single concern
- No overlap with existing policies
- Register new policy IDs and tags in `prompts/POLICY_INDEX.md`
- Add retrieval rules in `prompts/AUTO_RETRIEVAL_RULES.md`

## Archived Content

`archived/CONSTITUTION.md` is the superseded v4 monolithic constitution. It is kept as a reference but is not used in prompt assembly.
