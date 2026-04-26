package org.apache.logging.log4j.message;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/message/FormattedMessage.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class FormattedMessage implements org.apache.logging.log4j.message.Message {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -665975803997290697;
    private static final int HASHVAL = 31;
    private static final java.lang.String FORMAT_SPECIFIER = "%(\d+\$)?([-#+ 0,(\<]*)?(\d+)?(\.\d+)?([tT])?([a-zA-Z%])";
    private static final java.util.regex.Pattern MSG_PATTERN;
    private java.lang.String messagePattern;
    private transient java.lang.Object[] argArray;
    private java.lang.String[] stringArgs;
    private transient java.lang.String formattedMessage;
    private final java.lang.Throwable throwable;
    private org.apache.logging.log4j.message.Message message;
    private final java.util.Locale locale;

    // ========== МЕТОДЫ ==========

    public FormattedMessage(java.util.Locale arg0, java.lang.String arg1, java.lang.Object arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.message.FormattedMessage.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FormattedMessage(java.util.Locale arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.message.FormattedMessage.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FormattedMessage(java.util.Locale arg0, java.lang.String arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.message.FormattedMessage.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FormattedMessage(java.util.Locale arg0, java.lang.String arg1, java.lang.Object[] arg2, java.lang.Throwable arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.logging.log4j.message.FormattedMessage.locale, org.apache.logging.log4j.message.FormattedMessage.messagePattern, org.apache.logging.log4j.message.FormattedMessage.argArray, org.apache.logging.log4j.message.FormattedMessage.throwable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FormattedMessage(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.message.FormattedMessage.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FormattedMessage(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.logging.log4j.message.FormattedMessage.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FormattedMessage(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.message.FormattedMessage.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FormattedMessage(java.lang.String arg0, java.lang.Object[] arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>, java.util.Locale.getDefault
        // Доступ к полям: java.util.Locale$Category.FORMAT, org.apache.logging.log4j.message.FormattedMessage.locale, org.apache.logging.log4j.message.FormattedMessage.messagePattern, org.apache.logging.log4j.message.FormattedMessage.argArray, org.apache.logging.log4j.message.FormattedMessage.throwable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 49
        // Вызовы методов: java.lang.Object.getClass, java.lang.String.equals, java.util.Arrays.equals
        // Доступ к полям: org.apache.logging.log4j.message.FormattedMessage.messagePattern, org.apache.logging.log4j.message.FormattedMessage.stringArgs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getFormat() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.message.FormattedMessage.messagePattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getFormattedMessage() {
        // Байткод инструкций: 26
        // Вызовы методов: org.apache.logging.log4j.message.FormattedMessage.getMessage, org.apache.logging.log4j.message.Message.getFormattedMessage
        // Доступ к полям: org.apache.logging.log4j.message.FormattedMessage.formattedMessage, org.apache.logging.log4j.message.FormattedMessage.message, org.apache.logging.log4j.message.FormattedMessage.messagePattern, org.apache.logging.log4j.message.FormattedMessage.argArray, org.apache.logging.log4j.message.FormattedMessage.throwable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.logging.log4j.message.Message getMessage(java.lang.String arg0, java.lang.Object[] arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 54
        // Вызовы методов: java.text.MessageFormat.<init>, java.text.MessageFormat.getFormats, org.apache.logging.log4j.message.MessageFormatMessage.<init>, java.util.regex.Pattern.matcher, java.util.regex.Matcher.find и другие...
        // Доступ к полям: org.apache.logging.log4j.message.FormattedMessage.locale, org.apache.logging.log4j.message.FormattedMessage.MSG_PATTERN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object[] getParameters() {
        // Байткод инструкций: 10
        // Доступ к полям: org.apache.logging.log4j.message.FormattedMessage.argArray, org.apache.logging.log4j.message.FormattedMessage.stringArgs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Throwable getThrowable() {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.logging.log4j.message.FormattedMessage.getMessage, org.apache.logging.log4j.message.Message.getThrowable
        // Доступ к полям: org.apache.logging.log4j.message.FormattedMessage.throwable, org.apache.logging.log4j.message.FormattedMessage.message, org.apache.logging.log4j.message.FormattedMessage.messagePattern, org.apache.logging.log4j.message.FormattedMessage.argArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.String.hashCode, java.util.Arrays.hashCode
        // Доступ к полям: org.apache.logging.log4j.message.FormattedMessage.messagePattern, org.apache.logging.log4j.message.FormattedMessage.stringArgs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 33
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readUTF, java.io.ObjectInputStream.readInt
        // Доступ к полям: org.apache.logging.log4j.message.FormattedMessage.formattedMessage, org.apache.logging.log4j.message.FormattedMessage.messagePattern, org.apache.logging.log4j.message.FormattedMessage.stringArgs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.message.FormattedMessage.getFormattedMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 53
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, org.apache.logging.log4j.message.FormattedMessage.getFormattedMessage, java.io.ObjectOutputStream.writeUTF, java.io.ObjectOutputStream.writeInt, java.lang.Object.toString и другие...
        // Доступ к полям: org.apache.logging.log4j.message.FormattedMessage.formattedMessage, org.apache.logging.log4j.message.FormattedMessage.messagePattern, org.apache.logging.log4j.message.FormattedMessage.argArray, org.apache.logging.log4j.message.FormattedMessage.stringArgs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
