# Building a Notes Manager with JMiniApp

In this comprehensive tutorial, we'll create a fully functional Notes Manager application using the JMiniApp framework. This example demonstrates core framework concepts including state management, JSON serialization, and user interaction patterns.

## Prerequisites

- Java 11 or higher installed
- Maven 3.6 or higher installed
- Basic knowledge of Java and Maven
- JMiniApp framework cloned locally
- Familiarity with command line/terminal

## Learning Outcomes

By completing this tutorial, you will understand:
- How to structure a JMiniApp application
- State management using the AppState class
- JSON serialization with custom adapters
- Building interactive CLI applications
- Implementing CRUD operations (Create, Read, Update, Delete)

---

## Step 1: Project Setup

Navigate to the examples directory and create the project structure:

```bash
cd examples
mkdir notes-manager
cd notes-manager
mkdir -p src/main/java/com/jminiapp/examples/notesmanager
```

Your local project structure should look like this:

```
your-pc/jminiapp-project/jminiapp/examples/notes-manager/
```

---

## Step 2: Create the Maven Configuration (pom.xml)

Create the file `pom.xml` in the `notes-manager` directory with the following content:

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance" xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <groupId>com.jminiapp.examples</groupId>
    <artifactId>notes-manager</artifactId>
    <version>1.0.0</version>
    <packaging>jar</packaging>

    <name>Notes Manager Example</name>
    <description>A notes management application built with JMiniApp framework</description>

    <parent>
        <groupId>com.jminiapp</groupId>
        <artifactId>jminiapp-parent</artifactId>
        <version>1.0.0</version>
        <relativePath>../../pom.xml</relativePath>
    </parent>

    <properties>
        <maven.compiler.source>11</maven.compiler.source>
        <maven.compiler.target>11</maven.compiler.target>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>

    <dependencies>
        <dependency>
            <groupId>com.jminiapp</groupId>
            <artifactId>jminiapp-core</artifactId>
            <version>1.0.0</version>
        </dependency>

        <dependency>
            <groupId>com.google.code.gson</groupId>
            <artifactId>gson</artifactId>
            <version>2.10.1</version>
        </dependency>

        <dependency>
            <groupId>junit</groupId>
            <artifactId>junit</artifactId>
            <version>4.13.2</version>
            <scope>test</scope>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-compiler-plugin</artifactId>
                <version>3.10.1</version>
                <configuration>
                    <source>11</source>
                    <target>11</target>
                </configuration>
            </plugin>

            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-shade-plugin</artifactId>
                <version>3.4.1</version>
                <executions>
                    <execution>
                        <phase>package</phase>
                        <goals>
                            <goal>shade</goal>
                        </goals>
                        <configuration>
                            <transformers>
                                <transformer implementation="org.apache.maven.plugins.shade.resource.ManifestResourceTransformer">
                                    <mainClass>com.jminiapp.examples.notesmanager.NotesManagerAppRunner</mainClass>
                                </transformer>
                            </transformers>
                        </configuration>
                    </execution>
                </executions>
            </plugin>
        </plugins>
    </build>

</project>
```

**Key Configuration Points:**

- **groupId**: Identifies the organization/group
- **artifactId**: Project name (notes-manager)
- **version**: Application version (1.0.0)
- **parent**: References the JMiniApp parent POM
- **dependencies**: Lists required libraries (jminiapp-core, gson)
- **maven-compiler-plugin**: Targets Java 11
- **maven-shade-plugin**: Packages the application as an executable JAR

---

## Next Steps

This Maven configuration provides the foundation for your Notes Manager application. The next steps will include:

1. Creating the Note model class
2. Implementing the NotesManagerApp class with state management
3. Building the CLI interface
4. Adding CRUD operation handlers
5. Implementing JSON persistence
6. Testing the application

---

## Author

AXLAAF - https://github.com/AXLAAF

For more information about JMiniApp, visit the official repository: https://github.com/luisburgos/jminiapp
