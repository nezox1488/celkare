package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/HpackHuffmanEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class HpackHuffmanEncoder {

    // ========== ПОЛЯ ==========
    private final int[] codes;
    private final byte[] lengths;
    private final io.netty.handler.codec.http2.HpackHuffmanEncoder$EncodedLengthProcessor encodedLengthProcessor;
    private final io.netty.handler.codec.http2.HpackHuffmanEncoder$EncodeProcessor encodeProcessor;

    // ========== МЕТОДЫ ==========

    HpackHuffmanEncoder() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.HpackHuffmanEncoder.<init>
        // Доступ к полям: io.netty.handler.codec.http2.HpackUtil.HUFFMAN_CODES, io.netty.handler.codec.http2.HpackUtil.HUFFMAN_CODE_LENGTHS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private HpackHuffmanEncoder(int[] arg0, byte[] arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.Object.<init>, io.netty.handler.codec.http2.HpackHuffmanEncoder$EncodedLengthProcessor.<init>, io.netty.handler.codec.http2.HpackHuffmanEncoder$EncodeProcessor.<init>
        // Доступ к полям: io.netty.handler.codec.http2.HpackHuffmanEncoder.encodedLengthProcessor, io.netty.handler.codec.http2.HpackHuffmanEncoder.encodeProcessor, io.netty.handler.codec.http2.HpackHuffmanEncoder.codes, io.netty.handler.codec.http2.HpackHuffmanEncoder.lengths
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void encode(io.netty.buffer.ByteBuf arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 51
        // Строковые константы: "out"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.util.AsciiString.forEachByte, io.netty.handler.codec.http2.HpackHuffmanEncoder$EncodeProcessor.end, io.netty.util.internal.PlatformDependent.throwException, io.netty.handler.codec.http2.HpackHuffmanEncoder.encodeSlowPath и другие...
        // Доступ к полям: io.netty.handler.codec.http2.HpackHuffmanEncoder.encodeProcessor, io.netty.handler.codec.http2.HpackHuffmanEncoder$EncodeProcessor.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void encodeSlowPath(io.netty.buffer.ByteBuf arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 79
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt, io.netty.buffer.ByteBuf.writeByte и другие...
        // Доступ к полям: io.netty.handler.codec.http2.HpackHuffmanEncoder.codes, io.netty.handler.codec.http2.HpackHuffmanEncoder.lengths
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int getEncodedLength(java.lang.CharSequence arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: io.netty.handler.codec.http2.HpackHuffmanEncoder$EncodedLengthProcessor.reset, io.netty.util.AsciiString.forEachByte, io.netty.handler.codec.http2.HpackHuffmanEncoder$EncodedLengthProcessor.length, io.netty.util.internal.PlatformDependent.throwException, io.netty.handler.codec.http2.HpackHuffmanEncoder.getEncodedLengthSlowPath
        // Доступ к полям: io.netty.handler.codec.http2.HpackHuffmanEncoder.encodedLengthProcessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getEncodedLengthSlowPath(java.lang.CharSequence arg0) {
        // Байткод инструкций: 31
        // Числовые константы: 7
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt
        // Доступ к полям: io.netty.handler.codec.http2.HpackHuffmanEncoder.lengths
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static byte[] access$200(io.netty.handler.codec.http2.HpackHuffmanEncoder arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.HpackHuffmanEncoder.lengths
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int[] access$300(io.netty.handler.codec.http2.HpackHuffmanEncoder arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.HpackHuffmanEncoder.codes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
