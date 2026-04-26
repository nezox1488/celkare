package org.apache.logging.log4j.message;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/message/SimpleMessage.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class SimpleMessage implements org.apache.logging.log4j.message.Message, org.apache.logging.log4j.util.StringBuilderFormattable, java.lang.CharSequence {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -8398002534962715992;
    private java.lang.String message;
    private transient java.lang.CharSequence charSequence;

    // ========== МЕТОДЫ ==========

    public SimpleMessage() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.message.SimpleMessage.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SimpleMessage(java.lang.String arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.logging.log4j.message.SimpleMessage.message, org.apache.logging.log4j.message.SimpleMessage.charSequence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SimpleMessage(java.lang.CharSequence arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.logging.log4j.message.SimpleMessage.charSequence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getFormattedMessage() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.String.valueOf
        // Доступ к полям: org.apache.logging.log4j.message.SimpleMessage.message, org.apache.logging.log4j.message.SimpleMessage.charSequence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void formatTo(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.StringBuilder.append
        // Доступ к полям: org.apache.logging.log4j.message.SimpleMessage.message, org.apache.logging.log4j.message.SimpleMessage.charSequence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getFormat() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.message.SimpleMessage.getFormattedMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object[] getParameters() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.Object.getClass, java.lang.Object.equals
        // Доступ к полям: org.apache.logging.log4j.message.SimpleMessage.charSequence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.hashCode
        // Доступ к полям: org.apache.logging.log4j.message.SimpleMessage.charSequence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.message.SimpleMessage.getFormattedMessage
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

    public int length() {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.CharSequence.length
        // Доступ к полям: org.apache.logging.log4j.message.SimpleMessage.charSequence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public char charAt(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.CharSequence.charAt
        // Доступ к полям: org.apache.logging.log4j.message.SimpleMessage.charSequence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public java.lang.CharSequence subSequence(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.CharSequence.subSequence
        // Доступ к полям: org.apache.logging.log4j.message.SimpleMessage.charSequence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.message.SimpleMessage.getFormattedMessage, java.io.ObjectOutputStream.defaultWriteObject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject
        // Доступ к полям: org.apache.logging.log4j.message.SimpleMessage.message, org.apache.logging.log4j.message.SimpleMessage.charSequence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
