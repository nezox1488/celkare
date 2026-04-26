package io.netty.handler.codec.marshalling;

// Декомпилировано с демаппингом из: io/netty/handler/codec/marshalling/UnmarshallerProvider.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface UnmarshallerProvider {

    // ========== МЕТОДЫ ==========

    public abstract org.jboss.marshalling.Unmarshaller getUnmarshaller(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception;

}
