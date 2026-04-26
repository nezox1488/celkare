package org.apache.logging.log4j.core.layout;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/layout/AbstractCsvLayout.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class AbstractCsvLayout extends org.apache.logging.log4j.core.layout.AbstractStringLayout {

    // ========== ПОЛЯ ==========
    protected static final java.lang.String DEFAULT_CHARSET = "UTF-8";
    protected static final java.lang.String DEFAULT_FORMAT = "Default";
    private static final java.lang.String CONTENT_TYPE = "text/csv";
    private final org.apache.commons.csv.CSVFormat format;

    // ========== МЕТОДЫ ==========

    protected static org.apache.commons.csv.CSVFormat createFormat(java.lang.String arg0, java.lang.Character arg1, java.lang.Character arg2, java.lang.Character arg3, org.apache.commons.csv.QuoteMode arg4, java.lang.String arg5, java.lang.String arg6) {
        // Байткод инструкций: 51
        // Вызовы методов: org.apache.commons.csv.CSVFormat.valueOf, org.apache.logging.log4j.core.layout.AbstractCsvLayout.isNotNul, java.lang.Character.charValue, org.apache.commons.csv.CSVFormat.withDelimiter, org.apache.commons.csv.CSVFormat.withEscape и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isNotNul(java.lang.Character arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Character.charValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected AbstractCsvLayout(org.apache.logging.log4j.core.config.Configuration arg0, java.nio.charset.Charset arg1, org.apache.commons.csv.CSVFormat arg2, java.lang.String arg3, java.lang.String arg4) {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.logging.log4j.core.layout.PatternLayout.newSerializerBuilder, org.apache.logging.log4j.core.layout.PatternLayout$SerializerBuilder.setConfiguration, org.apache.logging.log4j.core.layout.PatternLayout$SerializerBuilder.setPattern, org.apache.logging.log4j.core.layout.PatternLayout$SerializerBuilder.build, org.apache.logging.log4j.core.layout.AbstractStringLayout.<init>
        // Доступ к полям: org.apache.logging.log4j.core.layout.AbstractCsvLayout.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getContentType() {
        // Байткод инструкций: 10
        // Строковые константы: "text/csv; charset="
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.layout.AbstractCsvLayout.getCharset, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.csv.CSVFormat getFormat() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.layout.AbstractCsvLayout.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
