package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/DefaultHttp2Connection$ActiveStreams.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class DefaultHttp2Connection$ActiveStreams {

    // ========== ПОЛЯ ==========
    private final java.util.List listeners;
    private final java.util.Queue pendingEvents;
    private final java.util.Set streams;
    private int pendingIterations;
    final io.netty.handler.codec.http2.DefaultHttp2Connection this$0;

    // ========== МЕТОДЫ ==========

    public DefaultHttp2Connection$ActiveStreams(io.netty.handler.codec.http2.DefaultHttp2Connection arg0, java.util.List arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayDeque.<init>, java.util.LinkedHashSet.<init>
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$ActiveStreams.this$0, io.netty.handler.codec.http2.DefaultHttp2Connection$ActiveStreams.pendingEvents, io.netty.handler.codec.http2.DefaultHttp2Connection$ActiveStreams.streams, io.netty.handler.codec.http2.DefaultHttp2Connection$ActiveStreams.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Set.size
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$ActiveStreams.streams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void activate(io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Connection$ActiveStreams.allowModifications, io.netty.handler.codec.http2.DefaultHttp2Connection$ActiveStreams.addToActiveStreams, io.netty.handler.codec.http2.DefaultHttp2Connection$ActiveStreams$1.<init>, java.util.Queue.add
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$ActiveStreams.pendingEvents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void deactivate(io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream arg0, java.util.Iterator arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Connection$ActiveStreams.allowModifications, io.netty.handler.codec.http2.DefaultHttp2Connection$ActiveStreams.removeFromActiveStreams, io.netty.handler.codec.http2.DefaultHttp2Connection$ActiveStreams$2.<init>, java.util.Queue.add
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$ActiveStreams.pendingEvents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http2.Http2Stream forEachActiveStream(io.netty.handler.codec.http2.Http2StreamVisitor arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 43
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Connection$ActiveStreams.incrementPendingIterations, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, io.netty.handler.codec.http2.Http2StreamVisitor.visit
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$ActiveStreams.streams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void addToActiveStreams(io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream arg0) {
        // Байткод инструкций: 41
        // Строковые константы: "Caught Throwable from listener..."
        // Вызовы методов: java.util.Set.add, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.createdBy, java.util.List.size, java.util.List.get, io.netty.handler.codec.http2.Http2Connection$Listener.onStreamActive
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$ActiveStreams.streams, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.numActiveStreams, io.netty.handler.codec.http2.DefaultHttp2Connection$ActiveStreams.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void removeFromActiveStreams(io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream arg0, java.util.Iterator arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.Set.remove, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.createdBy, io.netty.handler.codec.http2.DefaultHttp2Connection.notifyClosed, io.netty.handler.codec.http2.DefaultHttp2Connection.removeStream
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$ActiveStreams.streams, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.numActiveStreams, io.netty.handler.codec.http2.DefaultHttp2Connection$ActiveStreams.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean allowModifications() {
        // Байткод инструкций: 9
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$ActiveStreams.pendingIterations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void incrementPendingIterations() {
        // Байткод инструкций: 7
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$ActiveStreams.pendingIterations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void decrementPendingIterations() {
        // Байткод инструкций: 33
        // Строковые константы: "Caught Throwable while process..."
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Connection$ActiveStreams.allowModifications, java.util.Queue.poll, io.netty.handler.codec.http2.DefaultHttp2Connection$Event.process, io.netty.handler.codec.http2.DefaultHttp2Connection.access$400, io.netty.util.internal.logging.InternalLogger.error
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$ActiveStreams.pendingIterations, io.netty.handler.codec.http2.DefaultHttp2Connection$ActiveStreams.pendingEvents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
