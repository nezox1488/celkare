package org.apache.logging.log4j.core.util.datetime;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/util/datetime/FastDateParser$PatternStrategy.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

abstract class FastDateParser$PatternStrategy extends org.apache.logging.log4j.core.util.datetime.FastDateParser$Strategy {

    // ========== ПОЛЯ ==========
    private java.util.regex.Pattern pattern;

    // ========== МЕТОДЫ ==========

    private FastDateParser$PatternStrategy() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FastDateParser$Strategy.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void createPattern(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.StringBuilder.toString, org.apache.logging.log4j.core.util.datetime.FastDateParser$PatternStrategy.createPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void createPattern(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.regex.Pattern.compile
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateParser$PatternStrategy.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isNumber() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean parse(org.apache.logging.log4j.core.util.datetime.FastDateParser arg0, java.util.Calendar arg1, java.lang.String arg2, java.text.ParsePosition arg3, int arg4) {
        // Байткод инструкций: 35
        // Вызовы методов: java.text.ParsePosition.getIndex, java.lang.String.substring, java.util.regex.Pattern.matcher, java.util.regex.Matcher.lookingAt, java.text.ParsePosition.setErrorIndex
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateParser$PatternStrategy.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    abstract void setCalendar(org.apache.logging.log4j.core.util.datetime.FastDateParser arg0, java.util.Calendar arg1, java.lang.String arg2);

    FastDateParser$PatternStrategy(org.apache.logging.log4j.core.util.datetime.FastDateParser$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FastDateParser$PatternStrategy.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
