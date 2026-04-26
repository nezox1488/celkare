package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/DelegatingDecompressorFrameListener$Http2Decompressor.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class DelegatingDecompressorFrameListener$Http2Decompressor {

    // ========== ПОЛЯ ==========
    private final io.netty.channel.embedded.EmbeddedChannel decompressor;
    private int compressed;
    private int decompressed;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    DelegatingDecompressorFrameListener$Http2Decompressor(io.netty.channel.embedded.EmbeddedChannel arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.http2.DelegatingDecompressorFrameListener$Http2Decompressor.decompressor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    io.netty.channel.embedded.EmbeddedChannel decompressor() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DelegatingDecompressorFrameListener$Http2Decompressor.decompressor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void incrementCompressedBytes(int arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: io.netty.handler.codec.http2.DelegatingDecompressorFrameListener$Http2Decompressor.$assertionsDisabled, io.netty.handler.codec.http2.DelegatingDecompressorFrameListener$Http2Decompressor.compressed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void incrementDecompressedBytes(int arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: io.netty.handler.codec.http2.DelegatingDecompressorFrameListener$Http2Decompressor.$assertionsDisabled, io.netty.handler.codec.http2.DelegatingDecompressorFrameListener$Http2Decompressor.decompressed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int consumeBytes(int arg0, int arg1) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 116
        // Строковые константы: "decompressedBytes must not be ...", "Attempting to return too many ...", "overflow when converting decom..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, java.lang.Integer.valueOf и другие...
        // Доступ к полям: io.netty.handler.codec.http2.DelegatingDecompressorFrameListener$Http2Decompressor.decompressed, io.netty.handler.codec.http2.Http2Error.INTERNAL_ERROR, io.netty.handler.codec.http2.DelegatingDecompressorFrameListener$Http2Decompressor.compressed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
