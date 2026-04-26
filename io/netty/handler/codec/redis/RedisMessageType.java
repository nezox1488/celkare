package io.netty.handler.codec.redis;

// Декомпилировано с демаппингом из: io/netty/handler/codec/redis/RedisMessageType.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final enum RedisMessageType extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.redis.RedisMessageType INLINE_COMMAND;
    public static final io.netty.handler.codec.redis.RedisMessageType SIMPLE_STRING;
    public static final io.netty.handler.codec.redis.RedisMessageType ERROR;
    public static final io.netty.handler.codec.redis.RedisMessageType INTEGER;
    public static final io.netty.handler.codec.redis.RedisMessageType BULK_STRING;
    public static final io.netty.handler.codec.redis.RedisMessageType ARRAY_HEADER;
    private final java.lang.Byte value;
    private final boolean inline;
    private static final io.netty.handler.codec.redis.RedisMessageType[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static io.netty.handler.codec.redis.RedisMessageType[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lio.netty.handler.codec.redis.RedisMessageType;.clone
        // Доступ к полям: io.netty.handler.codec.redis.RedisMessageType.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.redis.RedisMessageType valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private RedisMessageType(java.lang.String arg0, int arg1, java.lang.Byte arg2, boolean arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Enum.<init>
        // Доступ к полям: io.netty.handler.codec.redis.RedisMessageType.value, io.netty.handler.codec.redis.RedisMessageType.inline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int length() {
        // Байткод инструкций: 9
        // Доступ к полям: io.netty.handler.codec.redis.RedisMessageType.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isInline() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.redis.RedisMessageType.inline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static io.netty.handler.codec.redis.RedisMessageType readFrom(io.netty.buffer.ByteBuf arg0, boolean arg1) {
        // Байткод инструкций: 25
        // Строковые константы: "Decoding of inline commands is..."
        // Вызовы методов: io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.readByte, io.netty.handler.codec.redis.RedisMessageType.valueOf, io.netty.handler.codec.redis.RedisCodecException.<init>
        // Доступ к полям: io.netty.handler.codec.redis.RedisMessageType.INLINE_COMMAND
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void writeTo(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Byte.byteValue, io.netty.buffer.ByteBuf.writeByte
        // Доступ к полям: io.netty.handler.codec.redis.RedisMessageType.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static io.netty.handler.codec.redis.RedisMessageType valueOf(byte arg0) {
        // Байткод инструкций: 20
        // Доступ к полям: io.netty.handler.codec.redis.RedisMessageType.SIMPLE_STRING, io.netty.handler.codec.redis.RedisMessageType.ERROR, io.netty.handler.codec.redis.RedisMessageType.INTEGER, io.netty.handler.codec.redis.RedisMessageType.BULK_STRING, io.netty.handler.codec.redis.RedisMessageType.ARRAY_HEADER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
