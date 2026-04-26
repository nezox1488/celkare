package org.apache.logging.log4j.message;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/message/MessageFactory.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface MessageFactory {

    // ========== МЕТОДЫ ==========

    public abstract org.apache.logging.log4j.message.Message newMessage(java.lang.Object arg0);

    public abstract org.apache.logging.log4j.message.Message newMessage(java.lang.String arg0);

    public abstract org.apache.logging.log4j.message.Message newMessage(java.lang.String arg0, java.lang.Object[] arg1);

}
