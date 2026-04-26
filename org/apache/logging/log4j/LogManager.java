package org.apache.logging.log4j;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/LogManager.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class LogManager {

    // ========== ПОЛЯ ==========
    public static final java.lang.String FACTORY_PROPERTY_NAME = "log4j2.loggerContextFactory";
    public static final java.lang.String ROOT_LOGGER_NAME = "";
    private static final org.apache.logging.log4j.Logger LOGGER;
    private static final java.lang.String FQCN;
    private static volatile org.apache.logging.log4j.spi.LoggerContextFactory factory;

    // ========== МЕТОДЫ ==========

    protected LogManager() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean exists(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.LogManager.getContext, org.apache.logging.log4j.spi.LoggerContext.hasLogger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static org.apache.logging.log4j.spi.LoggerContext getContext() {
        // Байткод инструкций: 31
        // Строковые константы: " Using SimpleLogger"
        // Вызовы методов: org.apache.logging.log4j.spi.LoggerContextFactory.getContext, java.lang.StringBuilder.<init>, java.lang.IllegalStateException.getMessage, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.LogManager.factory, org.apache.logging.log4j.LogManager.FQCN, org.apache.logging.log4j.LogManager.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.spi.LoggerContext getContext(boolean arg0) {
        // Байткод инструкций: 35
        // Строковые константы: " Using SimpleLogger"
        // Вызовы методов: org.apache.logging.log4j.spi.LoggerContextFactory.getContext, java.lang.StringBuilder.<init>, java.lang.IllegalStateException.getMessage, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.LogManager.factory, org.apache.logging.log4j.LogManager.FQCN, org.apache.logging.log4j.LogManager.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.spi.LoggerContext getContext(java.lang.ClassLoader arg0, boolean arg1) {
        // Байткод инструкций: 31
        // Строковые константы: " Using SimpleLogger"
        // Вызовы методов: org.apache.logging.log4j.spi.LoggerContextFactory.getContext, java.lang.StringBuilder.<init>, java.lang.IllegalStateException.getMessage, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.LogManager.factory, org.apache.logging.log4j.LogManager.FQCN, org.apache.logging.log4j.LogManager.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.spi.LoggerContext getContext(java.lang.ClassLoader arg0, boolean arg1, java.lang.Object arg2) {
        // Байткод инструкций: 31
        // Строковые константы: " Using SimpleLogger"
        // Вызовы методов: org.apache.logging.log4j.spi.LoggerContextFactory.getContext, java.lang.StringBuilder.<init>, java.lang.IllegalStateException.getMessage, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.LogManager.factory, org.apache.logging.log4j.LogManager.FQCN, org.apache.logging.log4j.LogManager.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.spi.LoggerContext getContext(java.lang.ClassLoader arg0, boolean arg1, java.net.URI arg2) {
        // Байткод инструкций: 35
        // Строковые константы: " Using SimpleLogger"
        // Вызовы методов: org.apache.logging.log4j.spi.LoggerContextFactory.getContext, java.lang.StringBuilder.<init>, java.lang.IllegalStateException.getMessage, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.LogManager.factory, org.apache.logging.log4j.LogManager.FQCN, org.apache.logging.log4j.LogManager.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.spi.LoggerContext getContext(java.lang.ClassLoader arg0, boolean arg1, java.lang.Object arg2, java.net.URI arg3) {
        // Байткод инструкций: 35
        // Строковые константы: " Using SimpleLogger"
        // Вызовы методов: org.apache.logging.log4j.spi.LoggerContextFactory.getContext, java.lang.StringBuilder.<init>, java.lang.IllegalStateException.getMessage, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.LogManager.factory, org.apache.logging.log4j.LogManager.FQCN, org.apache.logging.log4j.LogManager.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.spi.LoggerContext getContext(java.lang.ClassLoader arg0, boolean arg1, java.lang.Object arg2, java.net.URI arg3, java.lang.String arg4) {
        // Байткод инструкций: 35
        // Строковые константы: " Using SimpleLogger"
        // Вызовы методов: org.apache.logging.log4j.spi.LoggerContextFactory.getContext, java.lang.StringBuilder.<init>, java.lang.IllegalStateException.getMessage, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.LogManager.factory, org.apache.logging.log4j.LogManager.FQCN, org.apache.logging.log4j.LogManager.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static org.apache.logging.log4j.spi.LoggerContext getContext(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 31
        // Строковые константы: " Using SimpleLogger"
        // Вызовы методов: org.apache.logging.log4j.spi.LoggerContextFactory.getContext, java.lang.StringBuilder.<init>, java.lang.IllegalStateException.getMessage, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.LogManager.factory, org.apache.logging.log4j.LogManager.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static org.apache.logging.log4j.spi.LoggerContext getContext(java.lang.String arg0, java.lang.ClassLoader arg1, boolean arg2) {
        // Байткод инструкций: 31
        // Строковые константы: " Using SimpleLogger"
        // Вызовы методов: org.apache.logging.log4j.spi.LoggerContextFactory.getContext, java.lang.StringBuilder.<init>, java.lang.IllegalStateException.getMessage, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.LogManager.factory, org.apache.logging.log4j.LogManager.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void shutdown() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.LogManager.shutdown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void shutdown(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.LogManager.getContext, org.apache.logging.log4j.LogManager.shutdown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void shutdown(org.apache.logging.log4j.spi.LoggerContext arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.spi.Terminable.terminate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.spi.LoggerContextFactory getFactory() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.LogManager.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setFactory(org.apache.logging.log4j.spi.LoggerContextFactory arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.LogManager.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.Logger getFormatterLogger() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.util.ReflectionUtil.getCallerClass, org.apache.logging.log4j.LogManager.getFormatterLogger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.Logger getFormatterLogger(java.lang.Class arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.util.ReflectionUtil.getCallerClass, org.apache.logging.log4j.LogManager.getLogger
        // Доступ к полям: org.apache.logging.log4j.message.StringFormatterMessageFactory.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.Logger getFormatterLogger(java.lang.Object arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.getClass, org.apache.logging.log4j.util.ReflectionUtil.getCallerClass, org.apache.logging.log4j.LogManager.getLogger
        // Доступ к полям: org.apache.logging.log4j.message.StringFormatterMessageFactory.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.Logger getFormatterLogger(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.util.ReflectionUtil.getCallerClass, org.apache.logging.log4j.LogManager.getFormatterLogger, org.apache.logging.log4j.LogManager.getLogger
        // Доступ к полям: org.apache.logging.log4j.message.StringFormatterMessageFactory.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Class callerClass(java.lang.Class arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "No class provided, and an appr..."
        // Вызовы методов: org.apache.logging.log4j.util.ReflectionUtil.getCallerClass, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.Logger getLogger() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.util.ReflectionUtil.getCallerClass, org.apache.logging.log4j.LogManager.getLogger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.Logger getLogger(java.lang.Class arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.LogManager.callerClass, java.lang.Class.getClassLoader, org.apache.logging.log4j.LogManager.getContext, java.lang.Class.getName, org.apache.logging.log4j.spi.LoggerContext.getLogger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.Logger getLogger(java.lang.Class arg0, org.apache.logging.log4j.message.MessageFactory arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.LogManager.callerClass, java.lang.Class.getClassLoader, org.apache.logging.log4j.LogManager.getContext, java.lang.Class.getName, org.apache.logging.log4j.spi.LoggerContext.getLogger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.Logger getLogger(org.apache.logging.log4j.message.MessageFactory arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.util.ReflectionUtil.getCallerClass, org.apache.logging.log4j.LogManager.getLogger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.Logger getLogger(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.getClass, org.apache.logging.log4j.util.ReflectionUtil.getCallerClass, org.apache.logging.log4j.LogManager.getLogger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.Logger getLogger(java.lang.Object arg0, org.apache.logging.log4j.message.MessageFactory arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.getClass, org.apache.logging.log4j.util.ReflectionUtil.getCallerClass, org.apache.logging.log4j.LogManager.getLogger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.Logger getLogger(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.LogManager.getContext, org.apache.logging.log4j.spi.LoggerContext.getLogger, org.apache.logging.log4j.util.ReflectionUtil.getCallerClass, org.apache.logging.log4j.LogManager.getLogger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.Logger getLogger(java.lang.String arg0, org.apache.logging.log4j.message.MessageFactory arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.LogManager.getContext, org.apache.logging.log4j.spi.LoggerContext.getLogger, org.apache.logging.log4j.util.ReflectionUtil.getCallerClass, org.apache.logging.log4j.LogManager.getLogger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static org.apache.logging.log4j.Logger getLogger(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.LoggerContextFactory.getContext, org.apache.logging.log4j.spi.LoggerContext.getLogger
        // Доступ к полям: org.apache.logging.log4j.LogManager.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.Logger getRootLogger() {
        // Байткод инструкций: 3
        // Строковые константы: ""
        // Вызовы методов: org.apache.logging.log4j.LogManager.getLogger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
