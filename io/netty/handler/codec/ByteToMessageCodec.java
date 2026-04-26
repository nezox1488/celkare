package io.netty.handler.codec;

// Декомпилировано с демаппингом из: io/netty/handler/codec/ByteToMessageCodec.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class ByteToMessageCodec extends io.netty.channel.ChannelDuplexHandler {

    // ========== ПОЛЯ ==========
    private final io.netty.util.internal.TypeParameterMatcher outboundMsgMatcher;
    private final io.netty.handler.codec.MessageToByteEncoder encoder;
    private final io.netty.handler.codec.ByteToMessageDecoder decoder;

    // ========== МЕТОДЫ ==========

    protected ByteToMessageCodec() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.ByteToMessageCodec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected ByteToMessageCodec(java.lang.Class arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.ByteToMessageCodec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected ByteToMessageCodec(boolean arg0) {
        // Байткод инструкций: 24
        // Строковые константы: "I"
        // Вызовы методов: io.netty.channel.ChannelDuplexHandler.<init>, io.netty.handler.codec.ByteToMessageCodec$1.<init>, io.netty.handler.codec.ByteToMessageCodec.ensureNotSharable, io.netty.util.internal.TypeParameterMatcher.find, io.netty.handler.codec.ByteToMessageCodec$Encoder.<init>
        // Доступ к полям: io.netty.handler.codec.ByteToMessageCodec.decoder, io.netty.handler.codec.ByteToMessageCodec.outboundMsgMatcher, io.netty.handler.codec.ByteToMessageCodec.encoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected ByteToMessageCodec(java.lang.Class arg0, boolean arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.channel.ChannelDuplexHandler.<init>, io.netty.handler.codec.ByteToMessageCodec$1.<init>, io.netty.handler.codec.ByteToMessageCodec.ensureNotSharable, io.netty.util.internal.TypeParameterMatcher.get, io.netty.handler.codec.ByteToMessageCodec$Encoder.<init>
        // Доступ к полям: io.netty.handler.codec.ByteToMessageCodec.decoder, io.netty.handler.codec.ByteToMessageCodec.outboundMsgMatcher, io.netty.handler.codec.ByteToMessageCodec.encoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean acceptOutboundMessage(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.internal.TypeParameterMatcher.match
        // Доступ к полям: io.netty.handler.codec.ByteToMessageCodec.outboundMsgMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void channelRead(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.ByteToMessageDecoder.channelRead
        // Доступ к полям: io.netty.handler.codec.ByteToMessageCodec.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.channel.ChannelPromise arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.MessageToByteEncoder.write
        // Доступ к полям: io.netty.handler.codec.ByteToMessageCodec.encoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelReadComplete(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.ByteToMessageDecoder.channelReadComplete
        // Доступ к полям: io.netty.handler.codec.ByteToMessageCodec.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelInactive(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.ByteToMessageDecoder.channelInactive
        // Доступ к полям: io.netty.handler.codec.ByteToMessageCodec.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handlerAdded(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.handler.codec.ByteToMessageDecoder.handlerAdded, io.netty.handler.codec.MessageToByteEncoder.handlerAdded
        // Доступ к полям: io.netty.handler.codec.ByteToMessageCodec.decoder, io.netty.handler.codec.ByteToMessageCodec.encoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handlerRemoved(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.handler.codec.ByteToMessageDecoder.handlerRemoved, io.netty.handler.codec.MessageToByteEncoder.handlerRemoved
        // Доступ к полям: io.netty.handler.codec.ByteToMessageCodec.decoder, io.netty.handler.codec.ByteToMessageCodec.encoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.buffer.ByteBuf arg2) throws java.lang.Exception;

    protected abstract void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception;

    protected void decodeLast(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.ByteBuf.isReadable, io.netty.handler.codec.ByteToMessageCodec.decode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
