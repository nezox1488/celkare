package io.netty.channel.epoll;

// Декомпилировано с демаппингом из: io/netty/channel/epoll/EpollRecvByteAllocatorHandle.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class EpollRecvByteAllocatorHandle implements io.netty.channel.RecvByteBufAllocator$ExtendedHandle {

    // ========== ПОЛЯ ==========
    private final io.netty.channel.RecvByteBufAllocator$ExtendedHandle delegate;
    private final io.netty.util.UncheckedBooleanSupplier defaultMaybeMoreDataSupplier;
    private boolean isEdgeTriggered;
    private boolean receivedRdHup;

    // ========== МЕТОДЫ ==========

    EpollRecvByteAllocatorHandle(io.netty.channel.RecvByteBufAllocator$ExtendedHandle arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "handle"
        // Вызовы методов: java.lang.Object.<init>, io.netty.channel.epoll.EpollRecvByteAllocatorHandle$1.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.channel.epoll.EpollRecvByteAllocatorHandle.defaultMaybeMoreDataSupplier, io.netty.channel.epoll.EpollRecvByteAllocatorHandle.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void receivedRdHup() {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.channel.epoll.EpollRecvByteAllocatorHandle.receivedRdHup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean isReceivedRdHup() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.epoll.EpollRecvByteAllocatorHandle.receivedRdHup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean maybeMoreDataToRead() {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.channel.epoll.EpollRecvByteAllocatorHandle.lastBytesRead, io.netty.channel.epoll.EpollRecvByteAllocatorHandle.attemptedBytesRead
        // Доступ к полям: io.netty.channel.epoll.EpollRecvByteAllocatorHandle.isEdgeTriggered, io.netty.channel.epoll.EpollRecvByteAllocatorHandle.receivedRdHup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    final void edgeTriggered(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.channel.epoll.EpollRecvByteAllocatorHandle.isEdgeTriggered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean isEdgeTriggered() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.epoll.EpollRecvByteAllocatorHandle.isEdgeTriggered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final io.netty.buffer.ByteBuf allocate(io.netty.buffer.ByteBufAllocator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.RecvByteBufAllocator$ExtendedHandle.allocate
        // Доступ к полям: io.netty.channel.epoll.EpollRecvByteAllocatorHandle.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int guess() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.RecvByteBufAllocator$ExtendedHandle.guess
        // Доступ к полям: io.netty.channel.epoll.EpollRecvByteAllocatorHandle.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final void reset(io.netty.channel.ChannelConfig arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.RecvByteBufAllocator$ExtendedHandle.reset
        // Доступ к полям: io.netty.channel.epoll.EpollRecvByteAllocatorHandle.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void incMessagesRead(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.RecvByteBufAllocator$ExtendedHandle.incMessagesRead
        // Доступ к полям: io.netty.channel.epoll.EpollRecvByteAllocatorHandle.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void lastBytesRead(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.RecvByteBufAllocator$ExtendedHandle.lastBytesRead
        // Доступ к полям: io.netty.channel.epoll.EpollRecvByteAllocatorHandle.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int lastBytesRead() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.RecvByteBufAllocator$ExtendedHandle.lastBytesRead
        // Доступ к полям: io.netty.channel.epoll.EpollRecvByteAllocatorHandle.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int attemptedBytesRead() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.RecvByteBufAllocator$ExtendedHandle.attemptedBytesRead
        // Доступ к полям: io.netty.channel.epoll.EpollRecvByteAllocatorHandle.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final void attemptedBytesRead(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.RecvByteBufAllocator$ExtendedHandle.attemptedBytesRead
        // Доступ к полям: io.netty.channel.epoll.EpollRecvByteAllocatorHandle.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void readComplete() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.RecvByteBufAllocator$ExtendedHandle.readComplete
        // Доступ к полям: io.netty.channel.epoll.EpollRecvByteAllocatorHandle.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean continueReading(io.netty.util.UncheckedBooleanSupplier arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.RecvByteBufAllocator$ExtendedHandle.continueReading
        // Доступ к полям: io.netty.channel.epoll.EpollRecvByteAllocatorHandle.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean continueReading() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.RecvByteBufAllocator$ExtendedHandle.continueReading
        // Доступ к полям: io.netty.channel.epoll.EpollRecvByteAllocatorHandle.delegate, io.netty.channel.epoll.EpollRecvByteAllocatorHandle.defaultMaybeMoreDataSupplier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
