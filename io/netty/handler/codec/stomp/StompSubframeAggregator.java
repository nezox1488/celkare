package io.netty.handler.codec.stomp;

// Декомпилировано с демаппингом из: io/netty/handler/codec/stomp/StompSubframeAggregator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class StompSubframeAggregator extends io.netty.handler.codec.MessageAggregator {

    // ========== МЕТОДЫ ==========

    public StompSubframeAggregator(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.MessageAggregator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean isStartMessage(io.netty.handler.codec.stomp.StompSubframe arg0) throws java.lang.Exception {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isContentMessage(io.netty.handler.codec.stomp.StompSubframe arg0) throws java.lang.Exception {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isLastContentMessage(io.netty.handler.codec.stomp.StompContentSubframe arg0) throws java.lang.Exception {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isAggregated(io.netty.handler.codec.stomp.StompSubframe arg0) throws java.lang.Exception {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isContentLengthInvalid(io.netty.handler.codec.stomp.StompHeadersSubframe arg0, int arg1) {
        // Байткод инструкций: 16
        // Числовые константы: 2147483647, -1
        // Вызовы методов: io.netty.handler.codec.stomp.StompHeadersSubframe.headers, io.netty.handler.codec.stomp.StompHeaders.getLong, java.lang.Math.min
        // Доступ к полям: io.netty.handler.codec.stomp.StompHeaders.CONTENT_LENGTH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.lang.Object newContinueResponse(io.netty.handler.codec.stomp.StompHeadersSubframe arg0, int arg1, io.netty.channel.ChannelPipeline arg2) {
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

    protected io.netty.handler.codec.stomp.StompFrame beginAggregation(io.netty.handler.codec.stomp.StompHeadersSubframe arg0, io.netty.buffer.ByteBuf arg1) throws java.lang.Exception {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.stomp.StompHeadersSubframe.command, io.netty.handler.codec.stomp.DefaultStompFrame.<init>, io.netty.handler.codec.stomp.StompFrame.headers, io.netty.handler.codec.stomp.StompHeadersSubframe.headers, io.netty.handler.codec.stomp.StompHeaders.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.buffer.ByteBufHolder beginAggregation(java.lang.Object arg0, io.netty.buffer.ByteBuf arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.stomp.StompSubframeAggregator.beginAggregation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object newContinueResponse(java.lang.Object arg0, int arg1, io.netty.channel.ChannelPipeline arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.stomp.StompSubframeAggregator.newContinueResponse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean isContentLengthInvalid(java.lang.Object arg0, int arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.stomp.StompSubframeAggregator.isContentLengthInvalid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isAggregated(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.stomp.StompSubframeAggregator.isAggregated
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isLastContentMessage(io.netty.buffer.ByteBufHolder arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.stomp.StompSubframeAggregator.isLastContentMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isContentMessage(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.stomp.StompSubframeAggregator.isContentMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isStartMessage(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.stomp.StompSubframeAggregator.isStartMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
