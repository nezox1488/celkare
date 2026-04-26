package io.netty.handler.codec.marshalling;

// Декомпилировано с демаппингом из: io/netty/handler/codec/marshalling/CompatibleMarshallingDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class CompatibleMarshallingDecoder extends io.netty.handler.codec.ReplayingDecoder {

    // ========== ПОЛЯ ==========
    protected final io.netty.handler.codec.marshalling.UnmarshallerProvider provider;
    protected final int maxObjectSize;
    private boolean discardingTooLongFrame;

    // ========== МЕТОДЫ ==========

    public CompatibleMarshallingDecoder(io.netty.handler.codec.marshalling.UnmarshallerProvider arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoder.<init>
        // Доступ к полям: io.netty.handler.codec.marshalling.CompatibleMarshallingDecoder.provider, io.netty.handler.codec.marshalling.CompatibleMarshallingDecoder.maxObjectSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 69
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.handler.codec.marshalling.CompatibleMarshallingDecoder.actualReadableBytes, io.netty.buffer.ByteBuf.skipBytes, io.netty.handler.codec.marshalling.CompatibleMarshallingDecoder.checkpoint, io.netty.handler.codec.marshalling.UnmarshallerProvider.getUnmarshaller, io.netty.handler.codec.marshalling.ChannelBufferByteInput.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.marshalling.CompatibleMarshallingDecoder.discardingTooLongFrame, io.netty.handler.codec.marshalling.CompatibleMarshallingDecoder.provider, io.netty.handler.codec.marshalling.CompatibleMarshallingDecoder.maxObjectSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decodeLast(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 24
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.getByte, io.netty.buffer.ByteBuf.skipBytes, io.netty.handler.codec.marshalling.CompatibleMarshallingDecoder.decode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void exceptionCaught(io.netty.channel.ChannelHandlerContext arg0, java.lang.Throwable arg1) throws java.lang.Exception {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.close, io.netty.handler.codec.ReplayingDecoder.exceptionCaught
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
