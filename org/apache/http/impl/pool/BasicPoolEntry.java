package org.apache.http.impl.pool;

// Декомпилировано с демаппингом из: org/apache/http/impl/pool/BasicPoolEntry.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BasicPoolEntry extends org.apache.http.pool.PoolEntry {

    // ========== МЕТОДЫ ==========

    public BasicPoolEntry(java.lang.String arg0, org.apache.http.HttpHost arg1, org.apache.http.HttpClientConnection arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.pool.PoolEntry.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.impl.pool.BasicPoolEntry.getConnection, org.apache.http.HttpClientConnection.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isClosed() {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.impl.pool.BasicPoolEntry.getConnection, org.apache.http.HttpClientConnection.isOpen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
