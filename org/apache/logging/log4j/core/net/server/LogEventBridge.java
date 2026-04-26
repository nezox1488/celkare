package org.apache.logging.log4j.core.net.server;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/net/server/LogEventBridge.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface LogEventBridge {

    // ========== МЕТОДЫ ==========

    public abstract void logEvents(java.io.InputStream arg0, org.apache.logging.log4j.core.LogEventListener arg1) throws java.io.IOException;

    public abstract java.io.InputStream wrapStream(java.io.InputStream arg0) throws java.io.IOException;

}
