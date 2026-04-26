package org.apache.logging.log4j.message;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/message/ReusableSimpleMessage.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ReusableSimpleMessage implements org.apache.logging.log4j.message.ReusableMessage, java.lang.CharSequence {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -9199974506498249809;
    private static java.lang.Object[] EMPTY_PARAMS;
    private java.lang.CharSequence charSequence;

    // ========== МЕТОДЫ ==========

    public ReusableSimpleMessage() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void set(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.message.ReusableSimpleMessage.charSequence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void set(java.lang.CharSequence arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.message.ReusableSimpleMessage.charSequence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getFormattedMessage() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.String.valueOf
        // Доступ к полям: org.apache.logging.log4j.message.ReusableSimpleMessage.charSequence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getFormat() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.message.ReusableSimpleMessage.getFormattedMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object[] getParameters() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.message.ReusableSimpleMessage.EMPTY_PARAMS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Throwable getThrowable() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void formatTo(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.StringBuilder.append
        // Доступ к полям: org.apache.logging.log4j.message.ReusableSimpleMessage.charSequence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object[] swapParameters(java.lang.Object[] arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public short getParameterCount() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.apache.logging.log4j.message.Message memento() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.message.SimpleMessage.<init>
        // Доступ к полям: org.apache.logging.log4j.message.ReusableSimpleMessage.charSequence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int length() {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.CharSequence.length
        // Доступ к полям: org.apache.logging.log4j.message.ReusableSimpleMessage.charSequence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public char charAt(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.CharSequence.charAt
        // Доступ к полям: org.apache.logging.log4j.message.ReusableSimpleMessage.charSequence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public java.lang.CharSequence subSequence(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.CharSequence.subSequence
        // Доступ к полям: org.apache.logging.log4j.message.ReusableSimpleMessage.charSequence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
