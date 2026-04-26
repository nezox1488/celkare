package io.netty.handler.codec.compression;

// Декомпилировано с демаппингом из: io/netty/handler/codec/compression/LzfEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class LzfEncoder extends io.netty.handler.codec.MessageToByteEncoder {

    // ========== ПОЛЯ ==========
    private static final int MIN_BLOCK_TO_COMPRESS = 16;
    private final com.ning.compress.lzf.ChunkEncoder encoder;
    private final com.ning.compress.BufferRecycler recycler;

    // ========== МЕТОДЫ ==========

    public LzfEncoder() {
        // Байткод инструкций: 5
        // Числовые константы: 65535
        // Вызовы методов: io.netty.handler.codec.compression.LzfEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LzfEncoder(boolean arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 65535
        // Вызовы методов: io.netty.handler.codec.compression.LzfEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LzfEncoder(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.compression.LzfEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LzfEncoder(boolean arg0, int arg1) {
        // Байткод инструкций: 48
        // Строковые константы: "totalLength: ", " (expected: "
        // Числовые константы: 65535, 65535
        // Вызовы методов: io.netty.handler.codec.MessageToByteEncoder.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.codec.compression.LzfEncoder.encoder, io.netty.handler.codec.compression.LzfEncoder.recycler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, io.netty.buffer.ByteBuf arg2) throws java.lang.Exception {
        // Байткод инструкций: 81
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.hasArray, io.netty.buffer.ByteBuf.array, io.netty.buffer.ByteBuf.arrayOffset и другие...
        // Доступ к полям: io.netty.handler.codec.compression.LzfEncoder.recycler, io.netty.handler.codec.compression.LzfEncoder.encoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.buffer.ByteBuf arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.compression.LzfEncoder.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
