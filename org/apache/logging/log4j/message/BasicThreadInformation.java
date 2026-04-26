package org.apache.logging.log4j.message;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/message/BasicThreadInformation.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class BasicThreadInformation implements org.apache.logging.log4j.message.ThreadInformation {

    // ========== ПОЛЯ ==========
    private static final int HASH_SHIFT = 32;
    private static final int HASH_MULTIPLIER = 31;
    private final long field4;
    private final java.lang.String name;
    private final java.lang.String longName;
    private final java.lang.Thread$State state;
    private final int priority;
    private final boolean isAlive;
    private final boolean isDaemon;
    private final java.lang.String threadGroupName;

    // ========== МЕТОДЫ ==========

    BasicThreadInformation(java.lang.Thread arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.Object.<init>, java.lang.Thread.getId, java.lang.Thread.getName, java.lang.Thread.toString, java.lang.Thread.getState
        // Доступ к полям: org.apache.logging.log4j.message.BasicThreadInformation.id, org.apache.logging.log4j.message.BasicThreadInformation.name, org.apache.logging.log4j.message.BasicThreadInformation.longName, org.apache.logging.log4j.message.BasicThreadInformation.state, org.apache.logging.log4j.message.BasicThreadInformation.priority
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 49
        // Вызовы методов: java.lang.Object.getClass, java.lang.String.equals
        // Доступ к полям: org.apache.logging.log4j.message.BasicThreadInformation.id, org.apache.logging.log4j.message.BasicThreadInformation.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.String.hashCode
        // Доступ к полям: org.apache.logging.log4j.message.BasicThreadInformation.id, org.apache.logging.log4j.message.BasicThreadInformation.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void printThreadInfo(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 54
        // Строковые константы: "daemon ", "prio=", " tid=" и еще 2
        // Вызовы методов: org.apache.logging.log4j.util.StringBuilders.appendDqValue, java.lang.StringBuilder.append, org.apache.logging.log4j.util.StringBuilders.appendKeyDqValue, java.lang.Thread$State.name и другие...
        // Доступ к полям: org.apache.logging.log4j.message.BasicThreadInformation.name, org.apache.logging.log4j.message.BasicThreadInformation.isDaemon, org.apache.logging.log4j.message.BasicThreadInformation.priority, org.apache.logging.log4j.message.BasicThreadInformation.id, org.apache.logging.log4j.message.BasicThreadInformation.threadGroupName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void printStack(java.lang.StringBuilder arg0, java.lang.StackTraceElement[] arg1) {
        // Байткод инструкций: 27
        // Строковые константы: "	at "
        // Вызовы методов: java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
