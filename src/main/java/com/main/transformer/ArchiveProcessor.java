package com.main.transformer;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.apache.maven.plugin.logging.Log;

public class ArchiveProcessor {

    private final Log log;

    public ArchiveProcessor(Log log) {
        this.log = log;
    }

    public Path createTempOutputJar(File inputJar) throws IOException {
        Path parentDir = inputJar.toPath().toAbsolutePath().getParent();
        Path tempJar = Files.createTempFile(parentDir, "jakarta-transform-", ".jar");
        log.debug("Created temp transformation output: " + tempJar);
        return tempJar;
    }

    public void cleanupTempOutput(Path tempOutputPath) {
        if (tempOutputPath == null) {
            return;
        }

        try {
            Files.deleteIfExists(tempOutputPath);
        } catch (IOException cleanupException) {
            log.warn("Unable to delete temp output file: " + tempOutputPath, cleanupException);
        }
    }
}
