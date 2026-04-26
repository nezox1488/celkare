package io.netty.channel.epoll;

// Декомпилировано с демаппингом из: io/netty/channel/epoll/EpollEventArray.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class EpollEventArray {

    // ========== ПОЛЯ ==========
    private static final int EPOLL_EVENT_SIZE;
    private static final int EPOLL_DATA_OFFSET;
    private long memoryAddress;
    private int length;

    // ========== МЕТОДЫ ==========

    EpollEventArray(int arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "length must be >= 1 but was "
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.channel.epoll.EpollEventArray.length, io.netty.channel.epoll.EpollEventArray.memoryAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static long allocate(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.internal.PlatformDependent.allocateMemory
        // Доступ к полям: io.netty.channel.epoll.EpollEventArray.EPOLL_EVENT_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    long memoryAddress() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.epoll.EpollEventArray.memoryAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    int length() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.epoll.EpollEventArray.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void increase() {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.channel.epoll.EpollEventArray.free, io.netty.channel.epoll.EpollEventArray.allocate
        // Доступ к полям: io.netty.channel.epoll.EpollEventArray.length, io.netty.channel.epoll.EpollEventArray.memoryAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void free() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.PlatformDependent.freeMemory
        // Доступ к полям: io.netty.channel.epoll.EpollEventArray.memoryAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int events(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.util.internal.PlatformDependent.getInt
        // Доступ к полям: io.netty.channel.epoll.EpollEventArray.memoryAddress, io.netty.channel.epoll.EpollEventArray.EPOLL_EVENT_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int method25(int arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.util.internal.PlatformDependent.getInt
        // Доступ к полям: io.netty.channel.epoll.EpollEventArray.memoryAddress, io.netty.channel.epoll.EpollEventArray.EPOLL_EVENT_SIZE, io.netty.channel.epoll.EpollEventArray.EPOLL_DATA_OFFSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
