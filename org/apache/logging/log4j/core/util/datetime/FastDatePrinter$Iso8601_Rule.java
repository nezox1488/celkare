package org.apache.logging.log4j.core.util.datetime;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/util/datetime/FastDatePrinter$Iso8601_Rule.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class FastDatePrinter$Iso8601_Rule implements org.apache.logging.log4j.core.util.datetime.FastDatePrinter$Rule {

    // ========== ПОЛЯ ==========
    static final org.apache.logging.log4j.core.util.datetime.FastDatePrinter$Iso8601_Rule ISO8601_HOURS;
    static final org.apache.logging.log4j.core.util.datetime.FastDatePrinter$Iso8601_Rule ISO8601_HOURS_MINUTES;
    static final org.apache.logging.log4j.core.util.datetime.FastDatePrinter$Iso8601_Rule ISO8601_HOURS_COLON_MINUTES;
    final int length;

    // ========== МЕТОДЫ ==========

    static org.apache.logging.log4j.core.util.datetime.FastDatePrinter$Iso8601_Rule getRule(int arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "invalid number of X"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDatePrinter$Iso8601_Rule.ISO8601_HOURS, org.apache.logging.log4j.core.util.datetime.FastDatePrinter$Iso8601_Rule.ISO8601_HOURS_MINUTES, org.apache.logging.log4j.core.util.datetime.FastDatePrinter$Iso8601_Rule.ISO8601_HOURS_COLON_MINUTES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    FastDatePrinter$Iso8601_Rule(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDatePrinter$Iso8601_Rule.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int estimateLength() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDatePrinter$Iso8601_Rule.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void appendTo(java.lang.Appendable arg0, java.util.Calendar arg1) throws java.io.IOException {
        // Байткод инструкций: 66
        // Строковые константы: "Z"
        // Числовые константы: 3600000, 60000
        // Вызовы методов: java.util.Calendar.get, java.lang.Appendable.append, org.apache.logging.log4j.core.util.datetime.FastDatePrinter.access$000 и другие...
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDatePrinter$Iso8601_Rule.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
