# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## What This Repository Is

A **modular Software Development Constitution Framework** — a prompt-engineering control system for AI-assisted development. It is documentation-only; there is no build system, test runner, or application code at the repo root.

The `openspec` CLI tool is available for working with API specs in `openspec/`. Permitted commands are pre-approved in `.claude/settings.local.json`.

## Framework Architecture

Three layers work together to assemble minimal, token-efficient prompts:

### Core Layer (always loaded)
`constitutions/CORE_CONSTITUTION.md` — mandatory baseline for every session. Enforces TDD cycle, commit discipline, refactoring gate, and file-scope isolation.

### Policy Layer (on-demand)
`constitutions/` — fetch only when relevant:

| File | When to load |
|------|-------------|
| `TDD_POLICY.md` | Writing or modifying code |
| `WORKFLOW_POLICY.md` | Feature development lifecycle |
| `REFACTORING_POLICY.md` | Improving existing code |
| `ARCHITECTURE_POLICY.md` | Design or system decisions |
| `CODE_QUALITY_POLICY.md` | Code review or validation |
| `MEMORY_STRATEGY.md` | Long or iterative sessions |

### Prompt Layer (control plane)
`prompts/` — governs policy selection and assembly:
- `POLICY_INDEX.md` — maps policy IDs to intent tags
- `AUTO_RETRIEVAL_RULES.md` — keyword → policy mapping rules
- `PROMPT_ASSEMBLER.md` — decision tree for assembling the final prompt

## Prompt Assembly Flow

1. Always include `CORE_CONSTITUTION`
2. Detect intent from task description using `POLICY_INDEX.md` + `AUTO_RETRIEVAL_RULES.md`
3. Select the minimal set of policies (prefer fewer, avoid overlap)
4. Assemble: `[CORE_CONSTITUTION] + Task description + [Selected policies]`

Quick mapping:
- "implement / feature / code" → TDD + WORKFLOW
- "refactor / improve / clean" → REFACTORING
- "design / architecture" → ARCHITECTURE
- "review / validate" → CODE_QUALITY
- Long session → MEMORY

## Core Engineering Rules

These apply to all work in this repo and any downstream project:

- **TDD cycle**: RED (test files only) → GREEN (production code only) → PAUSE → REFACTOR (only with approval)
- **Commit tags**: `[RED]`, `[GREEN]`, `[REFACTOR]` are mandatory; commits must be atomic and single-purpose
- **Refactoring gate**: Never auto-refactor. Always ask scope (Local vs Global) and wait for confirmation
- **Minimal change**: Smallest possible change only — no opportunistic improvements

## Adding New Policies

Place new `.md` files in `constitutions/`, register them in `prompts/POLICY_INDEX.md` with an ID and tags. Keep each policy small and non-overlapping.

## openspec CLI

Used to work with API specifications in `openspec/`. Run `openspec --help` for available commands. Key subcommands: `spec`, `config`, `new`, `init`, `list`, `status`, `instructions`, `schemas`, `templates`.
