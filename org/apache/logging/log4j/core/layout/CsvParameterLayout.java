package org.apache.logging.log4j.core.layout;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/layout/CsvParameterLayout.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class CsvParameterLayout extends org.apache.logging.log4j.core.layout.AbstractCsvLayout {

    // ========== МЕТОДЫ ==========

    public static org.apache.logging.log4j.core.layout.AbstractCsvLayout createDefaultLayout() {
        // Байткод инструкций: 11
        // Строковые константы: "UTF-8", "Default"
        // Вызовы методов: java.nio.charset.Charset.forName, org.apache.commons.csv.CSVFormat.valueOf, org.apache.logging.log4j.core.layout.CsvParameterLayout.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.layout.AbstractCsvLayout createLayout(org.apache.commons.csv.CSVFormat arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "UTF-8"
        // Вызовы методов: java.nio.charset.Charset.forName, org.apache.logging.log4j.core.layout.CsvParameterLayout.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.layout.AbstractCsvLayout createLayout(org.apache.logging.log4j.core.config.Configuration arg0, java.lang.String arg1, java.lang.Character arg2, java.lang.Character arg3, java.lang.Character arg4, org.apache.commons.csv.QuoteMode arg5, java.lang.String arg6, java.lang.String arg7, java.nio.charset.Charset arg8, java.lang.String arg9, java.lang.String arg10) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.logging.log4j.core.layout.CsvParameterLayout.createFormat, org.apache.logging.log4j.core.layout.CsvParameterLayout.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public CsvParameterLayout(org.apache.logging.log4j.core.config.Configuration arg0, java.nio.charset.Charset arg1, org.apache.commons.csv.CSVFormat arg2, java.lang.String arg3, java.lang.String arg4) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.layout.AbstractCsvLayout.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toSerializable(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 37
        // Строковые константы: " "
        // Вызовы методов: org.apache.logging.log4j.core.LogEvent.getMessage, org.apache.logging.log4j.message.Message.getParameters, org.apache.logging.log4j.core.layout.CsvParameterLayout.getStringBuilder, org.apache.logging.log4j.core.layout.CsvParameterLayout.getFormat, org.apache.commons.csv.CSVFormat.printRecord
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.Serializable toSerializable(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.layout.CsvParameterLayout.toSerializable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
