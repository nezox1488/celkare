package org.apache.logging.log4j.core.layout;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/layout/JsonLayout.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class JsonLayout extends org.apache.logging.log4j.core.layout.AbstractJacksonLayout {

    // ========== ПОЛЯ ==========
    private static final java.lang.String DEFAULT_FOOTER = "]";
    private static final java.lang.String DEFAULT_HEADER = "[";
    static final java.lang.String CONTENT_TYPE = "application/json";

    // ========== МЕТОДЫ ==========

    protected JsonLayout(org.apache.logging.log4j.core.config.Configuration arg0, boolean arg1, boolean arg2, boolean arg3, boolean arg4, boolean arg5, boolean arg6, java.lang.String arg7, java.lang.String arg8, java.nio.charset.Charset arg9, boolean arg10) {
        // Байткод инструкций: 33
        // Строковые константы: "[", "]"
        // Вызовы методов: org.apache.logging.log4j.core.layout.JacksonFactory$JSON.<init>, org.apache.logging.log4j.core.layout.JacksonFactory$JSON.newWriter, org.apache.logging.log4j.core.layout.PatternLayout.newSerializerBuilder, org.apache.logging.log4j.core.layout.PatternLayout$SerializerBuilder.setConfiguration, org.apache.logging.log4j.core.layout.PatternLayout$SerializerBuilder.setPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte[] getHeader() {
        // Байткод инструкций: 32
        // Вызовы методов: java.lang.StringBuilder.<init>, org.apache.logging.log4j.core.layout.JsonLayout.getHeaderSerializer, org.apache.logging.log4j.core.layout.JsonLayout.serializeToString, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.layout.JsonLayout.complete, org.apache.logging.log4j.core.layout.JsonLayout.eol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getFooter() {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.layout.JsonLayout.getFooterSerializer, org.apache.logging.log4j.core.layout.JsonLayout.serializeToString, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.layout.JsonLayout.complete, org.apache.logging.log4j.core.layout.JsonLayout.eol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getContentFormat() {
        // Байткод инструкций: 11
        // Строковые константы: "version", "2.0"
        // Вызовы методов: java.util.HashMap.<init>, java.util.Map.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getContentType() {
        // Байткод инструкций: 10
        // Строковые константы: "application/json; charset="
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.layout.JsonLayout.getCharset, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.layout.JsonLayout createLayout(org.apache.logging.log4j.core.config.Configuration arg0, boolean arg1, boolean arg2, boolean arg3, boolean arg4, boolean arg5, boolean arg6, java.lang.String arg7, java.lang.String arg8, java.nio.charset.Charset arg9, boolean arg10) {
        // Байткод инструкций: 25
        // Вызовы методов: org.apache.logging.log4j.core.layout.JsonLayout.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.layout.JsonLayout$Builder newBuilder() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.layout.JsonLayout$Builder.<init>, org.apache.logging.log4j.core.layout.JsonLayout$Builder.asBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.layout.JsonLayout createDefaultLayout() {
        // Байткод инструкций: 17
        // Строковые константы: "[", "]"
        // Вызовы методов: org.apache.logging.log4j.core.config.DefaultConfiguration.<init>, org.apache.logging.log4j.core.layout.JsonLayout.<init>
        // Доступ к полям: java.nio.charset.StandardCharsets.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void toSerializable(org.apache.logging.log4j.core.LogEvent arg0, java.io.Writer arg1) throws java.io.IOException {
        // Байткод инструкций: 18
        // Строковые константы: ", "
        // Вызовы методов: java.io.Writer.append, org.apache.logging.log4j.core.layout.AbstractJacksonLayout.toSerializable
        // Доступ к полям: org.apache.logging.log4j.core.layout.JsonLayout.complete, org.apache.logging.log4j.core.layout.JsonLayout.eventCount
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
