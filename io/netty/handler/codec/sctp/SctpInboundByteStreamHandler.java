package io.netty.handler.codec.sctp;

// Декомпилировано с демаппингом из: io/netty/handler/codec/sctp/SctpInboundByteStreamHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class SctpInboundByteStreamHandler extends io.netty.handler.codec.MessageToMessageDecoder {

    // ========== ПОЛЯ ==========
    private final int protocolIdentifier;
    private final int streamIdentifier;

    // ========== МЕТОДЫ ==========

    public SctpInboundByteStreamHandler(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.MessageToMessageDecoder.<init>
        // Доступ к полям: io.netty.handler.codec.sctp.SctpInboundByteStreamHandler.protocolIdentifier, io.netty.handler.codec.sctp.SctpInboundByteStreamHandler.streamIdentifier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean acceptInboundMessage(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.codec.MessageToMessageDecoder.acceptInboundMessage, io.netty.handler.codec.sctp.SctpInboundByteStreamHandler.acceptInboundMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean acceptInboundMessage(io.netty.channel.sctp.SctpMessage arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.channel.sctp.SctpMessage.protocolIdentifier, io.netty.channel.sctp.SctpMessage.streamIdentifier
        // Доступ к полям: io.netty.handler.codec.sctp.SctpInboundByteStreamHandler.protocolIdentifier, io.netty.handler.codec.sctp.SctpInboundByteStreamHandler.streamIdentifier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.sctp.SctpMessage arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 24
        // Строковые константы: "Received SctpMessage is not co..."
        // Вызовы методов: io.netty.channel.sctp.SctpMessage.isComplete, java.lang.Class.getSimpleName, java.lang.String.format, io.netty.handler.codec.CodecException.<init>, io.netty.channel.sctp.SctpMessage.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.sctp.SctpInboundByteStreamHandler.decode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
