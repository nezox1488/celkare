package org.apache.logging.log4j.core.layout;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/layout/XmlLayout.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class XmlLayout extends org.apache.logging.log4j.core.layout.AbstractJacksonLayout {

    // ========== ПОЛЯ ==========
    private static final java.lang.String ROOT_TAG = "Events";

    // ========== МЕТОДЫ ==========

    protected XmlLayout(boolean arg0, boolean arg1, boolean arg2, boolean arg3, java.nio.charset.Charset arg4, boolean arg5) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.logging.log4j.core.layout.JacksonFactory$XML.<init>, org.apache.logging.log4j.core.layout.JacksonFactory$XML.newWriter, org.apache.logging.log4j.core.layout.AbstractJacksonLayout.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte[] getHeader() {
        // Байткод инструкций: 52
        // Строковые константы: "<?xml version="1.0" encoding="", ""?>", "Events" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.layout.XmlLayout.getCharset, java.nio.charset.Charset.name, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.logging.log4j.core.layout.XmlLayout.complete, org.apache.logging.log4j.core.layout.XmlLayout.eol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getFooter() {
        // Байткод инструкций: 18
        // Строковые константы: "</Events>"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.apache.logging.log4j.core.layout.XmlLayout.getBytes
        // Доступ к полям: org.apache.logging.log4j.core.layout.XmlLayout.complete, org.apache.logging.log4j.core.layout.XmlLayout.eol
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
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.layout.XmlLayout.getCharset, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.layout.XmlLayout createLayout(boolean arg0, boolean arg1, boolean arg2, boolean arg3, java.nio.charset.Charset arg4, boolean arg5) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.core.layout.XmlLayout.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.layout.XmlLayout createDefaultLayout() {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.core.layout.XmlLayout.<init>
        // Доступ к полям: java.nio.charset.StandardCharsets.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void toSerializable(org.apache.logging.log4j.core.LogEvent arg0, java.io.Writer arg1) throws com.fasterxml.jackson.core.JsonGenerationException, com.fasterxml.jackson.databind.JsonMappingException, java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.layout.AbstractJacksonLayout.toSerializable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toSerializable(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.layout.AbstractJacksonLayout.toSerializable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
