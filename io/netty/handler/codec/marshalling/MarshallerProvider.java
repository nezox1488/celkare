package io.netty.handler.codec.marshalling;

// Декомпилировано с демаппингом из: io/netty/handler/codec/marshalling/MarshallerProvider.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface MarshallerProvider {

    // ========== МЕТОДЫ ==========

    public abstract org.jboss.marshalling.Marshaller getMarshaller(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception;

}
