package org.apache.http.conn;

// Декомпилировано с демаппингом из: org/apache/http/conn/BasicManagedEntity.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BasicManagedEntity extends org.apache.http.entity.HttpEntityWrapper implements org.apache.http.conn.ConnectionReleaseTrigger, org.apache.http.conn.EofSensorWatcher {

    // ========== ПОЛЯ ==========
    protected org.apache.http.conn.ManagedClientConnection managedConn;
    protected final boolean attemptReuse;

    // ========== МЕТОДЫ ==========

    public BasicManagedEntity(org.apache.http.HttpEntity arg0, org.apache.http.conn.ManagedClientConnection arg1, boolean arg2) {
        // Байткод инструкций: 14
        // Строковые константы: "Connection"
        // Вызовы методов: org.apache.http.entity.HttpEntityWrapper.<init>, org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.conn.BasicManagedEntity.managedConn, org.apache.http.conn.BasicManagedEntity.attemptReuse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isRepeatable() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.io.InputStream getContent() throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.HttpEntity.getContent, org.apache.http.conn.EofSensorInputStream.<init>
        // Доступ к полям: org.apache.http.conn.BasicManagedEntity.wrappedEntity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void ensureConsumed() throws java.io.IOException {
        // Байткод инструкций: 32
        // Вызовы методов: org.apache.http.util.EntityUtils.consume, org.apache.http.conn.ManagedClientConnection.markReusable, org.apache.http.conn.ManagedClientConnection.unmarkReusable, org.apache.http.conn.BasicManagedEntity.releaseManagedConnection
        // Доступ к полям: org.apache.http.conn.BasicManagedEntity.managedConn, org.apache.http.conn.BasicManagedEntity.attemptReuse, org.apache.http.conn.BasicManagedEntity.wrappedEntity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void consumeContent() throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.http.conn.BasicManagedEntity.ensureConsumed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeTo(java.io.OutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.entity.HttpEntityWrapper.writeTo, org.apache.http.conn.BasicManagedEntity.ensureConsumed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void releaseConnection() throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.http.conn.BasicManagedEntity.ensureConsumed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void abortConnection() throws java.io.IOException {
        // Байткод инструкций: 22
        // Вызовы методов: org.apache.http.conn.ManagedClientConnection.abortConnection
        // Доступ к полям: org.apache.http.conn.BasicManagedEntity.managedConn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean eofDetected(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 31
        // Вызовы методов: java.io.InputStream.close, org.apache.http.conn.ManagedClientConnection.markReusable, org.apache.http.conn.ManagedClientConnection.unmarkReusable, org.apache.http.conn.BasicManagedEntity.releaseManagedConnection
        // Доступ к полям: org.apache.http.conn.BasicManagedEntity.managedConn, org.apache.http.conn.BasicManagedEntity.attemptReuse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean streamClosed(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 45
        // Вызовы методов: org.apache.http.conn.ManagedClientConnection.isOpen, java.io.InputStream.close, org.apache.http.conn.ManagedClientConnection.markReusable, org.apache.http.conn.ManagedClientConnection.unmarkReusable, org.apache.http.conn.BasicManagedEntity.releaseManagedConnection
        // Доступ к полям: org.apache.http.conn.BasicManagedEntity.managedConn, org.apache.http.conn.BasicManagedEntity.attemptReuse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean streamAbort(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.http.conn.ManagedClientConnection.abortConnection
        // Доступ к полям: org.apache.http.conn.BasicManagedEntity.managedConn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void releaseManagedConnection() throws java.io.IOException {
        // Байткод инструкций: 22
        // Вызовы методов: org.apache.http.conn.ManagedClientConnection.releaseConnection
        // Доступ к полям: org.apache.http.conn.BasicManagedEntity.managedConn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
