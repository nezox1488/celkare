package io.netty.handler.codec.compression;

// Декомпилировано с демаппингом из: io/netty/handler/codec/compression/Lz4FrameEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Lz4FrameEncoder extends io.netty.handler.codec.MessageToByteEncoder {

    // ========== ПОЛЯ ==========
    private static final io.netty.handler.codec.EncoderException ENCODE_FINSHED_EXCEPTION;
    static final int DEFAULT_MAX_ENCODE_SIZE = 2147483647;
    private final int blockSize;
    private final net.jpountz.lz4.LZ4Compressor compressor;
    private final io.netty.handler.codec.compression.ByteBufChecksum checksum;
    private final int compressionLevel;
    private io.netty.buffer.ByteBuf buffer;
    private final int maxEncodeSize;
    private volatile boolean finished;
    private volatile io.netty.channel.ChannelHandlerContext ctx;

    // ========== МЕТОДЫ ==========

    public Lz4FrameEncoder() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.compression.Lz4FrameEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Lz4FrameEncoder(boolean arg0) {
        // Байткод инструкций: 10
        // Числовые константы: 65536, -1756908916
        // Вызовы методов: net.jpountz.lz4.LZ4Factory.fastestInstance, net.jpountz.xxhash.XXHashFactory.fastestInstance, net.jpountz.xxhash.XXHashFactory.newStreamingHash32, net.jpountz.xxhash.StreamingXXHash32.asChecksum, io.netty.handler.codec.compression.Lz4FrameEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Lz4FrameEncoder(net.jpountz.lz4.LZ4Factory arg0, boolean arg1, int arg2, java.util.zip.Checksum arg3) {
        // Байткод инструкций: 8
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.handler.codec.compression.Lz4FrameEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Lz4FrameEncoder(net.jpountz.lz4.LZ4Factory arg0, boolean arg1, int arg2, java.util.zip.Checksum arg3, int arg4) {
        // Байткод инструкций: 49
        // Строковые константы: "factory", "checksum", "maxEncodeSize"
        // Вызовы методов: io.netty.handler.codec.MessageToByteEncoder.<init>, java.lang.NullPointerException.<init>, net.jpountz.lz4.LZ4Factory.highCompressor, net.jpountz.lz4.LZ4Factory.fastCompressor, io.netty.handler.codec.compression.ByteBufChecksum.wrapChecksum
        // Доступ к полям: io.netty.handler.codec.compression.Lz4FrameEncoder.compressor, io.netty.handler.codec.compression.Lz4FrameEncoder.checksum, io.netty.handler.codec.compression.Lz4FrameEncoder.compressionLevel, io.netty.handler.codec.compression.Lz4FrameEncoder.blockSize, io.netty.handler.codec.compression.Lz4FrameEncoder.maxEncodeSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int compressionLevel(int arg0) {
        // Байткод инструкций: 46
        // Строковые константы: "blockSize: %d (expected: %d-%d..."
        // Числовые константы: 33554432, 33554432
        // Вызовы методов: java.lang.Integer.valueOf, java.lang.String.format, java.lang.IllegalArgumentException.<init>, java.lang.Integer.numberOfLeadingZeros, java.lang.Math.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected io.netty.buffer.ByteBuf allocateBuffer(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, boolean arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.compression.Lz4FrameEncoder.allocateBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.buffer.ByteBuf allocateBuffer(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, boolean arg2, boolean arg3) {
        // Байткод инструкций: 91
        // Строковые константы: "too much data to allocate a bu...", "requested encode buffer size (..."
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.handler.codec.EncoderException.<init>, java.lang.Math.min, net.jpountz.lz4.LZ4Compressor.maxCompressedLength, java.lang.Integer.valueOf и другие...
        // Доступ к полям: io.netty.handler.codec.compression.Lz4FrameEncoder.buffer, io.netty.handler.codec.compression.Lz4FrameEncoder.blockSize, io.netty.handler.codec.compression.Lz4FrameEncoder.compressor, io.netty.handler.codec.compression.Lz4FrameEncoder.maxEncodeSize, io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, io.netty.buffer.ByteBuf arg2) throws java.lang.Exception {
        // Байткод инструкций: 46
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.isWritable, io.netty.buffer.ByteBuf.writeBytes, io.netty.buffer.ByteBuf.writableBytes, java.lang.Math.min
        // Доступ к полям: io.netty.handler.codec.compression.Lz4FrameEncoder.finished, io.netty.handler.codec.compression.Lz4FrameEncoder.ENCODE_FINSHED_EXCEPTION, io.netty.handler.codec.compression.Lz4FrameEncoder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void flushBufferedData(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 151
        // Числовые константы: 5501767354678207339
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.handler.codec.compression.ByteBufChecksum.reset, io.netty.buffer.ByteBuf.readerIndex, io.netty.handler.codec.compression.ByteBufChecksum.update, io.netty.handler.codec.compression.ByteBufChecksum.getValue и другие...
        // Доступ к полям: io.netty.handler.codec.compression.Lz4FrameEncoder.buffer, io.netty.handler.codec.compression.Lz4FrameEncoder.checksum, io.netty.handler.codec.compression.Lz4FrameEncoder.compressor, io.netty.handler.codec.compression.Lz4FrameEncoder.compressionLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 27
        // Вызовы методов: io.netty.buffer.ByteBuf.isReadable, io.netty.handler.codec.compression.Lz4FrameEncoder.isPreferDirect, io.netty.handler.codec.compression.Lz4FrameEncoder.allocateBuffer, io.netty.handler.codec.compression.Lz4FrameEncoder.flushBufferedData, io.netty.channel.ChannelHandlerContext.write
        // Доступ к полям: io.netty.handler.codec.compression.Lz4FrameEncoder.buffer, io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private io.netty.channel.ChannelFuture finishEncode(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 78
        // Числовые константы: 5501767354678207339
        // Вызовы методов: io.netty.channel.ChannelPromise.setSuccess, io.netty.channel.ChannelHandlerContext.alloc, io.netty.buffer.ByteBuf.readableBytes, net.jpountz.lz4.LZ4Compressor.maxCompressedLength, io.netty.buffer.ByteBufAllocator.heapBuffer и другие...
        // Доступ к полям: io.netty.handler.codec.compression.Lz4FrameEncoder.finished, io.netty.handler.codec.compression.Lz4FrameEncoder.compressor, io.netty.handler.codec.compression.Lz4FrameEncoder.buffer, io.netty.handler.codec.compression.Lz4FrameEncoder.compressionLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isClosed() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.compression.Lz4FrameEncoder.finished
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.ChannelFuture close() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.compression.Lz4FrameEncoder.ctx, io.netty.channel.ChannelHandlerContext.newPromise, io.netty.handler.codec.compression.Lz4FrameEncoder.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture close(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: io.netty.handler.codec.compression.Lz4FrameEncoder.ctx, io.netty.channel.ChannelHandlerContext.executor, io.netty.util.concurrent.EventExecutor.inEventLoop, io.netty.handler.codec.compression.Lz4FrameEncoder.finishEncode, io.netty.handler.codec.compression.Lz4FrameEncoder$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void close(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.ChannelPromise arg1) throws java.lang.Exception {
        // Байткод инструкций: 32
        // Числовые константы: 10
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.newPromise, io.netty.handler.codec.compression.Lz4FrameEncoder.finishEncode, io.netty.handler.codec.compression.Lz4FrameEncoder$2.<init>, io.netty.channel.ChannelFuture.addListener, io.netty.channel.ChannelFuture.isDone
        // Доступ к полям: java.util.concurrent.TimeUnit.SECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private io.netty.channel.ChannelHandlerContext ctx() {
        // Байткод инструкций: 13
        // Строковые константы: "not added to a pipeline"
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: io.netty.handler.codec.compression.Lz4FrameEncoder.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void handlerAdded(io.netty.channel.ChannelHandlerContext arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.buffer.Unpooled.wrappedBuffer, io.netty.buffer.ByteBuf.clear
        // Доступ к полям: io.netty.handler.codec.compression.Lz4FrameEncoder.ctx, io.netty.handler.codec.compression.Lz4FrameEncoder.blockSize, io.netty.handler.codec.compression.Lz4FrameEncoder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handlerRemoved(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.MessageToByteEncoder.handlerRemoved, io.netty.buffer.ByteBuf.release
        // Доступ к полям: io.netty.handler.codec.compression.Lz4FrameEncoder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final io.netty.buffer.ByteBuf getBackingBuffer() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.compression.Lz4FrameEncoder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.buffer.ByteBuf arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.compression.Lz4FrameEncoder.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.buffer.ByteBuf allocateBuffer(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, boolean arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.compression.Lz4FrameEncoder.allocateBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.channel.ChannelHandlerContext access$000(io.netty.handler.codec.compression.Lz4FrameEncoder arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.compression.Lz4FrameEncoder.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.channel.ChannelFuture access$100(io.netty.handler.codec.compression.Lz4FrameEncoder arg0, io.netty.channel.ChannelHandlerContext arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.compression.Lz4FrameEncoder.finishEncode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
