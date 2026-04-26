package io.netty.handler.codec;

// Декомпилировано с демаппингом из: io/netty/handler/codec/MessageToMessageCodec.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class MessageToMessageCodec extends io.netty.channel.ChannelDuplexHandler {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.MessageToMessageEncoder encoder;
    private final io.netty.handler.codec.MessageToMessageDecoder decoder;
    private final io.netty.util.internal.TypeParameterMatcher inboundMsgMatcher;
    private final io.netty.util.internal.TypeParameterMatcher outboundMsgMatcher;

    // ========== МЕТОДЫ ==========

    protected MessageToMessageCodec() {
        // Байткод инструкций: 27
        // Строковые константы: "INBOUND_IN", "OUTBOUND_IN"
        // Вызовы методов: io.netty.channel.ChannelDuplexHandler.<init>, io.netty.handler.codec.MessageToMessageCodec$1.<init>, io.netty.handler.codec.MessageToMessageCodec$2.<init>, io.netty.util.internal.TypeParameterMatcher.find
        // Доступ к полям: io.netty.handler.codec.MessageToMessageCodec.encoder, io.netty.handler.codec.MessageToMessageCodec.decoder, io.netty.handler.codec.MessageToMessageCodec.inboundMsgMatcher, io.netty.handler.codec.MessageToMessageCodec.outboundMsgMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected MessageToMessageCodec(java.lang.Class arg0, java.lang.Class arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.channel.ChannelDuplexHandler.<init>, io.netty.handler.codec.MessageToMessageCodec$1.<init>, io.netty.handler.codec.MessageToMessageCodec$2.<init>, io.netty.util.internal.TypeParameterMatcher.get
        // Доступ к полям: io.netty.handler.codec.MessageToMessageCodec.encoder, io.netty.handler.codec.MessageToMessageCodec.decoder, io.netty.handler.codec.MessageToMessageCodec.inboundMsgMatcher, io.netty.handler.codec.MessageToMessageCodec.outboundMsgMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelRead(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.MessageToMessageDecoder.channelRead
        // Доступ к полям: io.netty.handler.codec.MessageToMessageCodec.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.channel.ChannelPromise arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.MessageToMessageEncoder.write
        // Доступ к полям: io.netty.handler.codec.MessageToMessageCodec.encoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean acceptInboundMessage(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.internal.TypeParameterMatcher.match
        // Доступ к полям: io.netty.handler.codec.MessageToMessageCodec.inboundMsgMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean acceptOutboundMessage(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.internal.TypeParameterMatcher.match
        // Доступ к полям: io.netty.handler.codec.MessageToMessageCodec.outboundMsgMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected abstract void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception;

    protected abstract void decode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception;

}
