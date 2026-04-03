# jakarta-transformer-plugin

## Name
jakarta-transformer-plugin

## Description
This project creates a custom Maven plugin that performs `javax` to `jakarta` transformation on a given input JAR recursively.

The plugin is designed for Spring Boot fat JAR workflows and includes safer transformation behavior:
- transforms into a temporary output JAR first, then replaces the original file,
- validates input path readability/writability before execution,
- excludes signature artifacts from transformation (`META-INF/*.SF`, `*.RSA`, `*.DSA`),
- supports extra configurable excludes,
- supports optional non-failing mode (`failOnError=false`).

## Architecture
The plugin code is organized into focused components:

```text
jakarta-transformer-plugin
 ├── TransformerMojo (entry point)
 ├── TransformerService (core orchestration)
 ├── JarHandler (migration execution)
 ├── NestedJarProcessor (exclude and nested-jar policy)
 ├── Repackager (replace original artifact safely)
 ├── ArchiveProcessor (temp archive lifecycle)
 └── TransformerUtils (validation and shared utility)
```

## Usage
The plugin runs during the `package` phase with goal `jakarta-transform` and requires `fileLocation`.

```xml
<build>
  <plugins>
    <plugin>
      <groupId>com.main.transformer</groupId>
      <artifactId>jakarta-transformer-plugin</artifactId>
      <version>1.0.0</version>
      <executions>
        <execution>
          <goals>
            <goal>jakarta-transform</goal>
          </goals>
          <configuration>
            <fileLocation>${project.build.directory}/${project.build.finalName}.jar</fileLocation>
            <additionalExcludes>
              <exclude>*BOOT-INF/lib/some-vendor-*.jar</exclude>
            </additionalExcludes>
            <failOnError>true</failOnError>
          </configuration>
        </execution>
      </executions>
    </plugin>
  </plugins>
</build>
```

## Parameters
- `fileLocation` (required): absolute or relative path to the target JAR file.
- `additionalExcludes` (optional): extra excludes appended to plugin defaults.
- `failOnError` (optional, default `true`): when `true`, build fails on transform errors; when `false`, errors are logged and build continues.

## Default excludes
- `*BOOT-INF/lib/jakarta*.jar`
- `*BOOT-INF/lib/tomcat*.jar`
- `*META-INF/*.SF`
- `*META-INF/*.RSA`
- `*META-INF/*.DSA`
