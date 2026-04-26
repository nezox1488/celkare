package org.apache.commons.lang3.time;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/time/FastDateParser$PatternStrategy.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class FastDateParser$PatternStrategy extends org.apache.commons.lang3.time.FastDateParser$Strategy {

    // ========== ПОЛЯ ==========
    private java.util.regex.Pattern pattern;

    // ========== МЕТОДЫ ==========

    private FastDateParser$PatternStrategy() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.time.FastDateParser$Strategy.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void createPattern(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.StringBuilder.toString, org.apache.commons.lang3.time.FastDateParser$PatternStrategy.createPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void createPattern(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.regex.Pattern.compile
        // Доступ к полям: org.apache.commons.lang3.time.FastDateParser$PatternStrategy.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isNumber() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean parse(org.apache.commons.lang3.time.FastDateParser arg0, java.util.Calendar arg1, java.lang.String arg2, java.text.ParsePosition arg3, int arg4) {
        // Байткод инструкций: 35
        // Вызовы методов: java.text.ParsePosition.getIndex, java.lang.String.substring, java.util.regex.Pattern.matcher, java.util.regex.Matcher.lookingAt, java.text.ParsePosition.setErrorIndex
        // Доступ к полям: org.apache.commons.lang3.time.FastDateParser$PatternStrategy.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    abstract void setCalendar(org.apache.commons.lang3.time.FastDateParser arg0, java.util.Calendar arg1, java.lang.String arg2);

    FastDateParser$PatternStrategy(org.apache.commons.lang3.time.FastDateParser$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.lang3.time.FastDateParser$PatternStrategy.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
