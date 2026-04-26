package io.netty.channel.kqueue;

// Декомпилировано с демаппингом из: io/netty/channel/kqueue/KQueueEventArray.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class KQueueEventArray {

    // ========== ПОЛЯ ==========
    private static final int KQUEUE_EVENT_SIZE;
    private static final int KQUEUE_IDENT_OFFSET;
    private static final int KQUEUE_FILTER_OFFSET;
    private static final int KQUEUE_FFLAGS_OFFSET;
    private static final int KQUEUE_FLAGS_OFFSET;
    private static final int KQUEUE_DATA_OFFSET;
    private long memoryAddress;
    private int size;
    private int capacity;

    // ========== МЕТОДЫ ==========

    KQueueEventArray(int arg0) {
        // Байткод инструкций: 29
        // Строковые константы: "capacity must be >= 1 but was "
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.channel.kqueue.KQueueEventArray.KQUEUE_EVENT_SIZE, io.netty.channel.kqueue.KQueueEventArray.memoryAddress, io.netty.channel.kqueue.KQueueEventArray.capacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    long memoryAddress() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.kqueue.KQueueEventArray.memoryAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    int capacity() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.kqueue.KQueueEventArray.capacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int size() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.kqueue.KQueueEventArray.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void clear() {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.channel.kqueue.KQueueEventArray.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void evSet(io.netty.channel.kqueue.AbstractKQueueChannel arg0, short arg1, short arg2, int arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.channel.kqueue.KQueueEventArray.checkSize, io.netty.channel.kqueue.KQueueEventArray.getKEventOffset, io.netty.channel.kqueue.BsdSocket.intValue, io.netty.channel.kqueue.KQueueEventArray.evSet
        // Доступ к полям: io.netty.channel.kqueue.KQueueEventArray.size, io.netty.channel.kqueue.AbstractKQueueChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkSize() {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.kqueue.KQueueEventArray.realloc
        // Доступ к полям: io.netty.channel.kqueue.KQueueEventArray.size, io.netty.channel.kqueue.KQueueEventArray.capacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void realloc(boolean arg0) {
        // Байткод инструкций: 60
        // Строковые константы: "unable to allocate ", " new bytes! Existing capacity ..."
        // Числовые константы: 65536
        // Вызовы методов: io.netty.util.internal.PlatformDependent.reallocateMemory, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.OutOfMemoryError.<init> и другие...
        // Доступ к полям: io.netty.channel.kqueue.KQueueEventArray.capacity, io.netty.channel.kqueue.KQueueEventArray.memoryAddress, io.netty.channel.kqueue.KQueueEventArray.KQUEUE_EVENT_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void free() {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.util.internal.PlatformDependent.freeMemory
        // Доступ к полям: io.netty.channel.kqueue.KQueueEventArray.memoryAddress, io.netty.channel.kqueue.KQueueEventArray.capacity, io.netty.channel.kqueue.KQueueEventArray.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    long getKEventOffset(int arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: io.netty.channel.kqueue.KQueueEventArray.memoryAddress, io.netty.channel.kqueue.KQueueEventArray.KQUEUE_EVENT_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    short flags(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.kqueue.KQueueEventArray.getKEventOffset, io.netty.util.internal.PlatformDependent.getShort
        // Доступ к полям: io.netty.channel.kqueue.KQueueEventArray.KQUEUE_FLAGS_OFFSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    short filter(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.kqueue.KQueueEventArray.getKEventOffset, io.netty.util.internal.PlatformDependent.getShort
        // Доступ к полям: io.netty.channel.kqueue.KQueueEventArray.KQUEUE_FILTER_OFFSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    short fflags(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.kqueue.KQueueEventArray.getKEventOffset, io.netty.util.internal.PlatformDependent.getShort
        // Доступ к полям: io.netty.channel.kqueue.KQueueEventArray.KQUEUE_FFLAGS_OFFSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int method25(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.kqueue.KQueueEventArray.getKEventOffset, io.netty.util.internal.PlatformDependent.getInt
        // Доступ к полям: io.netty.channel.kqueue.KQueueEventArray.KQUEUE_IDENT_OFFSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    long data(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.kqueue.KQueueEventArray.getKEventOffset, io.netty.util.internal.PlatformDependent.getLong
        // Доступ к полям: io.netty.channel.kqueue.KQueueEventArray.KQUEUE_DATA_OFFSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    io.netty.channel.kqueue.AbstractKQueueChannel channel(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.kqueue.KQueueEventArray.getKEventOffset, io.netty.channel.kqueue.KQueueEventArray.getChannel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static native void evSet(long arg0, io.netty.channel.kqueue.AbstractKQueueChannel arg1, int arg2, short arg3, short arg4, int arg5);

    private static native io.netty.channel.kqueue.AbstractKQueueChannel getChannel(long arg0);

    static native void deleteGlobalRefs(long arg0, long arg1);

}
