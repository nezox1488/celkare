package org.apache.logging.log4j.core.config.plugins.util;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/plugins/util/ResolverUtil.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ResolverUtil {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.Logger LOGGER;
    private static final java.lang.String VFSZIP = "vfszip";
    private static final java.lang.String VFS = "vfs";
    private static final java.lang.String BUNDLE_RESOURCE = "bundleresource";
    private final java.util.Set classMatches;
    private final java.util.Set resourceMatches;
    private java.lang.ClassLoader classloader;

    // ========== МЕТОДЫ ==========

    public ResolverUtil() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>, java.util.HashSet.<init>
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.util.ResolverUtil.classMatches, org.apache.logging.log4j.core.config.plugins.util.ResolverUtil.resourceMatches
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set getClasses() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.util.ResolverUtil.classMatches
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set getResources() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.util.ResolverUtil.resourceMatches
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.ClassLoader getClassLoader() {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.core.util.Loader.getClassLoader
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.util.ResolverUtil.classloader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setClassLoader(java.lang.ClassLoader arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.util.ResolverUtil.classloader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void find(org.apache.logging.log4j.core.config.plugins.util.ResolverUtil$Test arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: org.apache.logging.log4j.core.config.plugins.util.ResolverUtil.findInPackage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void findInPackage(org.apache.logging.log4j.core.config.plugins.util.ResolverUtil$Test arg0, java.lang.String arg1) {
        // Байткод инструкций: 197
        // Строковые константы: "Could not read package: ", "Scanning for classes in [", "] matching criteria: " и еще 4
        // Вызовы методов: java.lang.String.replace, org.apache.logging.log4j.core.config.plugins.util.ResolverUtil.getClassLoader, java.lang.ClassLoader.getResources, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.util.ResolverUtil.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.lang.String extractPath(java.net.URL arg0) throws java.io.UnsupportedEncodingException, java.net.URISyntaxException {
        // Байткод инструкций: 79
        // Строковые константы: "jar:", "file:", "vfs" и еще 2
        // Вызовы методов: java.net.URL.getPath, java.lang.String.startsWith, java.lang.String.substring, java.lang.String.indexOf, java.net.URL.getProtocol и другие...
        // Доступ к полям: java.nio.charset.StandardCharsets.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void loadImplementationsInBundle(org.apache.logging.log4j.core.config.plugins.util.ResolverUtil$Test arg0, java.lang.String arg1) {
        // Байткод инструкций: 30
        // Строковые константы: "*.class"
        // Вызовы методов: org.osgi.framework.FrameworkUtil.getBundle, org.osgi.framework.Bundle.adapt, org.osgi.framework.wiring.BundleWiring.listResources, java.util.Collection.iterator, java.util.Iterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void loadImplementationsInDirectory(org.apache.logging.log4j.core.config.plugins.util.ResolverUtil$Test arg0, java.lang.String arg1, java.io.File arg2) {
        // Байткод инструкций: 70
        // Вызовы методов: java.io.File.listFiles, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.io.File.getName, java.lang.StringBuilder.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isTestApplicable(org.apache.logging.log4j.core.config.plugins.util.ResolverUtil$Test arg0, java.lang.String arg1) {
        // Байткод инструкций: 17
        // Строковые константы: ".class"
        // Вызовы методов: org.apache.logging.log4j.core.config.plugins.util.ResolverUtil$Test.doesMatchResource, java.lang.String.endsWith, org.apache.logging.log4j.core.config.plugins.util.ResolverUtil$Test.doesMatchClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void loadImplementationsInJar(org.apache.logging.log4j.core.config.plugins.util.ResolverUtil$Test arg0, java.lang.String arg1, java.io.File arg2) {
        // Байткод инструкций: 85
        // Строковые константы: "Could not search jar file '", "' for classes matching criteri...", " file not found" и еще 3
        // Вызовы методов: java.io.FileInputStream.<init>, java.util.jar.JarInputStream.<init>, java.io.File.getPath, org.apache.logging.log4j.core.config.plugins.util.ResolverUtil.loadImplementationsInJar, org.apache.logging.log4j.core.config.plugins.util.ResolverUtil.close и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.util.ResolverUtil.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void close(java.util.jar.JarInputStream arg0, java.lang.Object arg1) {
        // Байткод инструкций: 16
        // Строковые константы: "Error closing JAR file stream ..."
        // Вызовы методов: java.util.jar.JarInputStream.close, org.apache.logging.log4j.Logger.error
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.util.ResolverUtil.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void loadImplementationsInJar(org.apache.logging.log4j.core.config.plugins.util.ResolverUtil$Test arg0, java.lang.String arg1, java.lang.String arg2, java.util.jar.JarInputStream arg3) {
        // Байткод инструкций: 50
        // Строковые константы: "Could not search jar file '", "' for classes matching criteri...", " due to an IOException"
        // Вызовы методов: java.util.jar.JarInputStream.getNextJarEntry, java.util.jar.JarEntry.getName, java.util.jar.JarEntry.isDirectory, java.lang.String.startsWith, org.apache.logging.log4j.core.config.plugins.util.ResolverUtil.isTestApplicable
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.util.ResolverUtil.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void addIfMatching(org.apache.logging.log4j.core.config.plugins.util.ResolverUtil$Test arg0, java.lang.String arg1) {
        // Байткод инструкций: 97
        // Строковые константы: "Checking to see if class ", " matches criteria [", "Could not examine class '"
        // Вызовы методов: org.apache.logging.log4j.core.config.plugins.util.ResolverUtil.getClassLoader, org.apache.logging.log4j.core.config.plugins.util.ResolverUtil$Test.doesMatchClass, java.lang.String.indexOf, java.lang.String.substring, java.lang.String.replace и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.util.ResolverUtil.LOGGER, org.apache.logging.log4j.core.config.plugins.util.ResolverUtil.classMatches, org.apache.logging.log4j.core.config.plugins.util.ResolverUtil.resourceMatches
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
