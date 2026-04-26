package io.netty.handler.stream;

// Декомпилировано с демаппингом из: io/netty/handler/stream/ChunkedWriteHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ChunkedWriteHandler extends io.netty.channel.ChannelDuplexHandler {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private final java.util.Queue queue;
    private volatile io.netty.channel.ChannelHandlerContext ctx;
    private io.netty.handler.stream.ChunkedWriteHandler$PendingWrite currentWrite;

    // ========== МЕТОДЫ ==========

    public ChunkedWriteHandler() {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.ChannelDuplexHandler.<init>, java.util.ArrayDeque.<init>
        // Доступ к полям: io.netty.handler.stream.ChunkedWriteHandler.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ChunkedWriteHandler(int arg0) {
        // Байткод инструкций: 25
        // Строковые константы: "maxPendingWrites: ", " (expected: > 0)"
        // Вызовы методов: io.netty.channel.ChannelDuplexHandler.<init>, java.util.ArrayDeque.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.handler.stream.ChunkedWriteHandler.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handlerAdded(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.stream.ChunkedWriteHandler.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void resumeTransfer() {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.executor, io.netty.util.concurrent.EventExecutor.inEventLoop, io.netty.handler.stream.ChunkedWriteHandler.resumeTransfer0, io.netty.handler.stream.ChunkedWriteHandler$1.<init>, io.netty.util.concurrent.EventExecutor.execute
        // Доступ к полям: io.netty.handler.stream.ChunkedWriteHandler.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void resumeTransfer0(io.netty.channel.ChannelHandlerContext arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "Unexpected exception while sen..."
        // Вызовы методов: io.netty.handler.stream.ChunkedWriteHandler.doFlush, io.netty.util.internal.logging.InternalLogger.isWarnEnabled, io.netty.util.internal.logging.InternalLogger.warn
        // Доступ к полям: io.netty.handler.stream.ChunkedWriteHandler.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.channel.ChannelPromise arg2) throws java.lang.Exception {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.stream.ChunkedWriteHandler$PendingWrite.<init>, java.util.Queue.add
        // Доступ к полям: io.netty.handler.stream.ChunkedWriteHandler.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.stream.ChunkedWriteHandler.doFlush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelInactive(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.stream.ChunkedWriteHandler.doFlush, io.netty.channel.ChannelHandlerContext.fireChannelInactive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelWritabilityChanged(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.isWritable, io.netty.handler.stream.ChunkedWriteHandler.doFlush, io.netty.channel.ChannelHandlerContext.fireChannelWritabilityChanged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void discard(java.lang.Throwable arg0) {
        // Байткод инструкций: 92
        // Строковые константы: ".isEndOfInput() failed"
        // Вызовы методов: java.util.Queue.poll, io.netty.handler.stream.ChunkedInput.isEndOfInput, java.nio.channels.ClosedChannelException.<init>, io.netty.handler.stream.ChunkedWriteHandler$PendingWrite.fail, io.netty.handler.stream.ChunkedInput.length и другие...
        // Доступ к полям: io.netty.handler.stream.ChunkedWriteHandler.currentWrite, io.netty.handler.stream.ChunkedWriteHandler.queue, io.netty.handler.stream.ChunkedWriteHandler$PendingWrite.msg, io.netty.handler.stream.ChunkedWriteHandler.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doFlush(io.netty.channel.ChannelHandlerContext arg0) {
        // Байткод инструкций: 185
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.isActive, io.netty.handler.stream.ChunkedWriteHandler.discard, io.netty.channel.ChannelHandlerContext.alloc, io.netty.channel.Channel.isWritable и другие...
        // Доступ к полям: io.netty.handler.stream.ChunkedWriteHandler.currentWrite, io.netty.handler.stream.ChunkedWriteHandler.queue, io.netty.handler.stream.ChunkedWriteHandler$PendingWrite.msg, io.netty.buffer.Unpooled.EMPTY_BUFFER, io.netty.handler.stream.ChunkedWriteHandler$PendingWrite.promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void closeInput(io.netty.handler.stream.ChunkedInput arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "Failed to close a chunked inpu..."
        // Вызовы методов: io.netty.handler.stream.ChunkedInput.close, io.netty.util.internal.logging.InternalLogger.isWarnEnabled, io.netty.util.internal.logging.InternalLogger.warn
        // Доступ к полям: io.netty.handler.stream.ChunkedWriteHandler.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$000(io.netty.handler.stream.ChunkedWriteHandler arg0, io.netty.channel.ChannelHandlerContext arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.stream.ChunkedWriteHandler.resumeTransfer0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$100(io.netty.handler.stream.ChunkedInput arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.stream.ChunkedWriteHandler.closeInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
