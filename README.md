# Modular Software Constitution Framework

## Overview

This repository contains a modular, token-efficient Software Development Constitution Framework designed for:

- AI-assisted development (ChatGPT / LLM workflows)
- High-discipline engineering (TDD, controlled refactoring)
- Scalable prompt construction (RAG-style)

The framework enforces:
- Strict TDD discipline
- Minimal change philosophy
- Controlled refactoring
- Zero over-engineering bias

---

## Design Principles

| Principle | Description |
|----------|-------------|
| Minimal Core | Always load a small, strict core |
| On-Demand Policies | Fetch only required rules per task |
| Token Efficiency | Prevent context bloat |
| Deterministic Workflow | Enforce predictable engineering behavior |
| Explicit Control | No implicit refactoring or abstraction |

---

## Repository Structure

.
├── CORE_CONSTITUTION.md
├── TDD_POLICY.md
├── REFACTORING_POLICY.md
├── ARCHITECTURE_POLICY.md
├── CODE_QUALITY_POLICY.md
├── WORKFLOW_POLICY.md
├── MEMORY_STRATEGY.md
└── README.md

---

## Core Concept

### Core Constitution (Always Loaded)
CORE_CONSTITUTION.md is the minimal rule engine:
- TDD cycle enforcement
- Commit discipline
- Refactoring gate
- File-scope isolation

---

### On-Demand Policies (RAG Style)

| Scenario | Required Policies |
|----------|------------------|
| Feature Development | TDD_POLICY, WORKFLOW_POLICY |
| Refactoring | REFACTORING_POLICY |
| Design / Architecture | ARCHITECTURE_POLICY |
| Code Review | CODE_QUALITY_POLICY |
| Long Sessions | MEMORY_STRATEGY |

---

## Usage Pattern

### Prompt Assembly

[CORE_CONSTITUTION]

Task: Implement feature X

Include:
- TDD_POLICY
- WORKFLOW_POLICY

---

## Key Constraints

### TDD Discipline
- RED → GREEN → PAUSE → REFACTOR
- RED: tests only
- GREEN/REFACTOR: code only

### Commit Discipline
- [RED], [GREEN], [REFACTOR]
- Atomic commits only

### Refactoring Control
- User-approved only
- Strict scope
- Micro-step execution

---

## Memory & Context Management

- Periodic summarization
- Retain decisions
- Drop verbose reasoning
- Prevent context drift

---

## Extending

Add new policy files:
- PERFORMANCE_POLICY.md
- SECURITY_POLICY.md
- CLOUD_POLICY.md

Rules:
- Keep small
- No overlap
- Structured format

---

## Philosophy

Solve only the problem in front of you.
Evolve design through disciplined iteration.
Avoid unnecessary flexibility.

---

## Next Steps

- Integrate with workflow
- Automate prompt assembly
- Add org-specific policies
- Enforce via Git/CI
