package org.apache.logging.log4j.core;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/Logger.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class Logger extends org.apache.logging.log4j.spi.AbstractLogger implements org.apache.logging.log4j.util.Supplier {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    protected volatile org.apache.logging.log4j.core.Logger$PrivateConfig privateConfig;
    private final org.apache.logging.log4j.core.LoggerContext context;

    // ========== МЕТОДЫ ==========

    protected Logger(org.apache.logging.log4j.core.LoggerContext arg0, java.lang.String arg1, org.apache.logging.log4j.message.MessageFactory arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.<init>, org.apache.logging.log4j.core.LoggerContext.getConfiguration, org.apache.logging.log4j.core.Logger$PrivateConfig.<init>
        // Доступ к полям: org.apache.logging.log4j.core.Logger.context, org.apache.logging.log4j.core.Logger.privateConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.Object writeReplace() throws java.io.ObjectStreamException {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.Logger.getName, org.apache.logging.log4j.core.Logger.getMessageFactory, org.apache.logging.log4j.core.Logger$LoggerProxy.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Logger getParent() {
        // Байткод инструкций: 51
        // Вызовы методов: org.apache.logging.log4j.core.config.LoggerConfig.getName, org.apache.logging.log4j.core.Logger.getName, java.lang.String.equals, org.apache.logging.log4j.core.config.LoggerConfig.getParent, org.apache.logging.log4j.core.Logger.getMessageFactory и другие...
        // Доступ к полям: org.apache.logging.log4j.core.Logger.privateConfig, org.apache.logging.log4j.core.Logger$PrivateConfig.loggerConfig, org.apache.logging.log4j.core.Logger.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.LoggerContext getContext() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.Logger.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void setLevel(org.apache.logging.log4j.Level arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: org.apache.logging.log4j.core.Logger.getLevel, org.apache.logging.log4j.core.Logger.getParent, org.apache.logging.log4j.core.Logger$PrivateConfig.access$000, org.apache.logging.log4j.core.Logger$PrivateConfig.<init>
        // Доступ к полям: org.apache.logging.log4j.core.Logger.privateConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.config.LoggerConfig get() {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.Logger.privateConfig, org.apache.logging.log4j.core.Logger$PrivateConfig.loggerConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void logMessage(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, org.apache.logging.log4j.message.Message arg3, java.lang.Throwable arg4) {
        // Байткод инструкций: 27
        // Строковые константы: ""
        // Вызовы методов: org.apache.logging.log4j.message.SimpleMessage.<init>, org.apache.logging.log4j.core.config.LoggerConfig.getReliabilityStrategy, org.apache.logging.log4j.core.Logger.getName, org.apache.logging.log4j.core.config.ReliabilityStrategy.log
        // Доступ к полям: org.apache.logging.log4j.core.Logger.privateConfig, org.apache.logging.log4j.core.Logger$PrivateConfig.loggerConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Throwable arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.Logger$PrivateConfig.filter
        // Доступ к полям: org.apache.logging.log4j.core.Logger.privateConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.Logger$PrivateConfig.filter
        // Доступ к полям: org.apache.logging.log4j.core.Logger.privateConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object[] arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.Logger$PrivateConfig.filter
        // Доступ к полям: org.apache.logging.log4j.core.Logger.privateConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.Logger$PrivateConfig.filter
        // Доступ к полям: org.apache.logging.log4j.core.Logger.privateConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.core.Logger$PrivateConfig.filter
        // Доступ к полям: org.apache.logging.log4j.core.Logger.privateConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.core.Logger$PrivateConfig.filter
        // Доступ к полям: org.apache.logging.log4j.core.Logger.privateConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.core.Logger$PrivateConfig.filter
        // Доступ к полям: org.apache.logging.log4j.core.Logger.privateConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.core.Logger$PrivateConfig.filter
        // Доступ к полям: org.apache.logging.log4j.core.Logger.privateConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.core.Logger$PrivateConfig.filter
        // Доступ к полям: org.apache.logging.log4j.core.Logger.privateConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.logging.log4j.core.Logger$PrivateConfig.filter
        // Доступ к полям: org.apache.logging.log4j.core.Logger.privateConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.core.Logger$PrivateConfig.filter
        // Доступ к полям: org.apache.logging.log4j.core.Logger.privateConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.logging.log4j.core.Logger$PrivateConfig.filter
        // Доступ к полям: org.apache.logging.log4j.core.Logger.privateConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11, java.lang.Object arg12) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.logging.log4j.core.Logger$PrivateConfig.filter
        // Доступ к полям: org.apache.logging.log4j.core.Logger.privateConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.CharSequence arg2, java.lang.Throwable arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.Logger$PrivateConfig.filter
        // Доступ к полям: org.apache.logging.log4j.core.Logger.privateConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.Object arg2, java.lang.Throwable arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.Logger$PrivateConfig.filter
        // Доступ к полям: org.apache.logging.log4j.core.Logger.privateConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, org.apache.logging.log4j.message.Message arg2, java.lang.Throwable arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.Logger$PrivateConfig.filter
        // Доступ к полям: org.apache.logging.log4j.core.Logger.privateConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void addAppender(org.apache.logging.log4j.core.Appender arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.config.Configuration.addLoggerAppender
        // Доступ к полям: org.apache.logging.log4j.core.Logger.privateConfig, org.apache.logging.log4j.core.Logger$PrivateConfig.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeAppender(org.apache.logging.log4j.core.Appender arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.Appender.getName, org.apache.logging.log4j.core.config.LoggerConfig.removeAppender
        // Доступ к полям: org.apache.logging.log4j.core.Logger.privateConfig, org.apache.logging.log4j.core.Logger$PrivateConfig.loggerConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Map getAppenders() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.config.LoggerConfig.getAppenders
        // Доступ к полям: org.apache.logging.log4j.core.Logger.privateConfig, org.apache.logging.log4j.core.Logger$PrivateConfig.loggerConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator getFilters() {
        // Байткод инструкций: 32
        // Вызовы методов: org.apache.logging.log4j.core.config.LoggerConfig.getFilter, java.util.ArrayList.<init>, java.util.ArrayList.iterator, org.apache.logging.log4j.core.filter.CompositeFilter.iterator, java.util.List.add
        // Доступ к полям: org.apache.logging.log4j.core.Logger.privateConfig, org.apache.logging.log4j.core.Logger$PrivateConfig.loggerConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.Level getLevel() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.Logger$PrivateConfig.access$000
        // Доступ к полям: org.apache.logging.log4j.core.Logger.privateConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int filterCount() {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.logging.log4j.core.config.LoggerConfig.getFilter, org.apache.logging.log4j.core.filter.CompositeFilter.size
        // Доступ к полям: org.apache.logging.log4j.core.Logger.privateConfig, org.apache.logging.log4j.core.Logger$PrivateConfig.loggerConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void addFilter(org.apache.logging.log4j.core.Filter arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.config.Configuration.addLoggerFilter
        // Доступ к полям: org.apache.logging.log4j.core.Logger.privateConfig, org.apache.logging.log4j.core.Logger$PrivateConfig.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isAdditive() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.config.LoggerConfig.isAdditive
        // Доступ к полям: org.apache.logging.log4j.core.Logger.privateConfig, org.apache.logging.log4j.core.Logger$PrivateConfig.loggerConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setAdditive(boolean arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.config.Configuration.setLoggerAdditive
        // Доступ к полям: org.apache.logging.log4j.core.Logger.privateConfig, org.apache.logging.log4j.core.Logger$PrivateConfig.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void updateConfiguration(org.apache.logging.log4j.core.config.Configuration arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.core.Logger$PrivateConfig.<init>
        // Доступ к полям: org.apache.logging.log4j.core.Logger.privateConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 42
        // Строковые константы: "", " in "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.Logger.getName, org.apache.logging.log4j.core.Logger.getLevel, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.Logger.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.Object.getClass, org.apache.logging.log4j.core.Logger.getName, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.Logger.getName, java.lang.String.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object get() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.Logger.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
