package com.viaversion.viaversion.libs.flare;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/flare/SyncMap$ExpungingEntry.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface SyncMap$ExpungingEntry {

    // ========== МЕТОДЫ ==========

    public abstract boolean exists();

    public abstract java.lang.Object get();

    public abstract java.lang.Object getOr(java.lang.Object arg0);

    public abstract com.viaversion.viaversion.libs.flare.SyncMap$InsertionResult setIfAbsent(java.lang.Object arg0);

    public abstract com.viaversion.viaversion.libs.flare.SyncMap$InsertionResult computeIfAbsent(java.lang.Object arg0, java.util.function.Function arg1);

    public abstract com.viaversion.viaversion.libs.flare.SyncMap$InsertionResult computeIfPresent(java.lang.Object arg0, java.util.function.BiFunction arg1);

    public abstract com.viaversion.viaversion.libs.flare.SyncMap$InsertionResult compute(java.lang.Object arg0, java.util.function.BiFunction arg1);

    public abstract void set(java.lang.Object arg0);

    public abstract boolean replace(java.lang.Object arg0, java.lang.Object arg1);

    public abstract java.lang.Object clear();

    public abstract boolean trySet(java.lang.Object arg0);

    public abstract java.lang.Object tryReplace(java.lang.Object arg0);

    public abstract boolean tryExpunge();

    public abstract boolean tryUnexpungeAndSet(java.lang.Object arg0);

    public abstract boolean tryUnexpungeAndCompute(java.lang.Object arg0, java.util.function.Function arg1);

    public abstract boolean tryUnexpungeAndCompute(java.lang.Object arg0, java.util.function.BiFunction arg1);

}
