package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2ConnectionHandler$PrefaceDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class Http2ConnectionHandler$PrefaceDecoder extends io.netty.handler.codec.http2.Http2ConnectionHandler$BaseDecoder {

    // ========== ПОЛЯ ==========
    private io.netty.buffer.ByteBuf clientPrefaceString;
    private boolean prefaceSent;
    final io.netty.handler.codec.http2.Http2ConnectionHandler this$0;

    // ========== МЕТОДЫ ==========

    public Http2ConnectionHandler$PrefaceDecoder(io.netty.handler.codec.http2.Http2ConnectionHandler arg0, io.netty.channel.ChannelHandlerContext arg1) throws java.lang.Exception {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionHandler$BaseDecoder.<init>, io.netty.handler.codec.http2.Http2ConnectionHandler.access$100, io.netty.handler.codec.http2.Http2ConnectionEncoder.connection, io.netty.handler.codec.http2.Http2ConnectionHandler.access$200, io.netty.handler.codec.http2.Http2ConnectionHandler$PrefaceDecoder.sendPreface
        // Доступ к полям: io.netty.handler.codec.http2.Http2ConnectionHandler$PrefaceDecoder.this$0, io.netty.handler.codec.http2.Http2ConnectionHandler$PrefaceDecoder.clientPrefaceString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean prefaceSent() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2ConnectionHandler$PrefaceDecoder.prefaceSent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 42
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.isActive, io.netty.handler.codec.http2.Http2ConnectionHandler$PrefaceDecoder.readClientPrefaceString, io.netty.handler.codec.http2.Http2ConnectionHandler$PrefaceDecoder.verifyFirstFrameIsSettings, io.netty.handler.codec.http2.Http2ConnectionHandler$FrameDecoder.<init>
        // Доступ к полям: io.netty.handler.codec.http2.Http2ConnectionHandler$PrefaceDecoder.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelActive(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionHandler$PrefaceDecoder.sendPreface
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelInactive(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionHandler$PrefaceDecoder.cleanup, io.netty.handler.codec.http2.Http2ConnectionHandler$BaseDecoder.channelInactive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handlerRemoved(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionHandler$PrefaceDecoder.cleanup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void cleanup() {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.buffer.ByteBuf.release
        // Доступ к полям: io.netty.handler.codec.http2.Http2ConnectionHandler$PrefaceDecoder.clientPrefaceString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean readClientPrefaceString(io.netty.buffer.ByteBuf arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 113
        // Строковые константы: "Unexpected HTTP/1.x request: %...", "HTTP/2 client preface string m..."
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, java.lang.Math.min, io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBufUtil.equals, io.netty.handler.codec.http2.Http2ConnectionHandler.access$500 и другие...
        // Доступ к полям: io.netty.handler.codec.http2.Http2ConnectionHandler$PrefaceDecoder.clientPrefaceString, io.netty.util.CharsetUtil.US_ASCII, io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean verifyFirstFrameIsSettings(io.netty.buffer.ByteBuf arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 46
        // Строковые константы: "First received frame was not S..."
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.getUnsignedByte, io.netty.buffer.ByteBufUtil.hexDump, io.netty.handler.codec.http2.Http2Exception.connectionError
        // Доступ к полям: io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void sendPreface(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 55
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.isActive, io.netty.handler.codec.http2.Http2ConnectionHandler.connection, io.netty.handler.codec.http2.Http2Connection.isServer, io.netty.handler.codec.http2.Http2CodecUtil.connectionPrefaceBuf и другие...
        // Доступ к полям: io.netty.handler.codec.http2.Http2ConnectionHandler$PrefaceDecoder.prefaceSent, io.netty.handler.codec.http2.Http2ConnectionHandler$PrefaceDecoder.this$0, io.netty.channel.ChannelFutureListener.CLOSE_ON_FAILURE, io.netty.handler.codec.http2.Http2ConnectionPrefaceAndSettingsFrameWrittenEvent.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
