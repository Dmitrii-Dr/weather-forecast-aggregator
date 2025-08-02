# GitHub Copilot Instructions

This file provides guidance for using GitHub Copilot in this repository.

## General Guidelines
- Use Copilot to assist with code generation, documentation, and boilerplate.
- Review all Copilot suggestions for accuracy and security before committing.
- Prefer clear, maintainable code over clever or overly complex solutions.

## Project-Specific Instructions
- Follow the architecture and design described in `DESIGN.md`.
- Use Java 21 and Maven conventions.
- Ensure all code is container-friendly (Docker compatible).
- Write modular, testable code for provider integrations.

## Maven Dependency Management
- All Maven dependency versions must be specified in the parent module's `<dependencyManagement>` section.
- Child modules should reference dependencies without specifying the `<version>` tag, inheriting versions from the parent.

## Contribution
- Document any Copilot-generated code that is non-trivial.
- Report issues or unexpected Copilot behavior in project discussions.

---
Update these instructions as project needs evolve.
