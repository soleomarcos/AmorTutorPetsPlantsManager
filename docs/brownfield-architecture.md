# AmorTutorPetsPlantsManager Brownfield Architecture Document

## Introduction
This document captures the planned state of the AmorTutorPetsPlantsManager codebase. Since this is a new project, this document describes the initial architecture and setup.

### Document Scope
Comprehensive documentation of the initial system setup.

## Quick Reference - Key Files and Entry Points
The project is in its early stages. Currently, we have:
- **Resource files for internationalization**: `app/src/main/res/values/strings.xml`, `values-pt-rBR/strings.xml`, etc.
- **Project brief**: `.bmad-core/project-brief.md`

## High Level Architecture
### Technical Summary
- **Frontend**: Android (Java) with Material Design 3
- **Backend**: Firebase (Authentication, Firestore, Storage)
- **Monetization**: AdMob + Google Play Billing

### Actual Tech Stack
| Category       | Technology       | Version | Notes |
|----------------|------------------|---------|-------|
| Runtime        | Android          | 12+     |       |
| Language       | Java             | 11      |       |
| UI Framework   | Material Design  | 3       |       |
| Database       | Firebase Firestore |         |       |
| Authentication | Firebase Auth    |         |       |

## Source Tree and Module Organization
### Project Structure (Planned)
```
AmorTutorPetsPlantsManager/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/          # Java source code
│   │   │   ├── res/           # Resources
│   │   │   │   ├── values/    # English strings
│   │   │   │   ├── values-pt-rBR/ # Brazilian Portuguese
│   │   │   │   ├── ...
│   ├── build.gradle           # Module build script
├── .bmad-core/                # Project management files
│   ├── project-brief.md
│   ├── tasks/
│   │   ├── ...                # Task definitions
├── docs/                      # Documentation
│   ├── brainstorming_research.md
│   ├── brownfield-architecture.md
```

## Technical Debt and Known Issues
None at this stage (new project).

## Development and Deployment
### Local Development Setup
1. Open project in Android Studio
2. Build and run on emulator or device

### Build and Deployment Process
- **Build Command**: `./gradlew assembleDebug`
- **Deployment**: To be determined

## Appendix - Useful Commands and Scripts
```bash
./gradlew build  # Build the project
```
