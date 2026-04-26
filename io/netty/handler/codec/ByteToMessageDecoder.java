package io.netty.handler.codec;

// Декомпилировано с демаппингом из: io/netty/handler/codec/ByteToMessageDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class ByteToMessageDecoder extends io.netty.channel.ChannelInboundHandlerAdapter {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.ByteToMessageDecoder$Cumulator MERGE_CUMULATOR;
    public static final io.netty.handler.codec.ByteToMessageDecoder$Cumulator COMPOSITE_CUMULATOR;
    private static final byte STATE_INIT = 0;
    private static final byte STATE_CALLING_CHILD_DECODE = 1;
    private static final byte STATE_HANDLER_REMOVED_PENDING = 2;
    io.netty.buffer.ByteBuf cumulation;
    private io.netty.handler.codec.ByteToMessageDecoder$Cumulator cumulator;
    private boolean singleDecode;
    private boolean decodeWasNull;
    private boolean first;
    private byte decodeState;
    private int discardAfterReads;
    private int numReads;

    // ========== МЕТОДЫ ==========

    protected ByteToMessageDecoder() {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.channel.ChannelInboundHandlerAdapter.<init>, io.netty.handler.codec.ByteToMessageDecoder.ensureNotSharable
        // Доступ к полям: io.netty.handler.codec.ByteToMessageDecoder.MERGE_CUMULATOR, io.netty.handler.codec.ByteToMessageDecoder.cumulator, io.netty.handler.codec.ByteToMessageDecoder.decodeState, io.netty.handler.codec.ByteToMessageDecoder.discardAfterReads
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setSingleDecode(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.codec.ByteToMessageDecoder.singleDecode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isSingleDecode() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.ByteToMessageDecoder.singleDecode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setCumulator(io.netty.handler.codec.ByteToMessageDecoder$Cumulator arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "cumulator"
        // Вызовы методов: java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.handler.codec.ByteToMessageDecoder.cumulator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setDiscardAfterReads(int arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "discardAfterReads must be > 0"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.codec.ByteToMessageDecoder.discardAfterReads
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int actualReadableBytes() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.ByteToMessageDecoder.internalBuffer, io.netty.buffer.ByteBuf.readableBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected io.netty.buffer.ByteBuf internalBuffer() {
        // Байткод инструкций: 9
        // Доступ к полям: io.netty.handler.codec.ByteToMessageDecoder.cumulation, io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void handlerRemoved(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 50
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.readBytes, io.netty.buffer.ByteBuf.release, io.netty.channel.ChannelHandlerContext.fireChannelRead, io.netty.channel.ChannelHandlerContext.fireChannelReadComplete
        // Доступ к полям: io.netty.handler.codec.ByteToMessageDecoder.decodeState, io.netty.handler.codec.ByteToMessageDecoder.cumulation, io.netty.handler.codec.ByteToMessageDecoder.numReads
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void handlerRemoved0(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelRead(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 179
        // Вызовы методов: io.netty.handler.codec.CodecOutputList.newInstance, io.netty.channel.ChannelHandlerContext.alloc, io.netty.handler.codec.ByteToMessageDecoder$Cumulator.cumulate, io.netty.handler.codec.ByteToMessageDecoder.callDecode, io.netty.buffer.ByteBuf.isReadable и другие...
        // Доступ к полям: io.netty.handler.codec.ByteToMessageDecoder.cumulation, io.netty.handler.codec.ByteToMessageDecoder.first, io.netty.handler.codec.ByteToMessageDecoder.cumulator, io.netty.handler.codec.ByteToMessageDecoder.numReads, io.netty.handler.codec.ByteToMessageDecoder.discardAfterReads
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void fireChannelRead(io.netty.channel.ChannelHandlerContext arg0, java.util.List arg1, int arg2) {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.handler.codec.ByteToMessageDecoder.fireChannelRead, java.util.List.get, io.netty.channel.ChannelHandlerContext.fireChannelRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void fireChannelRead(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.CodecOutputList arg1, int arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.handler.codec.CodecOutputList.getUnsafe, io.netty.channel.ChannelHandlerContext.fireChannelRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelReadComplete(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 24
        // Вызовы методов: io.netty.handler.codec.ByteToMessageDecoder.discardSomeReadBytes, io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.config, io.netty.channel.ChannelConfig.isAutoRead, io.netty.channel.ChannelHandlerContext.read
        // Доступ к полям: io.netty.handler.codec.ByteToMessageDecoder.numReads, io.netty.handler.codec.ByteToMessageDecoder.decodeWasNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void discardSomeReadBytes() {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.buffer.ByteBuf.refCnt, io.netty.buffer.ByteBuf.discardSomeReadBytes
        // Доступ к полям: io.netty.handler.codec.ByteToMessageDecoder.cumulation, io.netty.handler.codec.ByteToMessageDecoder.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelInactive(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.ByteToMessageDecoder.channelInputClosed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void userEventTriggered(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.ByteToMessageDecoder.channelInputClosed, io.netty.channel.ChannelInboundHandlerAdapter.userEventTriggered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void channelInputClosed(io.netty.channel.ChannelHandlerContext arg0, boolean arg1) throws java.lang.Exception {
        // Байткод инструкций: 109
        // Вызовы методов: io.netty.handler.codec.CodecOutputList.newInstance, io.netty.handler.codec.ByteToMessageDecoder.channelInputClosed, io.netty.buffer.ByteBuf.release, io.netty.handler.codec.CodecOutputList.size, io.netty.handler.codec.ByteToMessageDecoder.fireChannelRead и другие...
        // Доступ к полям: io.netty.handler.codec.ByteToMessageDecoder.cumulation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void channelInputClosed(io.netty.channel.ChannelHandlerContext arg0, java.util.List arg1) throws java.lang.Exception {
        // Байткод инструкций: 24
        // Вызовы методов: io.netty.handler.codec.ByteToMessageDecoder.callDecode, io.netty.handler.codec.ByteToMessageDecoder.decodeLast
        // Доступ к полям: io.netty.handler.codec.ByteToMessageDecoder.cumulation, io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void callDecode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) {
        // Байткод инструкций: 86
        // Строковые константы: ".decode() did not read anythin..."
        // Вызовы методов: io.netty.buffer.ByteBuf.isReadable, java.util.List.size, io.netty.handler.codec.ByteToMessageDecoder.fireChannelRead, java.util.List.clear, io.netty.channel.ChannelHandlerContext.isRemoved и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception;

    final void decodeRemovalReentryProtection(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 56
        // Вызовы методов: io.netty.handler.codec.ByteToMessageDecoder.decode, io.netty.handler.codec.ByteToMessageDecoder.handlerRemoved и другие...
        // Доступ к полям: io.netty.handler.codec.ByteToMessageDecoder.decodeState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decodeLast(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.ByteBuf.isReadable, io.netty.handler.codec.ByteToMessageDecoder.decodeRemovalReentryProtection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.buffer.ByteBuf expandCumulation(io.netty.buffer.ByteBufAllocator arg0, io.netty.buffer.ByteBuf arg1, int arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBufAllocator.buffer, io.netty.buffer.ByteBuf.writeBytes, io.netty.buffer.ByteBuf.release
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
