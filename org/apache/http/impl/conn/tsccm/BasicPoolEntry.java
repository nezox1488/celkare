package org.apache.http.impl.conn.tsccm;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/tsccm/BasicPoolEntry.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BasicPoolEntry extends org.apache.http.impl.conn.AbstractPoolEntry {

    // ========== ПОЛЯ ==========
    private final long created;
    private long updated;
    private final long validUntil;
    private long expiry;

    // ========== МЕТОДЫ ==========

    public BasicPoolEntry(org.apache.http.conn.ClientConnectionOperator arg0, org.apache.http.conn.routing.HttpRoute arg1, java.lang.ref.ReferenceQueue arg2) {
        // Байткод инструкций: 19
        // Строковые константы: "HTTP route"
        // Числовые константы: 9223372036854775807
        // Вызовы методов: org.apache.http.impl.conn.AbstractPoolEntry.<init>, org.apache.http.util.Args.notNull, java.lang.System.currentTimeMillis
        // Доступ к полям: org.apache.http.impl.conn.tsccm.BasicPoolEntry.created, org.apache.http.impl.conn.tsccm.BasicPoolEntry.validUntil, org.apache.http.impl.conn.tsccm.BasicPoolEntry.expiry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BasicPoolEntry(org.apache.http.conn.ClientConnectionOperator arg0, org.apache.http.conn.routing.HttpRoute arg1) {
        // Байткод инструкций: 7
        // Числовые константы: -1
        // Вызовы методов: org.apache.http.impl.conn.tsccm.BasicPoolEntry.<init>
        // Доступ к полям: java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BasicPoolEntry(org.apache.http.conn.ClientConnectionOperator arg0, org.apache.http.conn.routing.HttpRoute arg1, long arg2, java.util.concurrent.TimeUnit arg3) {
        // Байткод инструкций: 34
        // Строковые константы: "HTTP route"
        // Числовые константы: 9223372036854775807
        // Вызовы методов: org.apache.http.impl.conn.AbstractPoolEntry.<init>, org.apache.http.util.Args.notNull, java.lang.System.currentTimeMillis, java.util.concurrent.TimeUnit.toMillis
        // Доступ к полям: org.apache.http.impl.conn.tsccm.BasicPoolEntry.created, org.apache.http.impl.conn.tsccm.BasicPoolEntry.validUntil, org.apache.http.impl.conn.tsccm.BasicPoolEntry.expiry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final org.apache.http.conn.OperatedClientConnection getConnection() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.conn.AbstractPoolEntry.connection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final org.apache.http.conn.routing.HttpRoute getPlannedRoute() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.conn.AbstractPoolEntry.route
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final org.apache.http.impl.conn.tsccm.BasicPoolEntryRef getWeakRef() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void shutdownEntry() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.http.impl.conn.AbstractPoolEntry.shutdownEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getCreated() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.conn.tsccm.BasicPoolEntry.created
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getUpdated() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.conn.tsccm.BasicPoolEntry.updated
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getExpiry() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.conn.tsccm.BasicPoolEntry.expiry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getValidUntil() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.conn.tsccm.BasicPoolEntry.validUntil
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void updateExpiry(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 26
        // Числовые константы: 9223372036854775807
        // Вызовы методов: java.lang.System.currentTimeMillis, java.util.concurrent.TimeUnit.toMillis, java.lang.Math.min
        // Доступ к полям: org.apache.http.impl.conn.tsccm.BasicPoolEntry.updated, org.apache.http.impl.conn.tsccm.BasicPoolEntry.validUntil, org.apache.http.impl.conn.tsccm.BasicPoolEntry.expiry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isExpired(long arg0) {
        // Байткод инструкций: 11
        // Доступ к полям: org.apache.http.impl.conn.tsccm.BasicPoolEntry.expiry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
