package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/HttpObjectAggregator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class HttpObjectAggregator extends io.netty.handler.codec.MessageAggregator {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final io.netty.handler.codec.http.FullHttpResponse CONTINUE;
    private static final io.netty.handler.codec.http.FullHttpResponse EXPECTATION_FAILED;
    private static final io.netty.handler.codec.http.FullHttpResponse TOO_LARGE_CLOSE;
    private static final io.netty.handler.codec.http.FullHttpResponse TOO_LARGE;
    private final boolean closeOnExpectationFailed;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public HttpObjectAggregator(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectAggregator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpObjectAggregator(int arg0, boolean arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.MessageAggregator.<init>
        // Доступ к полям: io.netty.handler.codec.http.HttpObjectAggregator.closeOnExpectationFailed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean isStartMessage(io.netty.handler.codec.http.HttpObject arg0) throws java.lang.Exception {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isContentMessage(io.netty.handler.codec.http.HttpObject arg0) throws java.lang.Exception {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isLastContentMessage(io.netty.handler.codec.http.HttpContent arg0) throws java.lang.Exception {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isAggregated(io.netty.handler.codec.http.HttpObject arg0) throws java.lang.Exception {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isContentLengthInvalid(io.netty.handler.codec.http.HttpMessage arg0, int arg1) {
        // Байткод инструкций: 18
        // Числовые константы: -1
        // Вызовы методов: io.netty.handler.codec.http.HttpUtil.getContentLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.lang.Object continueResponse(io.netty.handler.codec.http.HttpMessage arg0, int arg1, io.netty.channel.ChannelPipeline arg2) {
        // Байткод инструкций: 35
        // Числовые константы: -1
        // Вызовы методов: io.netty.handler.codec.http.HttpUtil.isUnsupportedExpectation, io.netty.channel.ChannelPipeline.fireUserEventTriggered, io.netty.handler.codec.http.FullHttpResponse.retainedDuplicate, io.netty.handler.codec.http.HttpUtil.is100ContinueExpected, io.netty.handler.codec.http.HttpUtil.getContentLength
        // Доступ к полям: io.netty.handler.codec.http.HttpExpectationFailedEvent.INSTANCE, io.netty.handler.codec.http.HttpObjectAggregator.EXPECTATION_FAILED, io.netty.handler.codec.http.HttpObjectAggregator.CONTINUE, io.netty.handler.codec.http.HttpObjectAggregator.TOO_LARGE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object newContinueResponse(io.netty.handler.codec.http.HttpMessage arg0, int arg1, io.netty.channel.ChannelPipeline arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectAggregator.continueResponse, io.netty.handler.codec.http.HttpMessage.headers, io.netty.handler.codec.http.HttpHeaders.remove
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderNames.EXPECT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean closeAfterContinueResponse(java.lang.Object arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectAggregator.ignoreContentAfterContinueResponse
        // Доступ к полям: io.netty.handler.codec.http.HttpObjectAggregator.closeOnExpectationFailed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean ignoreContentAfterContinueResponse(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.http.HttpResponse.status, io.netty.handler.codec.http.HttpResponseStatus.codeClass, io.netty.handler.codec.http.HttpStatusClass.equals
        // Доступ к полям: io.netty.handler.codec.http.HttpStatusClass.CLIENT_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected io.netty.handler.codec.http.FullHttpMessage beginAggregation(io.netty.handler.codec.http.HttpMessage arg0, io.netty.buffer.ByteBuf arg1) throws java.lang.Exception {
        // Байткод инструкций: 46
        // Вызовы методов: java.lang.AssertionError.<init>, io.netty.handler.codec.http.HttpUtil.setTransferEncodingChunked, io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpRequest.<init>, io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpResponse.<init>, java.lang.Error.<init>
        // Доступ к полям: io.netty.handler.codec.http.HttpObjectAggregator.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void aggregate(io.netty.handler.codec.http.FullHttpMessage arg0, io.netty.handler.codec.http.HttpContent arg1) throws java.lang.Exception {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.codec.http.LastHttpContent.trailingHeaders, io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.setTrailingHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void finishAggregation(io.netty.handler.codec.http.FullHttpMessage arg0) throws java.lang.Exception {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.codec.http.HttpUtil.isContentLengthSet, io.netty.handler.codec.http.FullHttpMessage.headers, io.netty.handler.codec.http.FullHttpMessage.content, io.netty.buffer.ByteBuf.readableBytes, java.lang.String.valueOf
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderNames.CONTENT_LENGTH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void handleOversizedMessage(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http.HttpMessage arg1) throws java.lang.Exception {
        // Байткод инструкций: 78
        // Строковые константы: "Response entity too large: "
        // Вызовы методов: io.netty.handler.codec.http.HttpUtil.is100ContinueExpected, io.netty.handler.codec.http.HttpUtil.isKeepAlive, io.netty.handler.codec.http.FullHttpResponse.retainedDuplicate, io.netty.channel.ChannelHandlerContext.writeAndFlush, io.netty.handler.codec.http.HttpObjectAggregator$1.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.http.HttpObjectAggregator.TOO_LARGE_CLOSE, io.netty.handler.codec.http.HttpObjectAggregator.TOO_LARGE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void handleOversizedMessage(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectAggregator.handleOversizedMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void finishAggregation(io.netty.buffer.ByteBufHolder arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectAggregator.finishAggregation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void aggregate(io.netty.buffer.ByteBufHolder arg0, io.netty.buffer.ByteBufHolder arg1) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectAggregator.aggregate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.buffer.ByteBufHolder beginAggregation(java.lang.Object arg0, io.netty.buffer.ByteBuf arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectAggregator.beginAggregation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object newContinueResponse(java.lang.Object arg0, int arg1, io.netty.channel.ChannelPipeline arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectAggregator.newContinueResponse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean isContentLengthInvalid(java.lang.Object arg0, int arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectAggregator.isContentLengthInvalid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isAggregated(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectAggregator.isAggregated
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isLastContentMessage(io.netty.buffer.ByteBufHolder arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectAggregator.isLastContentMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isContentMessage(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectAggregator.isContentMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isStartMessage(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectAggregator.isStartMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static io.netty.util.internal.logging.InternalLogger access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.codec.http.HttpObjectAggregator.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
