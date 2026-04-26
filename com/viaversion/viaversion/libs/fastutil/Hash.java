package com.viaversion.viaversion.libs.fastutil;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/Hash.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface Hash {

    // ========== ПОЛЯ ==========
    public static final int DEFAULT_INITIAL_SIZE = 16;
    public static final float DEFAULT_LOAD_FACTOR = 0.75;
    public static final float FAST_LOAD_FACTOR = 0.5;
    public static final float VERY_FAST_LOAD_FACTOR = 0.25;
    public static final int DEFAULT_GROWTH_FACTOR = 16;
    public static final byte FREE = 0;
    public static final byte OCCUPIED = -1;
    public static final byte REMOVED = 1;
    public static final int[] PRIMES;

    // ========== МЕТОДЫ ==========

}
