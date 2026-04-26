package org.apache.logging.log4j.message;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/message/ThreadDumpMessage.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ThreadDumpMessage implements org.apache.logging.log4j.message.Message, org.apache.logging.log4j.util.StringBuilderFormattable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -1103400781608841088;
    private static final org.apache.logging.log4j.message.ThreadDumpMessage$ThreadInfoFactory FACTORY;
    private volatile java.util.Map threads;
    private final java.lang.String title;
    private java.lang.String formattedMessage;

    // ========== МЕТОДЫ ==========

    public ThreadDumpMessage(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Строковые константы: ""
        // Вызовы методов: java.lang.Object.<init>, org.apache.logging.log4j.message.ThreadDumpMessage$ThreadInfoFactory.createThreadInfo
        // Доступ к полям: org.apache.logging.log4j.message.ThreadDumpMessage.title, org.apache.logging.log4j.message.ThreadDumpMessage.FACTORY, org.apache.logging.log4j.message.ThreadDumpMessage.threads
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private ThreadDumpMessage(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 15
        // Строковые константы: ""
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.logging.log4j.message.ThreadDumpMessage.formattedMessage, org.apache.logging.log4j.message.ThreadDumpMessage.title
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.message.ThreadDumpMessage.getFormattedMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getFormattedMessage() {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.StringBuilder.<init>, org.apache.logging.log4j.message.ThreadDumpMessage.formatTo, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.message.ThreadDumpMessage.formattedMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void formatTo(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.StringBuilder.append, java.lang.String.length, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext
        // Доступ к полям: org.apache.logging.log4j.message.ThreadDumpMessage.title, org.apache.logging.log4j.message.ThreadDumpMessage.threads
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getFormat() {
        // Байткод инструкций: 10
        // Строковые константы: ""
        // Доступ к полям: org.apache.logging.log4j.message.ThreadDumpMessage.title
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

    protected java.lang.Object writeReplace() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.message.ThreadDumpMessage$ThreadDumpMessageProxy.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.InvalidObjectException {
        // Байткод инструкций: 5
        // Строковые константы: "Proxy required"
        // Вызовы методов: java.io.InvalidObjectException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Throwable getThrowable() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String access$200(org.apache.logging.log4j.message.ThreadDumpMessage arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.message.ThreadDumpMessage.title
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    ThreadDumpMessage(java.lang.String arg0, java.lang.String arg1, org.apache.logging.log4j.message.ThreadDumpMessage$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.message.ThreadDumpMessage.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
