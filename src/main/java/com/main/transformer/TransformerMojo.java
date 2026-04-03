package com.main.transformer;

import java.util.List;

import org.apache.maven.plugin.AbstractMojo;
import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugins.annotations.LifecyclePhase;
import org.apache.maven.plugins.annotations.Mojo;
import org.apache.maven.plugins.annotations.Parameter;

@Mojo(name = "jakarta-transform", defaultPhase = LifecyclePhase.PACKAGE)
public class TransformerMojo extends AbstractMojo {

    @Parameter(property = "fileLocation", required = true)
    private String fileLocation;

    @Parameter(property = "additionalExcludes")
    private List<String> additionalExcludes;

    @Parameter(property = "failOnError", defaultValue = "true")
    private boolean failOnError;

    @Override
    public void execute() throws MojoExecutionException {
        TransformerConfig config = new TransformerConfig(fileLocation, additionalExcludes, failOnError);
        TransformerService transformerService = new TransformerService(getLog());
        transformerService.process(config);
    }
}
