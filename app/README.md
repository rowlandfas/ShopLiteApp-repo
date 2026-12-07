# Build ShopLite: Step-by-Step

Follow this guide to create a working ShopLite application from scratch. Create
each folder and file at the path shown, then copy the matching code into it.
When finished, you will have a Spring Boot web application with product,
health, version, and monitoring endpoints.

## 1. Install the prerequisites

You need:

- Java Development Kit (JDK) 21
- Apache Maven 3.9 or later
- Visual Studio Code or another text editor
- `curl` for testing the endpoints

On Ubuntu or WSL, install Java, Maven, and curl with:

```bash
sudo apt update
sudo apt install openjdk-21-jdk maven curl -y
```

Check that Java and Maven are available:

```bash
java -version
mvn -version
curl --version
```

Make sure `mvn -version` reports Java 21.

## 2. Create and open the project folder

Create a folder named `shoplite`, then open that folder in Visual Studio Code.
In VS Code, choose **File > Open Folder** and select `shoplite`.

Alternatively, create and open the folder from Ubuntu or WSL:

```bash
mkdir shoplite
cd shoplite
code .
```

All paths in the rest of this guide are relative to the `shoplite` project
folder. Create the following directory structure:

```text
shoplite/
├── pom.xml
└── src/
    ├── main/
    │   ├── java/
    │   │   └── com/
    │   │       └── shoplite/
    │   │           ├── ShopLiteApplication.java
    │   │           └── ShopLiteController.java
    │   └── resources/
    │       └── application.properties
    └── test/
        └── java/
            └── com/
                └── shoplite/
                    └── ShopLiteApplicationTests.java
```

To create the directories from Ubuntu or WSL in the project folder, run:

```bash
mkdir -p src/main/java/com/shoplite
mkdir -p src/main/resources
mkdir -p src/test/java/com/shoplite
```

In VS Code, create any missing folders and files using the Explorer panel.
File names and capitalization must match the paths shown below.

## 3. Create the Maven project file

Create `pom.xml` in the project root (next to the `src` folder) and paste:

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.5.7</version>
        <relativePath/>
    </parent>

    <groupId>com.shoplite</groupId>
    <artifactId>shoplite</artifactId>
    <version>1.0.0</version>
    <name>shoplite</name>
    <description>A small ShopLite web application</description>

    <properties>
        <java.version>21</java.version>
    </properties>

    <dependencies>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-web</artifactId>
        </dependency>

        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-actuator</artifactId>
        </dependency>

        <dependency>
            <groupId>io.micrometer</groupId>
            <artifactId>micrometer-registry-prometheus</artifactId>
        </dependency>

        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-test</artifactId>
            <scope>test</scope>
        </dependency>
    </dependencies>

    <build>
        <finalName>shoplite</finalName>
        <plugins>
            <plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
            </plugin>
        </plugins>
    </build>
