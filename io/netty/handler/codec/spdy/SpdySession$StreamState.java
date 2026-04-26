package io.netty.handler.codec.spdy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/spdy/SpdySession$StreamState.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class SpdySession$StreamState {

    // ========== ПОЛЯ ==========
    private final byte priority;
    private boolean remoteSideClosed;
    private boolean localSideClosed;
    private boolean receivedReply;
    private final java.util.concurrent.atomic.AtomicInteger sendWindowSize;
    private final java.util.concurrent.atomic.AtomicInteger receiveWindowSize;
    private int receiveWindowSizeLowerBound;
    private final java.util.Queue pendingWriteQueue;

    // ========== МЕТОДЫ ==========

    SpdySession$StreamState(byte arg0, boolean arg1, boolean arg2, int arg3, int arg4) {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.ConcurrentLinkedQueue.<init>, java.util.concurrent.atomic.AtomicInteger.<init>
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySession$StreamState.pendingWriteQueue, io.netty.handler.codec.spdy.SpdySession$StreamState.priority, io.netty.handler.codec.spdy.SpdySession$StreamState.remoteSideClosed, io.netty.handler.codec.spdy.SpdySession$StreamState.localSideClosed, io.netty.handler.codec.spdy.SpdySession$StreamState.sendWindowSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    byte getPriority() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySession$StreamState.priority
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    boolean isRemoteSideClosed() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySession$StreamState.remoteSideClosed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void closeRemoteSide() {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySession$StreamState.remoteSideClosed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isLocalSideClosed() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySession$StreamState.localSideClosed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void closeLocalSide() {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySession$StreamState.localSideClosed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean hasReceivedReply() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySession$StreamState.receivedReply
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void receivedReply() {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySession$StreamState.receivedReply
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int getSendWindowSize() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.atomic.AtomicInteger.get
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySession$StreamState.sendWindowSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int updateSendWindowSize(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.atomic.AtomicInteger.addAndGet
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySession$StreamState.sendWindowSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int updateReceiveWindowSize(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.atomic.AtomicInteger.addAndGet
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySession$StreamState.receiveWindowSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int getReceiveWindowSizeLowerBound() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySession$StreamState.receiveWindowSizeLowerBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void setReceiveWindowSizeLowerBound(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySession$StreamState.receiveWindowSizeLowerBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean putPendingWrite(io.netty.handler.codec.spdy.SpdySession$PendingWrite arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Queue.offer
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySession$StreamState.pendingWriteQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    io.netty.handler.codec.spdy.SpdySession$PendingWrite getPendingWrite() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Queue.peek
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySession$StreamState.pendingWriteQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    io.netty.handler.codec.spdy.SpdySession$PendingWrite removePendingWrite() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Queue.poll
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySession$StreamState.pendingWriteQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void clearPendingWrites(java.lang.Throwable arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Queue.poll, io.netty.handler.codec.spdy.SpdySession$PendingWrite.fail
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySession$StreamState.pendingWriteQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
