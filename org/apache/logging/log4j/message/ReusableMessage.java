package org.apache.logging.log4j.message;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/message/ReusableMessage.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface ReusableMessage implements org.apache.logging.log4j.message.Message, org.apache.logging.log4j.util.StringBuilderFormattable {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.Object[] swapParameters(java.lang.Object[] arg0);

    public abstract short getParameterCount();

    public abstract org.apache.logging.log4j.message.Message memento();

}
