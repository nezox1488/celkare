package io.netty.handler.codec.http.websocketx;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/websocketx/Utf8FrameValidator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Utf8FrameValidator extends io.netty.channel.ChannelInboundHandlerAdapter {

    // ========== ПОЛЯ ==========
    private int fragmentedFramesCount;
    private io.netty.handler.codec.http.websocketx.Utf8Validator utf8Validator;

    // ========== МЕТОДЫ ==========

    public Utf8FrameValidator() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.ChannelInboundHandlerAdapter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelRead(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 75
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketFrame.isFinalFragment, io.netty.handler.codec.http.websocketx.Utf8Validator.isChecking, io.netty.handler.codec.http.websocketx.WebSocketFrame.content, io.netty.handler.codec.http.websocketx.Utf8FrameValidator.checkUTF8String, io.netty.handler.codec.http.websocketx.Utf8Validator.finish и другие...
        // Доступ к полям: io.netty.handler.codec.http.websocketx.Utf8FrameValidator.fragmentedFramesCount, io.netty.handler.codec.http.websocketx.Utf8FrameValidator.utf8Validator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkUTF8String(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: io.netty.handler.codec.http.websocketx.Utf8Validator.<init>, io.netty.handler.codec.http.websocketx.Utf8Validator.check, io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.isActive, io.netty.channel.ChannelHandlerContext.writeAndFlush
        // Доступ к полям: io.netty.handler.codec.http.websocketx.Utf8FrameValidator.utf8Validator, io.netty.buffer.Unpooled.EMPTY_BUFFER, io.netty.channel.ChannelFutureListener.CLOSE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
