package com.main.transformer;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.apache.maven.plugin.logging.Log;
import org.apache.tomcat.jakartaee.Migration;

public class JarHandler {

    private final Log log;

    public JarHandler(Log log) {
        this.log = log;
    }

    public void transform(File sourceJar, File destinationJar, List<String> excludes) throws IOException {
        Migration migration = new Migration();
        migration.setSource(sourceJar);
        migration.setDestination(destinationJar);
        migration.setMatchExcludesAgainstPathName(true);

        for (String exclude : excludes) {
            migration.addExclude(exclude);
        }

        log.info("Running jakarta transformation for: " + sourceJar.getAbsolutePath());
        log.info("Using excludes: " + excludes);
        migration.execute();
    }
}
