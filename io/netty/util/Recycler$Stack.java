package io.netty.util;

// Декомпилировано с демаппингом из: io/netty/util/Recycler$Stack.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class Recycler$Stack {

    // ========== ПОЛЯ ==========
    final io.netty.util.Recycler parent;
    final java.lang.ref.WeakReference threadRef;
    final java.util.concurrent.atomic.AtomicInteger availableSharedCapacity;
    final int maxDelayedQueues;
    private final int maxCapacity;
    private final int ratioMask;
    private io.netty.util.Recycler$DefaultHandle[] elements;
    private int size;
    private int handleRecycleCount;
    private io.netty.util.Recycler$WeakOrderQueue cursor;
    private io.netty.util.Recycler$WeakOrderQueue prev;
    private volatile io.netty.util.Recycler$WeakOrderQueue head;

    // ========== МЕТОДЫ ==========

    Recycler$Stack(io.netty.util.Recycler arg0, java.lang.Thread arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.Object.<init>, java.lang.ref.WeakReference.<init>, io.netty.util.Recycler.access$900, java.lang.Math.max, java.util.concurrent.atomic.AtomicInteger.<init>
        // Доступ к полям: io.netty.util.Recycler$Stack.handleRecycleCount, io.netty.util.Recycler$Stack.parent, io.netty.util.Recycler$Stack.threadRef, io.netty.util.Recycler$Stack.maxCapacity, io.netty.util.Recycler$Stack.availableSharedCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    synchronized void setHead(io.netty.util.Recycler$WeakOrderQueue arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.util.Recycler$WeakOrderQueue.access$1600
        // Доступ к полям: io.netty.util.Recycler$Stack.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int increaseCapacity(int arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.Math.min, java.util.Arrays.copyOf
        // Доступ к полям: io.netty.util.Recycler$Stack.elements, io.netty.util.Recycler$Stack.maxCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    io.netty.util.Recycler$DefaultHandle pop() {
        // Байткод инструкций: 50
        // Строковые константы: "recycled multiple times"
        // Вызовы методов: io.netty.util.Recycler$Stack.scavenge, io.netty.util.Recycler$DefaultHandle.access$1100, io.netty.util.Recycler$DefaultHandle.access$1400, java.lang.IllegalStateException.<init>, io.netty.util.Recycler$DefaultHandle.access$1402
        // Доступ к полям: io.netty.util.Recycler$Stack.size, io.netty.util.Recycler$Stack.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean scavenge() {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.util.Recycler$Stack.scavengeSome
        // Доступ к полям: io.netty.util.Recycler$Stack.prev, io.netty.util.Recycler$Stack.head, io.netty.util.Recycler$Stack.cursor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean scavengeSome() {
        // Байткод инструкций: 74
        // Вызовы методов: io.netty.util.Recycler$WeakOrderQueue.transfer, io.netty.util.Recycler$WeakOrderQueue.access$1700, io.netty.util.Recycler$WeakOrderQueue.access$1800, java.lang.ref.WeakReference.get, io.netty.util.Recycler$WeakOrderQueue.hasFinalData и другие...
        // Доступ к полям: io.netty.util.Recycler$Stack.cursor, io.netty.util.Recycler$Stack.head, io.netty.util.Recycler$Stack.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void push(io.netty.util.Recycler$DefaultHandle arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Thread.currentThread, java.lang.ref.WeakReference.get, io.netty.util.Recycler$Stack.pushNow, io.netty.util.Recycler$Stack.pushLater
        // Доступ к полям: io.netty.util.Recycler$Stack.threadRef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void pushNow(io.netty.util.Recycler$DefaultHandle arg0) {
        // Байткод инструкций: 61
        // Строковые константы: "recycled already"
        // Вызовы методов: io.netty.util.Recycler$DefaultHandle.access$1400, io.netty.util.Recycler$DefaultHandle.access$1100, java.lang.IllegalStateException.<init>, io.netty.util.Recycler.access$1900, io.netty.util.Recycler$DefaultHandle.access$1102 и другие...
        // Доступ к полям: io.netty.util.Recycler$Stack.size, io.netty.util.Recycler$Stack.maxCapacity, io.netty.util.Recycler$Stack.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void pushLater(io.netty.util.Recycler$DefaultHandle arg0, java.lang.Thread arg1) {
        // Байткод инструкций: 47
        // Вызовы методов: io.netty.util.Recycler.access$400, io.netty.util.concurrent.FastThreadLocal.get, java.util.Map.get, java.util.Map.size, java.util.Map.put
        // Доступ к полям: io.netty.util.Recycler$Stack.maxDelayedQueues, io.netty.util.Recycler$WeakOrderQueue.DUMMY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean dropHandle(io.netty.util.Recycler$DefaultHandle arg0) {
        // Байткод инструкций: 23
        // Доступ к полям: io.netty.util.Recycler$DefaultHandle.hasBeenRecycled, io.netty.util.Recycler$Stack.handleRecycleCount, io.netty.util.Recycler$Stack.ratioMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    io.netty.util.Recycler$DefaultHandle newHandle() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.Recycler$DefaultHandle.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.util.Recycler$DefaultHandle[] access$700(io.netty.util.Recycler$Stack arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.Recycler$Stack.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$800(io.netty.util.Recycler$Stack arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.Recycler$Stack.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$802(io.netty.util.Recycler$Stack arg0, int arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.util.Recycler$Stack.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
