package org.apache.logging.log4j.core.util.datetime;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/util/datetime/FastDateParser$CaseInsensitiveTextStrategy.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class FastDateParser$CaseInsensitiveTextStrategy extends org.apache.logging.log4j.core.util.datetime.FastDateParser$PatternStrategy {

    // ========== ПОЛЯ ==========
    private final int field;
    final java.util.Locale locale;
    private final java.util.Map lKeyValues;

    // ========== МЕТОДЫ ==========

    FastDateParser$CaseInsensitiveTextStrategy(int arg0, java.util.Calendar arg1, java.util.Locale arg2) {
        // Байткод инструкций: 38
        // Строковые константы: "((?iu)", ")"
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FastDateParser$PatternStrategy.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.util.datetime.FastDateParser.access$600, java.lang.StringBuilder.length
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateParser$CaseInsensitiveTextStrategy.field, org.apache.logging.log4j.core.util.datetime.FastDateParser$CaseInsensitiveTextStrategy.locale, org.apache.logging.log4j.core.util.datetime.FastDateParser$CaseInsensitiveTextStrategy.lKeyValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setCalendar(org.apache.logging.log4j.core.util.datetime.FastDateParser arg0, java.util.Calendar arg1, java.lang.String arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.String.toLowerCase, java.util.Map.get, java.lang.Integer.intValue, java.util.Calendar.set
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateParser$CaseInsensitiveTextStrategy.lKeyValues, org.apache.logging.log4j.core.util.datetime.FastDateParser$CaseInsensitiveTextStrategy.locale, org.apache.logging.log4j.core.util.datetime.FastDateParser$CaseInsensitiveTextStrategy.field
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
