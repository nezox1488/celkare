package org.apache.logging.log4j.status;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/status/StatusListener.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface StatusListener implements java.io.Closeable, java.util.EventListener {

    // ========== МЕТОДЫ ==========

    public abstract void log(org.apache.logging.log4j.status.StatusData arg0);

    public abstract org.apache.logging.log4j.Level getStatusLevel();

}
