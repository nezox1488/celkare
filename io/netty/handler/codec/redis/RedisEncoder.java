package io.netty.handler.codec.redis;

// Декомпилировано с демаппингом из: io/netty/handler/codec/redis/RedisEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class RedisEncoder extends io.netty.handler.codec.MessageToMessageEncoder {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.redis.RedisMessagePool messagePool;

    // ========== МЕТОДЫ ==========

    public RedisEncoder() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.redis.RedisEncoder.<init>
        // Доступ к полям: io.netty.handler.codec.redis.FixedRedisMessagePool.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RedisEncoder(io.netty.handler.codec.redis.RedisMessagePool arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "messagePool"
        // Вызовы методов: io.netty.handler.codec.MessageToMessageEncoder.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.redis.RedisEncoder.messagePool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.redis.RedisMessage arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.alloc, io.netty.handler.codec.redis.RedisEncoder.writeRedisMessage, io.netty.handler.codec.CodecException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeRedisMessage(io.netty.buffer.ByteBufAllocator arg0, io.netty.handler.codec.redis.RedisMessage arg1, java.util.List arg2) {
        // Байткод инструкций: 109
        // Строковые константы: "unknown message type: "
        // Вызовы методов: io.netty.handler.codec.redis.RedisEncoder.writeInlineCommandMessage, io.netty.handler.codec.redis.RedisEncoder.writeSimpleStringMessage, io.netty.handler.codec.redis.RedisEncoder.writeErrorMessage, io.netty.handler.codec.redis.RedisEncoder.writeIntegerMessage, io.netty.handler.codec.redis.RedisEncoder.writeFullBulkStringMessage и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void writeInlineCommandMessage(io.netty.buffer.ByteBufAllocator arg0, io.netty.handler.codec.redis.InlineCommandRedisMessage arg1, java.util.List arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.redis.InlineCommandRedisMessage.content, io.netty.handler.codec.redis.RedisEncoder.writeString
        // Доступ к полям: io.netty.handler.codec.redis.RedisMessageType.INLINE_COMMAND
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void writeSimpleStringMessage(io.netty.buffer.ByteBufAllocator arg0, io.netty.handler.codec.redis.SimpleStringRedisMessage arg1, java.util.List arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.redis.SimpleStringRedisMessage.content, io.netty.handler.codec.redis.RedisEncoder.writeString
        // Доступ к полям: io.netty.handler.codec.redis.RedisMessageType.SIMPLE_STRING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void writeErrorMessage(io.netty.buffer.ByteBufAllocator arg0, io.netty.handler.codec.redis.ErrorRedisMessage arg1, java.util.List arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.redis.ErrorRedisMessage.content, io.netty.handler.codec.redis.RedisEncoder.writeString
        // Доступ к полям: io.netty.handler.codec.redis.RedisMessageType.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void writeString(io.netty.buffer.ByteBufAllocator arg0, io.netty.handler.codec.redis.RedisMessageType arg1, java.lang.String arg2, java.util.List arg3) {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.handler.codec.redis.RedisMessageType.length, io.netty.buffer.ByteBufUtil.utf8MaxBytes, io.netty.buffer.ByteBufAllocator.ioBuffer, io.netty.handler.codec.redis.RedisMessageType.writeTo, io.netty.buffer.ByteBufUtil.writeUtf8
        // Доступ к полям: io.netty.handler.codec.redis.RedisConstants.EOL_SHORT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeIntegerMessage(io.netty.buffer.ByteBufAllocator arg0, io.netty.handler.codec.redis.IntegerRedisMessage arg1, java.util.List arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.buffer.ByteBufAllocator.ioBuffer, io.netty.handler.codec.redis.RedisMessageType.writeTo, io.netty.handler.codec.redis.IntegerRedisMessage.value, io.netty.handler.codec.redis.RedisEncoder.numberToBytes, io.netty.buffer.ByteBuf.writeBytes
        // Доступ к полям: io.netty.handler.codec.redis.RedisMessageType.INTEGER, io.netty.handler.codec.redis.RedisConstants.EOL_SHORT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeBulkStringHeader(io.netty.buffer.ByteBufAllocator arg0, io.netty.handler.codec.redis.BulkStringHeaderRedisMessage arg1, java.util.List arg2) {
        // Байткод инструкций: 43
        // Вызовы методов: io.netty.handler.codec.redis.BulkStringHeaderRedisMessage.isNull, io.netty.buffer.ByteBufAllocator.ioBuffer, io.netty.handler.codec.redis.RedisMessageType.writeTo, io.netty.buffer.ByteBuf.writeShort, io.netty.handler.codec.redis.BulkStringHeaderRedisMessage.bulkStringLength
        // Доступ к полям: io.netty.handler.codec.redis.RedisMessageType.BULK_STRING, io.netty.handler.codec.redis.RedisConstants.NULL_SHORT, io.netty.handler.codec.redis.RedisConstants.EOL_SHORT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void writeBulkStringContent(io.netty.buffer.ByteBufAllocator arg0, io.netty.handler.codec.redis.BulkStringRedisContent arg1, java.util.List arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.codec.redis.BulkStringRedisContent.content, io.netty.buffer.ByteBuf.retain, java.util.List.add, io.netty.buffer.ByteBufAllocator.ioBuffer, io.netty.buffer.ByteBuf.writeShort
        // Доступ к полям: io.netty.handler.codec.redis.RedisConstants.EOL_SHORT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeFullBulkStringMessage(io.netty.buffer.ByteBufAllocator arg0, io.netty.handler.codec.redis.FullBulkStringRedisMessage arg1, java.util.List arg2) {
        // Байткод инструкций: 64
        // Вызовы методов: io.netty.handler.codec.redis.FullBulkStringRedisMessage.isNull, io.netty.buffer.ByteBufAllocator.ioBuffer, io.netty.handler.codec.redis.RedisMessageType.writeTo, io.netty.buffer.ByteBuf.writeShort, java.util.List.add и другие...
        // Доступ к полям: io.netty.handler.codec.redis.RedisMessageType.BULK_STRING, io.netty.handler.codec.redis.RedisConstants.NULL_SHORT, io.netty.handler.codec.redis.RedisConstants.EOL_SHORT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeArrayHeader(io.netty.buffer.ByteBufAllocator arg0, io.netty.handler.codec.redis.ArrayHeaderRedisMessage arg1, java.util.List arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.redis.ArrayHeaderRedisMessage.isNull, io.netty.handler.codec.redis.ArrayHeaderRedisMessage.length, io.netty.handler.codec.redis.RedisEncoder.writeArrayHeader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeArrayMessage(io.netty.buffer.ByteBufAllocator arg0, io.netty.handler.codec.redis.ArrayRedisMessage arg1, java.util.List arg2) {
        // Байткод инструкций: 42
        // Числовые константы: -1
        // Вызовы методов: io.netty.handler.codec.redis.ArrayRedisMessage.isNull, io.netty.handler.codec.redis.RedisEncoder.writeArrayHeader, io.netty.handler.codec.redis.ArrayRedisMessage.children, java.util.List.size, java.util.List.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeArrayHeader(io.netty.buffer.ByteBufAllocator arg0, boolean arg1, long arg2, java.util.List arg3) {
        // Байткод инструкций: 46
        // Вызовы методов: io.netty.buffer.ByteBufAllocator.ioBuffer, io.netty.handler.codec.redis.RedisMessageType.writeTo, io.netty.buffer.ByteBuf.writeShort, java.util.List.add, io.netty.handler.codec.redis.RedisEncoder.numberToBytes
        // Доступ к полям: io.netty.handler.codec.redis.RedisMessageType.ARRAY_HEADER, io.netty.handler.codec.redis.RedisConstants.NULL_SHORT, io.netty.handler.codec.redis.RedisConstants.EOL_SHORT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private byte[] numberToBytes(long arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.codec.redis.RedisMessagePool.getByteBufOfInteger, io.netty.handler.codec.redis.RedisCodecUtil.longToAsciiBytes
        // Доступ к полям: io.netty.handler.codec.redis.RedisEncoder.messagePool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.redis.RedisEncoder.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
