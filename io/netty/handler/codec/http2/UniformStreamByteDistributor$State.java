package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/UniformStreamByteDistributor$State.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class UniformStreamByteDistributor$State {

    // ========== ПОЛЯ ==========
    final io.netty.handler.codec.http2.Http2Stream stream;
    int streamableBytes;
    boolean windowNegative;
    boolean enqueued;
    boolean writing;
    static final boolean $assertionsDisabled;
    final io.netty.handler.codec.http2.UniformStreamByteDistributor this$0;

    // ========== МЕТОДЫ ==========

    UniformStreamByteDistributor$State(io.netty.handler.codec.http2.UniformStreamByteDistributor arg0, io.netty.handler.codec.http2.Http2Stream arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.http2.UniformStreamByteDistributor$State.this$0, io.netty.handler.codec.http2.UniformStreamByteDistributor$State.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void updateStreamableBytes(int arg0, boolean arg1, int arg2) {
        // Байткод инструкций: 67
        // Строковые константы: "hasFrame: ", " newStreamableBytes: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.AssertionError.<init>, io.netty.handler.codec.http2.UniformStreamByteDistributor.access$200 и другие...
        // Доступ к полям: io.netty.handler.codec.http2.UniformStreamByteDistributor$State.$assertionsDisabled, io.netty.handler.codec.http2.UniformStreamByteDistributor$State.streamableBytes, io.netty.handler.codec.http2.UniformStreamByteDistributor$State.this$0, io.netty.handler.codec.http2.UniformStreamByteDistributor$State.windowNegative, io.netty.handler.codec.http2.UniformStreamByteDistributor$State.writing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void write(int arg0, io.netty.handler.codec.http2.StreamByteDistributor$Writer arg1) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 33
        // Строковые константы: "byte distribution write error"
        // Вызовы методов: io.netty.handler.codec.http2.StreamByteDistributor$Writer.write, io.netty.handler.codec.http2.Http2Exception.connectionError
        // Доступ к полям: io.netty.handler.codec.http2.UniformStreamByteDistributor$State.writing, io.netty.handler.codec.http2.UniformStreamByteDistributor$State.stream, io.netty.handler.codec.http2.Http2Error.INTERNAL_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void addToQueue() {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http2.UniformStreamByteDistributor.access$300, java.util.Deque.addLast
        // Доступ к полям: io.netty.handler.codec.http2.UniformStreamByteDistributor$State.enqueued, io.netty.handler.codec.http2.UniformStreamByteDistributor$State.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void removeFromQueue() {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.codec.http2.UniformStreamByteDistributor.access$300, java.util.Deque.remove
        // Доступ к полям: io.netty.handler.codec.http2.UniformStreamByteDistributor$State.enqueued, io.netty.handler.codec.http2.UniformStreamByteDistributor$State.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void close() {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http2.UniformStreamByteDistributor$State.removeFromQueue, io.netty.handler.codec.http2.UniformStreamByteDistributor$State.updateStreamableBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
