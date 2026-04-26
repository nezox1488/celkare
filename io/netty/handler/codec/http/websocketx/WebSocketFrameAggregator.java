package io.netty.handler.codec.http.websocketx;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/websocketx/WebSocketFrameAggregator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class WebSocketFrameAggregator extends io.netty.handler.codec.MessageAggregator {

    // ========== МЕТОДЫ ==========

    public WebSocketFrameAggregator(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.MessageAggregator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean isStartMessage(io.netty.handler.codec.http.websocketx.WebSocketFrame arg0) throws java.lang.Exception {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isContentMessage(io.netty.handler.codec.http.websocketx.WebSocketFrame arg0) throws java.lang.Exception {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isLastContentMessage(io.netty.handler.codec.http.websocketx.ContinuationWebSocketFrame arg0) throws java.lang.Exception {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketFrameAggregator.isContentMessage, io.netty.handler.codec.http.websocketx.ContinuationWebSocketFrame.isFinalFragment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isAggregated(io.netty.handler.codec.http.websocketx.WebSocketFrame arg0) throws java.lang.Exception {
        // Байткод инструкций: 28
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketFrame.isFinalFragment, io.netty.handler.codec.http.websocketx.WebSocketFrameAggregator.isContentMessage, io.netty.handler.codec.http.websocketx.WebSocketFrameAggregator.isStartMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isContentLengthInvalid(io.netty.handler.codec.http.websocketx.WebSocketFrame arg0, int arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.lang.Object newContinueResponse(io.netty.handler.codec.http.websocketx.WebSocketFrame arg0, int arg1, io.netty.channel.ChannelPipeline arg2) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean closeAfterContinueResponse(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean ignoreContentAfterContinueResponse(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected io.netty.handler.codec.http.websocketx.WebSocketFrame beginAggregation(io.netty.handler.codec.http.websocketx.WebSocketFrame arg0, io.netty.buffer.ByteBuf arg1) throws java.lang.Exception {
        // Байткод инструкций: 28
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketFrame.rsv, io.netty.handler.codec.http.websocketx.TextWebSocketFrame.<init>, io.netty.handler.codec.http.websocketx.BinaryWebSocketFrame.<init>, java.lang.Error.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.buffer.ByteBufHolder beginAggregation(java.lang.Object arg0, io.netty.buffer.ByteBuf arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketFrameAggregator.beginAggregation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object newContinueResponse(java.lang.Object arg0, int arg1, io.netty.channel.ChannelPipeline arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketFrameAggregator.newContinueResponse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean isContentLengthInvalid(java.lang.Object arg0, int arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketFrameAggregator.isContentLengthInvalid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isAggregated(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketFrameAggregator.isAggregated
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isLastContentMessage(io.netty.buffer.ByteBufHolder arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketFrameAggregator.isLastContentMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isContentMessage(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketFrameAggregator.isContentMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isStartMessage(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketFrameAggregator.isStartMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
