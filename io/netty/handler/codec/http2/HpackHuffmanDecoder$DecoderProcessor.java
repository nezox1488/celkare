package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/HpackHuffmanDecoder$DecoderProcessor.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class HpackHuffmanDecoder$DecoderProcessor implements io.netty.util.ByteProcessor {

    // ========== ПОЛЯ ==========
    private final int initialCapacity;
    private byte[] bytes;
    private int index;
    private io.netty.handler.codec.http2.HpackHuffmanDecoder$Node node;
    private int current;
    private int currentBits;
    private int symbolBits;

    // ========== МЕТОДЫ ==========

    HpackHuffmanDecoder$DecoderProcessor(int arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "initialCapacity"
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkPositive
        // Доступ к полям: io.netty.handler.codec.http2.HpackHuffmanDecoder$DecoderProcessor.initialCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void reset() {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.handler.codec.http2.HpackHuffmanDecoder.access$200
        // Доступ к полям: io.netty.handler.codec.http2.HpackHuffmanDecoder$DecoderProcessor.node, io.netty.handler.codec.http2.HpackHuffmanDecoder$DecoderProcessor.current, io.netty.handler.codec.http2.HpackHuffmanDecoder$DecoderProcessor.currentBits, io.netty.handler.codec.http2.HpackHuffmanDecoder$DecoderProcessor.symbolBits, io.netty.handler.codec.http2.HpackHuffmanDecoder$DecoderProcessor.initialCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean process(byte arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 77
        // Вызовы методов: io.netty.handler.codec.http2.HpackHuffmanDecoder$Node.access$100, io.netty.handler.codec.http2.HpackHuffmanDecoder$Node.access$300, io.netty.handler.codec.http2.HpackHuffmanDecoder$Node.access$000, io.netty.handler.codec.http2.HpackHuffmanDecoder$Node.access$400, io.netty.handler.codec.http2.HpackHuffmanDecoder.access$500 и другие...
        // Доступ к полям: io.netty.handler.codec.http2.HpackHuffmanDecoder$DecoderProcessor.current, io.netty.handler.codec.http2.HpackHuffmanDecoder$DecoderProcessor.currentBits, io.netty.handler.codec.http2.HpackHuffmanDecoder$DecoderProcessor.symbolBits, io.netty.handler.codec.http2.HpackHuffmanDecoder$DecoderProcessor.node
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    io.netty.util.AsciiString end() throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 90
        // Вызовы методов: io.netty.handler.codec.http2.HpackHuffmanDecoder$Node.access$100, io.netty.handler.codec.http2.HpackHuffmanDecoder$Node.access$000, io.netty.handler.codec.http2.HpackHuffmanDecoder$Node.access$300, io.netty.handler.codec.http2.HpackHuffmanDecoder$Node.access$400, io.netty.handler.codec.http2.HpackHuffmanDecoder.access$500 и другие...
        // Доступ к полям: io.netty.handler.codec.http2.HpackHuffmanDecoder$DecoderProcessor.currentBits, io.netty.handler.codec.http2.HpackHuffmanDecoder$DecoderProcessor.node, io.netty.handler.codec.http2.HpackHuffmanDecoder$DecoderProcessor.current, io.netty.handler.codec.http2.HpackHuffmanDecoder$DecoderProcessor.symbolBits, io.netty.handler.codec.http2.HpackHuffmanDecoder$DecoderProcessor.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void append(int arg0) {
        // Байткод инструкций: 55
        // Вызовы методов: java.lang.System.arraycopy и другие...
        // Доступ к полям: io.netty.handler.codec.http2.HpackHuffmanDecoder$DecoderProcessor.bytes, io.netty.handler.codec.http2.HpackHuffmanDecoder$DecoderProcessor.index, io.netty.handler.codec.http2.HpackHuffmanDecoder$DecoderProcessor.initialCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
