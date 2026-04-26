package io.netty.handler.codec;

// Декомпилировано с демаппингом из: io/netty/handler/codec/MessageToMessageEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class MessageToMessageEncoder extends io.netty.channel.ChannelOutboundHandlerAdapter {

    // ========== ПОЛЯ ==========
    private final io.netty.util.internal.TypeParameterMatcher matcher;

    // ========== МЕТОДЫ ==========

    protected MessageToMessageEncoder() {
        // Байткод инструкций: 9
        // Строковые константы: "I"
        // Вызовы методов: io.netty.channel.ChannelOutboundHandlerAdapter.<init>, io.netty.util.internal.TypeParameterMatcher.find
        // Доступ к полям: io.netty.handler.codec.MessageToMessageEncoder.matcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected MessageToMessageEncoder(java.lang.Class arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.ChannelOutboundHandlerAdapter.<init>, io.netty.util.internal.TypeParameterMatcher.get
        // Доступ к полям: io.netty.handler.codec.MessageToMessageEncoder.matcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean acceptOutboundMessage(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.internal.TypeParameterMatcher.match
        // Доступ к полям: io.netty.handler.codec.MessageToMessageEncoder.matcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void write(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.channel.ChannelPromise arg2) throws java.lang.Exception {
        // Байткод инструкций: 216
        // Строковые константы: " must produce at least one mes..."
        // Вызовы методов: io.netty.handler.codec.MessageToMessageEncoder.acceptOutboundMessage, io.netty.handler.codec.CodecOutputList.newInstance, io.netty.handler.codec.MessageToMessageEncoder.encode, io.netty.util.ReferenceCountUtil.release, io.netty.handler.codec.CodecOutputList.isEmpty и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception;

}