</project>
```

This file tells Maven to use Spring Boot, Java 21, the web and monitoring
libraries, and the test library.

## 4. Create the Spring Boot application entry point

Create `src/main/java/com/shoplite/ShopLiteApplication.java` and paste:

```java
package com.shoplite;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ShopLiteApplication {

    public static void main(String[] args) {
        SpringApplication.run(ShopLiteApplication.class, args);
    }
}
```

This is the program entry point. The `@SpringBootApplication` annotation
enables Spring Boot configuration and component scanning.

## 5. Create the REST controller

Create `src/main/java/com/shoplite/ShopLiteController.java` and paste:

```java
package com.shoplite;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ShopLiteController {

    @GetMapping("/")
    public String home() {
        return "<h1>Welcome to ShopLite</h1>"
                + "<p>Local DevOps Capstone Application</p>";
    }

    @GetMapping("/products")
    public List<String> products() {
        return List.of(
                "Laptop",
                "Smartphone",
                "Headphones",
                "Keyboard",
                "Mouse"
        );
    }

    @GetMapping("/health")
    public String health() {
        return "ShopLite application is healthy";
    }

    @GetMapping("/version")
    public String version() {
        return "ShopLite version 1.0.0";
    }
}
```

`@RestController` makes these methods available as HTTP responses.
`@GetMapping` connects each URL path to a method.

## 6. Configure the application

Create `src/main/resources/application.properties` and paste:

```properties
server.port=8080
spring.application.name=shoplite
management.endpoints.web.exposure.include=health,info,prometheus
management.endpoint.health.show-details=always
management.endpoints.web.base-path=/actuator
```

ShopLite will listen on port `8080`. The configuration also exposes Spring
Boot's health and Prometheus monitoring endpoints under `/actuator`.

## 7. Add an automated test

Create `src/test/java/com/shoplite/ShopLiteApplicationTests.java` and paste:

```java
package com.shoplite;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class ShopLiteApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void homepageReturnsWelcomeMessage() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Welcome to ShopLite")));
    }

    @Test
    void productsReturnsProductList() throws Exception {
        mockMvc.perform(get("/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0]").value("Laptop"))
                .andExpect(jsonPath("$[4]").value("Mouse"));
    }

    @Test
    void healthEndpointReturnsHealthyMessage() throws Exception {
        mockMvc.perform(get("/health"))
                .andExpect(status().isOk())
                .andExpect(content().string("ShopLite application is healthy"));
    }

    @Test
    void actuatorHealthReportsUp() throws Exception {
        mockMvc.perform(get("/actuator/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"));
    }
}
```

These tests start the application in a test environment and check that key
endpoints return the expected response.

## 8. Run the tests and build

Open a terminal in the project root—the directory containing `pom.xml`—and run:

```bash
mvn clean test
```

Maven downloads the dependencies, compiles the code, and runs the tests. The
final output should include:

```text
BUILD SUCCESS
```

Now create the executable JAR:

```bash
mvn clean package
```

The finished application should be at:

```text
target/shoplite.jar
```

## 9. Start ShopLite

Run the packaged application:

```bash
java -jar target/shoplite.jar
```

Keep this terminal open. Wait for the Spring Boot startup message before
testing endpoints. To stop the application, press `Ctrl+C`.

For development, you can alternatively start it with Maven:

```bash
mvn spring-boot:run
```

## 10. Test the endpoints

Open a second terminal while the application is running. Try each request:

| Purpose | Command | Expected result |
| --- | --- | --- |
| Homepage | `curl http://localhost:8080/` | Welcome HTML |
| Products | `curl http://localhost:8080/products` | JSON array of five products |
| Health | `curl http://localhost:8080/health` | `ShopLite application is healthy` |
| Version | `curl http://localhost:8080/version` | `ShopLite version 1.0.0` |
| Actuator health | `curl http://localhost:8080/actuator/health` | JSON with `"status":"UP"` |
| Prometheus metrics | `curl http://localhost:8080/actuator/prometheus` | Prometheus-formatted metrics |

The products endpoint should return:

```json
["Laptop","Smartphone","Headphones","Keyboard","Mouse"]
```

## 11. Troubleshooting

### `mvn` or `java` is not recognized

Install Maven and Java 21, then open a new terminal and check the versions:

```bash
sudo apt install openjdk-21-jdk maven -y
java -version
mvn -version
```

### Maven is using the wrong Java version

Check the Java version Maven uses:

```bash
mvn -version
```

On Ubuntu, you can select the Java 21 installation with:

```bash
export JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64
export PATH="$JAVA_HOME/bin:$PATH"
```

### Port 8080 is already in use

Start ShopLite on port 8081 instead:

```bash
java -jar target/shoplite.jar --server.port=8081
```

Use port `8081` in the endpoint URLs while the application is running this way.

### The endpoint cannot be reached

Make sure the application is still running, check its terminal for startup
errors, and confirm that the request uses the same port as the application.
When using WSL, `http://localhost:8080` is normally accessible from Windows.
