package io.netty.handler.codec.compression;

// Декомпилировано с демаппингом из: io/netty/handler/codec/compression/Bzip2Encoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Bzip2Encoder extends io.netty.handler.codec.MessageToByteEncoder {

    // ========== ПОЛЯ ==========
    private io.netty.handler.codec.compression.Bzip2Encoder$State currentState;
    private final io.netty.handler.codec.compression.Bzip2BitWriter writer;
    private final int streamBlockSize;
    private int streamCRC;
    private io.netty.handler.codec.compression.Bzip2BlockCompressor blockCompressor;
    private volatile boolean finished;
    private volatile io.netty.channel.ChannelHandlerContext ctx;

    // ========== МЕТОДЫ ==========

    public Bzip2Encoder() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.compression.Bzip2Encoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Bzip2Encoder(int arg0) {
        // Байткод инструкций: 38
        // Строковые константы: "blockSizeMultiplier: ", " (expected: 1-9)"
        // Числовые константы: 100000
        // Вызовы методов: io.netty.handler.codec.MessageToByteEncoder.<init>, io.netty.handler.codec.compression.Bzip2BitWriter.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2Encoder$State.INIT, io.netty.handler.codec.compression.Bzip2Encoder.currentState, io.netty.handler.codec.compression.Bzip2Encoder.writer, io.netty.handler.codec.compression.Bzip2Encoder.streamBlockSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, io.netty.buffer.ByteBuf arg2) throws java.lang.Exception {
        // Байткод инструкций: 101
        // Числовые константы: 4348520, 100000
        // Вызовы методов: io.netty.buffer.ByteBuf.writeBytes, io.netty.handler.codec.compression.Bzip2Encoder$State.ordinal, io.netty.buffer.ByteBuf.ensureWritable, io.netty.buffer.ByteBuf.writeMedium, io.netty.buffer.ByteBuf.writeByte и другие...
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2Encoder.finished, io.netty.handler.codec.compression.Bzip2Encoder$4.$SwitchMap$io$netty$handler$codec$compression$Bzip2Encoder$State, io.netty.handler.codec.compression.Bzip2Encoder.currentState, io.netty.handler.codec.compression.Bzip2Encoder.streamBlockSize, io.netty.handler.codec.compression.Bzip2Encoder$State.INIT_BLOCK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void closeBlock(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: io.netty.handler.codec.compression.Bzip2BlockCompressor.isEmpty, io.netty.handler.codec.compression.Bzip2BlockCompressor.close, io.netty.handler.codec.compression.Bzip2BlockCompressor.crc
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2Encoder.blockCompressor, io.netty.handler.codec.compression.Bzip2Encoder.streamCRC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isClosed() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2Encoder.finished
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.ChannelFuture close() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.compression.Bzip2Encoder.ctx, io.netty.channel.ChannelHandlerContext.newPromise, io.netty.handler.codec.compression.Bzip2Encoder.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture close(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: io.netty.handler.codec.compression.Bzip2Encoder.ctx, io.netty.channel.ChannelHandlerContext.executor, io.netty.util.concurrent.EventExecutor.inEventLoop, io.netty.handler.codec.compression.Bzip2Encoder.finishEncode, io.netty.handler.codec.compression.Bzip2Encoder$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void close(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.ChannelPromise arg1) throws java.lang.Exception {
        // Байткод инструкций: 32
        // Числовые константы: 10
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.newPromise, io.netty.handler.codec.compression.Bzip2Encoder.finishEncode, io.netty.handler.codec.compression.Bzip2Encoder$2.<init>, io.netty.channel.ChannelFuture.addListener, io.netty.channel.ChannelFuture.isDone
        // Доступ к полям: java.util.concurrent.TimeUnit.SECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private io.netty.channel.ChannelFuture finishEncode(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 62
        // Числовые константы: 1536581, 3690640
        // Вызовы методов: io.netty.channel.ChannelPromise.setSuccess, io.netty.channel.ChannelHandlerContext.alloc, io.netty.buffer.ByteBufAllocator.buffer, io.netty.handler.codec.compression.Bzip2Encoder.closeBlock, io.netty.handler.codec.compression.Bzip2BitWriter.writeBits и другие...
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2Encoder.finished, io.netty.handler.codec.compression.Bzip2Encoder.streamCRC, io.netty.handler.codec.compression.Bzip2Encoder.writer, io.netty.handler.codec.compression.Bzip2Encoder.blockCompressor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.channel.ChannelHandlerContext ctx() {
        // Байткод инструкций: 13
        // Строковые константы: "not added to a pipeline"
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2Encoder.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void handlerAdded(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2Encoder.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.buffer.ByteBuf arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.compression.Bzip2Encoder.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.channel.ChannelHandlerContext access$000(io.netty.handler.codec.compression.Bzip2Encoder arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.compression.Bzip2Encoder.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.channel.ChannelFuture access$100(io.netty.handler.codec.compression.Bzip2Encoder arg0, io.netty.channel.ChannelHandlerContext arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.compression.Bzip2Encoder.finishEncode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
