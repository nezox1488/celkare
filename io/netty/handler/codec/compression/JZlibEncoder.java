package io.netty.handler.codec.compression;

// Декомпилировано с демаппингом из: io/netty/handler/codec/compression/JZlibEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class JZlibEncoder extends io.netty.handler.codec.compression.ZlibEncoder {

    // ========== ПОЛЯ ==========
    private final int wrapperOverhead;
    private final com.jcraft.jzlib.Deflater z;
    private volatile boolean finished;
    private volatile io.netty.channel.ChannelHandlerContext ctx;

    // ========== МЕТОДЫ ==========

    public JZlibEncoder() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.compression.JZlibEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JZlibEncoder(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.compression.JZlibEncoder.<init>
        // Доступ к полям: io.netty.handler.codec.compression.ZlibWrapper.ZLIB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JZlibEncoder(io.netty.handler.codec.compression.ZlibWrapper arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.compression.JZlibEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JZlibEncoder(io.netty.handler.codec.compression.ZlibWrapper arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.compression.JZlibEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JZlibEncoder(io.netty.handler.codec.compression.ZlibWrapper arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 120
        // Строковые константы: "compressionLevel: ", " (expected: 0-9)", "windowBits: " и еще 7
        // Вызовы методов: io.netty.handler.codec.compression.ZlibEncoder.<init>, com.jcraft.jzlib.Deflater.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.handler.codec.compression.JZlibEncoder.z, io.netty.handler.codec.compression.ZlibWrapper.ZLIB_OR_NONE, io.netty.handler.codec.compression.JZlibEncoder.wrapperOverhead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JZlibEncoder(byte[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.compression.JZlibEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JZlibEncoder(int arg0, byte[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.compression.JZlibEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JZlibEncoder(int arg0, int arg1, int arg2, byte[] arg3) {
        // Байткод инструкций: 117
        // Строковые константы: "compressionLevel: ", " (expected: 0-9)", "windowBits: " и еще 6
        // Вызовы методов: io.netty.handler.codec.compression.ZlibEncoder.<init>, com.jcraft.jzlib.Deflater.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.handler.codec.compression.JZlibEncoder.z, com.jcraft.jzlib.JZlib.W_ZLIB, io.netty.handler.codec.compression.ZlibWrapper.ZLIB, io.netty.handler.codec.compression.JZlibEncoder.wrapperOverhead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.ChannelFuture close() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.compression.JZlibEncoder.ctx, io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.newPromise, io.netty.handler.codec.compression.JZlibEncoder.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture close(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: io.netty.handler.codec.compression.JZlibEncoder.ctx, io.netty.channel.ChannelHandlerContext.executor, io.netty.util.concurrent.EventExecutor.inEventLoop, io.netty.handler.codec.compression.JZlibEncoder.finishEncode, io.netty.channel.ChannelHandlerContext.newPromise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.channel.ChannelHandlerContext ctx() {
        // Байткод инструкций: 13
        // Строковые константы: "not added to a pipeline"
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: io.netty.handler.codec.compression.JZlibEncoder.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isClosed() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.compression.JZlibEncoder.finished
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, io.netty.buffer.ByteBuf arg2) throws java.lang.Exception {
        // Байткод инструкций: 177
        // Строковые константы: "compression failure"
        // Числовые константы: 1.001
        // Вызовы методов: io.netty.buffer.ByteBuf.writeBytes, io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.hasArray, io.netty.buffer.ByteBuf.array, io.netty.buffer.ByteBuf.arrayOffset и другие...
        // Доступ к полям: io.netty.handler.codec.compression.JZlibEncoder.finished, io.netty.handler.codec.compression.JZlibEncoder.z, com.jcraft.jzlib.Deflater.avail_in, com.jcraft.jzlib.Deflater.next_in, com.jcraft.jzlib.Deflater.next_in_index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 32
        // Числовые константы: 10
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.newPromise, io.netty.handler.codec.compression.JZlibEncoder.finishEncode, io.netty.handler.codec.compression.JZlibEncoder$2.<init>, io.netty.channel.ChannelFuture.addListener, io.netty.channel.ChannelFuture.isDone
        // Доступ к полям: java.util.concurrent.TimeUnit.SECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private io.netty.channel.ChannelFuture finishEncode(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 129
        // Строковые константы: "compression failure"
        // Вызовы методов: io.netty.channel.ChannelPromise.setSuccess, com.jcraft.jzlib.Deflater.deflate, io.netty.handler.codec.compression.ZlibUtil.deflaterException, io.netty.channel.ChannelPromise.setFailure, com.jcraft.jzlib.Deflater.deflateEnd и другие...
        // Доступ к полям: io.netty.handler.codec.compression.JZlibEncoder.finished, io.netty.handler.codec.compression.JZlibEncoder.z, io.netty.util.internal.EmptyArrays.EMPTY_BYTES, com.jcraft.jzlib.Deflater.next_in, com.jcraft.jzlib.Deflater.next_in_index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void handlerAdded(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.codec.compression.JZlibEncoder.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.buffer.ByteBuf arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.compression.JZlibEncoder.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.channel.ChannelHandlerContext access$000(io.netty.handler.codec.compression.JZlibEncoder arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.compression.JZlibEncoder.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.channel.ChannelFuture access$100(io.netty.handler.codec.compression.JZlibEncoder arg0, io.netty.channel.ChannelHandlerContext arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.compression.JZlibEncoder.finishEncode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
