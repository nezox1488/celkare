package org.apache.http.pool;

// Декомпилировано с демаппингом из: org/apache/http/pool/RouteSpecificPool.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

abstract class RouteSpecificPool {

    // ========== ПОЛЯ ==========
    private final java.lang.Object route;
    private final java.util.Set leased;
    private final java.util.LinkedList available;
    private final java.util.LinkedList pending;

    // ========== МЕТОДЫ ==========

    RouteSpecificPool(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Object.<init>, java.util.HashSet.<init>, java.util.LinkedList.<init>
        // Доступ к полям: org.apache.http.pool.RouteSpecificPool.route, org.apache.http.pool.RouteSpecificPool.leased, org.apache.http.pool.RouteSpecificPool.available, org.apache.http.pool.RouteSpecificPool.pending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract org.apache.http.pool.PoolEntry createEntry(java.lang.Object arg0);

    public final java.lang.Object getRoute() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.pool.RouteSpecificPool.route
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getLeasedCount() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Set.size
        // Доступ к полям: org.apache.http.pool.RouteSpecificPool.leased
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getPendingCount() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.LinkedList.size
        // Доступ к полям: org.apache.http.pool.RouteSpecificPool.pending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getAvailableCount() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.LinkedList.size
        // Доступ к полям: org.apache.http.pool.RouteSpecificPool.available
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getAllocatedCount() {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.LinkedList.size, java.util.Set.size
        // Доступ к полям: org.apache.http.pool.RouteSpecificPool.available, org.apache.http.pool.RouteSpecificPool.leased
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.apache.http.pool.PoolEntry getFree(java.lang.Object arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: java.util.LinkedList.isEmpty, java.util.LinkedList.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.http.pool.PoolEntry.getState и другие...
        // Доступ к полям: org.apache.http.pool.RouteSpecificPool.available, org.apache.http.pool.RouteSpecificPool.leased
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.pool.PoolEntry getLastUsed() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.LinkedList.isEmpty, java.util.LinkedList.getLast
        // Доступ к полям: org.apache.http.pool.RouteSpecificPool.available
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(org.apache.http.pool.PoolEntry arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "Pool entry"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.util.LinkedList.remove, java.util.Set.remove
        // Доступ к полям: org.apache.http.pool.RouteSpecificPool.available, org.apache.http.pool.RouteSpecificPool.leased
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void free(org.apache.http.pool.PoolEntry arg0, boolean arg1) {
        // Байткод инструкций: 26
        // Строковые константы: "Pool entry", "Entry %s has not been leased f..."
        // Вызовы методов: org.apache.http.util.Args.notNull, java.util.Set.remove, org.apache.http.util.Asserts.check, java.util.LinkedList.addFirst
        // Доступ к полям: org.apache.http.pool.RouteSpecificPool.leased, org.apache.http.pool.RouteSpecificPool.available
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.pool.PoolEntry add(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.pool.RouteSpecificPool.createEntry, java.util.Set.add
        // Доступ к полям: org.apache.http.pool.RouteSpecificPool.leased
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void queue(org.apache.http.pool.PoolEntryFuture arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.LinkedList.add
        // Доступ к полям: org.apache.http.pool.RouteSpecificPool.pending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.pool.PoolEntryFuture nextPending() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.LinkedList.poll
        // Доступ к полям: org.apache.http.pool.RouteSpecificPool.pending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void unqueue(org.apache.http.pool.PoolEntryFuture arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.LinkedList.remove
        // Доступ к полям: org.apache.http.pool.RouteSpecificPool.pending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void shutdown() {
        // Байткод инструкций: 60
        // Вызовы методов: java.util.LinkedList.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.http.pool.PoolEntryFuture.cancel, java.util.LinkedList.clear и другие...
        // Доступ к полям: org.apache.http.pool.RouteSpecificPool.pending, org.apache.http.pool.RouteSpecificPool.available, org.apache.http.pool.RouteSpecificPool.leased
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 50
        // Строковые константы: "[route: ", "][leased: ", "][available: " и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.util.Set.size, java.util.LinkedList.size, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.http.pool.RouteSpecificPool.route, org.apache.http.pool.RouteSpecificPool.leased, org.apache.http.pool.RouteSpecificPool.available, org.apache.http.pool.RouteSpecificPool.pending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
