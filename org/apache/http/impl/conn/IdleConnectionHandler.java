package org.apache.http.impl.conn;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/IdleConnectionHandler.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class IdleConnectionHandler {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.logging.Log log;
    private final java.util.Map connectionToTimes;

    // ========== МЕТОДЫ ==========

    public IdleConnectionHandler() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>, java.lang.Object.getClass, org.apache.commons.logging.LogFactory.getLog, java.util.HashMap.<init>
        // Доступ к полям: org.apache.http.impl.conn.IdleConnectionHandler.log, org.apache.http.impl.conn.IdleConnectionHandler.connectionToTimes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(org.apache.http.HttpConnection arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 30
        // Строковые константы: "Adding connection at: "
        // Вызовы методов: java.lang.System.currentTimeMillis, org.apache.commons.logging.Log.isDebugEnabled, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.http.impl.conn.IdleConnectionHandler.log, org.apache.http.impl.conn.IdleConnectionHandler.connectionToTimes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean remove(org.apache.http.HttpConnection arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "Removing a connection that nev..."
        // Вызовы методов: java.util.Map.remove, org.apache.commons.logging.Log.warn, java.lang.System.currentTimeMillis, org.apache.http.impl.conn.IdleConnectionHandler$TimeValues.access$000
        // Доступ к полям: org.apache.http.impl.conn.IdleConnectionHandler.connectionToTimes, org.apache.http.impl.conn.IdleConnectionHandler.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void removeAll() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Map.clear
        // Доступ к полям: org.apache.http.impl.conn.IdleConnectionHandler.connectionToTimes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void closeIdleConnections(long arg0) {
        // Байткод инструкций: 79
        // Строковые константы: "Checking for connections, idle...", "Closing idle connection, conne...", "I/O error closing connection"
        // Вызовы методов: java.lang.System.currentTimeMillis, org.apache.commons.logging.Log.isDebugEnabled, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.http.impl.conn.IdleConnectionHandler.log, org.apache.http.impl.conn.IdleConnectionHandler.connectionToTimes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void closeExpiredConnections() {
        // Байткод инструкций: 76
        // Строковые константы: "Checking for expired connectio...", "Closing connection, expired @:...", "I/O error closing connection"
        // Вызовы методов: java.lang.System.currentTimeMillis, org.apache.commons.logging.Log.isDebugEnabled, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.http.impl.conn.IdleConnectionHandler.log, org.apache.http.impl.conn.IdleConnectionHandler.connectionToTimes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
