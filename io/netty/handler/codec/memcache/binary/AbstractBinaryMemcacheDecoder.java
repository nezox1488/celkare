package io.netty.handler.codec.memcache.binary;

// Декомпилировано с демаппингом из: io/netty/handler/codec/memcache/binary/AbstractBinaryMemcacheDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AbstractBinaryMemcacheDecoder extends io.netty.handler.codec.memcache.AbstractMemcacheObjectDecoder {

    // ========== ПОЛЯ ==========
    public static final int DEFAULT_MAX_CHUNK_SIZE = 8192;
    private final int chunkSize;
    private io.netty.handler.codec.memcache.binary.BinaryMemcacheMessage currentMessage;
    private int alreadyReadChunkSize;
    private io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheDecoder$State state;

    // ========== МЕТОДЫ ==========

    protected AbstractBinaryMemcacheDecoder() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected AbstractBinaryMemcacheDecoder(int arg0) {
        // Байткод инструкций: 24
        // Строковые константы: "chunkSize must be a positive i..."
        // Вызовы методов: io.netty.handler.codec.memcache.AbstractMemcacheObjectDecoder.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheDecoder$State.READ_HEADER, io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheDecoder.state, io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheDecoder.chunkSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 244
        // Строковые константы: "Unknown state reached: "
        // Вызовы методов: io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheDecoder$State.ordinal, io.netty.buffer.ByteBuf.readableBytes, io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheDecoder.resetDecoder, io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheDecoder.decodeHeader, io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheDecoder.invalidMessage и другие...
        // Доступ к полям: io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheDecoder$1.$SwitchMap$io$netty$handler$codec$memcache$binary$AbstractBinaryMemcacheDecoder$State, io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheDecoder.state, io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheDecoder.currentMessage, io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheDecoder$State.READ_EXTRAS, io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheDecoder$State.READ_KEY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private io.netty.handler.codec.memcache.binary.BinaryMemcacheMessage invalidMessage(java.lang.Exception arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheDecoder.buildInvalidMessage, io.netty.handler.codec.DecoderResult.failure, io.netty.handler.codec.memcache.binary.BinaryMemcacheMessage.setDecoderResult
        // Доступ к полям: io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheDecoder$State.BAD_MESSAGE, io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheDecoder.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.handler.codec.memcache.MemcacheContent invalidChunk(java.lang.Exception arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.codec.memcache.DefaultLastMemcacheContent.<init>, io.netty.handler.codec.DecoderResult.failure, io.netty.handler.codec.memcache.MemcacheContent.setDecoderResult
        // Доступ к полям: io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheDecoder$State.BAD_MESSAGE, io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheDecoder.state, io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void channelInactive(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.memcache.AbstractMemcacheObjectDecoder.channelInactive, io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheDecoder.resetDecoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void resetDecoder() {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.memcache.binary.BinaryMemcacheMessage.release
        // Доступ к полям: io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheDecoder.currentMessage, io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheDecoder.alreadyReadChunkSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract io.netty.handler.codec.memcache.binary.BinaryMemcacheMessage decodeHeader(io.netty.buffer.ByteBuf arg0);

    protected abstract io.netty.handler.codec.memcache.binary.BinaryMemcacheMessage buildInvalidMessage();

}
