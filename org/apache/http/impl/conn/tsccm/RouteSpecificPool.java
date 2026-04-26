package org.apache.http.impl.conn.tsccm;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/tsccm/RouteSpecificPool.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class RouteSpecificPool {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.logging.Log log;
    protected final org.apache.http.conn.routing.HttpRoute route;
    protected final int maxEntries;
    protected final org.apache.http.conn.params.ConnPerRoute connPerRoute;
    protected final java.util.LinkedList freeEntries;
    protected final java.util.Queue waitingThreads;
    protected int numEntries;

    // ========== МЕТОДЫ ==========

    public RouteSpecificPool(org.apache.http.conn.routing.HttpRoute arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.Object.<init>, java.lang.Object.getClass, org.apache.commons.logging.LogFactory.getLog, org.apache.http.impl.conn.tsccm.RouteSpecificPool$1.<init>, java.util.LinkedList.<init>
        // Доступ к полям: org.apache.http.impl.conn.tsccm.RouteSpecificPool.log, org.apache.http.impl.conn.tsccm.RouteSpecificPool.route, org.apache.http.impl.conn.tsccm.RouteSpecificPool.maxEntries, org.apache.http.impl.conn.tsccm.RouteSpecificPool.connPerRoute, org.apache.http.impl.conn.tsccm.RouteSpecificPool.freeEntries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RouteSpecificPool(org.apache.http.conn.routing.HttpRoute arg0, org.apache.http.conn.params.ConnPerRoute arg1) {
        // Байткод инструкций: 32
        // Вызовы методов: java.lang.Object.<init>, java.lang.Object.getClass, org.apache.commons.logging.LogFactory.getLog, org.apache.http.conn.params.ConnPerRoute.getMaxForRoute, java.util.LinkedList.<init>
        // Доступ к полям: org.apache.http.impl.conn.tsccm.RouteSpecificPool.log, org.apache.http.impl.conn.tsccm.RouteSpecificPool.route, org.apache.http.impl.conn.tsccm.RouteSpecificPool.connPerRoute, org.apache.http.impl.conn.tsccm.RouteSpecificPool.maxEntries, org.apache.http.impl.conn.tsccm.RouteSpecificPool.freeEntries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final org.apache.http.conn.routing.HttpRoute getRoute() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.conn.tsccm.RouteSpecificPool.route
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int getMaxEntries() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.conn.tsccm.RouteSpecificPool.maxEntries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isUnused() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Queue.isEmpty
        // Доступ к полям: org.apache.http.impl.conn.tsccm.RouteSpecificPool.numEntries, org.apache.http.impl.conn.tsccm.RouteSpecificPool.waitingThreads
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getCapacity() {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.http.conn.params.ConnPerRoute.getMaxForRoute
        // Доступ к полям: org.apache.http.impl.conn.tsccm.RouteSpecificPool.connPerRoute, org.apache.http.impl.conn.tsccm.RouteSpecificPool.route, org.apache.http.impl.conn.tsccm.RouteSpecificPool.numEntries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getEntryCount() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.conn.tsccm.RouteSpecificPool.numEntries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.apache.http.impl.conn.tsccm.BasicPoolEntry allocEntry(java.lang.Object arg0) {
        // Байткод инструкций: 70
        // Строковые константы: "I/O error closing connection"
        // Вызовы методов: java.util.LinkedList.isEmpty, java.util.LinkedList.size, java.util.LinkedList.listIterator, java.util.ListIterator.hasPrevious, java.util.ListIterator.previous и другие...
        // Доступ к полям: org.apache.http.impl.conn.tsccm.RouteSpecificPool.freeEntries, org.apache.http.impl.conn.tsccm.RouteSpecificPool.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void freeEntry(org.apache.http.impl.conn.tsccm.BasicPoolEntry arg0) {
        // Байткод инструкций: 44
        // Строковые константы: "No entry created for this pool...", "No entry allocated from this p..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalStateException.<init>, java.util.LinkedList.size
        // Доступ к полям: org.apache.http.impl.conn.tsccm.RouteSpecificPool.numEntries, org.apache.http.impl.conn.tsccm.RouteSpecificPool.route, org.apache.http.impl.conn.tsccm.RouteSpecificPool.freeEntries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void createdEntry(org.apache.http.impl.conn.tsccm.BasicPoolEntry arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "Entry not planned for this poo..."
        // Вызовы методов: org.apache.http.impl.conn.tsccm.BasicPoolEntry.getPlannedRoute, org.apache.http.conn.routing.HttpRoute.equals, org.apache.http.util.Args.check
        // Доступ к полям: org.apache.http.impl.conn.tsccm.RouteSpecificPool.route, org.apache.http.impl.conn.tsccm.RouteSpecificPool.numEntries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean deleteEntry(org.apache.http.impl.conn.tsccm.BasicPoolEntry arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.LinkedList.remove
        // Доступ к полям: org.apache.http.impl.conn.tsccm.RouteSpecificPool.freeEntries, org.apache.http.impl.conn.tsccm.RouteSpecificPool.numEntries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void dropEntry() {
        // Байткод инструкций: 17
        // Строковые константы: "There is no entry that could b..."
        // Вызовы методов: org.apache.http.util.Asserts.check
        // Доступ к полям: org.apache.http.impl.conn.tsccm.RouteSpecificPool.numEntries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void queueThread(org.apache.http.impl.conn.tsccm.WaitingThread arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "Waiting thread"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.util.Queue.add
        // Доступ к полям: org.apache.http.impl.conn.tsccm.RouteSpecificPool.waitingThreads
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasThread() {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Queue.isEmpty
        // Доступ к полям: org.apache.http.impl.conn.tsccm.RouteSpecificPool.waitingThreads
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.http.impl.conn.tsccm.WaitingThread nextThread() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Queue.peek
        // Доступ к полям: org.apache.http.impl.conn.tsccm.RouteSpecificPool.waitingThreads
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void removeThread(org.apache.http.impl.conn.tsccm.WaitingThread arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Queue.remove
        // Доступ к полям: org.apache.http.impl.conn.tsccm.RouteSpecificPool.waitingThreads
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
