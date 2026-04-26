package io.netty.handler.timeout;

// Декомпилировано с демаппингом из: io/netty/handler/timeout/ReadTimeoutHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ReadTimeoutHandler extends io.netty.handler.timeout.IdleStateHandler {

    // ========== ПОЛЯ ==========
    private boolean closed;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public ReadTimeoutHandler(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.timeout.ReadTimeoutHandler.<init>
        // Доступ к полям: java.util.concurrent.TimeUnit.SECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReadTimeoutHandler(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.timeout.IdleStateHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void channelIdle(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.timeout.IdleStateEvent arg1) throws java.lang.Exception {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.timeout.IdleStateEvent.state, java.lang.AssertionError.<init>, io.netty.handler.timeout.ReadTimeoutHandler.readTimedOut
        // Доступ к полям: io.netty.handler.timeout.ReadTimeoutHandler.$assertionsDisabled, io.netty.handler.timeout.IdleState.READER_IDLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void readTimedOut(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.fireExceptionCaught, io.netty.channel.ChannelHandlerContext.close
        // Доступ к полям: io.netty.handler.timeout.ReadTimeoutHandler.closed, io.netty.handler.timeout.ReadTimeoutException.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
