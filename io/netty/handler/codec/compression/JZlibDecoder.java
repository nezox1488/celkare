package io.netty.handler.codec.compression;

// Декомпилировано с демаппингом из: io/netty/handler/codec/compression/JZlibDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class JZlibDecoder extends io.netty.handler.codec.compression.ZlibDecoder {

    // ========== ПОЛЯ ==========
    private final com.jcraft.jzlib.Inflater z;
    private byte[] dictionary;
    private volatile boolean finished;

    // ========== МЕТОДЫ ==========

    public JZlibDecoder() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.compression.JZlibDecoder.<init>
        // Доступ к полям: io.netty.handler.codec.compression.ZlibWrapper.ZLIB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JZlibDecoder(io.netty.handler.codec.compression.ZlibWrapper arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "wrapper", "initialization failure"
        // Вызовы методов: io.netty.handler.codec.compression.ZlibDecoder.<init>, com.jcraft.jzlib.Inflater.<init>, java.lang.NullPointerException.<init>, io.netty.handler.codec.compression.ZlibUtil.convertWrapperType, com.jcraft.jzlib.Inflater.init
        // Доступ к полям: io.netty.handler.codec.compression.JZlibDecoder.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JZlibDecoder(byte[] arg0) {
        // Байткод инструкций: 32
        // Строковые константы: "dictionary", "initialization failure"
        // Вызовы методов: io.netty.handler.codec.compression.ZlibDecoder.<init>, com.jcraft.jzlib.Inflater.<init>, java.lang.NullPointerException.<init>, com.jcraft.jzlib.Inflater.inflateInit, io.netty.handler.codec.compression.ZlibUtil.fail
        // Доступ к полям: io.netty.handler.codec.compression.JZlibDecoder.z, io.netty.handler.codec.compression.JZlibDecoder.dictionary, com.jcraft.jzlib.JZlib.W_ZLIB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isClosed() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.compression.JZlibDecoder.finished
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 248
        // Строковые константы: "decompression failure", "failed to set the dictionary", "decompression failure"
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.skipBytes, io.netty.buffer.ByteBuf.hasArray, io.netty.buffer.ByteBuf.array, io.netty.buffer.ByteBuf.arrayOffset и другие...
        // Доступ к полям: io.netty.handler.codec.compression.JZlibDecoder.finished, io.netty.handler.codec.compression.JZlibDecoder.z, com.jcraft.jzlib.Inflater.avail_in, com.jcraft.jzlib.Inflater.next_in, com.jcraft.jzlib.Inflater.next_in_index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
