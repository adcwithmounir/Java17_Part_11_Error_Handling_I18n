<div align="center">

# ☕ Java SE 17 — Part 11: Error Handling & i18n

### Master exceptions, try/catch/finally, automatic resource management, formatting & localization and prepare for the OCP 1Z0-829 certification

**Source code for the video course by _ADC with Mounir_**

[![Java](https://img.shields.io/badge/Java-SE%2017-58A6FF?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/projects/jdk/17/)
[![YouTube](https://img.shields.io/badge/Watch%20on-YouTube-FF0000?style=for-the-badge&logo=youtube&logoColor=white)](https://tinyurl.com/java17fundamental)

</div>

---

## 📖 About this repository

This repository contains **all the code examples** shown in **Part 11 — Error Handling & i18n** of the *Java SE 17 Full Course* on the **ADC with Mounir** YouTube channel.

Every folder matches one video. Open the folder, follow along with the video, run the code, break it, fix it — that is the fastest way to really learn Java.

All examples are built around the same **streaming-platform project** as the rest of the course (videos, players, viewers, subscriptions…), so every error has a real cause: a missing video, an empty title, a lost connection, or a price shown in the wrong currency.

---

## 🎯 Who is this for?

| | Profile | How to use this repo |
|---|---|---|
| 🟢 | **Learners who finished Parts 1 to 10** — comfortable with methods, inheritance and interfaces | Follow the folders in order, one video at a time |
| 🔵 | **Developers coming from JavaScript, Python, C# or Kotlin** | Jump to the topics you need — checked exceptions, try-with-resources and resource bundles are specific to Java |
| 🟠 | **OCP 1Z0-829 candidates** | Focus on the 🎓 exam traps and practice questions in each video — checked vs unchecked, unreachable code, `catch` order and overriding rules are heavily tested |

---

## 🗂️ Course content

| # | Folder | Video topic | What you'll learn | Status |
|:-:|---|---|---|:-:|
| 1 | `Part_11_1_Error_Handling_I18n` | **When things go wrong in Java** | What an exception is, checked and unchecked exceptions, errors, handle or declare, `throw` vs `throws`, unreachable code, what an overriding method may declare, three ways to print an exception, reading a stack trace | ✅ |
| 2 | `Part_11_2_Error_Handling_I18n` | **The exception classes to know** | The exceptions and errors you meet most often, and who throws them | ✅ |
| 3 | `Part_11_3_Error_Handling_I18n` | **Catching problems the right way** | `try`, `catch` and `finally`, the order of `catch` blocks, multi-catch | ✅ |
| 4 | `Part_11_4_Error_Handling_I18n` | **Closing resources automatically** | try-with-resources, `AutoCloseable`, closing order, suppressed exceptions | ✅ |
| 5 | `Part_11_5_Error_Handling_I18n` | **Formatting numbers, dates and messages** | Number, date and time patterns, custom text in a format | ✅ |
| 6 | `Part_11_6_Error_Handling_I18n` | **Speaking every user's language** | `Locale`, numbers, currencies and dates for each country | ✅ |
| 7 | `Part_11_7_Error_Handling_I18n` | **Translating an app with resource bundles** | Properties files, how Java finds the right bundle, messages with parameters | ✅ |
| 8 | NO LABS (see the video) | **Chapter Review & Practice Questions** | Summary, exam essentials and OCP-style practice questions | ✅ |

> ✅ Available · 🔜 Coming soon — the repo is updated as new videos are released.

---

## 🎓 OCP 1Z0-829 objectives covered

- **Handling Exceptions**
  - Handle exceptions using try/catch/finally, try-with-resources, and multi-catch blocks, including custom exceptions
- **Implementing Localization**
  - Implement localization using locales, resource bundles, parse and format messages, dates, times, and numbers including currency and percentage values

---

## 🛠️ Prerequisites

- **JDK 17** installed ([Eclipse Temurin](https://adoptium.net/) or [Oracle JDK](https://www.oracle.com/java/technologies/downloads/#java17))
- A code editor — the course uses **VS Code** with the *Extension Pack for Java*, but any IDE works (IntelliJ IDEA, Eclipse…)
- The **basics of Java**: syntax (covered in [Part 1](https://github.com/adcwithmounir/Java17_Part_1_Fundamentals_Core_Syntax)), methods (covered in [Part 5](https://github.com/adcwithmounir/Java17_Part_5_Functions_Parameters)), and classes and inheritance (covered in [Part 6](https://github.com/adcwithmounir/Java17_Part_6_Object_Oriented_Basics))

Check your installation:

```bash
javac -version   # should print 17.x
java  -version   # should print 17.x
```

---

## 🚀 Getting started

```bash
# 1. Clone the repository
git clone https://github.com/adcwithmounir/Java17_Part_11_Error_Handling_I18n.git
cd Java17_Part_11_Error_Handling_I18n

# 2. Open the folder of the video you are watching
cd Part_11_1_Error_Handling_I18n
```

Each folder is independent. You can open it directly in VS Code, or compile and run from the terminal:

```bash
# Compile all the classes of the folder
javac *.java

# Run the class that has the main method (no .class extension!)
java StreamPlayer
```

---

## 📺 Watch the course

| Resource | Link |
|---|---|
| 📃 Part 11 playlist | [Java SE 17 (Part 11) Error Handling & i18n](https://www.youtube.com/playlist?list=PLX2PC8bVPflg) |
| 📃 Part 1 playlist (start here if you're new) | [tinyurl.com/java17fundamental](https://tinyurl.com/java17fundamental) |
| 📃 All the course playlists | [youtube.com/@ADCWithMounir/playlists](https://www.youtube.com/@ADCWithMounir/playlists) |
| 💻 Source code (this repo) | [github.com/adcwithmounir/Java17_Part_11_Error_Handling_I18n](https://github.com/adcwithmounir/Java17_Part_11_Error_Handling_I18n) |

---

## 🧭 Course roadmap

This repository is **Part 11** of a complete Java SE 17 course. Each part has its own repository.

| Part | Topic | Status |
|:-:|---|:-:|
| 1 | [Java Fundamentals / Core Syntax](https://github.com/adcwithmounir/Java17_Part_1_Fundamentals_Core_Syntax) | ✅ |
| 2 | [Expressions & Computations](https://github.com/adcwithmounir/Java17_Part_2_Expressions_Computations) | ✅ |
| 3 | [Control Flow & Conditionals](https://github.com/adcwithmounir/Java17_Part_3_Control_Flow_Conditionals) | ✅ |
| 4 | [Essential Java Libraries](https://github.com/adcwithmounir/Java17_Part_4_Essential_Java_Libraries) | ✅ |
| 5 | [Functions & Parameters](https://github.com/adcwithmounir/Java17_Part_5_Functions_Parameters) | ✅ |
| 6 | [Object-Oriented Basics](https://github.com/adcwithmounir/Java17_Part_6_Object_Oriented_Basics) | ✅ |
| 7 | [Interfaces & Abstract Types](https://github.com/adcwithmounir/Java17_Part_7_Interfaces_Abstract_Types) | ✅ |
| 8 | [Functional Programming](https://github.com/adcwithmounir/Java17_Part_8_Functional_Programming) | ✅ |
| 9 | [Data Structures & Type Safety](https://github.com/adcwithmounir/Java17_Part_9_Data_Structures_Type_Safety) | ✅ |
| 10 | [Data Processing Pipelines](https://github.com/adcwithmounir/Java17_Part_10_Data_Processing_Pipelines) | ✅ |
| 11 | [Error Handling & i18n](https://github.com/adcwithmounir/Java17_Part_11_Error_Handling_I18n) | ✅ |
| 12 | [Java Module System (JPMS)](https://github.com/adcwithmounir/Java17_Part_12_Java_Module_System) | ✅ |
| 13 | [Multithreading & Parallelism](https://github.com/adcwithmounir/Java17_Part_13_Multithreading_Parallelism) | ✅ |
| 14 | [File & Stream Operations](https://github.com/adcwithmounir/Java17_Part_14_File_Stream_Operations) | ✅ |
| 15 | [Database Connectivity](https://github.com/adcwithmounir/Java17_Part_15_Database_Connectivity) | ✅ |

> ✅ Available · 🚧 In progress · 🔜 Coming soon

---

## 📚 Recommended reading

This course is inspired by, and complements, the official study guide:

> **OCP Oracle Certified Professional Java SE 17 Developer Study Guide: Exam 1Z0-829**
> Scott Selikoff & Jeanne Boyarsky — Sybex

The course does not replace the book. All code, explanations and practice questions in this repository are original.

---

## 🤝 Contributing

Found a typo, a bug, or have an idea for a better example?
Feel free to [open an issue](https://github.com/adcwithmounir/Java17_Part_11_Error_Handling_I18n/issues) or submit a pull request. Questions about the videos are welcome in the YouTube comments too.

---

## 📄 License

This project is licensed under the [MIT License](./LICENSE) — use the code freely to learn and practice.

---

<div align="center">

**⭐ If this repository helps you learn Java, give it a star — it helps other learners find it!**

Made with ☕ by **ADC with Mounir**

</div>
