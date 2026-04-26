package io.netty.util;

// Декомпилировано с демаппингом из: io/netty/util/Recycler$WeakOrderQueue$Link.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class Recycler$WeakOrderQueue$Link extends java.util.concurrent.atomic.AtomicInteger {

    // ========== ПОЛЯ ==========
    private final io.netty.util.Recycler$DefaultHandle[] elements;
    private int readIndex;
    io.netty.util.Recycler$WeakOrderQueue$Link next;

    // ========== МЕТОДЫ ==========

    Recycler$WeakOrderQueue$Link() {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.concurrent.atomic.AtomicInteger.<init>, io.netty.util.Recycler.access$900
        // Доступ к полям: io.netty.util.Recycler$WeakOrderQueue$Link.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.util.Recycler$DefaultHandle[] access$1200(io.netty.util.Recycler$WeakOrderQueue$Link arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.Recycler$WeakOrderQueue$Link.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$1300(io.netty.util.Recycler$WeakOrderQueue$Link arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.Recycler$WeakOrderQueue$Link.readIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$1302(io.netty.util.Recycler$WeakOrderQueue$Link arg0, int arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.util.Recycler$WeakOrderQueue$Link.readIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
