package io.netty.handler.codec;

// Декомпилировано с демаппингом из: io/netty/handler/codec/MessageAggregator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class MessageAggregator extends io.netty.handler.codec.MessageToMessageDecoder {

    // ========== ПОЛЯ ==========
    private static final int DEFAULT_MAX_COMPOSITEBUFFER_COMPONENTS = 1024;
    private final int maxContentLength;
    private io.netty.buffer.ByteBufHolder currentMessage;
    private boolean handlingOversizedMessage;
    private int maxCumulationBufferComponents;
    private io.netty.channel.ChannelHandlerContext ctx;
    private io.netty.channel.ChannelFutureListener continueResponseWriteListener;

    // ========== МЕТОДЫ ==========

    protected MessageAggregator(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.codec.MessageToMessageDecoder.<init>, io.netty.handler.codec.MessageAggregator.validateMaxContentLength
        // Доступ к полям: io.netty.handler.codec.MessageAggregator.maxCumulationBufferComponents, io.netty.handler.codec.MessageAggregator.maxContentLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected MessageAggregator(int arg0, java.lang.Class arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.codec.MessageToMessageDecoder.<init>, io.netty.handler.codec.MessageAggregator.validateMaxContentLength
        // Доступ к полям: io.netty.handler.codec.MessageAggregator.maxCumulationBufferComponents, io.netty.handler.codec.MessageAggregator.maxContentLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void validateMaxContentLength(int arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "maxContentLength: ", " (expected: >= 0)"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean acceptInboundMessage(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 28
        // Вызовы методов: io.netty.handler.codec.MessageToMessageDecoder.acceptInboundMessage, io.netty.handler.codec.MessageAggregator.isContentMessage, io.netty.handler.codec.MessageAggregator.isStartMessage, io.netty.handler.codec.MessageAggregator.isAggregated
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected abstract boolean isStartMessage(java.lang.Object arg0) throws java.lang.Exception;

    protected abstract boolean isContentMessage(java.lang.Object arg0) throws java.lang.Exception;

    protected abstract boolean isLastContentMessage(io.netty.buffer.ByteBufHolder arg0) throws java.lang.Exception;

    protected abstract boolean isAggregated(java.lang.Object arg0) throws java.lang.Exception;

    public final int maxContentLength() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.MessageAggregator.maxContentLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int maxCumulationBufferComponents() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.MessageAggregator.maxCumulationBufferComponents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final void setMaxCumulationBufferComponents(int arg0) {
        // Байткод инструкций: 33
        // Строковые константы: "maxCumulationBufferComponents:...", " (expected: >= 2)", "decoder properties cannot be c..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, java.lang.IllegalStateException.<init>
        // Доступ к полям: io.netty.handler.codec.MessageAggregator.ctx, io.netty.handler.codec.MessageAggregator.maxCumulationBufferComponents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isHandlingOversizedMessage() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.MessageAggregator.handlingOversizedMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final io.netty.channel.ChannelHandlerContext ctx() {
        // Байткод инструкций: 12
        // Строковые константы: "not added to a pipeline yet"
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: io.netty.handler.codec.MessageAggregator.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 255
        // Вызовы методов: io.netty.handler.codec.MessageAggregator.isStartMessage, io.netty.buffer.ByteBufHolder.release, io.netty.handler.codec.MessageAggregationException.<init>, io.netty.channel.ChannelHandlerContext.pipeline, io.netty.handler.codec.MessageAggregator.newContinueResponse и другие...
        // Доступ к полям: io.netty.handler.codec.MessageAggregator.handlingOversizedMessage, io.netty.handler.codec.MessageAggregator.currentMessage, io.netty.handler.codec.MessageAggregator.maxContentLength, io.netty.handler.codec.MessageAggregator.continueResponseWriteListener, io.netty.channel.ChannelFutureListener.CLOSE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void appendPartialContent(io.netty.buffer.CompositeByteBuf arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.ByteBuf.isReadable, io.netty.buffer.ByteBuf.retain, io.netty.buffer.CompositeByteBuf.addComponent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract boolean isContentLengthInvalid(java.lang.Object arg0, int arg1) throws java.lang.Exception;

    protected abstract java.lang.Object newContinueResponse(java.lang.Object arg0, int arg1, io.netty.channel.ChannelPipeline arg2) throws java.lang.Exception;

    protected abstract boolean closeAfterContinueResponse(java.lang.Object arg0) throws java.lang.Exception;

    protected abstract boolean ignoreContentAfterContinueResponse(java.lang.Object arg0) throws java.lang.Exception;

    protected abstract io.netty.buffer.ByteBufHolder beginAggregation(java.lang.Object arg0, io.netty.buffer.ByteBuf arg1) throws java.lang.Exception;

    protected void aggregate(io.netty.buffer.ByteBufHolder arg0, io.netty.buffer.ByteBufHolder arg1) throws java.lang.Exception {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void finishAggregation(io.netty.buffer.ByteBufHolder arg0) throws java.lang.Exception {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void invokeHandleOversizedMessage(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.handler.codec.MessageAggregator.handleOversizedMessage, io.netty.util.ReferenceCountUtil.release
        // Доступ к полям: io.netty.handler.codec.MessageAggregator.handlingOversizedMessage, io.netty.handler.codec.MessageAggregator.currentMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void handleOversizedMessage(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 18
        // Строковые константы: "content length exceeded ", " bytes."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, io.netty.handler.codec.MessageAggregator.maxContentLength, java.lang.StringBuilder.toString, io.netty.handler.codec.TooLongFrameException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelReadComplete(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.config, io.netty.channel.ChannelConfig.isAutoRead, io.netty.channel.ChannelHandlerContext.read, io.netty.channel.ChannelHandlerContext.fireChannelReadComplete
        // Доступ к полям: io.netty.handler.codec.MessageAggregator.currentMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelInactive(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.handler.codec.MessageToMessageDecoder.channelInactive, io.netty.handler.codec.MessageAggregator.releaseCurrentMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handlerAdded(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.codec.MessageAggregator.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handlerRemoved(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.handler.codec.MessageToMessageDecoder.handlerRemoved, io.netty.handler.codec.MessageAggregator.releaseCurrentMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void releaseCurrentMessage() {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.buffer.ByteBufHolder.release
        // Доступ к полям: io.netty.handler.codec.MessageAggregator.currentMessage, io.netty.handler.codec.MessageAggregator.handlingOversizedMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
