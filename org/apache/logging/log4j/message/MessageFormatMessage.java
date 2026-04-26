package org.apache.logging.log4j.message;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/message/MessageFormatMessage.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class MessageFormatMessage implements org.apache.logging.log4j.message.Message {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.Logger LOGGER;
    private static final long serialVersionUID = 1;
    private static final int HASHVAL = 31;
    private java.lang.String messagePattern;
    private transient java.lang.Object[] parameters;
    private java.lang.String[] serializedParameters;
    private transient java.lang.String formattedMessage;
    private transient java.lang.Throwable throwable;
    private final java.util.Locale locale;

    // ========== МЕТОДЫ ==========

    public MessageFormatMessage(java.util.Locale arg0, java.lang.String arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.logging.log4j.message.MessageFormatMessage.locale, org.apache.logging.log4j.message.MessageFormatMessage.messagePattern, org.apache.logging.log4j.message.MessageFormatMessage.parameters, org.apache.logging.log4j.message.MessageFormatMessage.throwable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MessageFormatMessage(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Locale.getDefault, org.apache.logging.log4j.message.MessageFormatMessage.<init>
        // Доступ к полям: java.util.Locale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getFormattedMessage() {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.message.MessageFormatMessage.formatMessage
        // Доступ к полям: org.apache.logging.log4j.message.MessageFormatMessage.formattedMessage, org.apache.logging.log4j.message.MessageFormatMessage.messagePattern, org.apache.logging.log4j.message.MessageFormatMessage.parameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getFormat() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.message.MessageFormatMessage.messagePattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object[] getParameters() {
        // Байткод инструкций: 10
        // Доступ к полям: org.apache.logging.log4j.message.MessageFormatMessage.parameters, org.apache.logging.log4j.message.MessageFormatMessage.serializedParameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String formatMessage(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 28
        // Строковые константы: "Unable to format msg: "
        // Вызовы методов: java.text.MessageFormat.<init>, java.text.MessageFormat.format, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.message.MessageFormatMessage.locale, org.apache.logging.log4j.message.MessageFormatMessage.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.Object.getClass, java.lang.String.equals, java.util.Arrays.equals
        // Доступ к полям: org.apache.logging.log4j.message.MessageFormatMessage.messagePattern, org.apache.logging.log4j.message.MessageFormatMessage.serializedParameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.String.hashCode, java.util.Arrays.hashCode
        // Доступ к полям: org.apache.logging.log4j.message.MessageFormatMessage.messagePattern, org.apache.logging.log4j.message.MessageFormatMessage.serializedParameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.message.MessageFormatMessage.getFormattedMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 56
        // Вызовы методов: org.apache.logging.log4j.message.MessageFormatMessage.getFormattedMessage, java.io.ObjectOutputStream.writeUTF, java.io.ObjectOutputStream.writeInt, java.lang.String.valueOf и другие...
        // Доступ к полям: org.apache.logging.log4j.message.MessageFormatMessage.formattedMessage, org.apache.logging.log4j.message.MessageFormatMessage.messagePattern, org.apache.logging.log4j.message.MessageFormatMessage.parameters, org.apache.logging.log4j.message.MessageFormatMessage.serializedParameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 37
        // Вызовы методов: java.io.ObjectInputStream.readUTF, java.io.ObjectInputStream.readInt
        // Доступ к полям: org.apache.logging.log4j.message.MessageFormatMessage.parameters, org.apache.logging.log4j.message.MessageFormatMessage.throwable, org.apache.logging.log4j.message.MessageFormatMessage.formattedMessage, org.apache.logging.log4j.message.MessageFormatMessage.messagePattern, org.apache.logging.log4j.message.MessageFormatMessage.serializedParameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Throwable getThrowable() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.message.MessageFormatMessage.throwable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
