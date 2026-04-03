package com.main.transformer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class NestedJarProcessor {

    private static final List<String> DEFAULT_EXCLUDES = Arrays.asList(
            "*BOOT-INF/lib/jakarta*.jar",
            "*BOOT-INF/lib/tomcat*.jar",
            "*META-INF/*.SF",
            "*META-INF/*.RSA",
            "*META-INF/*.DSA");

    public List<String> buildExcludePatterns(List<String> additionalExcludes) {
        List<String> excludes = new ArrayList<>(DEFAULT_EXCLUDES);
        if (additionalExcludes != null) {
            excludes.addAll(additionalExcludes);
        }
        return excludes;
    }
}
