package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/SimpleChannelInboundHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class SimpleChannelInboundHandler extends io.netty.channel.ChannelInboundHandlerAdapter {

    // ========== ПОЛЯ ==========
    private final io.netty.util.internal.TypeParameterMatcher matcher;
    private final boolean autoRelease;

    // ========== МЕТОДЫ ==========

    protected SimpleChannelInboundHandler() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.SimpleChannelInboundHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected SimpleChannelInboundHandler(boolean arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "I"
        // Вызовы методов: io.netty.channel.ChannelInboundHandlerAdapter.<init>, io.netty.util.internal.TypeParameterMatcher.find
        // Доступ к полям: io.netty.channel.SimpleChannelInboundHandler.matcher, io.netty.channel.SimpleChannelInboundHandler.autoRelease
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected SimpleChannelInboundHandler(java.lang.Class arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.SimpleChannelInboundHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected SimpleChannelInboundHandler(java.lang.Class arg0, boolean arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.ChannelInboundHandlerAdapter.<init>, io.netty.util.internal.TypeParameterMatcher.get
        // Доступ к полям: io.netty.channel.SimpleChannelInboundHandler.matcher, io.netty.channel.SimpleChannelInboundHandler.autoRelease
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean acceptInboundMessage(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.internal.TypeParameterMatcher.match
        // Доступ к полям: io.netty.channel.SimpleChannelInboundHandler.matcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void channelRead(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 47
        // Вызовы методов: io.netty.channel.SimpleChannelInboundHandler.acceptInboundMessage, io.netty.channel.SimpleChannelInboundHandler.channelRead0, io.netty.channel.ChannelHandlerContext.fireChannelRead, io.netty.util.ReferenceCountUtil.release
        // Доступ к полям: io.netty.channel.SimpleChannelInboundHandler.autoRelease
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void channelRead0(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1) throws java.lang.Exception;

}
