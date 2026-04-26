package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/DefaultChannelHandlerContext.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class DefaultChannelHandlerContext extends io.netty.channel.AbstractChannelHandlerContext {

    // ========== ПОЛЯ ==========
    private final io.netty.channel.ChannelHandler handler;

    // ========== МЕТОДЫ ==========

    DefaultChannelHandlerContext(io.netty.channel.DefaultChannelPipeline arg0, io.netty.util.concurrent.EventExecutor arg1, java.lang.String arg2, io.netty.channel.ChannelHandler arg3) {
        // Байткод инструкций: 21
        // Строковые константы: "handler"
        // Вызовы методов: io.netty.channel.DefaultChannelHandlerContext.isInbound, io.netty.channel.DefaultChannelHandlerContext.isOutbound, io.netty.channel.AbstractChannelHandlerContext.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.channel.DefaultChannelHandlerContext.handler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.ChannelHandler handler() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.DefaultChannelHandlerContext.handler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isInbound(io.netty.channel.ChannelHandler arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isOutbound(io.netty.channel.ChannelHandler arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
