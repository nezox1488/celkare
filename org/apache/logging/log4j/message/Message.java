package org.apache.logging.log4j.message;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/message/Message.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface Message implements java.io.Serializable {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.String getFormattedMessage();

    public abstract java.lang.String getFormat();

    public abstract java.lang.Object[] getParameters();

    public abstract java.lang.Throwable getThrowable();

}
