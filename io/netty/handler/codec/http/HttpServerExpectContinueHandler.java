package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/HttpServerExpectContinueHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class HttpServerExpectContinueHandler extends io.netty.channel.ChannelInboundHandlerAdapter {

    // ========== ПОЛЯ ==========
    private static final io.netty.handler.codec.http.FullHttpResponse EXPECTATION_FAILED;
    private static final io.netty.handler.codec.http.FullHttpResponse ACCEPT;

    // ========== МЕТОДЫ ==========

    public HttpServerExpectContinueHandler() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.ChannelInboundHandlerAdapter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.handler.codec.http.HttpResponse acceptMessage(io.netty.handler.codec.http.HttpRequest arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.FullHttpResponse.retainedDuplicate
        // Доступ к полям: io.netty.handler.codec.http.HttpServerExpectContinueHandler.ACCEPT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.handler.codec.http.HttpResponse rejectResponse(io.netty.handler.codec.http.HttpRequest arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.FullHttpResponse.retainedDuplicate
        // Доступ к полям: io.netty.handler.codec.http.HttpServerExpectContinueHandler.EXPECTATION_FAILED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void channelRead(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 47
        // Вызовы методов: io.netty.handler.codec.http.HttpUtil.is100ContinueExpected, io.netty.handler.codec.http.HttpServerExpectContinueHandler.acceptMessage, io.netty.handler.codec.http.HttpServerExpectContinueHandler.rejectResponse, io.netty.util.ReferenceCountUtil.release, io.netty.channel.ChannelHandlerContext.writeAndFlush
        // Доступ к полям: io.netty.channel.ChannelFutureListener.CLOSE_ON_FAILURE, io.netty.handler.codec.http.HttpHeaderNames.EXPECT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
