package io.netty.util;

// Декомпилировано с демаппингом из: io/netty/util/Recycler$WeakOrderQueue.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class Recycler$WeakOrderQueue {

    // ========== ПОЛЯ ==========
    static final io.netty.util.Recycler$WeakOrderQueue DUMMY;
    private final io.netty.util.Recycler$WeakOrderQueue$Head head;
    private io.netty.util.Recycler$WeakOrderQueue$Link tail;
    private io.netty.util.Recycler$WeakOrderQueue next;
    private final java.lang.ref.WeakReference owner;
    private final int field4;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    private Recycler$WeakOrderQueue() {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.Recycler.access$1000, java.util.concurrent.atomic.AtomicInteger.getAndIncrement, io.netty.util.Recycler$WeakOrderQueue$Head.<init>
        // Доступ к полям: io.netty.util.Recycler$WeakOrderQueue.id, io.netty.util.Recycler$WeakOrderQueue.owner, io.netty.util.Recycler$WeakOrderQueue.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private Recycler$WeakOrderQueue(io.netty.util.Recycler$Stack arg0, java.lang.Thread arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.Recycler.access$1000, java.util.concurrent.atomic.AtomicInteger.getAndIncrement, io.netty.util.Recycler$WeakOrderQueue$Link.<init>, io.netty.util.Recycler$WeakOrderQueue$Head.<init>
        // Доступ к полям: io.netty.util.Recycler$WeakOrderQueue.id, io.netty.util.Recycler$WeakOrderQueue.tail, io.netty.util.Recycler$Stack.availableSharedCapacity, io.netty.util.Recycler$WeakOrderQueue.head, io.netty.util.Recycler$WeakOrderQueue$Head.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.util.Recycler$WeakOrderQueue newQueue(io.netty.util.Recycler$Stack arg0, java.lang.Thread arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.util.Recycler$WeakOrderQueue.<init>, io.netty.util.Recycler$Stack.setHead, io.netty.util.internal.ObjectCleaner.register
        // Доступ к полям: io.netty.util.Recycler$WeakOrderQueue.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void setNext(io.netty.util.Recycler$WeakOrderQueue arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: io.netty.util.Recycler$WeakOrderQueue.$assertionsDisabled, io.netty.util.Recycler$WeakOrderQueue.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.util.Recycler$WeakOrderQueue allocate(io.netty.util.Recycler$Stack arg0, java.lang.Thread arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.util.Recycler.access$900, io.netty.util.Recycler$WeakOrderQueue$Head.reserveSpace, io.netty.util.Recycler$WeakOrderQueue.newQueue
        // Доступ к полям: io.netty.util.Recycler$Stack.availableSharedCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void add(io.netty.util.Recycler$DefaultHandle arg0) {
        // Байткод инструкций: 50
        // Вызовы методов: io.netty.util.Recycler$DefaultHandle.access$1102, io.netty.util.Recycler$WeakOrderQueue$Link.get, io.netty.util.Recycler.access$900, io.netty.util.Recycler$WeakOrderQueue$Head.reserveSpace, io.netty.util.Recycler$WeakOrderQueue$Link.<init>
        // Доступ к полям: io.netty.util.Recycler$WeakOrderQueue.id, io.netty.util.Recycler$WeakOrderQueue.tail, io.netty.util.Recycler$WeakOrderQueue.head, io.netty.util.Recycler$WeakOrderQueue$Link.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean hasFinalData() {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.util.Recycler$WeakOrderQueue$Link.access$1300, io.netty.util.Recycler$WeakOrderQueue$Link.get
        // Доступ к полям: io.netty.util.Recycler$WeakOrderQueue.tail
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean transfer(io.netty.util.Recycler$Stack arg0) {
        // Байткод инструкций: 168
        // Строковые константы: "recycled already"
        // Вызовы методов: io.netty.util.Recycler$WeakOrderQueue$Link.access$1300, io.netty.util.Recycler.access$900, io.netty.util.Recycler$WeakOrderQueue$Link.get, io.netty.util.Recycler$Stack.access$800, io.netty.util.Recycler$Stack.access$700 и другие...
        // Доступ к полям: io.netty.util.Recycler$WeakOrderQueue.head, io.netty.util.Recycler$WeakOrderQueue$Head.link, io.netty.util.Recycler$WeakOrderQueue$Link.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static void access$1600(io.netty.util.Recycler$WeakOrderQueue arg0, io.netty.util.Recycler$WeakOrderQueue arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.Recycler$WeakOrderQueue.setNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.util.Recycler$WeakOrderQueue access$1700(io.netty.util.Recycler$WeakOrderQueue arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.Recycler$WeakOrderQueue.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.ref.WeakReference access$1800(io.netty.util.Recycler$WeakOrderQueue arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.Recycler$WeakOrderQueue.owner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
