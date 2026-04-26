package org.apache.logging.log4j.message;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/message/ThreadInformation.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

abstract interface ThreadInformation {

    // ========== МЕТОДЫ ==========

    public abstract void printThreadInfo(java.lang.StringBuilder arg0);

    public abstract void printStack(java.lang.StringBuilder arg0, java.lang.StackTraceElement[] arg1);

}
