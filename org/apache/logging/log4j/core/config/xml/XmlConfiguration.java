package org.apache.logging.log4j.core.config.xml;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/xml/XmlConfiguration.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class XmlConfiguration extends org.apache.logging.log4j.core.config.AbstractConfiguration implements org.apache.logging.log4j.core.config.Reconfigurable {

    // ========== ПОЛЯ ==========
    private static final java.lang.String XINCLUDE_FIXUP_LANGUAGE = "http://apache.org/xml/features/xinclude/fixup-language";
    private static final java.lang.String XINCLUDE_FIXUP_BASE_URIS = "http://apache.org/xml/features/xinclude/fixup-base-uris";
    private static final java.lang.String[] VERBOSE_CLASSES;
    private static final java.lang.String LOG4J_XSD = "Log4j-config.xsd";
    private final java.util.List status;
    private org.w3c.dom.Element rootElement;
    private boolean strict;
    private java.lang.String schemaResource;

    // ========== МЕТОДЫ ==========

    public XmlConfiguration(org.apache.logging.log4j.core.LoggerContext arg0, org.apache.logging.log4j.core.config.ConfigurationSource arg1) {
        // Байткод инструкций: 430
        // Строковые константы: "The DocumentBuilder {} does no...", "status", "dest" и еще 18
        // Вызовы методов: org.apache.logging.log4j.core.config.AbstractConfiguration.<init>, java.util.ArrayList.<init>, org.apache.logging.log4j.core.config.ConfigurationSource.getFile, org.apache.logging.log4j.core.config.ConfigurationSource.getInputStream, org.apache.logging.log4j.core.config.xml.XmlConfiguration.toByteArray и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.xml.XmlConfiguration.status, org.apache.logging.log4j.core.config.xml.XmlConfiguration.LOGGER, org.apache.logging.log4j.core.config.xml.XmlConfiguration.rootElement, org.apache.logging.log4j.core.config.xml.XmlConfiguration.rootNode, org.apache.logging.log4j.core.config.xml.XmlConfiguration.VERBOSE_CLASSES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static javax.xml.parsers.DocumentBuilder newDocumentBuilder(boolean arg0) throws javax.xml.parsers.ParserConfigurationException {
        // Байткод инструкций: 13
        // Вызовы методов: javax.xml.parsers.DocumentBuilderFactory.newInstance, javax.xml.parsers.DocumentBuilderFactory.setNamespaceAware, org.apache.logging.log4j.core.config.xml.XmlConfiguration.enableXInclude, javax.xml.parsers.DocumentBuilderFactory.newDocumentBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void enableXInclude(javax.xml.parsers.DocumentBuilderFactory arg0) {
        // Байткод инструкций: 69
        // Строковые константы: "The DocumentBuilderFactory [{}...", "The DocumentBuilderFactory [{}...", "http://apache.org/xml/features..." и еще 7
        // Вызовы методов: javax.xml.parsers.DocumentBuilderFactory.setXIncludeAware, org.apache.logging.log4j.Logger.warn, javax.xml.parsers.DocumentBuilderFactory.setFeature и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.xml.XmlConfiguration.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setup() {
        // Байткод инструкций: 47
        // Строковые константы: "No logging configuration", "Error processing element {} ({..."
        // Вызовы методов: org.apache.logging.log4j.Logger.error, org.apache.logging.log4j.core.config.xml.XmlConfiguration.constructHierarchy, java.util.List.size, java.util.List.iterator, java.util.Iterator.hasNext
        // Доступ к полям: org.apache.logging.log4j.core.config.xml.XmlConfiguration.rootElement, org.apache.logging.log4j.core.config.xml.XmlConfiguration.LOGGER, org.apache.logging.log4j.core.config.xml.XmlConfiguration.rootNode, org.apache.logging.log4j.core.config.xml.XmlConfiguration.status
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.config.Configuration reconfigure() {
        // Байткод инструкций: 37
        // Строковые константы: "Cannot locate file {}"
        // Вызовы методов: org.apache.logging.log4j.core.config.xml.XmlConfiguration.getConfigurationSource, org.apache.logging.log4j.core.config.ConfigurationSource.resetInputStream, org.apache.logging.log4j.core.config.xml.XmlConfiguration.getLoggerContext, org.apache.logging.log4j.core.config.xml.XmlConfiguration.<init>, org.apache.logging.log4j.Logger.error
        // Доступ к полям: org.apache.logging.log4j.core.config.xml.XmlConfiguration.rootElement, org.apache.logging.log4j.core.config.xml.XmlConfiguration.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void constructHierarchy(org.apache.logging.log4j.core.config.Node arg0, org.w3c.dom.Element arg1) {
        // Байткод инструкций: 124
        // Вызовы методов: org.apache.logging.log4j.core.config.xml.XmlConfiguration.processAttributes, java.lang.StringBuilder.<init>, org.w3c.dom.Element.getChildNodes, org.apache.logging.log4j.core.config.Node.getChildren, org.w3c.dom.NodeList.getLength и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.xml.XmlConfiguration.pluginManager, org.apache.logging.log4j.core.config.xml.XmlConfiguration.status, org.apache.logging.log4j.core.config.xml.XmlConfiguration$ErrorType.CLASS_NOT_FOUND
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String getType(org.w3c.dom.Element arg0) {
        // Байткод инструкций: 45
        // Строковые константы: "type"
        // Вызовы методов: org.w3c.dom.Element.getAttributes, org.w3c.dom.NamedNodeMap.getLength, org.w3c.dom.NamedNodeMap.item, org.w3c.dom.Attr.getName, java.lang.String.equalsIgnoreCase
        // Доступ к полям: org.apache.logging.log4j.core.config.xml.XmlConfiguration.strict
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Map processAttributes(org.apache.logging.log4j.core.config.Node arg0, org.w3c.dom.Element arg1) {
        // Байткод инструкций: 43
        // Строковые константы: "xml:base"
        // Вызовы методов: org.w3c.dom.Element.getAttributes, org.apache.logging.log4j.core.config.Node.getAttributes, org.w3c.dom.NamedNodeMap.getLength, org.w3c.dom.NamedNodeMap.item, org.w3c.dom.Attr.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 16
        // Строковые константы: "[location=", "]"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Object.getClass, java.lang.Class.getSimpleName, java.lang.StringBuilder.append, org.apache.logging.log4j.core.config.xml.XmlConfiguration.getConfigurationSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
