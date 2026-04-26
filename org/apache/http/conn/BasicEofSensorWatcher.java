package org.apache.http.conn;

// Декомпилировано с демаппингом из: org/apache/http/conn/BasicEofSensorWatcher.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BasicEofSensorWatcher implements org.apache.http.conn.EofSensorWatcher {

    // ========== ПОЛЯ ==========
    protected final org.apache.http.conn.ManagedClientConnection managedConn;
    protected final boolean attemptReuse;

    // ========== МЕТОДЫ ==========

    public BasicEofSensorWatcher(org.apache.http.conn.ManagedClientConnection arg0, boolean arg1) {
        // Байткод инструкций: 13
        // Строковые константы: "Connection"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.conn.BasicEofSensorWatcher.managedConn, org.apache.http.conn.BasicEofSensorWatcher.attemptReuse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean eofDetected(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 25
        // Вызовы методов: java.io.InputStream.close, org.apache.http.conn.ManagedClientConnection.markReusable, org.apache.http.conn.ManagedClientConnection.releaseConnection
        // Доступ к полям: org.apache.http.conn.BasicEofSensorWatcher.attemptReuse, org.apache.http.conn.BasicEofSensorWatcher.managedConn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean streamClosed(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 25
        // Вызовы методов: java.io.InputStream.close, org.apache.http.conn.ManagedClientConnection.markReusable, org.apache.http.conn.ManagedClientConnection.releaseConnection
        // Доступ к полям: org.apache.http.conn.BasicEofSensorWatcher.attemptReuse, org.apache.http.conn.BasicEofSensorWatcher.managedConn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean streamAbort(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.conn.ManagedClientConnection.abortConnection
        // Доступ к полям: org.apache.http.conn.BasicEofSensorWatcher.managedConn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
