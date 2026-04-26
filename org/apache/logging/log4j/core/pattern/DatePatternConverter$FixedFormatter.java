package org.apache.logging.log4j.core.pattern;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/pattern/DatePatternConverter$FixedFormatter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class DatePatternConverter$FixedFormatter extends org.apache.logging.log4j.core.pattern.DatePatternConverter$Formatter {

    // ========== ПОЛЯ ==========
    private final org.apache.logging.log4j.core.util.datetime.FixedDateFormat fixedDateFormat;
    private final char[] cachedBuffer;
    private int length;

    // ========== МЕТОДЫ ==========

    DatePatternConverter$FixedFormatter(org.apache.logging.log4j.core.util.datetime.FixedDateFormat arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.logging.log4j.core.pattern.DatePatternConverter$Formatter.<init>
        // Доступ к полям: org.apache.logging.log4j.core.pattern.DatePatternConverter$FixedFormatter.cachedBuffer, org.apache.logging.log4j.core.pattern.DatePatternConverter$FixedFormatter.length, org.apache.logging.log4j.core.pattern.DatePatternConverter$FixedFormatter.fixedDateFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.lang.String format(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FixedDateFormat.format
        // Доступ к полям: org.apache.logging.log4j.core.pattern.DatePatternConverter$FixedFormatter.fixedDateFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void formatToBuffer(long arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FixedDateFormat.format, java.lang.StringBuilder.append
        // Доступ к полям: org.apache.logging.log4j.core.pattern.DatePatternConverter$FixedFormatter.previousTime, org.apache.logging.log4j.core.pattern.DatePatternConverter$FixedFormatter.fixedDateFormat, org.apache.logging.log4j.core.pattern.DatePatternConverter$FixedFormatter.cachedBuffer, org.apache.logging.log4j.core.pattern.DatePatternConverter$FixedFormatter.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toPattern() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FixedDateFormat.getFormat
        // Доступ к полям: org.apache.logging.log4j.core.pattern.DatePatternConverter$FixedFormatter.fixedDateFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
