package com.mojang.patchy;

// Декомпилировано с демаппингом из: com/mojang/patchy/LegacyXMLLayout.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class LegacyXMLLayout extends org.apache.logging.log4j.core.layout.AbstractStringLayout {

    // ========== ПОЛЯ ==========
    private static final java.lang.String XML_NAMESPACE = "http://logging.apache.org/log4j/2.0/events";
    private static final java.lang.String ROOT_TAG = "Events";
    private static final int DEFAULT_SIZE = 256;
    private static final java.lang.String DEFAULT_EOL = "
";
    private static final java.lang.String COMPACT_EOL = "";
    private static final java.lang.String DEFAULT_INDENT = "  ";
    private static final java.lang.String COMPACT_INDENT = "";
    private static final java.lang.String DEFAULT_NS_PREFIX = "log4j";
    private static final java.lang.String[] FORMATS;
    private final boolean locationInfo;
    private final boolean properties;
    private final boolean complete;
    private final java.lang.String namespacePrefix;
    private final java.lang.String eol;
    private final java.lang.String indent1;
    private final java.lang.String indent2;
    private final java.lang.String indent3;

    // ========== МЕТОДЫ ==========

    protected LegacyXMLLayout(boolean arg0, boolean arg1, boolean arg2, boolean arg3, java.lang.String arg4, java.nio.charset.Charset arg5) {
        // Байткод инструкций: 72
        // Строковые константы: "", "\n", "" и еще 3
        // Вызовы методов: org.apache.logging.log4j.core.layout.AbstractStringLayout.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.apache.logging.log4j.util.Strings.isEmpty и другие...
        // Доступ к полям: com.mojang.patchy.LegacyXMLLayout.locationInfo, com.mojang.patchy.LegacyXMLLayout.properties, com.mojang.patchy.LegacyXMLLayout.complete, com.mojang.patchy.LegacyXMLLayout.eol, com.mojang.patchy.LegacyXMLLayout.indent1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toSerializable(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 547
        // Строковые константы: "Event logger="", "root", "" timestamp="" и еще 28
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.LogEvent.getLoggerName, java.lang.String.isEmpty, org.apache.logging.log4j.core.util.Transform.escapeHtmlTags и другие...
        // Доступ к полям: com.mojang.patchy.LegacyXMLLayout.indent1, com.mojang.patchy.LegacyXMLLayout.complete, com.mojang.patchy.LegacyXMLLayout.namespacePrefix, com.mojang.patchy.LegacyXMLLayout.eol, com.mojang.patchy.LegacyXMLLayout.indent2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getHeader() {
        // Байткод инструкций: 52
        // Строковые константы: "<?xml version="1.0" encoding="", ""?>", "Events" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.mojang.patchy.LegacyXMLLayout.getCharset, java.nio.charset.Charset.name, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.mojang.patchy.LegacyXMLLayout.complete, com.mojang.patchy.LegacyXMLLayout.eol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getFooter() {
        // Байткод инструкций: 19
        // Строковые константы: "</Events>"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.mojang.patchy.LegacyXMLLayout.getCharset, java.lang.String.getBytes
        // Доступ к полям: com.mojang.patchy.LegacyXMLLayout.complete, com.mojang.patchy.LegacyXMLLayout.eol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getContentFormat() {
        // Байткод инструкций: 16
        // Строковые константы: "xsd", "log4j-events.xsd", "version" и еще 1
        // Вызовы методов: java.util.HashMap.<init>, java.util.Map.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getContentType() {
        // Байткод инструкций: 10
        // Строковые константы: "text/xml; charset="
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.mojang.patchy.LegacyXMLLayout.getCharset, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.patchy.LegacyXMLLayout createLayout(boolean arg0, boolean arg1, boolean arg2, boolean arg3, java.lang.String arg4, java.nio.charset.Charset arg5) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.patchy.LegacyXMLLayout.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.Serializable toSerializable(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.patchy.LegacyXMLLayout.toSerializable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
