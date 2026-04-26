package io.netty.handler.codec.sctp;

// Декомпилировано с демаппингом из: io/netty/handler/codec/sctp/SctpOutboundByteStreamHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class SctpOutboundByteStreamHandler extends io.netty.handler.codec.MessageToMessageEncoder {

    // ========== ПОЛЯ ==========
    private final int streamIdentifier;
    private final int protocolIdentifier;
    private final boolean unordered;

    // ========== МЕТОДЫ ==========

    public SctpOutboundByteStreamHandler(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.sctp.SctpOutboundByteStreamHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SctpOutboundByteStreamHandler(int arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.codec.MessageToMessageEncoder.<init>
        // Доступ к полям: io.netty.handler.codec.sctp.SctpOutboundByteStreamHandler.streamIdentifier, io.netty.handler.codec.sctp.SctpOutboundByteStreamHandler.protocolIdentifier, io.netty.handler.codec.sctp.SctpOutboundByteStreamHandler.unordered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.buffer.ByteBuf.retain, io.netty.channel.sctp.SctpMessage.<init>, java.util.List.add
        // Доступ к полям: io.netty.handler.codec.sctp.SctpOutboundByteStreamHandler.protocolIdentifier, io.netty.handler.codec.sctp.SctpOutboundByteStreamHandler.streamIdentifier, io.netty.handler.codec.sctp.SctpOutboundByteStreamHandler.unordered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.sctp.SctpOutboundByteStreamHandler.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
