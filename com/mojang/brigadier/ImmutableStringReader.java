package com.mojang.brigadier;

// Декомпилировано с демаппингом из: com/mojang/brigadier/ImmutableStringReader.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ImmutableStringReader {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.String getString();

    public abstract int getRemainingLength();

    public abstract int getTotalLength();

    public abstract int getCursor();

    public abstract java.lang.String getRead();

    public abstract java.lang.String getRemaining();

    public abstract boolean canRead(int arg0);

    public abstract boolean canRead();

    public abstract char peek();

    public abstract char peek(int arg0);

}
