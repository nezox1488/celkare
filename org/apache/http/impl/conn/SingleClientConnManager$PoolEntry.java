package org.apache.http.impl.conn;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/SingleClientConnManager$PoolEntry.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class SingleClientConnManager$PoolEntry extends org.apache.http.impl.conn.AbstractPoolEntry {

    // ========== ПОЛЯ ==========
    final org.apache.http.impl.conn.SingleClientConnManager this$0;

    // ========== МЕТОДЫ ==========

    protected SingleClientConnManager$PoolEntry(org.apache.http.impl.conn.SingleClientConnManager arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.http.impl.conn.AbstractPoolEntry.<init>
        // Доступ к полям: org.apache.http.impl.conn.SingleClientConnManager$PoolEntry.this$0, org.apache.http.impl.conn.SingleClientConnManager.connOperator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void close() throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.impl.conn.SingleClientConnManager$PoolEntry.shutdownEntry, org.apache.http.conn.OperatedClientConnection.isOpen, org.apache.http.conn.OperatedClientConnection.close
        // Доступ к полям: org.apache.http.impl.conn.SingleClientConnManager$PoolEntry.connection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void shutdown() throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.impl.conn.SingleClientConnManager$PoolEntry.shutdownEntry, org.apache.http.conn.OperatedClientConnection.isOpen, org.apache.http.conn.OperatedClientConnection.shutdown
        // Доступ к полям: org.apache.http.impl.conn.SingleClientConnManager$PoolEntry.connection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
