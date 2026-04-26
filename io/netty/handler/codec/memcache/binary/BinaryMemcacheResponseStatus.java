package io.netty.handler.codec.memcache.binary;

// Декомпилировано с демаппингом из: io/netty/handler/codec/memcache/binary/BinaryMemcacheResponseStatus.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class BinaryMemcacheResponseStatus {

    // ========== ПОЛЯ ==========
    public static final short SUCCESS = 0;
    public static final short KEY_ENOENT = 1;
    public static final short KEY_EEXISTS = 2;
    public static final short E2BIG = 3;
    public static final short EINVA = 4;
    public static final short NOT_STORED = 5;
    public static final short DELTA_BADVAL = 6;
    public static final short AUTH_ERROR = 32;
    public static final short AUTH_CONTINUE = 33;
    public static final short UNKNOWN_COMMAND = 129;
    public static final short ENOMEM = 130;

    // ========== МЕТОДЫ ==========

    private BinaryMemcacheResponseStatus() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
