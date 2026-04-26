package io.netty.handler.stream;

// Декомпилировано с демаппингом из: io/netty/handler/stream/ChunkedInput.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface ChunkedInput {

    // ========== МЕТОДЫ ==========

    public abstract boolean isEndOfInput() throws java.lang.Exception;

    public abstract void close() throws java.lang.Exception;

    public abstract java.lang.Object readChunk(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception;

    public abstract java.lang.Object readChunk(io.netty.buffer.ByteBufAllocator arg0) throws java.lang.Exception;

    public abstract long length();

    public abstract long progress();

}
