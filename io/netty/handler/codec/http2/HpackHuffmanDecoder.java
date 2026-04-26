package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/HpackHuffmanDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class HpackHuffmanDecoder {

    // ========== ПОЛЯ ==========
    private static final io.netty.handler.codec.http2.Http2Exception EOS_DECODED;
    private static final io.netty.handler.codec.http2.Http2Exception INVALID_PADDING;
    private static final io.netty.handler.codec.http2.HpackHuffmanDecoder$Node ROOT;
    private final io.netty.handler.codec.http2.HpackHuffmanDecoder$DecoderProcessor processor;

    // ========== МЕТОДЫ ==========

    HpackHuffmanDecoder(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>, io.netty.handler.codec.http2.HpackHuffmanDecoder$DecoderProcessor.<init>
        // Доступ к полям: io.netty.handler.codec.http2.HpackHuffmanDecoder.processor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.util.AsciiString decode(io.netty.buffer.ByteBuf arg0, int arg1) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.codec.http2.HpackHuffmanDecoder$DecoderProcessor.reset, io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.forEachByte, io.netty.buffer.ByteBuf.skipBytes, io.netty.handler.codec.http2.HpackHuffmanDecoder$DecoderProcessor.end
        // Доступ к полям: io.netty.handler.codec.http2.HpackHuffmanDecoder.processor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.handler.codec.http2.HpackHuffmanDecoder$Node buildTree(int[] arg0, byte[] arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.handler.codec.http2.HpackHuffmanDecoder$Node.<init>, io.netty.handler.codec.http2.HpackHuffmanDecoder.insert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void insert(io.netty.handler.codec.http2.HpackHuffmanDecoder$Node arg0, int arg1, int arg2, byte arg3) {
        // Байткод инструкций: 83
        // Строковые константы: "invalid Huffman code: prefix n..."
        // Вызовы методов: io.netty.handler.codec.http2.HpackHuffmanDecoder$Node.access$000, java.lang.IllegalStateException.<init>, io.netty.handler.codec.http2.HpackHuffmanDecoder$Node.access$100, io.netty.handler.codec.http2.HpackHuffmanDecoder$Node.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.handler.codec.http2.HpackHuffmanDecoder$Node access$200() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.codec.http2.HpackHuffmanDecoder.ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.codec.http2.Http2Exception access$500() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.codec.http2.HpackHuffmanDecoder.EOS_DECODED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.codec.http2.Http2Exception access$600() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.codec.http2.HpackHuffmanDecoder.INVALID_PADDING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
