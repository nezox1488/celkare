package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2MultiplexCodec$FlowControlledFrameSizeEstimator$1.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class Http2MultiplexCodec$FlowControlledFrameSizeEstimator$1 implements io.netty.channel.MessageSizeEstimator$Handle {

    // ========== МЕТОДЫ ==========

    Http2MultiplexCodec$FlowControlledFrameSizeEstimator$1() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size(java.lang.Object arg0) {
        // Байткод инструкций: 17
        // Числовые константы: 2147483647, 9
        // Вызовы методов: io.netty.handler.codec.http2.Http2DataFrame.initialFlowControlledBytes, java.lang.Math.min
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
