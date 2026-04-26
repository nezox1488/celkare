package io.netty.handler.codec.spdy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/spdy/SpdyFrameCodec.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class SpdyFrameCodec extends io.netty.handler.codec.ByteToMessageDecoder implements io.netty.handler.codec.spdy.SpdyFrameDecoderDelegate, io.netty.channel.ChannelOutboundHandler {

    // ========== ПОЛЯ ==========
    private static final io.netty.handler.codec.spdy.SpdyProtocolException INVALID_FRAME;
    private final io.netty.handler.codec.spdy.SpdyFrameDecoder spdyFrameDecoder;
    private final io.netty.handler.codec.spdy.SpdyFrameEncoder spdyFrameEncoder;
    private final io.netty.handler.codec.spdy.SpdyHeaderBlockDecoder spdyHeaderBlockDecoder;
    private final io.netty.handler.codec.spdy.SpdyHeaderBlockEncoder spdyHeaderBlockEncoder;
    private io.netty.handler.codec.spdy.SpdyHeadersFrame spdyHeadersFrame;
    private io.netty.handler.codec.spdy.SpdySettingsFrame spdySettingsFrame;
    private io.netty.channel.ChannelHandlerContext ctx;
    private boolean read;
    private final boolean validateHeaders;

    // ========== МЕТОДЫ ==========

    public SpdyFrameCodec(io.netty.handler.codec.spdy.SpdyVersion arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.spdy.SpdyFrameCodec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SpdyFrameCodec(io.netty.handler.codec.spdy.SpdyVersion arg0, boolean arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.spdy.SpdyFrameCodec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SpdyFrameCodec(io.netty.handler.codec.spdy.SpdyVersion arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.spdy.SpdyFrameCodec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SpdyFrameCodec(io.netty.handler.codec.spdy.SpdyVersion arg0, int arg1, int arg2, int arg3, int arg4, int arg5, boolean arg6) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.codec.spdy.SpdyHeaderBlockDecoder.newInstance, io.netty.handler.codec.spdy.SpdyHeaderBlockEncoder.newInstance, io.netty.handler.codec.spdy.SpdyFrameCodec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected SpdyFrameCodec(io.netty.handler.codec.spdy.SpdyVersion arg0, int arg1, io.netty.handler.codec.spdy.SpdyHeaderBlockDecoder arg2, io.netty.handler.codec.spdy.SpdyHeaderBlockEncoder arg3, boolean arg4) {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.handler.codec.ByteToMessageDecoder.<init>, io.netty.handler.codec.spdy.SpdyFrameDecoder.<init>, io.netty.handler.codec.spdy.SpdyFrameEncoder.<init>
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyFrameCodec.spdyFrameDecoder, io.netty.handler.codec.spdy.SpdyFrameCodec.spdyFrameEncoder, io.netty.handler.codec.spdy.SpdyFrameCodec.spdyHeaderBlockDecoder, io.netty.handler.codec.spdy.SpdyFrameCodec.spdyHeaderBlockEncoder, io.netty.handler.codec.spdy.SpdyFrameCodec.validateHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handlerAdded(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.handler.codec.ByteToMessageDecoder.handlerAdded, io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.closeFuture, io.netty.handler.codec.spdy.SpdyFrameCodec$1.<init>, io.netty.channel.ChannelFuture.addListener
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyFrameCodec.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.spdy.SpdyFrameDecoder.decode
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyFrameCodec.spdyFrameDecoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelReadComplete(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.config, io.netty.channel.ChannelConfig.isAutoRead, io.netty.channel.ChannelHandlerContext.read, io.netty.handler.codec.ByteToMessageDecoder.channelReadComplete
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyFrameCodec.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void bind(io.netty.channel.ChannelHandlerContext arg0, java.net.SocketAddress arg1, io.netty.channel.ChannelPromise arg2) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.bind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void connect(io.netty.channel.ChannelHandlerContext arg0, java.net.SocketAddress arg1, java.net.SocketAddress arg2, io.netty.channel.ChannelPromise arg3) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.connect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void disconnect(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.ChannelPromise arg1) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.disconnect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.ChannelPromise arg1) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void deregister(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.ChannelPromise arg1) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.deregister
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void read(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.flush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.channel.ChannelPromise arg2) throws java.lang.Exception {
        // Байткод инструкций: 293
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.alloc, io.netty.handler.codec.spdy.SpdyDataFrame.streamId, io.netty.handler.codec.spdy.SpdyDataFrame.isLast, io.netty.handler.codec.spdy.SpdyDataFrame.content, io.netty.handler.codec.spdy.SpdyFrameEncoder.encodeDataFrame и другие...
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyFrameCodec.spdyFrameEncoder, io.netty.handler.codec.spdy.SpdyFrameCodec.spdyHeaderBlockEncoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void readDataFrame(int arg0, boolean arg1, io.netty.buffer.ByteBuf arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.codec.spdy.DefaultSpdyDataFrame.<init>, io.netty.handler.codec.spdy.SpdyDataFrame.setLast, io.netty.channel.ChannelHandlerContext.fireChannelRead
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyFrameCodec.read, io.netty.handler.codec.spdy.SpdyFrameCodec.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void readSynStreamFrame(int arg0, int arg1, byte arg2, boolean arg3, boolean arg4) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.handler.codec.spdy.DefaultSpdySynStreamFrame.<init>, io.netty.handler.codec.spdy.SpdySynStreamFrame.setLast, io.netty.handler.codec.spdy.SpdySynStreamFrame.setUnidirectional
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyFrameCodec.validateHeaders, io.netty.handler.codec.spdy.SpdyFrameCodec.spdyHeadersFrame
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void readSynReplyFrame(int arg0, boolean arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.spdy.DefaultSpdySynReplyFrame.<init>, io.netty.handler.codec.spdy.SpdySynReplyFrame.setLast
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyFrameCodec.validateHeaders, io.netty.handler.codec.spdy.SpdyFrameCodec.spdyHeadersFrame
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void readRstStreamFrame(int arg0, int arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.spdy.DefaultSpdyRstStreamFrame.<init>, io.netty.channel.ChannelHandlerContext.fireChannelRead
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyFrameCodec.read, io.netty.handler.codec.spdy.SpdyFrameCodec.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void readSettingsFrame(boolean arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.codec.spdy.DefaultSpdySettingsFrame.<init>, io.netty.handler.codec.spdy.SpdySettingsFrame.setClearPreviouslyPersistedSettings
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyFrameCodec.read, io.netty.handler.codec.spdy.SpdyFrameCodec.spdySettingsFrame
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void readSetting(int arg0, int arg1, boolean arg2, boolean arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.spdy.SpdySettingsFrame.setValue
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyFrameCodec.spdySettingsFrame
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void readSettingsEnd() {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.fireChannelRead
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyFrameCodec.read, io.netty.handler.codec.spdy.SpdyFrameCodec.spdySettingsFrame, io.netty.handler.codec.spdy.SpdyFrameCodec.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void readPingFrame(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.codec.spdy.DefaultSpdyPingFrame.<init>, io.netty.channel.ChannelHandlerContext.fireChannelRead
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyFrameCodec.read, io.netty.handler.codec.spdy.SpdyFrameCodec.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void readGoAwayFrame(int arg0, int arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.spdy.DefaultSpdyGoAwayFrame.<init>, io.netty.channel.ChannelHandlerContext.fireChannelRead
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyFrameCodec.read, io.netty.handler.codec.spdy.SpdyFrameCodec.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void readHeadersFrame(int arg0, boolean arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.codec.spdy.DefaultSpdyHeadersFrame.<init>, io.netty.handler.codec.spdy.SpdyHeadersFrame.setLast
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyFrameCodec.validateHeaders, io.netty.handler.codec.spdy.SpdyFrameCodec.spdyHeadersFrame
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void readWindowUpdateFrame(int arg0, int arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.spdy.DefaultSpdyWindowUpdateFrame.<init>, io.netty.channel.ChannelHandlerContext.fireChannelRead
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyFrameCodec.read, io.netty.handler.codec.spdy.SpdyFrameCodec.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void readHeaderBlock(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.alloc, io.netty.handler.codec.spdy.SpdyHeaderBlockDecoder.decode, io.netty.buffer.ByteBuf.release, io.netty.channel.ChannelHandlerContext.fireExceptionCaught
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyFrameCodec.spdyHeaderBlockDecoder, io.netty.handler.codec.spdy.SpdyFrameCodec.ctx, io.netty.handler.codec.spdy.SpdyFrameCodec.spdyHeadersFrame
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void readHeaderBlockEnd() {
        // Байткод инструкций: 36
        // Вызовы методов: io.netty.handler.codec.spdy.SpdyHeaderBlockDecoder.endHeaderBlock, io.netty.channel.ChannelHandlerContext.fireExceptionCaught, io.netty.channel.ChannelHandlerContext.fireChannelRead
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyFrameCodec.spdyHeaderBlockDecoder, io.netty.handler.codec.spdy.SpdyFrameCodec.spdyHeadersFrame, io.netty.handler.codec.spdy.SpdyFrameCodec.ctx, io.netty.handler.codec.spdy.SpdyFrameCodec.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void readFrameError(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.fireExceptionCaught
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyFrameCodec.ctx, io.netty.handler.codec.spdy.SpdyFrameCodec.INVALID_FRAME
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.handler.codec.spdy.SpdyHeaderBlockDecoder access$000(io.netty.handler.codec.spdy.SpdyFrameCodec arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyFrameCodec.spdyHeaderBlockDecoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.codec.spdy.SpdyHeaderBlockEncoder access$100(io.netty.handler.codec.spdy.SpdyFrameCodec arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyFrameCodec.spdyHeaderBlockEncoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
