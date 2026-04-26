package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/UniformStreamByteDistributor.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class UniformStreamByteDistributor implements io.netty.handler.codec.http2.StreamByteDistributor {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.http2.Http2Connection$PropertyKey stateKey;
    private final java.util.Deque queue;
    private int minAllocationChunk;
    private long totalStreamableBytes;

    // ========== МЕТОДЫ ==========

    public UniformStreamByteDistributor(io.netty.handler.codec.http2.Http2Connection arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayDeque.<init>, io.netty.handler.codec.http2.Http2Connection.newKey, io.netty.handler.codec.http2.Http2Connection.connectionStream, io.netty.handler.codec.http2.UniformStreamByteDistributor$State.<init>
        // Доступ к полям: io.netty.handler.codec.http2.UniformStreamByteDistributor.queue, io.netty.handler.codec.http2.UniformStreamByteDistributor.minAllocationChunk, io.netty.handler.codec.http2.UniformStreamByteDistributor.stateKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void minAllocationChunk(int arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "minAllocationChunk must be > 0"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.codec.http2.UniformStreamByteDistributor.minAllocationChunk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void updateStreamableBytes(io.netty.handler.codec.http2.StreamByteDistributor$StreamState arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.codec.http2.StreamByteDistributor$StreamState.stream, io.netty.handler.codec.http2.UniformStreamByteDistributor.state, io.netty.handler.codec.http2.Http2CodecUtil.streamableBytes, io.netty.handler.codec.http2.StreamByteDistributor$StreamState.hasFrame, io.netty.handler.codec.http2.StreamByteDistributor$StreamState.windowSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void updateDependencyTree(int arg0, int arg1, short arg2, boolean arg3) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean distribute(int arg0, io.netty.handler.codec.http2.StreamByteDistributor$Writer arg1) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 88
        // Вызовы методов: java.util.Deque.size, java.lang.Math.max, java.util.Deque.pollFirst, java.util.Deque.addFirst, java.lang.Math.min и другие...
        // Доступ к полям: io.netty.handler.codec.http2.UniformStreamByteDistributor.queue, io.netty.handler.codec.http2.UniformStreamByteDistributor.totalStreamableBytes, io.netty.handler.codec.http2.UniformStreamByteDistributor.minAllocationChunk, io.netty.handler.codec.http2.UniformStreamByteDistributor$State.enqueued, io.netty.handler.codec.http2.UniformStreamByteDistributor$State.windowNegative
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private io.netty.handler.codec.http2.UniformStreamByteDistributor$State state(io.netty.handler.codec.http2.Http2Stream arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "stream"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.http2.Http2Stream.getProperty
        // Доступ к полям: io.netty.handler.codec.http2.UniformStreamByteDistributor.stateKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.codec.http2.Http2Connection$PropertyKey access$000(io.netty.handler.codec.http2.UniformStreamByteDistributor arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.UniformStreamByteDistributor.stateKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.codec.http2.UniformStreamByteDistributor$State access$100(io.netty.handler.codec.http2.UniformStreamByteDistributor arg0, io.netty.handler.codec.http2.Http2Stream arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.UniformStreamByteDistributor.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static long access$200(io.netty.handler.codec.http2.UniformStreamByteDistributor arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.UniformStreamByteDistributor.totalStreamableBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static long access$202(io.netty.handler.codec.http2.UniformStreamByteDistributor arg0, long arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.http2.UniformStreamByteDistributor.totalStreamableBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static java.util.Deque access$300(io.netty.handler.codec.http2.UniformStreamByteDistributor arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.UniformStreamByteDistributor.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
