# Modular Software Constitution Framework

---

## Overview

This repository provides a **modular, token-efficient Software Development Constitution Framework** designed for:

- AI-assisted development (LLM / ChatGPT workflows)
- Strict engineering discipline (TDD, controlled refactoring)
- Scalable prompt construction using **RAG-style assembly**

The system is designed to:
- Minimize token usage
- Prevent context drift
- Enforce deterministic engineering behavior

---

## Key Capabilities

| Capability | Description |
|-----------|------------|
| Core + Modular Policies | Always-load minimal core, fetch others on demand |
| Prompt Assembler | Deterministic prompt construction |
| Auto Retrieval | Tag-based policy selection |
| Token Control | Prevent context explosion |
| Engineering Discipline | Enforced via structured rules |

---

## Repository Structure

```
.
├── archived
│   └── CONSTITUTION.md
├── constitutions
│   ├── ARCHITECTURE_POLICY.md
│   ├── CODE_QUALITY_POLICY.md
│   ├── CORE_CONSTITUTION.md
│   ├── MEMORY_STRATEGY.md
│   ├── REFACTORING_POLICY.md
│   ├── TDD_POLICY.md
│   └── WORKFLOW_POLICY.md
├── prompts
│   ├── AUTO_RETRIEVAL_RULES.md
│   ├── POLICY_INDEX.md
│   └── PROMPT_ASSEMBLER.md
└── README.md
```

---

## System Architecture

### 1. Core Layer (Always Loaded)

File:
- `constitutions/CORE_CONSTITUTION.md`

Responsibilities:
- Enforce TDD cycle
- Commit discipline
- Refactoring gate
- File-scope isolation

---

### 2. Policy Layer (On-Demand)

Location:
- `constitutions/`

| Policy | Purpose |
|-------|--------|
| TDD_POLICY | Coding discipline |
| WORKFLOW_POLICY | Development lifecycle |
| REFACTORING_POLICY | Controlled refactoring |
| ARCHITECTURE_POLICY | Design constraints |
| CODE_QUALITY_POLICY | Code standards |
| MEMORY_STRATEGY | Context management |

---

### 3. Prompt Layer (Control Plane)

Location:
- `prompts/`

#### Files

**PROMPT_ASSEMBLER.md**
- Decision tree for prompt construction

**POLICY_INDEX.md**
- Policy IDs + tags
- Enables mapping: intent → policy

**AUTO_RETRIEVAL_RULES.md**
- Rules for automatic policy selection

---

## How It Works

### Step 1: Load Core
Always include:
```
CORE_CONSTITUTION
```

---

### Step 2: Detect Intent

Using:
- Task description
- Tags from POLICY_INDEX
- Rules from AUTO_RETRIEVAL_RULES

---

### Step 3: Select Policies

Examples:

| Task | Policies |
|-----|--------|
| Feature Development | TDD + WORKFLOW |
| Refactoring | REFACTORING |
| Architecture | ARCHITECTURE |
| Code Review | CODE_QUALITY |
| Long Session | MEMORY |

---

### Step 4: Assemble Prompt

```
[CORE_CONSTITUTION]

Task: <your task>

Include:
- <selected policies>
```

---

## Auto Retrieval Model

### Tag-Based Mapping

Defined in:
- `prompts/POLICY_INDEX.md`

Example:

| Tag | Policy |
|-----|-------|
| coding | TDD |
| refactor | REFACTORING |
| design | ARCHITECTURE |

---

### Rule-Based Selection

Defined in:
- `prompts/AUTO_RETRIEVAL_RULES.md`

Example:

- "implement" → TDD + WORKFLOW
- "refactor" → REFACTORING
- "design" → ARCHITECTURE

---

## Prompt Assembler

Defined in:
- `prompts/PROMPT_ASSEMBLER.md`

Provides:
- Decision tree
- Minimal policy inclusion
- Deterministic assembly logic

---

## Memory & Context Strategy

Defined in:
- `constitutions/MEMORY_STRATEGY.md`

Controls:
- Context growth
- Token limits
- Summarization

Rules:
- Retain decisions
- Drop verbose reasoning
- Periodically compress history

---

## Design Constraints Enforced

### TDD Discipline
- RED → GREEN → PAUSE → REFACTOR
- Strict file isolation

---

### Minimal Change Philosophy
- Smallest possible changes only
- No opportunistic improvements

---

### Refactoring Control
- Explicit approval required
- Strict scope
- Micro-step execution

---

### Anti-Patterns Prevented
- Over-engineering
- Premature abstraction
- Pattern-driven development
- Uncontrolled refactoring

---

## Archived Version

Location:
```
archived/CONSTITUTION.md
```

Purpose:
- Reference legacy full document
- Not used in active prompt assembly

---

## Extending the Framework

Add new policies under:
```
constitutions/
```

Examples:
- PERFORMANCE_POLICY.md
- SECURITY_POLICY.md
- CLOUD_POLICY.md

Rules:
- Keep small and focused
- No overlap
- Add tags in POLICY_INDEX

---

## Operationalization (Next Steps)

### 1. Prompt Builder (Automation)
- Input: task
- Output: assembled prompt

---

### 2. LLM Router
- Detect intent
- Inject policies automatically

---

### 3. Git + CI Integration
- Enforce:
  - Commit format
  - File-scope discipline
  - No large diffs

---

## Philosophy

- Solve only current problem
- Evolve design incrementally
- Avoid unnecessary flexibility
- Control complexity through discipline

---

## Summary

This repository is not just documentation—it is a **prompt-driven engineering control system** enabling:

- Deterministic AI-assisted development
- Strict engineering discipline
- Scalable, low-token workflows
