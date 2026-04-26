package org.apache.logging.log4j.core.config;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/LoggerConfig.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class LoggerConfig extends org.apache.logging.log4j.core.filter.AbstractFilterable {

    // ========== ПОЛЯ ==========
    public static final java.lang.String ROOT = "root";
    private static org.apache.logging.log4j.core.impl.LogEventFactory LOG_EVENT_FACTORY;
    private java.util.List appenderRefs;
    private final org.apache.logging.log4j.core.config.AppenderControlArraySet appenders;
    private final java.lang.String name;
    private org.apache.logging.log4j.core.impl.LogEventFactory logEventFactory;
    private org.apache.logging.log4j.Level level;
    private boolean additive;
    private boolean includeLocation;
    private org.apache.logging.log4j.core.config.LoggerConfig parent;
    private java.util.Map propertiesMap;
    private final java.util.List properties;
    private final boolean propertiesRequireLookup;
    private final org.apache.logging.log4j.core.config.Configuration config;
    private final org.apache.logging.log4j.core.config.ReliabilityStrategy reliabilityStrategy;

    // ========== МЕТОДЫ ==========

    public LoggerConfig() {
        // Байткод инструкций: 43
        // Строковые константы: ""
        // Вызовы методов: org.apache.logging.log4j.core.filter.AbstractFilterable.<init>, java.util.ArrayList.<init>, org.apache.logging.log4j.core.config.AppenderControlArraySet.<init>, org.apache.logging.log4j.core.config.DefaultReliabilityStrategy.<init>
        // Доступ к полям: org.apache.logging.log4j.core.config.LoggerConfig.appenderRefs, org.apache.logging.log4j.core.config.LoggerConfig.appenders, org.apache.logging.log4j.core.config.LoggerConfig.additive, org.apache.logging.log4j.core.config.LoggerConfig.includeLocation, org.apache.logging.log4j.core.config.LoggerConfig.LOG_EVENT_FACTORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LoggerConfig(java.lang.String arg0, org.apache.logging.log4j.Level arg1, boolean arg2) {
        // Байткод инструкций: 46
        // Вызовы методов: org.apache.logging.log4j.core.filter.AbstractFilterable.<init>, java.util.ArrayList.<init>, org.apache.logging.log4j.core.config.AppenderControlArraySet.<init>, org.apache.logging.log4j.core.config.DefaultReliabilityStrategy.<init>
        // Доступ к полям: org.apache.logging.log4j.core.config.LoggerConfig.appenderRefs, org.apache.logging.log4j.core.config.LoggerConfig.appenders, org.apache.logging.log4j.core.config.LoggerConfig.additive, org.apache.logging.log4j.core.config.LoggerConfig.includeLocation, org.apache.logging.log4j.core.config.LoggerConfig.LOG_EVENT_FACTORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected LoggerConfig(java.lang.String arg0, java.util.List arg1, org.apache.logging.log4j.core.Filter arg2, org.apache.logging.log4j.Level arg3, boolean arg4, org.apache.logging.log4j.core.config.Property[] arg5, org.apache.logging.log4j.core.config.Configuration arg6, boolean arg7) {
        // Байткод инструкций: 69
        // Вызовы методов: org.apache.logging.log4j.core.filter.AbstractFilterable.<init>, java.util.ArrayList.<init>, org.apache.logging.log4j.core.config.AppenderControlArraySet.<init>, java.util.Arrays.copyOf, java.util.Arrays.asList и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.LoggerConfig.appenderRefs, org.apache.logging.log4j.core.config.LoggerConfig.appenders, org.apache.logging.log4j.core.config.LoggerConfig.additive, org.apache.logging.log4j.core.config.LoggerConfig.includeLocation, org.apache.logging.log4j.core.config.LoggerConfig.LOG_EVENT_FACTORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean containsPropertyRequiringLookup(org.apache.logging.log4j.core.config.Property[] arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: org.apache.logging.log4j.core.config.Property.isValueNeedsLookup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.logging.log4j.core.Filter getFilter() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.filter.AbstractFilterable.getFilter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.LoggerConfig.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setParent(org.apache.logging.log4j.core.config.LoggerConfig arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.config.LoggerConfig.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.config.LoggerConfig getParent() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.LoggerConfig.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addAppender(org.apache.logging.log4j.core.Appender arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.core.Filter arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.core.config.AppenderControl.<init>, org.apache.logging.log4j.core.config.AppenderControlArraySet.add
        // Доступ к полям: org.apache.logging.log4j.core.config.LoggerConfig.appenders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeAppender(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.logging.log4j.core.config.AppenderControlArraySet.remove, org.apache.logging.log4j.core.config.LoggerConfig.cleanupFilter
        // Доступ к полям: org.apache.logging.log4j.core.config.LoggerConfig.appenders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Map getAppenders() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.config.AppenderControlArraySet.asMap
        // Доступ к полям: org.apache.logging.log4j.core.config.LoggerConfig.appenders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void clearAppenders() {
        // Байткод инструкций: 31
        // Вызовы методов: org.apache.logging.log4j.core.config.AppenderControlArraySet.clear, org.apache.logging.log4j.core.config.LoggerConfig.cleanupFilter, org.apache.logging.log4j.core.config.AppenderControlArraySet.isEmpty
        // Доступ к полям: org.apache.logging.log4j.core.config.LoggerConfig.appenders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void cleanupFilter(org.apache.logging.log4j.core.config.AppenderControl arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.core.config.AppenderControl.getFilter, org.apache.logging.log4j.core.config.AppenderControl.removeFilter, org.apache.logging.log4j.core.Filter.stop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List getAppenderRefs() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.LoggerConfig.appenderRefs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setLevel(org.apache.logging.log4j.Level arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.config.LoggerConfig.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.Level getLevel() {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.core.config.LoggerConfig.getLevel
        // Доступ к полям: org.apache.logging.log4j.core.config.LoggerConfig.level, org.apache.logging.log4j.core.config.LoggerConfig.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.impl.LogEventFactory getLogEventFactory() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.LoggerConfig.logEventFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setLogEventFactory(org.apache.logging.log4j.core.impl.LogEventFactory arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.config.LoggerConfig.logEventFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isAdditive() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.LoggerConfig.additive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setAdditive(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.config.LoggerConfig.additive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isIncludeLocation() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.LoggerConfig.includeLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Map getProperties() {
        // Байткод инструкций: 51
        // Вызовы методов: java.util.List.size, java.util.HashMap.<init>, java.util.List.get, org.apache.logging.log4j.core.config.Property.isValueNeedsLookup, java.lang.Boolean.valueOf и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.LoggerConfig.properties, org.apache.logging.log4j.core.config.LoggerConfig.propertiesMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getPropertyList() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.LoggerConfig.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isPropertiesRequireLookup() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.LoggerConfig.propertiesRequireLookup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void log(java.lang.String arg0, java.lang.String arg1, org.apache.logging.log4j.Marker arg2, org.apache.logging.log4j.Level arg3, org.apache.logging.log4j.message.Message arg4, java.lang.Throwable arg5) {
        // Байткод инструкций: 103
        // Вызовы методов: java.util.List.size, java.util.ArrayList.<init>, org.apache.logging.log4j.core.impl.Log4jLogEvent.newBuilder, org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.setMessage, org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.setMarker и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.LoggerConfig.propertiesRequireLookup, org.apache.logging.log4j.core.config.LoggerConfig.properties, org.apache.logging.log4j.core.config.LoggerConfig.config, org.apache.logging.log4j.core.config.LoggerConfig.logEventFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.core.config.LoggerConfig.isFiltered, org.apache.logging.log4j.core.config.LoggerConfig.processLogEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.config.ReliabilityStrategy getReliabilityStrategy() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.LoggerConfig.reliabilityStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void processLogEvent(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.core.config.LoggerConfig.isIncludeLocation, org.apache.logging.log4j.core.LogEvent.setIncludeLocation, org.apache.logging.log4j.core.config.LoggerConfig.callAppenders, org.apache.logging.log4j.core.config.LoggerConfig.logParent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void logParent(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.core.config.LoggerConfig.log
        // Доступ к полям: org.apache.logging.log4j.core.config.LoggerConfig.additive, org.apache.logging.log4j.core.config.LoggerConfig.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void callAppenders(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.logging.log4j.core.config.AppenderControlArraySet.get, org.apache.logging.log4j.core.config.AppenderControl.callAppender
        // Доступ к полям: org.apache.logging.log4j.core.config.LoggerConfig.appenders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 11
        // Строковые константы: "root"
        // Вызовы методов: org.apache.logging.log4j.util.Strings.isEmpty
        // Доступ к полям: org.apache.logging.log4j.core.config.LoggerConfig.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.config.LoggerConfig createLogger(java.lang.String arg0, org.apache.logging.log4j.Level arg1, java.lang.String arg2, java.lang.String arg3, org.apache.logging.log4j.core.config.AppenderRef[] arg4, org.apache.logging.log4j.core.config.Property[] arg5, org.apache.logging.log4j.core.config.Configuration arg6, org.apache.logging.log4j.core.Filter arg7) {
        // Байткод инструкций: 38
        // Строковые константы: "Loggers cannot be configured w...", "root", ""
        // Вызовы методов: org.apache.logging.log4j.Logger.error, java.util.Arrays.asList, java.lang.String.equals, org.apache.logging.log4j.core.util.Booleans.parseBoolean, org.apache.logging.log4j.core.config.LoggerConfig.includeLocation
        // Доступ к полям: org.apache.logging.log4j.core.config.LoggerConfig.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.config.LoggerConfig createLogger(boolean arg0, org.apache.logging.log4j.Level arg1, java.lang.String arg2, java.lang.String arg3, org.apache.logging.log4j.core.config.AppenderRef[] arg4, org.apache.logging.log4j.core.config.Property[] arg5, org.apache.logging.log4j.core.config.Configuration arg6, org.apache.logging.log4j.core.Filter arg7) {
        // Байткод инструкций: 24
        // Строковые константы: "root", ""
        // Вызовы методов: java.lang.String.equals, java.util.Arrays.asList, org.apache.logging.log4j.core.config.LoggerConfig.includeLocation, org.apache.logging.log4j.core.config.LoggerConfig.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static boolean includeLocation(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.logging.log4j.core.async.AsyncLoggerContextSelector.isSelected, java.lang.Boolean.parseBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
