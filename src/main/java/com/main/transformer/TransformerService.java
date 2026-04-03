package com.main.transformer;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugin.logging.Log;

public class TransformerService {

    private final Log log;
    private final ArchiveProcessor archiveProcessor;
    private final JarHandler jarHandler;
    private final NestedJarProcessor nestedJarProcessor;
    private final Repackager repackager;

    public TransformerService(Log log) {
        this.log = log;
        this.archiveProcessor = new ArchiveProcessor(log);
        this.jarHandler = new JarHandler(log);
        this.nestedJarProcessor = new NestedJarProcessor();
        this.repackager = new Repackager(log);
    }

    public void process(TransformerConfig config) throws MojoExecutionException {
        File inputJar = new File(config.getFileLocation());
        TransformerUtils.validateInputJar(inputJar);

        Path tempJar = null;
        try {
            tempJar = archiveProcessor.createTempOutputJar(inputJar);

            List<String> excludes = nestedJarProcessor.buildExcludePatterns(config.getAdditionalExcludes());
            jarHandler.transform(inputJar, tempJar.toFile(), excludes);

            repackager.replaceOriginal(tempJar, inputJar.toPath());
            log.info("Transformation completed successfully: " + inputJar.getAbsolutePath());
        } catch (IOException exception) {
            handleFailure(config, inputJar, exception);
        } finally {
            archiveProcessor.cleanupTempOutput(tempJar);
        }
    }

    private void handleFailure(TransformerConfig config, File inputJar, Exception exception) throws MojoExecutionException {
        String message = "Failed to transform JAR file: " + inputJar.getAbsolutePath();
        if (config.isFailOnError()) {
            throw new MojoExecutionException(message, exception);
        }

        log.error(message, exception);
    }
}
