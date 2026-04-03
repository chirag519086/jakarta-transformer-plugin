package com.main.transformer;

import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

import org.apache.maven.plugin.logging.Log;

public class Repackager {

    private final Log log;

    public Repackager(Log log) {
        this.log = log;
    }

    public void replaceOriginal(Path transformedJar, Path targetJar) throws IOException {
        try {
            Files.move(transformedJar, targetJar, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
        } catch (AtomicMoveNotSupportedException exception) {
            log.warn("Atomic move is not supported for the current filesystem; falling back to non-atomic replace.");
            Files.move(transformedJar, targetJar, StandardCopyOption.REPLACE_EXISTING);
        }
    }
}
