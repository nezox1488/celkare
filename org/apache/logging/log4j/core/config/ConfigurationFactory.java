package org.apache.logging.log4j.core.config;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/ConfigurationFactory.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class ConfigurationFactory extends org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilderFactory {

    // ========== ПОЛЯ ==========
    public static final java.lang.String CONFIGURATION_FACTORY_PROPERTY = "log4j.configurationFactory";
    public static final java.lang.String CONFIGURATION_FILE_PROPERTY = "log4j.configurationFile";
    public static final java.lang.String CATEGORY = "ConfigurationFactory";
    protected static final org.apache.logging.log4j.Logger LOGGER;
    protected static final java.lang.String TEST_PREFIX = "log4j2-test";
    protected static final java.lang.String DEFAULT_PREFIX = "log4j2";
    private static final java.lang.String CLASS_LOADER_SCHEME = "classloader";
    private static final java.lang.String CLASS_PATH_SCHEME = "classpath";
    private static volatile java.util.List factories;
    private static org.apache.logging.log4j.core.config.ConfigurationFactory configFactory;
    protected final org.apache.logging.log4j.core.lookup.StrSubstitutor substitutor;
    private static final java.util.concurrent.locks.Lock LOCK;

    // ========== МЕТОДЫ ==========

    public ConfigurationFactory() {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilderFactory.<init>, org.apache.logging.log4j.core.lookup.Interpolator.<init>, org.apache.logging.log4j.core.lookup.StrSubstitutor.<init>
        // Доступ к полям: org.apache.logging.log4j.core.config.ConfigurationFactory.substitutor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.config.ConfigurationFactory getInstance() {
        // Байткод инструкций: 110
        // Строковые константы: "log4j.configurationFactory", "ConfigurationFactory", "Unable to add class {}" и еще 1
        // Вызовы методов: java.util.concurrent.locks.Lock.lock, java.util.ArrayList.<init>, org.apache.logging.log4j.util.PropertiesUtil.getProperties, org.apache.logging.log4j.util.PropertiesUtil.getStringProperty, org.apache.logging.log4j.core.config.ConfigurationFactory.addFactory и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.ConfigurationFactory.factories, org.apache.logging.log4j.core.config.ConfigurationFactory.LOCK, org.apache.logging.log4j.core.config.ConfigurationFactory.LOGGER, org.apache.logging.log4j.core.config.ConfigurationFactory.configFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void addFactory(java.util.Collection arg0, java.lang.String arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "Unable to load class {}"
        // Вызовы методов: org.apache.logging.log4j.util.LoaderUtil.loadClass, java.lang.Class.asSubclass, org.apache.logging.log4j.core.config.ConfigurationFactory.addFactory, org.apache.logging.log4j.Logger.error
        // Доступ к полям: org.apache.logging.log4j.core.config.ConfigurationFactory.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void addFactory(java.util.Collection arg0, java.lang.Class arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "Unable to create instance of {..."
        // Вызовы методов: org.apache.logging.log4j.core.util.ReflectionUtil.instantiate, java.util.Collection.add, java.lang.Class.getName, org.apache.logging.log4j.Logger.error
        // Доступ к полям: org.apache.logging.log4j.core.config.ConfigurationFactory.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void setConfigurationFactory(org.apache.logging.log4j.core.config.ConfigurationFactory arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.ConfigurationFactory.configFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void resetConfigurationFactory() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.config.ConfigurationFactory$Factory.<init>
        // Доступ к полям: org.apache.logging.log4j.core.config.ConfigurationFactory.configFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void removeConfigurationFactory(org.apache.logging.log4j.core.config.ConfigurationFactory arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.core.config.ConfigurationFactory$Factory.<init>
        // Доступ к полям: org.apache.logging.log4j.core.config.ConfigurationFactory.configFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract java.lang.String[] getSupportedTypes();

    protected boolean isActive() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract org.apache.logging.log4j.core.config.Configuration getConfiguration(org.apache.logging.log4j.core.LoggerContext arg0, org.apache.logging.log4j.core.config.ConfigurationSource arg1);

    public org.apache.logging.log4j.core.config.Configuration getConfiguration(org.apache.logging.log4j.core.LoggerContext arg0, java.lang.String arg1, java.net.URI arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: org.apache.logging.log4j.core.config.ConfigurationFactory.isActive, org.apache.logging.log4j.core.config.ConfigurationFactory.getInputFromUri, org.apache.logging.log4j.core.config.ConfigurationFactory.getConfiguration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.Configuration getConfiguration(org.apache.logging.log4j.core.LoggerContext arg0, java.lang.String arg1, java.net.URI arg2, java.lang.ClassLoader arg3) {
        // Байткод инструкций: 44
        // Вызовы методов: org.apache.logging.log4j.core.config.ConfigurationFactory.isActive, org.apache.logging.log4j.core.config.ConfigurationFactory.getConfiguration, org.apache.logging.log4j.core.config.ConfigurationFactory.isClassLoaderUri, org.apache.logging.log4j.core.config.ConfigurationFactory.extractClassLoaderUriPath, org.apache.logging.log4j.core.config.ConfigurationFactory.getInputFromResource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.logging.log4j.core.config.ConfigurationSource getInputFromUri(java.net.URI arg0) {
        // Байткод инструкций: 90
        // Строковые константы: "Cannot locate file {}", "File not found in file system ...", "Invalid URL {}" и еще 1
        // Вызовы методов: org.apache.logging.log4j.core.util.FileUtils.fileFromUri, java.io.File.exists, java.io.File.canRead, java.io.FileInputStream.<init>, org.apache.logging.log4j.core.config.ConfigurationSource.<init> и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.ConfigurationFactory.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isClassLoaderUri(java.net.URI arg0) {
        // Байткод инструкций: 25
        // Строковые константы: "classloader", "classpath"
        // Вызовы методов: java.net.URI.getScheme, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.lang.String extractClassLoaderUriPath(java.net.URI arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.net.URI.getScheme, java.net.URI.getPath, java.net.URI.getSchemeSpecificPart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.logging.log4j.core.config.ConfigurationSource getInputFromString(java.lang.String arg0, java.lang.ClassLoader arg1) {
        // Байткод инструкций: 50
        // Вызовы методов: java.net.URL.<init>, java.net.URL.openStream, java.net.URL.toURI, org.apache.logging.log4j.core.util.FileUtils.fileFromUri, org.apache.logging.log4j.core.config.ConfigurationSource.<init>
        // Доступ к полям: org.apache.logging.log4j.core.config.ConfigurationFactory.LOGGER, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.logging.log4j.core.config.ConfigurationSource getInputFromResource(java.lang.String arg0, java.lang.ClassLoader arg1) {
        // Байткод инструкций: 57
        // Вызовы методов: org.apache.logging.log4j.core.util.Loader.getResource, java.net.URL.openStream, org.apache.logging.log4j.Logger.catching, org.apache.logging.log4j.core.util.FileUtils.isFile, java.net.URL.toURI и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.ConfigurationFactory.LOGGER, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.List getFactories() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.config.ConfigurationFactory.factories
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
