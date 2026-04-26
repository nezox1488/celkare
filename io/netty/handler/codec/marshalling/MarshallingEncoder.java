package io.netty.handler.codec.marshalling;

// Декомпилировано с демаппингом из: io/netty/handler/codec/marshalling/MarshallingEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class MarshallingEncoder extends io.netty.handler.codec.MessageToByteEncoder {

    // ========== ПОЛЯ ==========
    private static final byte[] LENGTH_PLACEHOLDER;
    private final io.netty.handler.codec.marshalling.MarshallerProvider provider;

    // ========== МЕТОДЫ ==========

    public MarshallingEncoder(io.netty.handler.codec.marshalling.MarshallerProvider arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.MessageToByteEncoder.<init>
        // Доступ к полям: io.netty.handler.codec.marshalling.MarshallingEncoder.provider
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.buffer.ByteBuf arg2) throws java.lang.Exception {
        // Байткод инструкций: 38
        // Вызовы методов: io.netty.handler.codec.marshalling.MarshallerProvider.getMarshaller, io.netty.buffer.ByteBuf.writerIndex, io.netty.buffer.ByteBuf.writeBytes, io.netty.handler.codec.marshalling.ChannelBufferByteOutput.<init>, org.jboss.marshalling.Marshaller.start
        // Доступ к полям: io.netty.handler.codec.marshalling.MarshallingEncoder.provider, io.netty.handler.codec.marshalling.MarshallingEncoder.LENGTH_PLACEHOLDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
