package io.netty.handler.codec.spdy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/spdy/SpdySession.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class SpdySession {

    // ========== ПОЛЯ ==========
    private final java.util.concurrent.atomic.AtomicInteger activeLocalStreams;
    private final java.util.concurrent.atomic.AtomicInteger activeRemoteStreams;
    private final java.util.Map activeStreams;
    private final io.netty.handler.codec.spdy.SpdySession$StreamComparator streamComparator;
    private final java.util.concurrent.atomic.AtomicInteger sendWindowSize;
    private final java.util.concurrent.atomic.AtomicInteger receiveWindowSize;

    // ========== МЕТОДЫ ==========

    SpdySession(int arg0, int arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.atomic.AtomicInteger.<init>, io.netty.util.internal.PlatformDependent.newConcurrentHashMap, io.netty.handler.codec.spdy.SpdySession$StreamComparator.<init>
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySession.activeLocalStreams, io.netty.handler.codec.spdy.SpdySession.activeRemoteStreams, io.netty.handler.codec.spdy.SpdySession.activeStreams, io.netty.handler.codec.spdy.SpdySession.streamComparator, io.netty.handler.codec.spdy.SpdySession.sendWindowSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int numActiveStreams(boolean arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.concurrent.atomic.AtomicInteger.get
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySession.activeRemoteStreams, io.netty.handler.codec.spdy.SpdySession.activeLocalStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    boolean noActiveStreams() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Map.isEmpty
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySession.activeStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean isActiveStream(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.containsKey
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySession.activeStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    java.util.Map activeStreams() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.TreeMap.<init>, java.util.Map.putAll
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySession.streamComparator, io.netty.handler.codec.spdy.SpdySession.activeStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void acceptStream(int arg0, byte arg1, boolean arg2, boolean arg3, int arg4, int arg5, boolean arg6) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Integer.valueOf, io.netty.handler.codec.spdy.SpdySession$StreamState.<init>, java.util.Map.put, java.util.concurrent.atomic.AtomicInteger.incrementAndGet
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySession.activeStreams, io.netty.handler.codec.spdy.SpdySession.activeRemoteStreams, io.netty.handler.codec.spdy.SpdySession.activeLocalStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private io.netty.handler.codec.spdy.SpdySession$StreamState removeActiveStream(int arg0, boolean arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.remove, java.util.concurrent.atomic.AtomicInteger.decrementAndGet
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySession.activeStreams, io.netty.handler.codec.spdy.SpdySession.activeRemoteStreams, io.netty.handler.codec.spdy.SpdySession.activeLocalStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void removeStream(int arg0, java.lang.Throwable arg1, boolean arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.codec.spdy.SpdySession.removeActiveStream, io.netty.handler.codec.spdy.SpdySession$StreamState.clearPendingWrites
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isRemoteSideClosed(int arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.get, io.netty.handler.codec.spdy.SpdySession$StreamState.isRemoteSideClosed
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySession.activeStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void closeRemoteSide(int arg0, boolean arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.get, io.netty.handler.codec.spdy.SpdySession$StreamState.closeRemoteSide, io.netty.handler.codec.spdy.SpdySession$StreamState.isLocalSideClosed, io.netty.handler.codec.spdy.SpdySession.removeActiveStream
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySession.activeStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isLocalSideClosed(int arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.get, io.netty.handler.codec.spdy.SpdySession$StreamState.isLocalSideClosed
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySession.activeStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void closeLocalSide(int arg0, boolean arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.get, io.netty.handler.codec.spdy.SpdySession$StreamState.closeLocalSide, io.netty.handler.codec.spdy.SpdySession$StreamState.isRemoteSideClosed, io.netty.handler.codec.spdy.SpdySession.removeActiveStream
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySession.activeStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean hasReceivedReply(int arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.get, io.netty.handler.codec.spdy.SpdySession$StreamState.hasReceivedReply
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySession.activeStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void receivedReply(int arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.get, io.netty.handler.codec.spdy.SpdySession$StreamState.receivedReply
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySession.activeStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int getSendWindowSize(int arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.concurrent.atomic.AtomicInteger.get, java.lang.Integer.valueOf, java.util.Map.get, io.netty.handler.codec.spdy.SpdySession$StreamState.getSendWindowSize
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySession.sendWindowSize, io.netty.handler.codec.spdy.SpdySession.activeStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int updateSendWindowSize(int arg0, int arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.concurrent.atomic.AtomicInteger.addAndGet, java.lang.Integer.valueOf, java.util.Map.get, io.netty.handler.codec.spdy.SpdySession$StreamState.updateSendWindowSize
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySession.sendWindowSize, io.netty.handler.codec.spdy.SpdySession.activeStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int updateReceiveWindowSize(int arg0, int arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.concurrent.atomic.AtomicInteger.addAndGet, java.lang.Integer.valueOf, java.util.Map.get, io.netty.handler.codec.spdy.SpdySession$StreamState.setReceiveWindowSizeLowerBound, io.netty.handler.codec.spdy.SpdySession$StreamState.updateReceiveWindowSize
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySession.receiveWindowSize, io.netty.handler.codec.spdy.SpdySession.activeStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int getReceiveWindowSizeLowerBound(int arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.get, io.netty.handler.codec.spdy.SpdySession$StreamState.getReceiveWindowSizeLowerBound
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySession.activeStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void updateAllSendWindowSizes(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.Map.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, io.netty.handler.codec.spdy.SpdySession$StreamState.updateSendWindowSize
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySession.activeStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void updateAllReceiveWindowSizes(int arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.util.Map.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, io.netty.handler.codec.spdy.SpdySession$StreamState.updateReceiveWindowSize
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySession.activeStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean putPendingWrite(int arg0, io.netty.handler.codec.spdy.SpdySession$PendingWrite arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.get, io.netty.handler.codec.spdy.SpdySession$StreamState.putPendingWrite
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySession.activeStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    io.netty.handler.codec.spdy.SpdySession$PendingWrite getPendingWrite(int arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: io.netty.handler.codec.spdy.SpdySession.activeStreams, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySession.activeStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    io.netty.handler.codec.spdy.SpdySession$PendingWrite removePendingWrite(int arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.get, io.netty.handler.codec.spdy.SpdySession$StreamState.removePendingWrite
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySession.activeStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Map access$000(io.netty.handler.codec.spdy.SpdySession arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySession.activeStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
