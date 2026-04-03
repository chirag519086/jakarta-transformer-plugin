package com.main.transformer;

import java.io.File;

import org.apache.maven.plugin.MojoExecutionException;

public final class TransformerUtils {

    private TransformerUtils() {
    }

    public static void validateInputJar(File inputFile) throws MojoExecutionException {
        if (!inputFile.exists()) {
            throw new MojoExecutionException("Input JAR file does not exist: " + inputFile.getAbsolutePath());
        }

        if (!inputFile.isFile()) {
            throw new MojoExecutionException("Provided fileLocation is not a file: " + inputFile.getAbsolutePath());
        }

        if (!inputFile.canRead()) {
            throw new MojoExecutionException("Input JAR file is not readable: " + inputFile.getAbsolutePath());
        }

        if (!inputFile.canWrite()) {
            throw new MojoExecutionException("Input JAR file is not writable: " + inputFile.getAbsolutePath());
        }
    }
}
