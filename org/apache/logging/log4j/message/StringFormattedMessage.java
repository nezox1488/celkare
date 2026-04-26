package org.apache.logging.log4j.message;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/message/StringFormattedMessage.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class StringFormattedMessage implements org.apache.logging.log4j.message.Message {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.Logger LOGGER;
    private static final long serialVersionUID = -665975803997290697;
    private static final int HASHVAL = 31;
    private java.lang.String messagePattern;
    private transient java.lang.Object[] argArray;
    private java.lang.String[] stringArgs;
    private transient java.lang.String formattedMessage;
    private transient java.lang.Throwable throwable;
    private final java.util.Locale locale;

    // ========== МЕТОДЫ ==========

    public StringFormattedMessage(java.util.Locale arg0, java.lang.String arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 35
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.logging.log4j.message.StringFormattedMessage.locale, org.apache.logging.log4j.message.StringFormattedMessage.messagePattern, org.apache.logging.log4j.message.StringFormattedMessage.argArray, org.apache.logging.log4j.message.StringFormattedMessage.throwable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StringFormattedMessage(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Locale.getDefault, org.apache.logging.log4j.message.StringFormattedMessage.<init>
        // Доступ к полям: java.util.Locale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getFormattedMessage() {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.message.StringFormattedMessage.formatMessage
        // Доступ к полям: org.apache.logging.log4j.message.StringFormattedMessage.formattedMessage, org.apache.logging.log4j.message.StringFormattedMessage.messagePattern, org.apache.logging.log4j.message.StringFormattedMessage.argArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getFormat() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.message.StringFormattedMessage.messagePattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object[] getParameters() {
        // Байткод инструкций: 10
        // Доступ к полям: org.apache.logging.log4j.message.StringFormattedMessage.argArray, org.apache.logging.log4j.message.StringFormattedMessage.stringArgs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String formatMessage(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 23
        // Строковые константы: "Unable to format msg: "
        // Вызовы методов: java.lang.String.format, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.apache.logging.log4j.Logger.error
        // Доступ к полям: org.apache.logging.log4j.message.StringFormattedMessage.locale, org.apache.logging.log4j.message.StringFormattedMessage.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.Object.getClass, java.lang.String.equals, java.util.Arrays.equals
        // Доступ к полям: org.apache.logging.log4j.message.StringFormattedMessage.messagePattern, org.apache.logging.log4j.message.StringFormattedMessage.stringArgs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.String.hashCode, java.util.Arrays.hashCode
        // Доступ к полям: org.apache.logging.log4j.message.StringFormattedMessage.messagePattern, org.apache.logging.log4j.message.StringFormattedMessage.stringArgs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.message.StringFormattedMessage.getFormattedMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 58
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, org.apache.logging.log4j.message.StringFormattedMessage.getFormattedMessage, java.io.ObjectOutputStream.writeUTF, java.io.ObjectOutputStream.writeInt, java.lang.String.valueOf и другие...
        // Доступ к полям: org.apache.logging.log4j.message.StringFormattedMessage.formattedMessage, org.apache.logging.log4j.message.StringFormattedMessage.messagePattern, org.apache.logging.log4j.message.StringFormattedMessage.argArray, org.apache.logging.log4j.message.StringFormattedMessage.stringArgs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 33
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readUTF, java.io.ObjectInputStream.readInt
        // Доступ к полям: org.apache.logging.log4j.message.StringFormattedMessage.formattedMessage, org.apache.logging.log4j.message.StringFormattedMessage.messagePattern, org.apache.logging.log4j.message.StringFormattedMessage.stringArgs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Throwable getThrowable() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.message.StringFormattedMessage.throwable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
