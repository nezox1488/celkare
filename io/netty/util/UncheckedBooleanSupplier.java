package io.netty.util;

// Декомпилировано с демаппингом из: io/netty/util/UncheckedBooleanSupplier.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface UncheckedBooleanSupplier implements io.netty.util.BooleanSupplier {

    // ========== ПОЛЯ ==========
    public static final io.netty.util.UncheckedBooleanSupplier FALSE_SUPPLIER;
    public static final io.netty.util.UncheckedBooleanSupplier TRUE_SUPPLIER;

    // ========== МЕТОДЫ ==========

    public abstract boolean get();

}
