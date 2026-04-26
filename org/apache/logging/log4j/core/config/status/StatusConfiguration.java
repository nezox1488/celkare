package org.apache.logging.log4j.core.config.status;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/status/StatusConfiguration.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class StatusConfiguration {

    // ========== ПОЛЯ ==========
    private static final java.io.PrintStream DEFAULT_STREAM;
    private static final org.apache.logging.log4j.Level DEFAULT_STATUS;
    private static final org.apache.logging.log4j.core.config.status.StatusConfiguration$Verbosity DEFAULT_VERBOSITY;
    private final java.util.Collection errorMessages;
    private final org.apache.logging.log4j.status.StatusLogger logger;
    private volatile boolean initialized;
    private java.io.PrintStream destination;
    private org.apache.logging.log4j.Level status;
    private org.apache.logging.log4j.core.config.status.StatusConfiguration$Verbosity verbosity;
    private java.lang.String[] verboseClasses;

    // ========== МЕТОДЫ ==========

    public StatusConfiguration() {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>, java.util.LinkedList.<init>, java.util.Collections.synchronizedCollection, org.apache.logging.log4j.status.StatusLogger.getLogger
        // Доступ к полям: org.apache.logging.log4j.core.config.status.StatusConfiguration.errorMessages, org.apache.logging.log4j.core.config.status.StatusConfiguration.logger, org.apache.logging.log4j.core.config.status.StatusConfiguration.initialized, org.apache.logging.log4j.core.config.status.StatusConfiguration.DEFAULT_STREAM, org.apache.logging.log4j.core.config.status.StatusConfiguration.destination
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Collection.add, org.apache.logging.log4j.status.StatusLogger.error
        // Доступ к полям: org.apache.logging.log4j.core.config.status.StatusConfiguration.initialized, org.apache.logging.log4j.core.config.status.StatusConfiguration.errorMessages, org.apache.logging.log4j.core.config.status.StatusConfiguration.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.config.status.StatusConfiguration withDestination(java.lang.String arg0) {
        // Байткод инструкций: 46
        // Строковые константы: "Could not parse URI [", "]. Falling back to default of ...", "File could not be found at [" и еще 1
        // Вызовы методов: org.apache.logging.log4j.core.config.status.StatusConfiguration.parseStreamName, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.apache.logging.log4j.core.config.status.StatusConfiguration.error
        // Доступ к полям: org.apache.logging.log4j.core.config.status.StatusConfiguration.destination, org.apache.logging.log4j.core.config.status.StatusConfiguration.DEFAULT_STREAM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.io.PrintStream parseStreamName(java.lang.String arg0) throws java.net.URISyntaxException, java.io.FileNotFoundException {
        // Байткод инструкций: 39
        // Строковые константы: "out", "err"
        // Вызовы методов: java.lang.String.equalsIgnoreCase, org.apache.logging.log4j.core.util.NetUtils.toURI, org.apache.logging.log4j.core.util.FileUtils.fileFromUri, java.io.FileOutputStream.<init>, java.io.PrintStream.<init>
        // Доступ к полям: org.apache.logging.log4j.core.config.status.StatusConfiguration.DEFAULT_STREAM, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.status.StatusConfiguration withStatus(java.lang.String arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "Invalid status level specified...", ". Defaulting to ERROR."
        // Вызовы методов: org.apache.logging.log4j.Level.toLevel, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.apache.logging.log4j.core.config.status.StatusConfiguration.error
        // Доступ к полям: org.apache.logging.log4j.core.config.status.StatusConfiguration.status, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.status.StatusConfiguration withStatus(org.apache.logging.log4j.Level arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.config.status.StatusConfiguration.status
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.status.StatusConfiguration withVerbosity(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.config.status.StatusConfiguration$Verbosity.toVerbosity
        // Доступ к полям: org.apache.logging.log4j.core.config.status.StatusConfiguration.verbosity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.status.StatusConfiguration withVerboseClasses(java.lang.String[] arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.config.status.StatusConfiguration.verboseClasses
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void initialize() {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.logging.log4j.core.config.status.StatusConfiguration.configureExistingStatusConsoleListener, org.apache.logging.log4j.core.config.status.StatusConfiguration.registerNewStatusConsoleListener, org.apache.logging.log4j.core.config.status.StatusConfiguration.migrateSavedLogMessages
        // Доступ к полям: org.apache.logging.log4j.core.config.status.StatusConfiguration.initialized, org.apache.logging.log4j.core.config.status.StatusConfiguration.status, org.apache.logging.log4j.Level.OFF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean configureExistingStatusConsoleListener() {
        // Байткод инструкций: 46
        // Вызовы методов: org.apache.logging.log4j.status.StatusLogger.getListeners, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.logging.log4j.status.StatusConsoleListener.setLevel
        // Доступ к полям: org.apache.logging.log4j.core.config.status.StatusConfiguration.logger, org.apache.logging.log4j.core.config.status.StatusConfiguration.status, org.apache.logging.log4j.core.config.status.StatusConfiguration.verbosity, org.apache.logging.log4j.core.config.status.StatusConfiguration$Verbosity.QUIET, org.apache.logging.log4j.core.config.status.StatusConfiguration.verboseClasses
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void registerNewStatusConsoleListener() {
        // Байткод инструкций: 22
        // Вызовы методов: org.apache.logging.log4j.status.StatusConsoleListener.<init>, org.apache.logging.log4j.status.StatusConsoleListener.setFilters, org.apache.logging.log4j.status.StatusLogger.registerListener
        // Доступ к полям: org.apache.logging.log4j.core.config.status.StatusConfiguration.status, org.apache.logging.log4j.core.config.status.StatusConfiguration.destination, org.apache.logging.log4j.core.config.status.StatusConfiguration.verbosity, org.apache.logging.log4j.core.config.status.StatusConfiguration$Verbosity.QUIET, org.apache.logging.log4j.core.config.status.StatusConfiguration.verboseClasses
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void migrateSavedLogMessages() {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.logging.log4j.status.StatusLogger.error, java.util.Collection.clear
        // Доступ к полям: org.apache.logging.log4j.core.config.status.StatusConfiguration.errorMessages, org.apache.logging.log4j.core.config.status.StatusConfiguration.logger, org.apache.logging.log4j.core.config.status.StatusConfiguration.initialized
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
