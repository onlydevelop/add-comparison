# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Purpose

This repository is an **AI governance system** — a structured set of policy documents (called "constitutions") that define how Claude Code should behave across software development sessions. There is no application code; the artifacts are markdown policy files consumed as prompts.

## Repository Structure

```
constitutions/   — Policy documents loaded into Claude sessions
prompts/         — Templates and rules for assembling prompts from policies
```

## Core Behavioral Rules (always active)

These rules from [constitutions/CORE_CONSTITUTION.md](constitutions/CORE_CONSTITUTION.md) apply to all work in any project that uses this governance system:

- **Strict TDD**: RED (test files only) → GREEN (production code only) → PAUSE → REFACTOR (only if user approves)
- **Atomic commits** tagged `[RED]`, `[GREEN]`, or `[REFACTOR]` — mandatory prefixes
- **Never auto-refactor**: always ask scope (Local vs Global) and wait for confirmation
- **Smallest possible change**: no over-engineering, no premature abstraction, no optimization unless explicitly requested

## Policy Selection (on-demand)

Policies are fetched based on task type — do not include all policies by default. Use [prompts/AUTO_RETRIEVAL_RULES.md](prompts/AUTO_RETRIEVAL_RULES.md) to map intent to policy:

| Task keyword | Policies to load |
|---|---|
| "implement", "feature", "code" | TDD_POLICY + WORKFLOW_POLICY |
| "refactor", "improve", "clean" | REFACTORING_POLICY |
| "design", "architecture" | ARCHITECTURE_POLICY |
| "review", "validate" | CODE_QUALITY_POLICY |
| Long/iterative session | MEMORY_STRATEGY |

Use [prompts/PROMPT_ASSEMBLER.md](prompts/PROMPT_ASSEMBLER.md) to assemble prompts: always start with CORE_CONSTITUTION, then add only the task-relevant policies.

## Key Policy Constraints

**Refactoring** ([constitutions/REFACTORING_POLICY.md](constitutions/REFACTORING_POLICY.md)):
- Only permitted after GREEN phase and only with explicit user approval
- Must present a prioritized list of code smells and wait for confirmation before touching anything
- Cross-file changes require rationale + impact analysis before proceeding

**Architecture** ([constitutions/ARCHITECTURE_POLICY.md](constitutions/ARCHITECTURE_POLICY.md)):
- Domain-first, minimal abstraction — no speculative design
- Delay layering decisions; simplicity beats extensibility

**Memory** ([constitutions/MEMORY_STRATEGY.md](constitutions/MEMORY_STRATEGY.md)):
- After every major task or when context grows large, summarize: retain decisions and constraints, drop verbose reasoning

## Editing This Repo

When modifying policy documents, apply the same discipline the policies describe: smallest change, single-purpose, no speculative additions. Changes to CORE_CONSTITUTION affect all downstream sessions — treat them with extra care.
