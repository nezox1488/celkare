package org.apache.http.impl.conn.tsccm;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/tsccm/BasicPoolEntryRef.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BasicPoolEntryRef extends java.lang.ref.WeakReference {

    // ========== ПОЛЯ ==========
    private final org.apache.http.conn.routing.HttpRoute route;

    // ========== МЕТОДЫ ==========

    public BasicPoolEntryRef(org.apache.http.impl.conn.tsccm.BasicPoolEntry arg0, java.lang.ref.ReferenceQueue arg1) {
        // Байткод инструкций: 13
        // Строковые константы: "Pool entry"
        // Вызовы методов: java.lang.ref.WeakReference.<init>, org.apache.http.util.Args.notNull, org.apache.http.impl.conn.tsccm.BasicPoolEntry.getPlannedRoute
        // Доступ к полям: org.apache.http.impl.conn.tsccm.BasicPoolEntryRef.route
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final org.apache.http.conn.routing.HttpRoute getRoute() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.conn.tsccm.BasicPoolEntryRef.route
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
