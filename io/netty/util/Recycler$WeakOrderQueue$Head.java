package io.netty.util;

// Декомпилировано с демаппингом из: io/netty/util/Recycler$WeakOrderQueue$Head.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class Recycler$WeakOrderQueue$Head implements java.lang.Runnable {

    // ========== ПОЛЯ ==========
    private final java.util.concurrent.atomic.AtomicInteger availableSharedCapacity;
    io.netty.util.Recycler$WeakOrderQueue$Link link;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    Recycler$WeakOrderQueue$Head(java.util.concurrent.atomic.AtomicInteger arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.util.Recycler$WeakOrderQueue$Head.availableSharedCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void run() {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.util.Recycler.access$900, io.netty.util.Recycler$WeakOrderQueue$Head.reclaimSpace
        // Доступ к полям: io.netty.util.Recycler$WeakOrderQueue$Head.link, io.netty.util.Recycler$WeakOrderQueue$Link.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void reclaimSpace(int arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.AssertionError.<init>, java.util.concurrent.atomic.AtomicInteger.addAndGet
        // Доступ к полям: io.netty.util.Recycler$WeakOrderQueue$Head.$assertionsDisabled, io.netty.util.Recycler$WeakOrderQueue$Head.availableSharedCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean reserveSpace(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.Recycler$WeakOrderQueue$Head.reserveSpace
        // Доступ к полям: io.netty.util.Recycler$WeakOrderQueue$Head.availableSharedCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean reserveSpace(java.util.concurrent.atomic.AtomicInteger arg0, int arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.AssertionError.<init>, java.util.concurrent.atomic.AtomicInteger.get, java.util.concurrent.atomic.AtomicInteger.compareAndSet
        // Доступ к полям: io.netty.util.Recycler$WeakOrderQueue$Head.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
