package io.netty.handler.codec.compression;

// Декомпилировано с демаппингом из: io/netty/handler/codec/compression/JdkZlibEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class JdkZlibEncoder extends io.netty.handler.codec.compression.ZlibEncoder {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.compression.ZlibWrapper wrapper;
    private final java.util.zip.Deflater deflater;
    private volatile boolean finished;
    private volatile io.netty.channel.ChannelHandlerContext ctx;
    private final java.util.zip.CRC32 crc;
    private static final byte[] gzipHeader;
    private boolean writeHeader;

    // ========== МЕТОДЫ ==========

    public JdkZlibEncoder() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.compression.JdkZlibEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JdkZlibEncoder(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.compression.JdkZlibEncoder.<init>
        // Доступ к полям: io.netty.handler.codec.compression.ZlibWrapper.ZLIB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JdkZlibEncoder(io.netty.handler.codec.compression.ZlibWrapper arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.compression.JdkZlibEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JdkZlibEncoder(io.netty.handler.codec.compression.ZlibWrapper arg0, int arg1) {
        // Байткод инструкций: 75
        // Строковые константы: "compressionLevel: ", " (expected: 0-9)", "wrapper" и еще 2
        // Вызовы методов: io.netty.handler.codec.compression.ZlibEncoder.<init>, java.util.zip.CRC32.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.handler.codec.compression.JdkZlibEncoder.crc, io.netty.handler.codec.compression.JdkZlibEncoder.writeHeader, io.netty.handler.codec.compression.ZlibWrapper.ZLIB_OR_NONE, io.netty.handler.codec.compression.JdkZlibEncoder.wrapper, io.netty.handler.codec.compression.ZlibWrapper.ZLIB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JdkZlibEncoder(byte[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.compression.JdkZlibEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JdkZlibEncoder(int arg0, byte[] arg1) {
        // Байткод инструкций: 53
        // Строковые константы: "compressionLevel: ", " (expected: 0-9)", "dictionary"
        // Вызовы методов: io.netty.handler.codec.compression.ZlibEncoder.<init>, java.util.zip.CRC32.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.handler.codec.compression.JdkZlibEncoder.crc, io.netty.handler.codec.compression.JdkZlibEncoder.writeHeader, io.netty.handler.codec.compression.ZlibWrapper.ZLIB, io.netty.handler.codec.compression.JdkZlibEncoder.wrapper, io.netty.handler.codec.compression.JdkZlibEncoder.deflater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.ChannelFuture close() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.compression.JdkZlibEncoder.ctx, io.netty.channel.ChannelHandlerContext.newPromise, io.netty.handler.codec.compression.JdkZlibEncoder.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture close(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: io.netty.handler.codec.compression.JdkZlibEncoder.ctx, io.netty.channel.ChannelHandlerContext.executor, io.netty.util.concurrent.EventExecutor.inEventLoop, io.netty.handler.codec.compression.JdkZlibEncoder.finishEncode, io.netty.channel.ChannelHandlerContext.newPromise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.channel.ChannelHandlerContext ctx() {
        // Байткод инструкций: 13
        // Строковые константы: "not added to a pipeline"
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: io.netty.handler.codec.compression.JdkZlibEncoder.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isClosed() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.compression.JdkZlibEncoder.finished
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, io.netty.buffer.ByteBuf arg2) throws java.lang.Exception {
        // Байткод инструкций: 87
        // Вызовы методов: io.netty.buffer.ByteBuf.writeBytes, io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.hasArray, io.netty.buffer.ByteBuf.array, io.netty.buffer.ByteBuf.arrayOffset и другие...
        // Доступ к полям: io.netty.handler.codec.compression.JdkZlibEncoder.finished, io.netty.handler.codec.compression.JdkZlibEncoder.writeHeader, io.netty.handler.codec.compression.JdkZlibEncoder.wrapper, io.netty.handler.codec.compression.ZlibWrapper.GZIP, io.netty.handler.codec.compression.JdkZlibEncoder.gzipHeader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final io.netty.buffer.ByteBuf allocateBuffer(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, boolean arg2) throws java.lang.Exception {
        // Байткод инструкций: 35
        // Числовые константы: 1.001
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, java.lang.Math.ceil, io.netty.handler.codec.compression.ZlibWrapper.ordinal, io.netty.channel.ChannelHandlerContext.alloc, io.netty.buffer.ByteBufAllocator.heapBuffer
        // Доступ к полям: io.netty.handler.codec.compression.JdkZlibEncoder.writeHeader, io.netty.handler.codec.compression.JdkZlibEncoder$4.$SwitchMap$io$netty$handler$codec$compression$ZlibWrapper, io.netty.handler.codec.compression.JdkZlibEncoder.wrapper, io.netty.handler.codec.compression.JdkZlibEncoder.gzipHeader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void close(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.ChannelPromise arg1) throws java.lang.Exception {
        // Байткод инструкций: 32
        // Числовые константы: 10
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.newPromise, io.netty.handler.codec.compression.JdkZlibEncoder.finishEncode, io.netty.handler.codec.compression.JdkZlibEncoder$2.<init>, io.netty.channel.ChannelFuture.addListener, io.netty.channel.ChannelFuture.isDone
        // Доступ к полям: java.util.concurrent.TimeUnit.SECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private io.netty.channel.ChannelFuture finishEncode(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 121
        // Вызовы методов: io.netty.channel.ChannelPromise.setSuccess, io.netty.channel.ChannelHandlerContext.alloc, io.netty.buffer.ByteBufAllocator.heapBuffer, io.netty.buffer.ByteBuf.writeBytes, java.util.zip.Deflater.finish и другие...
        // Доступ к полям: io.netty.handler.codec.compression.JdkZlibEncoder.finished, io.netty.handler.codec.compression.JdkZlibEncoder.writeHeader, io.netty.handler.codec.compression.JdkZlibEncoder.wrapper, io.netty.handler.codec.compression.ZlibWrapper.GZIP, io.netty.handler.codec.compression.JdkZlibEncoder.gzipHeader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void deflate(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.buffer.ByteBuf.writerIndex, io.netty.buffer.ByteBuf.array, io.netty.buffer.ByteBuf.arrayOffset, io.netty.buffer.ByteBuf.writableBytes, java.util.zip.Deflater.deflate
        // Доступ к полям: io.netty.handler.codec.compression.JdkZlibEncoder.deflater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handlerAdded(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.codec.compression.JdkZlibEncoder.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.buffer.ByteBuf arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.compression.JdkZlibEncoder.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.buffer.ByteBuf allocateBuffer(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, boolean arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.compression.JdkZlibEncoder.allocateBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.channel.ChannelHandlerContext access$000(io.netty.handler.codec.compression.JdkZlibEncoder arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.compression.JdkZlibEncoder.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.channel.ChannelFuture access$100(io.netty.handler.codec.compression.JdkZlibEncoder arg0, io.netty.channel.ChannelHandlerContext arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.compression.JdkZlibEncoder.finishEncode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
