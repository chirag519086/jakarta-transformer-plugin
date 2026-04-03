package com.main.transformer;

import java.util.List;

public class TransformerConfig {

    private final String fileLocation;
    private final List<String> additionalExcludes;
    private final boolean failOnError;

    public TransformerConfig(String fileLocation, List<String> additionalExcludes, boolean failOnError) {
        this.fileLocation = fileLocation;
        this.additionalExcludes = additionalExcludes;
        this.failOnError = failOnError;
    }

    public String getFileLocation() {
        return fileLocation;
    }

    public List<String> getAdditionalExcludes() {
        return additionalExcludes;
    }

    public boolean isFailOnError() {
        return failOnError;
    }
}
