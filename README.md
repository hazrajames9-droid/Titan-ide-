# Titan IDE

Titan IDE is a professional, production-ready Android-based Integrated Development Environment (IDE) that allows users to build Android applications entirely from their Android devices.

## Features

- **Project Manager**: Create, Import, and Manage projects.
- **File Manager**: Comprehensive file explorer with support for internal/external storage.
- **Code Editor**: Professional editor with syntax highlighting and AI-powered features.
- **AI Integration**: Support for OpenRouter, OpenAI, Gemini, Claude, and more. Fully configurable.
- **Git Integration**: Full Git support (Clone, Commit, Push, Pull).
- **Terminal**: Professional Linux Terminal with Bash support.
- **Build System**: Gradle support to build APKs and AABs.
- **Logcat**: Live log viewer for debugging.

## Architecture

Built with modern Android development standards:
- **Language**: Kotlin
- **UI**: Jetpack Compose
- **Architecture**: MVVM + Clean Architecture + Modular Architecture
- **DI**: Hilt
- **Database**: Room
- **Preferences**: DataStore
- **Networking**: Retrofit + OkHttp
- **Async**: Coroutines + Flow

## Module Structure

- `:app`: The main entry point and navigation.
- `:core:*`: Shared logic, data, domain, and design system modules.
- `:feature:*`: Independent feature modules for Editor, Git, AI, etc.

## Setup AI Provider

Go to **Settings > AI Settings** to add your own AI provider by specifying the Base URL, API Key, and Model Name.
