# Maven Hands-on Tasks – 

## Overview

This repository contains five practical tasks completed as part of my Maven learning and Veeva Systems interview preparation.

Through these tasks, I learned how to create and manage multi-module Maven projects, configure different environments, manage Maven plugins, set up a local Nexus repository, and integrate Maven with Nexus.

## Technologies Used

- Java 17
- Apache Maven 3.10.3
- IntelliJ IDEA
- TestNG
- Selenium WebDriver
- Sonatype Nexus Repository Manager 3
- XML
- Windows 11

---

# Tasks Completed

## Task 1: Create a Multi-Module Maven Project

### Objective
To create a Maven project containing multiple modules and manage dependencies between them.

### Project Structure

```text
MavenTasks/
│
├── pom.xml
│
├── common-module/
│   └── pom.xml
│
├── page-module/
│   └── pom.xml
│
└── test-module/
    ├── pom.xml
    └── testng.xml
```

### Module Description

| Module | Responsibility |
|---|---|
| common-module | Contains reusable common code |
| page-module | Contains Selenium page classes |
| test-module | Contains TestNG test classes |

### Concepts Learned

- Parent POM and Child POM
- GroupId, ArtifactId and Version
- Multi-module project configuration
- Dependency management
- Module dependencies
- Maven reactor build

### Command

```bash
mvn clean install
```

---

## Task 2: Configure Maven Profiles

### Objective
To configure different environments using Maven profiles.

### Profiles Implemented

| Profile | Environment | Base URL |
|---|---|---|
| dev | Development | https://dev.example.com |
| test | Testing | https://test.example.com |
| prod | Production | https://example.com |

### Implementation

Configured three profiles inside the parent `pom.xml`:

- dev
- test
- prod

Each profile contains environment-specific properties such as environment name and base URL.

### Why Maven Profiles?

Profiles allow us to use different configurations for different environments without modifying the project source code.

### Commands

Activate profiles:

```bash
mvn clean install -Pdev
mvn clean install -Ptest
mvn clean install -Pprod
```

Check active profiles:

```bash
mvn help:active-profiles -Pdev
```

Evaluate a profile property:

```bash
mvn help:evaluate -Dexpression=base.url -q -DforceStdout -Pdev
```

---

## Task 3: Configure Maven Plugins

### Objective
To configure Maven plugins and manage their versions centrally.

### Plugins Configured

| Plugin | Purpose |
|---|---|
| Maven Compiler Plugin | Compiles Java source code |
| Maven Surefire Plugin | Executes unit tests and TestNG tests |
| Maven Failsafe Plugin | Executes integration tests |
| Maven Clean Plugin | Removes previous build output |
| Maven JAR Plugin | Packages compiled classes into JAR files |

### Implementation

Configured plugin versions in the parent POM using:

```xml
<build>
    <pluginManagement>
        <plugins>
            <!-- Plugin configurations -->
        </plugins>
    </pluginManagement>
</build>
```

Configured the Surefire plugin in the test module to execute the TestNG suite using `testng.xml`.

### Maven Build Lifecycle Commands

```bash
mvn clean
mvn compile
mvn test
mvn package
mvn verify
mvn install
```

### Concepts Learned

- Maven build lifecycle
- Maven plugins and goals
- Plugin management
- Surefire and Failsafe
- TestNG integration
- Build and packaging process

---

## Task 4: Set Up a Local Nexus Repository

### Objective
To install and configure Sonatype Nexus Repository Manager locally.

### Implementation Steps

1. Downloaded Sonatype Nexus Repository Manager.
2. Extracted the Nexus ZIP distribution.
3. Installed Nexus as a Windows service.
4. Started the Nexus service.
5. Accessed the Nexus web interface.

Nexus URL:

```text
http://localhost:8081
```

### Repositories

| Repository | Type | Purpose |
|---|---|---|
| maven-releases | Hosted | Stores release artifacts |
| maven-snapshots | Hosted | Stores snapshot artifacts |
| maven-central | Proxy | Retrieves artifacts from Maven Central |
| maven-public | Group | Combines configured repositories |

### Why Nexus?

Nexus is an artifact repository manager used to store, manage, and distribute build artifacts such as JAR files and POM files.

It also acts as a proxy repository for external artifact repositories.

### Concepts Learned

- Repository Manager
- Hosted Repository
- Proxy Repository
- Group Repository
- Release and Snapshot artifacts

---

## Task 5: Configure settings.xml to Access Nexus

### Objective
To configure Maven to access artifacts through the local Nexus repository.

### File Location

```text
C:\Users\<username>\.m2\settings.xml
```

### Configuration

Configured a Maven mirror pointing to the Nexus `maven-public` repository.

```xml
<settings xmlns="http://maven.apache.org/SETTINGS/1.2.0"
          xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
          xsi:schemaLocation="http://maven.apache.org/SETTINGS/1.2.0
          https://maven.apache.org/xsd/settings-1.2.0.xsd">

    <mirrors>
        <mirror>
            <id>local-nexus</id>
            <mirrorOf>*</mirrorOf>
            <url>http://localhost:8081/repository/maven-public/</url>
        </mirror>
    </mirrors>

</settings>
```

### Explanation

| Element | Purpose |
|---|---|
| settings | Root Maven settings element |
| mirrors | Defines alternative repository locations |
| mirror | Defines a specific mirror |
| id | Unique identifier for the mirror |
| mirrorOf | Specifies which repositories the mirror replaces |
| url | Nexus repository URL |

### Why settings.xml?

The `settings.xml` file allows Maven to use a configured Nexus repository as a mirror for dependency and plugin downloads.

It can also store repository authentication credentials using the `servers` section when required.

### Verification Command

```bash
mvn help:effective-settings
```

---

# Important Maven Commands

| Command | Description |
|---|---|
| `mvn clean` | Deletes the target directory |
| `mvn compile` | Compiles source code |
| `mvn test` | Executes tests |
| `mvn package` | Creates JAR or WAR packages |
| `mvn verify` | Runs verification checks |
| `mvn install` | Installs artifacts into the local repository |
| `mvn deploy` | Deploys artifacts to a remote repository |
| `mvn dependency:tree` | Displays project dependencies |
| `mvn help:active-profiles` | Displays active Maven profiles |
| `mvn help:effective-settings` | Displays effective Maven settings |

---

# Key Learnings

By completing these five practical tasks, I gained hands-on experience in:

- Creating and managing multi-module Maven projects.
- Managing dependencies through parent and child POM files.
- Configuring environment-specific Maven profiles.
- Managing Maven plugins and build lifecycles.
- Executing TestNG tests using Maven Surefire.
- Understanding Nexus repository management.
- Configuring Maven settings and repository mirrors.
- Understanding how Maven integrates with an artifact repository.


