package org.apache.logging.log4j.message;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/message/FlowMessageFactory.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface FlowMessageFactory {

    // ========== МЕТОДЫ ==========

    public abstract org.apache.logging.log4j.message.EntryMessage newEntryMessage(org.apache.logging.log4j.message.Message arg0);

    public abstract org.apache.logging.log4j.message.ExitMessage newExitMessage(java.lang.Object arg0, org.apache.logging.log4j.message.Message arg1);

    public abstract org.apache.logging.log4j.message.ExitMessage newExitMessage(org.apache.logging.log4j.message.EntryMessage arg0);

    public abstract org.apache.logging.log4j.message.ExitMessage newExitMessage(java.lang.Object arg0, org.apache.logging.log4j.message.EntryMessage arg1);

}
