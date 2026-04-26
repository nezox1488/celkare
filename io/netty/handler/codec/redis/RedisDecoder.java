package io.netty.handler.codec.redis;

// Декомпилировано с демаппингом из: io/netty/handler/codec/redis/RedisDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class RedisDecoder extends io.netty.handler.codec.ByteToMessageDecoder {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.redis.RedisDecoder$ToPositiveLongProcessor toPositiveLongProcessor;
    private final boolean decodeInlineCommands;
    private final int maxInlineMessageLength;
    private final io.netty.handler.codec.redis.RedisMessagePool messagePool;
    private io.netty.handler.codec.redis.RedisDecoder$State state;
    private io.netty.handler.codec.redis.RedisMessageType type;
    private int remainingBulkLength;

    // ========== МЕТОДЫ ==========

    public RedisDecoder() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.redis.RedisDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RedisDecoder(boolean arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 65536
        // Вызовы методов: io.netty.handler.codec.redis.RedisDecoder.<init>
        // Доступ к полям: io.netty.handler.codec.redis.FixedRedisMessagePool.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RedisDecoder(int arg0, io.netty.handler.codec.redis.RedisMessagePool arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.redis.RedisDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RedisDecoder(int arg0, io.netty.handler.codec.redis.RedisMessagePool arg1, boolean arg2) {
        // Байткод инструкций: 46
        // Строковые константы: "maxInlineMessageLength: ", " (expected: <= ", ")"
        // Числовые константы: 536870912, 536870912
        // Вызовы методов: io.netty.handler.codec.ByteToMessageDecoder.<init>, io.netty.handler.codec.redis.RedisDecoder$ToPositiveLongProcessor.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.handler.codec.redis.RedisDecoder.toPositiveLongProcessor, io.netty.handler.codec.redis.RedisDecoder$State.DECODE_TYPE, io.netty.handler.codec.redis.RedisDecoder.state, io.netty.handler.codec.redis.RedisDecoder.maxInlineMessageLength, io.netty.handler.codec.redis.RedisDecoder.messagePool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 75
        // Строковые константы: "Unknown state: "
        // Вызовы методов: io.netty.handler.codec.redis.RedisDecoder$State.ordinal, io.netty.handler.codec.redis.RedisDecoder.decodeType, io.netty.handler.codec.redis.RedisDecoder.decodeInline, io.netty.handler.codec.redis.RedisDecoder.decodeLength, io.netty.handler.codec.redis.RedisDecoder.decodeBulkStringEndOfLine и другие...
        // Доступ к полям: io.netty.handler.codec.redis.RedisDecoder$1.$SwitchMap$io$netty$handler$codec$redis$RedisDecoder$State, io.netty.handler.codec.redis.RedisDecoder.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void resetDecoder() {
        // Байткод инструкций: 7
        // Доступ к полям: io.netty.handler.codec.redis.RedisDecoder$State.DECODE_TYPE, io.netty.handler.codec.redis.RedisDecoder.state, io.netty.handler.codec.redis.RedisDecoder.remainingBulkLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean decodeType(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.buffer.ByteBuf.isReadable, io.netty.handler.codec.redis.RedisMessageType.readFrom, io.netty.handler.codec.redis.RedisMessageType.isInline
        // Доступ к полям: io.netty.handler.codec.redis.RedisDecoder.decodeInlineCommands, io.netty.handler.codec.redis.RedisDecoder.type, io.netty.handler.codec.redis.RedisDecoder$State.DECODE_INLINE, io.netty.handler.codec.redis.RedisDecoder$State.DECODE_LENGTH, io.netty.handler.codec.redis.RedisDecoder.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean decodeInline(io.netty.buffer.ByteBuf arg0, java.util.List arg1) throws java.lang.Exception {
        // Байткод инструкций: 46
        // Строковые константы: "length: ", " (expected: <= ", ")"
        // Вызовы методов: io.netty.handler.codec.redis.RedisDecoder.readLine, io.netty.buffer.ByteBuf.readableBytes, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.handler.codec.redis.RedisDecoder.maxInlineMessageLength, io.netty.handler.codec.redis.RedisDecoder.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean decodeLength(io.netty.buffer.ByteBuf arg0, java.util.List arg1) throws java.lang.Exception {
        // Байткод инструкций: 100
        // Строковые константы: "length: ", " (expected: >= ", ")" и еще 4
        // Числовые константы: -1, 536870912, 536870912
        // Вызовы методов: io.netty.handler.codec.redis.RedisDecoder.readLine, io.netty.handler.codec.redis.RedisDecoder.parseRedisNumber, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.handler.codec.redis.RedisDecoder$1.$SwitchMap$io$netty$handler$codec$redis$RedisMessageType, io.netty.handler.codec.redis.RedisDecoder.type, io.netty.handler.codec.redis.RedisDecoder.remainingBulkLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean decodeBulkString(io.netty.buffer.ByteBuf arg0, java.util.List arg1) throws java.lang.Exception {
        // Байткод инструкций: 38
        // Вызовы методов: java.util.List.add, io.netty.handler.codec.redis.RedisDecoder.resetDecoder, io.netty.handler.codec.redis.RedisDecoder.decodeBulkStringEndOfLine, io.netty.handler.codec.redis.BulkStringHeaderRedisMessage.<init>, io.netty.handler.codec.redis.RedisDecoder.decodeBulkStringContent
        // Доступ к полям: io.netty.handler.codec.redis.RedisDecoder.remainingBulkLength, io.netty.handler.codec.redis.FullBulkStringRedisMessage.NULL_INSTANCE, io.netty.handler.codec.redis.RedisDecoder$State.DECODE_BULK_STRING_EOL, io.netty.handler.codec.redis.RedisDecoder.state, io.netty.handler.codec.redis.RedisDecoder$State.DECODE_BULK_STRING_CONTENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean decodeBulkStringEndOfLine(io.netty.buffer.ByteBuf arg0, java.util.List arg1) throws java.lang.Exception {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.handler.codec.redis.RedisDecoder.readEndOfLine, java.util.List.add, io.netty.handler.codec.redis.RedisDecoder.resetDecoder
        // Доступ к полям: io.netty.handler.codec.redis.FullBulkStringRedisMessage.EMPTY_INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean decodeBulkStringContent(io.netty.buffer.ByteBuf arg0, java.util.List arg1) throws java.lang.Exception {
        // Байткод инструкций: 64
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.readSlice, io.netty.handler.codec.redis.RedisDecoder.readEndOfLine, io.netty.buffer.ByteBuf.retain, io.netty.handler.codec.redis.DefaultLastBulkStringRedisContent.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.redis.RedisDecoder.remainingBulkLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static void readEndOfLine(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 33
        // Строковые константы: "delimiter: [", ",", "] (expected: \r\n)"
        // Вызовы методов: io.netty.buffer.ByteBuf.readShort, io.netty.handler.codec.redis.RedisCodecUtil.shortToBytes, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.handler.codec.redis.RedisConstants.EOL_SHORT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private io.netty.handler.codec.redis.RedisMessage newInlineRedisMessage(io.netty.handler.codec.redis.RedisMessageType arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 83
        // Строковые константы: "bad type: "
        // Вызовы методов: io.netty.handler.codec.redis.RedisMessageType.ordinal, io.netty.buffer.ByteBuf.toString, io.netty.handler.codec.redis.InlineCommandRedisMessage.<init>, io.netty.handler.codec.redis.RedisMessagePool.getSimpleString, io.netty.handler.codec.redis.SimpleStringRedisMessage.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.redis.RedisDecoder$1.$SwitchMap$io$netty$handler$codec$redis$RedisMessageType, io.netty.util.CharsetUtil.UTF_8, io.netty.handler.codec.redis.RedisDecoder.messagePool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.buffer.ByteBuf readLine(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: io.netty.buffer.ByteBuf.isReadable, io.netty.buffer.ByteBuf.forEachByte, io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.readSlice, io.netty.handler.codec.redis.RedisDecoder.readEndOfLine
        // Доступ к полям: io.netty.util.ByteProcessor.FIND_LF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private long parseRedisNumber(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 77
        // Строковые константы: "no number to parse: ", "too many characters to be a va..."
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.getByte, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: io.netty.util.CharsetUtil.US_ASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long parsePositiveNumber(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.codec.redis.RedisDecoder$ToPositiveLongProcessor.reset, io.netty.buffer.ByteBuf.forEachByte, io.netty.handler.codec.redis.RedisDecoder$ToPositiveLongProcessor.content
        // Доступ к полям: io.netty.handler.codec.redis.RedisDecoder.toPositiveLongProcessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
