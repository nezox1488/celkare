package io.netty.handler.codec.compression;

// Декомпилировано с демаппингом из: io/netty/handler/codec/compression/JdkZlibDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class JdkZlibDecoder extends io.netty.handler.codec.compression.ZlibDecoder {

    // ========== ПОЛЯ ==========
    private static final int FHCRC = 2;
    private static final int FEXTRA = 4;
    private static final int FNAME = 8;
    private static final int FCOMMENT = 16;
    private static final int FRESERVED = 224;
    private java.util.zip.Inflater inflater;
    private final byte[] dictionary;
    private final io.netty.handler.codec.compression.ByteBufChecksum crc;
    private final boolean decompressConcatenated;
    private io.netty.handler.codec.compression.JdkZlibDecoder$GzipState gzipState;
    private int flags;
    private int xlen;
    private volatile boolean finished;
    private boolean decideZlibOrNone;

    // ========== МЕТОДЫ ==========

    public JdkZlibDecoder() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.compression.JdkZlibDecoder.<init>
        // Доступ к полям: io.netty.handler.codec.compression.ZlibWrapper.ZLIB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JdkZlibDecoder(byte[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.compression.JdkZlibDecoder.<init>
        // Доступ к полям: io.netty.handler.codec.compression.ZlibWrapper.ZLIB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JdkZlibDecoder(io.netty.handler.codec.compression.ZlibWrapper arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.compression.JdkZlibDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JdkZlibDecoder(io.netty.handler.codec.compression.ZlibWrapper arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.compression.JdkZlibDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JdkZlibDecoder(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.compression.JdkZlibDecoder.<init>
        // Доступ к полям: io.netty.handler.codec.compression.ZlibWrapper.GZIP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private JdkZlibDecoder(io.netty.handler.codec.compression.ZlibWrapper arg0, byte[] arg1, boolean arg2) {
        // Байткод инструкций: 88
        // Строковые константы: "wrapper", "Only GZIP or ZLIB is supported..."
        // Вызовы методов: io.netty.handler.codec.compression.ZlibDecoder.<init>, java.lang.NullPointerException.<init>, io.netty.handler.codec.compression.ZlibWrapper.ordinal, java.util.zip.Inflater.<init>, java.util.zip.CRC32.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.compression.JdkZlibDecoder$GzipState.HEADER_START, io.netty.handler.codec.compression.JdkZlibDecoder.gzipState, io.netty.handler.codec.compression.JdkZlibDecoder.flags, io.netty.handler.codec.compression.JdkZlibDecoder.xlen, io.netty.handler.codec.compression.JdkZlibDecoder.decompressConcatenated
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isClosed() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.compression.JdkZlibDecoder.finished
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 292
        // Строковые константы: "decompression failure, unable ...", "decompression failure"
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.skipBytes, io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.getShort, io.netty.handler.codec.compression.JdkZlibDecoder.looksLikeZlib и другие...
        // Доступ к полям: io.netty.handler.codec.compression.JdkZlibDecoder.finished, io.netty.handler.codec.compression.JdkZlibDecoder.decideZlibOrNone, io.netty.handler.codec.compression.JdkZlibDecoder.inflater, io.netty.handler.codec.compression.JdkZlibDecoder.crc, io.netty.handler.codec.compression.JdkZlibDecoder$1.$SwitchMap$io$netty$handler$codec$compression$JdkZlibDecoder$GzipState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void handlerRemoved0(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.codec.compression.ZlibDecoder.handlerRemoved0, java.util.zip.Inflater.end
        // Доступ к полям: io.netty.handler.codec.compression.JdkZlibDecoder.inflater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean readGZIPHeader(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 268
        // Строковые константы: "Input is not in the GZIP forma...", "Unsupported compression method...", " in the GZIP header" и еще 1
        // Вызовы методов: io.netty.handler.codec.compression.JdkZlibDecoder$GzipState.ordinal, io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.readByte, io.netty.handler.codec.compression.DecompressionException.<init>, io.netty.handler.codec.compression.ByteBufChecksum.update и другие...
        // Доступ к полям: io.netty.handler.codec.compression.JdkZlibDecoder$1.$SwitchMap$io$netty$handler$codec$compression$JdkZlibDecoder$GzipState, io.netty.handler.codec.compression.JdkZlibDecoder.gzipState, io.netty.handler.codec.compression.JdkZlibDecoder.crc, io.netty.handler.codec.compression.JdkZlibDecoder.flags, io.netty.handler.codec.compression.JdkZlibDecoder$GzipState.FLG_READ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean readGZIPFooter(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 56
        // Строковые константы: "Number of bytes mismatch. Expe...", ", Got: "
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.handler.codec.compression.JdkZlibDecoder.verifyCrc, io.netty.buffer.ByteBuf.readUnsignedByte, java.util.zip.Inflater.getTotalOut, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.compression.JdkZlibDecoder.inflater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void verifyCrc(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 47
        // Строковые константы: "CRC value mismatch. Expected: ", ", Got: "
        // Вызовы методов: io.netty.buffer.ByteBuf.readUnsignedByte, io.netty.handler.codec.compression.ByteBufChecksum.getValue, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.handler.codec.compression.JdkZlibDecoder.crc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean looksLikeZlib(short arg0) {
        // Байткод инструкций: 15
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
