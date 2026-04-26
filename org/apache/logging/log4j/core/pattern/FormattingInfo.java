package org.apache.logging.log4j.core.pattern;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/pattern/FormattingInfo.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class FormattingInfo {

    // ========== ПОЛЯ ==========
    private static final char[] SPACES;
    private static final org.apache.logging.log4j.core.pattern.FormattingInfo DEFAULT;
    private final int minLength;
    private final int maxLength;
    private final boolean leftAlign;
    private final boolean leftTruncate;

    // ========== МЕТОДЫ ==========

    public FormattingInfo(boolean arg0, int arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.logging.log4j.core.pattern.FormattingInfo.leftAlign, org.apache.logging.log4j.core.pattern.FormattingInfo.minLength, org.apache.logging.log4j.core.pattern.FormattingInfo.maxLength, org.apache.logging.log4j.core.pattern.FormattingInfo.leftTruncate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.pattern.FormattingInfo getDefault() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.pattern.FormattingInfo.DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isLeftAligned() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.pattern.FormattingInfo.leftAlign
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isLeftTruncate() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.pattern.FormattingInfo.leftTruncate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getMinLength() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.pattern.FormattingInfo.minLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMaxLength() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.pattern.FormattingInfo.maxLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void format(int arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 99
        // Вызовы методов: java.lang.StringBuilder.length, java.lang.StringBuilder.delete, java.lang.StringBuilder.setLength, java.lang.StringBuilder.setCharAt, java.lang.StringBuilder.insert и другие...
        // Доступ к полям: org.apache.logging.log4j.core.pattern.FormattingInfo.maxLength, org.apache.logging.log4j.core.pattern.FormattingInfo.leftTruncate, org.apache.logging.log4j.core.pattern.FormattingInfo.minLength, org.apache.logging.log4j.core.pattern.FormattingInfo.leftAlign, org.apache.logging.log4j.core.pattern.FormattingInfo.SPACES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 52
        // Строковые константы: "[leftAlign=", ", maxLength=", ", minLength=" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Object.toString, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.logging.log4j.core.pattern.FormattingInfo.leftAlign, org.apache.logging.log4j.core.pattern.FormattingInfo.maxLength, org.apache.logging.log4j.core.pattern.FormattingInfo.minLength, org.apache.logging.log4j.core.pattern.FormattingInfo.leftTruncate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
