package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/HpackHuffmanEncoder$EncodeProcessor.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class HpackHuffmanEncoder$EncodeProcessor implements io.netty.util.ByteProcessor {

    // ========== ПОЛЯ ==========
    io.netty.buffer.ByteBuf out;
    private long current;
    private int n;
    final io.netty.handler.codec.http2.HpackHuffmanEncoder this$0;

    // ========== МЕТОДЫ ==========

    private HpackHuffmanEncoder$EncodeProcessor(io.netty.handler.codec.http2.HpackHuffmanEncoder arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.http2.HpackHuffmanEncoder$EncodeProcessor.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean process(byte arg0) {
        // Байткод инструкций: 58
        // Вызовы методов: io.netty.handler.codec.http2.HpackHuffmanEncoder.access$200, io.netty.handler.codec.http2.HpackHuffmanEncoder.access$300, io.netty.buffer.ByteBuf.writeByte и другие...
        // Доступ к полям: io.netty.handler.codec.http2.HpackHuffmanEncoder$EncodeProcessor.this$0, io.netty.handler.codec.http2.HpackHuffmanEncoder$EncodeProcessor.current, io.netty.handler.codec.http2.HpackHuffmanEncoder$EncodeProcessor.n, io.netty.handler.codec.http2.HpackHuffmanEncoder$EncodeProcessor.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void end() {
        // Байткод инструкций: 56
        // Вызовы методов: io.netty.buffer.ByteBuf.writeByte и другие...
        // Доступ к полям: io.netty.handler.codec.http2.HpackHuffmanEncoder$EncodeProcessor.n, io.netty.handler.codec.http2.HpackHuffmanEncoder$EncodeProcessor.current, io.netty.handler.codec.http2.HpackHuffmanEncoder$EncodeProcessor.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    HpackHuffmanEncoder$EncodeProcessor(io.netty.handler.codec.http2.HpackHuffmanEncoder arg0, io.netty.handler.codec.http2.HpackHuffmanEncoder$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.HpackHuffmanEncoder$EncodeProcessor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
