package io.netty.channel.kqueue;

// Декомпилировано с демаппингом из: io/netty/channel/kqueue/NativeLongArray.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class NativeLongArray {

    // ========== ПОЛЯ ==========
    private long memoryAddress;
    private int capacity;
    private int size;

    // ========== МЕТОДЫ ==========

    NativeLongArray(int arg0) {
        // Байткод инструкций: 29
        // Строковые константы: "capacity must be >= 1 but was "
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.channel.unix.Limits.SIZEOF_JLONG, io.netty.channel.kqueue.NativeLongArray.memoryAddress, io.netty.channel.kqueue.NativeLongArray.capacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void add(long arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.channel.kqueue.NativeLongArray.checkSize, io.netty.channel.kqueue.NativeLongArray.memoryOffset, io.netty.util.internal.PlatformDependent.putLong
        // Доступ к полям: io.netty.channel.kqueue.NativeLongArray.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void clear() {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.channel.kqueue.NativeLongArray.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: io.netty.channel.kqueue.NativeLongArray.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void free() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.internal.PlatformDependent.freeMemory
        // Доступ к полям: io.netty.channel.kqueue.NativeLongArray.memoryAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    long memoryAddress() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.kqueue.NativeLongArray.memoryAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    long memoryAddressEnd() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.kqueue.NativeLongArray.memoryOffset
        // Доступ к полям: io.netty.channel.kqueue.NativeLongArray.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long memoryOffset(int arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: io.netty.channel.kqueue.NativeLongArray.memoryAddress, io.netty.channel.unix.Limits.SIZEOF_JLONG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private void checkSize() {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.channel.kqueue.NativeLongArray.realloc
        // Доступ к полям: io.netty.channel.kqueue.NativeLongArray.size, io.netty.channel.kqueue.NativeLongArray.capacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void realloc() {
        // Байткод инструкций: 56
        // Строковые константы: "unable to allocate ", " new bytes! Existing capacity ..."
        // Числовые константы: 65536
        // Вызовы методов: io.netty.util.internal.PlatformDependent.reallocateMemory, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.OutOfMemoryError.<init> и другие...
        // Доступ к полям: io.netty.channel.kqueue.NativeLongArray.capacity, io.netty.channel.kqueue.NativeLongArray.memoryAddress, io.netty.channel.unix.Limits.SIZEOF_JLONG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 20
        // Строковые константы: "memoryAddress: ", " capacity: ", " size: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.channel.kqueue.NativeLongArray.memoryAddress, io.netty.channel.kqueue.NativeLongArray.capacity, io.netty.channel.kqueue.NativeLongArray.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
