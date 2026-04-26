package io.netty.handler.codec;

// Декомпилировано с демаппингом из: io/netty/handler/codec/MessageToMessageDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class MessageToMessageDecoder extends io.netty.channel.ChannelInboundHandlerAdapter {

    // ========== ПОЛЯ ==========
    private final io.netty.util.internal.TypeParameterMatcher matcher;

    // ========== МЕТОДЫ ==========

    protected MessageToMessageDecoder() {
        // Байткод инструкций: 9
        // Строковые константы: "I"
        // Вызовы методов: io.netty.channel.ChannelInboundHandlerAdapter.<init>, io.netty.util.internal.TypeParameterMatcher.find
        // Доступ к полям: io.netty.handler.codec.MessageToMessageDecoder.matcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected MessageToMessageDecoder(java.lang.Class arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.ChannelInboundHandlerAdapter.<init>, io.netty.util.internal.TypeParameterMatcher.get
        // Доступ к полям: io.netty.handler.codec.MessageToMessageDecoder.matcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean acceptInboundMessage(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.internal.TypeParameterMatcher.match
        // Доступ к полям: io.netty.handler.codec.MessageToMessageDecoder.matcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void channelRead(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 95
        // Вызовы методов: io.netty.handler.codec.CodecOutputList.newInstance, io.netty.handler.codec.MessageToMessageDecoder.acceptInboundMessage, io.netty.handler.codec.MessageToMessageDecoder.decode, io.netty.util.ReferenceCountUtil.release, io.netty.handler.codec.CodecOutputList.add и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void decode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception;

}
