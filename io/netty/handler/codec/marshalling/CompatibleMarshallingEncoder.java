package io.netty.handler.codec.marshalling;

// Декомпилировано с демаппингом из: io/netty/handler/codec/marshalling/CompatibleMarshallingEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class CompatibleMarshallingEncoder extends io.netty.handler.codec.MessageToByteEncoder {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.marshalling.MarshallerProvider provider;

    // ========== МЕТОДЫ ==========

    public CompatibleMarshallingEncoder(io.netty.handler.codec.marshalling.MarshallerProvider arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.MessageToByteEncoder.<init>
        // Доступ к полям: io.netty.handler.codec.marshalling.CompatibleMarshallingEncoder.provider
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.buffer.ByteBuf arg2) throws java.lang.Exception {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.codec.marshalling.MarshallerProvider.getMarshaller, io.netty.handler.codec.marshalling.ChannelBufferByteOutput.<init>, org.jboss.marshalling.Marshaller.start, org.jboss.marshalling.Marshaller.writeObject, org.jboss.marshalling.Marshaller.finish
        // Доступ к полям: io.netty.handler.codec.marshalling.CompatibleMarshallingEncoder.provider
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
