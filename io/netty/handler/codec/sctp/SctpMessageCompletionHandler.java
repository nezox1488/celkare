package io.netty.handler.codec.sctp;

// Декомпилировано с демаппингом из: io/netty/handler/codec/sctp/SctpMessageCompletionHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class SctpMessageCompletionHandler extends io.netty.handler.codec.MessageToMessageDecoder {

    // ========== ПОЛЯ ==========
    private final java.util.Map fragments;

    // ========== МЕТОДЫ ==========

    public SctpMessageCompletionHandler() {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.MessageToMessageDecoder.<init>, java.util.HashMap.<init>
        // Доступ к полям: io.netty.handler.codec.sctp.SctpMessageCompletionHandler.fragments
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.sctp.SctpMessage arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 103
        // Вызовы методов: io.netty.channel.sctp.SctpMessage.content, io.netty.channel.sctp.SctpMessage.protocolIdentifier, io.netty.channel.sctp.SctpMessage.streamIdentifier, io.netty.channel.sctp.SctpMessage.isComplete, io.netty.channel.sctp.SctpMessage.isUnordered и другие...
        // Доступ к полям: io.netty.handler.codec.sctp.SctpMessageCompletionHandler.fragments, io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handlerRemoved(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.Map.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, io.netty.buffer.ByteBuf.release
        // Доступ к полям: io.netty.handler.codec.sctp.SctpMessageCompletionHandler.fragments
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.sctp.SctpMessageCompletionHandler.decode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
