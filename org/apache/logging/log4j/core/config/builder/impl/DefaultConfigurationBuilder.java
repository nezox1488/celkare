package org.apache.logging.log4j.core.config.builder.impl;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/builder/impl/DefaultConfigurationBuilder.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class DefaultConfigurationBuilder implements org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder {

    // ========== ПОЛЯ ==========
    private static final java.lang.String INDENT = "  ";
    private static final java.lang.String EOL;
    private final org.apache.logging.log4j.core.config.builder.api.Component root;
    private org.apache.logging.log4j.core.config.builder.api.Component loggers;
    private org.apache.logging.log4j.core.config.builder.api.Component appenders;
    private org.apache.logging.log4j.core.config.builder.api.Component filters;
    private org.apache.logging.log4j.core.config.builder.api.Component properties;
    private org.apache.logging.log4j.core.config.builder.api.Component customLevels;
    private org.apache.logging.log4j.core.config.builder.api.Component scripts;
    private final java.lang.Class clazz;
    private org.apache.logging.log4j.core.config.ConfigurationSource source;
    private int monitorInterval;
    private org.apache.logging.log4j.Level level;
    private java.lang.String verbosity;
    private java.lang.String destination;
    private java.lang.String packages;
    private java.lang.String shutdownFlag;
    private long shutdownTimeoutMillis;
    private java.lang.String advertiser;
    private org.apache.logging.log4j.core.LoggerContext loggerContext;
    private java.lang.String name;

    // ========== МЕТОДЫ ==========

    public DefaultConfigurationBuilder() {
        // Байткод инструкций: 10
        // Строковые константы: "name", "Built"
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.<init>, org.apache.logging.log4j.core.config.builder.api.Component.addAttribute
        // Доступ к полям: org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.root
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultConfigurationBuilder(java.lang.Class arg0) {
        // Байткод инструкций: 89
        // Строковые константы: "A Configuration class must be ...", "Properties", "Scripts" и еще 4
        // Вызовы методов: java.lang.Object.<init>, org.apache.logging.log4j.core.config.builder.api.Component.<init>, java.lang.IllegalArgumentException.<init>, org.apache.logging.log4j.core.config.builder.api.Component.getComponents, java.util.List.add и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.root, org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.clazz, org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.properties, org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.scripts, org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.customLevels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder add(org.apache.logging.log4j.core.config.builder.api.Component arg0, org.apache.logging.log4j.core.config.builder.api.ComponentBuilder arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.api.Component.getComponents, org.apache.logging.log4j.core.config.builder.api.ComponentBuilder.build, java.util.List.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder add(org.apache.logging.log4j.core.config.builder.api.AppenderComponentBuilder arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.add
        // Доступ к полям: org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.appenders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder add(org.apache.logging.log4j.core.config.builder.api.CustomLevelComponentBuilder arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.add
        // Доступ к полям: org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.customLevels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder add(org.apache.logging.log4j.core.config.builder.api.FilterComponentBuilder arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.add
        // Доступ к полям: org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.filters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder add(org.apache.logging.log4j.core.config.builder.api.ScriptComponentBuilder arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.add
        // Доступ к полям: org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.scripts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder add(org.apache.logging.log4j.core.config.builder.api.ScriptFileComponentBuilder arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.add
        // Доступ к полям: org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.scripts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder add(org.apache.logging.log4j.core.config.builder.api.LoggerComponentBuilder arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.add
        // Доступ к полям: org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.loggers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder add(org.apache.logging.log4j.core.config.builder.api.RootLoggerComponentBuilder arg0) {
        // Байткод инструкций: 32
        // Строковые константы: "root", "Root Logger was previously def..."
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.api.Component.getComponents, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.logging.log4j.core.config.builder.api.Component.getPluginType
        // Доступ к полям: org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.loggers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder addProperty(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 12
        // Строковые константы: "Property"
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.newComponent, org.apache.logging.log4j.core.config.builder.api.ComponentBuilder.build, org.apache.logging.log4j.core.config.builder.api.Component.addComponent
        // Доступ к полям: org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.impl.BuiltConfiguration build() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.impl.BuiltConfiguration build(boolean arg0) {
        // Байткод инструкций: 152
        // Строковые константы: "Invalid Configuration class sp..."
        // Вызовы методов: java.lang.Class.getConstructor, java.lang.reflect.Constructor.newInstance, org.apache.logging.log4j.core.config.builder.impl.BuiltConfiguration.setMonitorInterval, org.apache.logging.log4j.core.config.builder.impl.BuiltConfiguration.getRootNode, org.apache.logging.log4j.core.config.Node.getAttributes и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.source, org.apache.logging.log4j.core.config.ConfigurationSource.NULL_SOURCE, org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.clazz, org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.loggerContext, org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.root
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void writeXmlConfiguration(java.io.OutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 27
        // Вызовы методов: javax.xml.stream.XMLOutputFactory.newInstance, javax.xml.stream.XMLOutputFactory.createXMLStreamWriter, org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.writeXmlConfiguration, javax.xml.stream.XMLStreamWriter.close, javax.xml.stream.XMLStreamException.getNestedException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toXmlConfiguration() {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.StringWriter.<init>, javax.xml.stream.XMLOutputFactory.newInstance, javax.xml.stream.XMLOutputFactory.createXMLStreamWriter, org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.writeXmlConfiguration, javax.xml.stream.XMLStreamWriter.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeXmlConfiguration(javax.xml.stream.XMLStreamWriter arg0) throws javax.xml.stream.XMLStreamException {
        // Байткод инструкций: 160
        // Строковые константы: "Configuration", "name", "status" и еще 7
        // Вызовы методов: javax.xml.stream.XMLStreamWriter.writeStartDocument, javax.xml.stream.XMLStreamWriter.writeCharacters, javax.xml.stream.XMLStreamWriter.writeStartElement, javax.xml.stream.XMLStreamWriter.writeAttribute, org.apache.logging.log4j.Level.name и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.EOL, org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.name, org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.level, org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.verbosity, org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.destination
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeXmlSection(javax.xml.stream.XMLStreamWriter arg0, org.apache.logging.log4j.core.config.builder.api.Component arg1) throws javax.xml.stream.XMLStreamException {
        // Байткод инструкций: 19
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.api.Component.getAttributes, java.util.Map.isEmpty, org.apache.logging.log4j.core.config.builder.api.Component.getComponents, java.util.List.isEmpty, org.apache.logging.log4j.core.config.builder.api.Component.getValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeXmlComponent(javax.xml.stream.XMLStreamWriter arg0, org.apache.logging.log4j.core.config.builder.api.Component arg1, int arg2) throws javax.xml.stream.XMLStreamException {
        // Байткод инструкций: 87
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.api.Component.getComponents, java.util.List.isEmpty, org.apache.logging.log4j.core.config.builder.api.Component.getValue, org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.writeXmlIndent, org.apache.logging.log4j.core.config.builder.api.Component.getPluginType и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.EOL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeXmlIndent(javax.xml.stream.XMLStreamWriter arg0, int arg1) throws javax.xml.stream.XMLStreamException {
        // Байткод инструкций: 13
        // Строковые константы: "  "
        // Вызовы методов: javax.xml.stream.XMLStreamWriter.writeCharacters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeXmlAttributes(javax.xml.stream.XMLStreamWriter arg0, org.apache.logging.log4j.core.config.builder.api.Component arg1) throws javax.xml.stream.XMLStreamException {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.api.Component.getAttributes, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.config.builder.api.ScriptComponentBuilder newScript(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.impl.DefaultScriptComponentBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.ScriptFileComponentBuilder newScriptFile(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.impl.DefaultScriptFileComponentBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.ScriptFileComponentBuilder newScriptFile(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.impl.DefaultScriptFileComponentBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.AppenderComponentBuilder newAppender(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.impl.DefaultAppenderComponentBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.AppenderRefComponentBuilder newAppenderRef(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.impl.DefaultAppenderRefComponentBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.LoggerComponentBuilder newAsyncLogger(java.lang.String arg0, org.apache.logging.log4j.Level arg1) {
        // Байткод инструкций: 9
        // Строковые константы: "AsyncLogger"
        // Вызовы методов: org.apache.logging.log4j.Level.toString, org.apache.logging.log4j.core.config.builder.impl.DefaultLoggerComponentBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.LoggerComponentBuilder newAsyncLogger(java.lang.String arg0, org.apache.logging.log4j.Level arg1, boolean arg2) {
        // Байткод инструкций: 10
        // Строковые константы: "AsyncLogger"
        // Вызовы методов: org.apache.logging.log4j.Level.toString, org.apache.logging.log4j.core.config.builder.impl.DefaultLoggerComponentBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.LoggerComponentBuilder newAsyncLogger(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 8
        // Строковые константы: "AsyncLogger"
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.impl.DefaultLoggerComponentBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.LoggerComponentBuilder newAsyncLogger(java.lang.String arg0, java.lang.String arg1, boolean arg2) {
        // Байткод инструкций: 8
        // Строковые константы: "AsyncLogger"
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.impl.DefaultLoggerComponentBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.RootLoggerComponentBuilder newAsyncRootLogger(org.apache.logging.log4j.Level arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "AsyncRoot"
        // Вызовы методов: org.apache.logging.log4j.Level.toString, org.apache.logging.log4j.core.config.builder.impl.DefaultRootLoggerComponentBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.RootLoggerComponentBuilder newAsyncRootLogger(org.apache.logging.log4j.Level arg0, boolean arg1) {
        // Байткод инструкций: 9
        // Строковые константы: "AsyncRoot"
        // Вызовы методов: org.apache.logging.log4j.Level.toString, org.apache.logging.log4j.core.config.builder.impl.DefaultRootLoggerComponentBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.RootLoggerComponentBuilder newAsyncRootLogger(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Строковые константы: "AsyncRoot"
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.impl.DefaultRootLoggerComponentBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.RootLoggerComponentBuilder newAsyncRootLogger(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 8
        // Строковые константы: "AsyncRoot"
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.impl.DefaultRootLoggerComponentBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.ComponentBuilder newComponent(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.impl.DefaultComponentBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.ComponentBuilder newComponent(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.impl.DefaultComponentBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.ComponentBuilder newComponent(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.impl.DefaultComponentBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.CustomLevelComponentBuilder newCustomLevel(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.impl.DefaultCustomLevelComponentBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.FilterComponentBuilder newFilter(java.lang.String arg0, org.apache.logging.log4j.core.Filter$Result arg1, org.apache.logging.log4j.core.Filter$Result arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.core.Filter$Result.name, org.apache.logging.log4j.core.config.builder.impl.DefaultFilterComponentBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.FilterComponentBuilder newFilter(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.impl.DefaultFilterComponentBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.LayoutComponentBuilder newLayout(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.impl.DefaultLayoutComponentBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.LoggerComponentBuilder newLogger(java.lang.String arg0, org.apache.logging.log4j.Level arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.Level.toString, org.apache.logging.log4j.core.config.builder.impl.DefaultLoggerComponentBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.LoggerComponentBuilder newLogger(java.lang.String arg0, org.apache.logging.log4j.Level arg1, boolean arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.Level.toString, org.apache.logging.log4j.core.config.builder.impl.DefaultLoggerComponentBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.LoggerComponentBuilder newLogger(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.impl.DefaultLoggerComponentBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.LoggerComponentBuilder newLogger(java.lang.String arg0, java.lang.String arg1, boolean arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.impl.DefaultLoggerComponentBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.RootLoggerComponentBuilder newRootLogger(org.apache.logging.log4j.Level arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.Level.toString, org.apache.logging.log4j.core.config.builder.impl.DefaultRootLoggerComponentBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.RootLoggerComponentBuilder newRootLogger(org.apache.logging.log4j.Level arg0, boolean arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.Level.toString, org.apache.logging.log4j.core.config.builder.impl.DefaultRootLoggerComponentBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.RootLoggerComponentBuilder newRootLogger(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.impl.DefaultRootLoggerComponentBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.RootLoggerComponentBuilder newRootLogger(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.impl.DefaultRootLoggerComponentBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder setAdvertiser(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.advertiser
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder setConfigurationName(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder setConfigurationSource(org.apache.logging.log4j.core.config.ConfigurationSource arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.source
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder setMonitorInterval(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Integer.parseInt
        // Доступ к полям: org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.monitorInterval
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder setPackages(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.packages
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder setShutdownHook(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.shutdownFlag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder setShutdownTimeout(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.concurrent.TimeUnit.toMillis
        // Доступ к полям: org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.shutdownTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder setStatusLevel(org.apache.logging.log4j.Level arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder setVerbosity(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.verbosity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder setDestination(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.destination
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setLoggerContext(org.apache.logging.log4j.core.LoggerContext arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.loggerContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder addRootProperty(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.api.Component.getAttributes, java.util.Map.put
        // Доступ к полям: org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.root
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.Configuration build(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object build() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.impl.DefaultConfigurationBuilder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
