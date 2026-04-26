package org.apache.logging.log4j.message;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/message/LocalizedMessage.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class LocalizedMessage implements org.apache.logging.log4j.message.Message, org.apache.logging.log4j.message.LoggerNameAwareMessage {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 3893703791567290742;
    private java.lang.String baseName;
    private transient java.util.ResourceBundle resourceBundle;
    private final java.util.Locale locale;
    private transient org.apache.logging.log4j.status.StatusLogger logger;
    private java.lang.String loggerName;
    private java.lang.String key;
    private java.lang.String[] stringArgs;
    private transient java.lang.Object[] argArray;
    private java.lang.String formattedMessage;
    private transient java.lang.Throwable throwable;

    // ========== МЕТОДЫ ==========

    public LocalizedMessage(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.message.LocalizedMessage.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LocalizedMessage(java.lang.String arg0, java.lang.String arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.message.LocalizedMessage.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LocalizedMessage(java.util.ResourceBundle arg0, java.lang.String arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.message.LocalizedMessage.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LocalizedMessage(java.lang.String arg0, java.util.Locale arg1, java.lang.String arg2, java.lang.Object[] arg3) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>, org.apache.logging.log4j.status.StatusLogger.getLogger
        // Доступ к полям: org.apache.logging.log4j.message.LocalizedMessage.logger, org.apache.logging.log4j.message.LocalizedMessage.key, org.apache.logging.log4j.message.LocalizedMessage.argArray, org.apache.logging.log4j.message.LocalizedMessage.throwable, org.apache.logging.log4j.message.LocalizedMessage.baseName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LocalizedMessage(java.util.ResourceBundle arg0, java.util.Locale arg1, java.lang.String arg2, java.lang.Object[] arg3) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>, org.apache.logging.log4j.status.StatusLogger.getLogger
        // Доступ к полям: org.apache.logging.log4j.message.LocalizedMessage.logger, org.apache.logging.log4j.message.LocalizedMessage.key, org.apache.logging.log4j.message.LocalizedMessage.argArray, org.apache.logging.log4j.message.LocalizedMessage.throwable, org.apache.logging.log4j.message.LocalizedMessage.baseName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LocalizedMessage(java.util.Locale arg0, java.lang.String arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.message.LocalizedMessage.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LocalizedMessage(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.logging.log4j.message.LocalizedMessage.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LocalizedMessage(java.lang.String arg0, java.lang.String arg1, java.lang.Object arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.message.LocalizedMessage.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LocalizedMessage(java.util.ResourceBundle arg0, java.lang.String arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.message.LocalizedMessage.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LocalizedMessage(java.util.ResourceBundle arg0, java.lang.String arg1, java.lang.Object arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.message.LocalizedMessage.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LocalizedMessage(java.lang.String arg0, java.util.Locale arg1, java.lang.String arg2, java.lang.Object arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.message.LocalizedMessage.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LocalizedMessage(java.util.ResourceBundle arg0, java.util.Locale arg1, java.lang.String arg2, java.lang.Object arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.message.LocalizedMessage.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LocalizedMessage(java.util.Locale arg0, java.lang.String arg1, java.lang.Object arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.message.LocalizedMessage.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LocalizedMessage(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.logging.log4j.message.LocalizedMessage.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LocalizedMessage(java.lang.String arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.logging.log4j.message.LocalizedMessage.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LocalizedMessage(java.util.ResourceBundle arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.logging.log4j.message.LocalizedMessage.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LocalizedMessage(java.lang.String arg0, java.util.Locale arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.logging.log4j.message.LocalizedMessage.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LocalizedMessage(java.util.ResourceBundle arg0, java.util.Locale arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.logging.log4j.message.LocalizedMessage.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LocalizedMessage(java.util.Locale arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.logging.log4j.message.LocalizedMessage.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setLoggerName(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.message.LocalizedMessage.loggerName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getLoggerName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.message.LocalizedMessage.loggerName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getFormattedMessage() {
        // Байткод инструкций: 80
        // Вызовы методов: org.apache.logging.log4j.message.LocalizedMessage.getResourceBundle, org.apache.logging.log4j.message.LocalizedMessage.getFormat, java.util.ResourceBundle.containsKey, java.util.ResourceBundle.getString, org.apache.logging.log4j.message.FormattedMessage.<init> и другие...
        // Доступ к полям: org.apache.logging.log4j.message.LocalizedMessage.formattedMessage, org.apache.logging.log4j.message.LocalizedMessage.resourceBundle, org.apache.logging.log4j.message.LocalizedMessage.baseName, org.apache.logging.log4j.message.LocalizedMessage.locale, org.apache.logging.log4j.message.LocalizedMessage.loggerName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getFormat() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.message.LocalizedMessage.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object[] getParameters() {
        // Байткод инструкций: 10
        // Доступ к полям: org.apache.logging.log4j.message.LocalizedMessage.argArray, org.apache.logging.log4j.message.LocalizedMessage.stringArgs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Throwable getThrowable() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.message.LocalizedMessage.throwable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.ResourceBundle getResourceBundle(java.lang.String arg0, java.util.Locale arg1, boolean arg2) {
        // Байткод инструкций: 85
        // Строковые константы: "Unable to locate ResourceBundl...", "Unable to locate ResourceBundl..."
        // Вызовы методов: java.util.ResourceBundle.getBundle, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.apache.logging.log4j.status.StatusLogger.debug и другие...
        // Доступ к полям: org.apache.logging.log4j.message.LocalizedMessage.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.message.LocalizedMessage.getFormattedMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 61
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, org.apache.logging.log4j.message.LocalizedMessage.getFormattedMessage, java.io.ObjectOutputStream.writeUTF, java.io.ObjectOutputStream.writeInt, java.lang.Object.toString и другие...
        // Доступ к полям: org.apache.logging.log4j.message.LocalizedMessage.formattedMessage, org.apache.logging.log4j.message.LocalizedMessage.key, org.apache.logging.log4j.message.LocalizedMessage.baseName, org.apache.logging.log4j.message.LocalizedMessage.argArray, org.apache.logging.log4j.message.LocalizedMessage.stringArgs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 33
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readUTF, java.io.ObjectInputStream.readInt, java.io.ObjectInputStream.readObject, org.apache.logging.log4j.status.StatusLogger.getLogger
        // Доступ к полям: org.apache.logging.log4j.message.LocalizedMessage.formattedMessage, org.apache.logging.log4j.message.LocalizedMessage.key, org.apache.logging.log4j.message.LocalizedMessage.baseName, org.apache.logging.log4j.message.LocalizedMessage.stringArgs, org.apache.logging.log4j.message.LocalizedMessage.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
