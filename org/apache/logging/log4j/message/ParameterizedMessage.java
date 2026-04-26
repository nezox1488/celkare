package org.apache.logging.log4j.message;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/message/ParameterizedMessage.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ParameterizedMessage implements org.apache.logging.log4j.message.Message, org.apache.logging.log4j.util.StringBuilderFormattable {

    // ========== ПОЛЯ ==========
    private static final int DEFAULT_STRING_BUILDER_SIZE = 255;
    public static final java.lang.String RECURSION_PREFIX = "[...";
    public static final java.lang.String RECURSION_SUFFIX = "...]";
    public static final java.lang.String ERROR_PREFIX = "[!!!";
    public static final java.lang.String ERROR_SEPARATOR = "=>";
    public static final java.lang.String ERROR_MSG_SEPARATOR = ":";
    public static final java.lang.String ERROR_SUFFIX = "!!!]";
    private static final long serialVersionUID = -665975803997290697;
    private static final int HASHVAL = 31;
    private static java.lang.ThreadLocal threadLocalStringBuilder;
    private java.lang.String messagePattern;
    private transient java.lang.Object[] argArray;
    private java.lang.String formattedMessage;
    private transient java.lang.Throwable throwable;
    private int[] indices;
    private int usedCount;

    // ========== МЕТОДЫ ==========

    public ParameterizedMessage(java.lang.String arg0, java.lang.String[] arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>, org.apache.logging.log4j.message.ParameterizedMessage.init
        // Доступ к полям: org.apache.logging.log4j.message.ParameterizedMessage.argArray, org.apache.logging.log4j.message.ParameterizedMessage.throwable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ParameterizedMessage(java.lang.String arg0, java.lang.Object[] arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>, org.apache.logging.log4j.message.ParameterizedMessage.init
        // Доступ к полям: org.apache.logging.log4j.message.ParameterizedMessage.argArray, org.apache.logging.log4j.message.ParameterizedMessage.throwable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ParameterizedMessage(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>, org.apache.logging.log4j.message.ParameterizedMessage.init
        // Доступ к полям: org.apache.logging.log4j.message.ParameterizedMessage.argArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ParameterizedMessage(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.message.ParameterizedMessage.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ParameterizedMessage(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.logging.log4j.message.ParameterizedMessage.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void init(java.lang.String arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.String.length, java.lang.Math.max, org.apache.logging.log4j.message.ParameterFormatter.countArgumentPlaceholders2, org.apache.logging.log4j.message.ParameterizedMessage.initThrowable, java.lang.Math.min
        // Доступ к полям: org.apache.logging.log4j.message.ParameterizedMessage.messagePattern, org.apache.logging.log4j.message.ParameterizedMessage.indices, org.apache.logging.log4j.message.ParameterizedMessage.argArray, org.apache.logging.log4j.message.ParameterizedMessage.usedCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void initThrowable(java.lang.Object[] arg0, int arg1) {
        // Байткод инструкций: 28
        // Доступ к полям: org.apache.logging.log4j.message.ParameterizedMessage.throwable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getFormat() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.message.ParameterizedMessage.messagePattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object[] getParameters() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.message.ParameterizedMessage.argArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Throwable getThrowable() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.message.ParameterizedMessage.throwable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getFormattedMessage() {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.logging.log4j.message.ParameterizedMessage.getThreadLocalStringBuilder, org.apache.logging.log4j.message.ParameterizedMessage.formatTo, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.message.ParameterizedMessage.formattedMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.StringBuilder getThreadLocalStringBuilder() {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.ThreadLocal.get, java.lang.StringBuilder.<init>, java.lang.ThreadLocal.set, java.lang.StringBuilder.setLength
        // Доступ к полям: org.apache.logging.log4j.message.ParameterizedMessage.threadLocalStringBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void formatTo(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.StringBuilder.append, org.apache.logging.log4j.message.ParameterFormatter.formatMessage, org.apache.logging.log4j.message.ParameterFormatter.formatMessage2
        // Доступ к полям: org.apache.logging.log4j.message.ParameterizedMessage.formattedMessage, org.apache.logging.log4j.message.ParameterizedMessage.indices, org.apache.logging.log4j.message.ParameterizedMessage.messagePattern, org.apache.logging.log4j.message.ParameterizedMessage.argArray, org.apache.logging.log4j.message.ParameterizedMessage.usedCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String format(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.message.ParameterFormatter.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 49
        // Вызовы методов: java.lang.Object.getClass, java.lang.String.equals, java.util.Arrays.equals
        // Доступ к полям: org.apache.logging.log4j.message.ParameterizedMessage.messagePattern, org.apache.logging.log4j.message.ParameterizedMessage.argArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.String.hashCode, java.util.Arrays.hashCode
        // Доступ к полям: org.apache.logging.log4j.message.ParameterizedMessage.messagePattern, org.apache.logging.log4j.message.ParameterizedMessage.argArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int countArgumentPlaceholders(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.message.ParameterFormatter.countArgumentPlaceholders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.String deepToString(java.lang.Object arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.message.ParameterFormatter.deepToString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String identityToString(java.lang.Object arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.message.ParameterFormatter.identityToString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 23
        // Строковые константы: "ParameterizedMessage[messagePa...", ", stringArgs=", ", throwable="
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.util.Arrays.toString, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.message.ParameterizedMessage.messagePattern, org.apache.logging.log4j.message.ParameterizedMessage.argArray, org.apache.logging.log4j.message.ParameterizedMessage.throwable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
