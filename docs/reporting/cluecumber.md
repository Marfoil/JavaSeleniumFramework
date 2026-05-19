---
title: Cluecumber Report
parent: Reporting
nav_order: 2
---

# Cluecumber Report

[Cluecumber](https://github.com/trivago/cluecumber) generates a standalone HTML report from Cucumber results. It runs automatically during the Maven `post-integration-test` phase.

## Output Location

```
target/generated-report/index.html
```

Open this file in a browser after running tests.

## Configuration

In `pom.xml`:

```xml
<plugin>
    <groupId>com.trivago.rta</groupId>
    <artifactId>cluecumber-maven</artifactId>
    <version>3.1.0</version>
    <configuration>
        <customPageTitle>JavaSeleniumFramework</customPageTitle>
        <sourceJsonReportDirectory>${project.build.directory}/cucumber-report</sourceJsonReportDirectory>
        <generatedHtmlReportDirectory>${project.build.directory}/generated-report</generatedHtmlReportDirectory>
        <expandAttachments>true</expandAttachments>
        <expandBeforeAfterHooks>true</expandBeforeAfterHooks>
        <expandStepHooks>true</expandStepHooks>
        <expandDocStrings>true</expandDocStrings>
    </configuration>
</plugin>
```

## Features

- Scenario overview with pass/fail/skip counts
- Step-level detail with duration
- Tag-based filtering
- Expandable hooks and attachments
- No server needed -- pure static HTML
