package com.viaversion.viaversion.libs.flare.fastutil;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/flare/fastutil/Int2ObjectSyncMap$ExpungingEntry.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface Int2ObjectSyncMap$ExpungingEntry {

    // ========== МЕТОДЫ ==========

    public abstract boolean exists();

    public abstract java.lang.Object get();

    public abstract java.lang.Object getOr(java.lang.Object arg0);

    public abstract com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMap$InsertionResult setIfAbsent(java.lang.Object arg0);

    public abstract com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMap$InsertionResult computeIfAbsent(int arg0, java.util.function.IntFunction arg1);

    public abstract com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMap$InsertionResult computeIfAbsentPrimitive(int arg0, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectFunction arg1);

    public abstract com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMap$InsertionResult computeIfPresent(int arg0, java.util.function.BiFunction arg1);

    public abstract com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMap$InsertionResult compute(int arg0, java.util.function.BiFunction arg1);

    public abstract void set(java.lang.Object arg0);

    public abstract boolean replace(java.lang.Object arg0, java.lang.Object arg1);

    public abstract java.lang.Object clear();

    public abstract boolean trySet(java.lang.Object arg0);

    public abstract java.lang.Object tryReplace(java.lang.Object arg0);

    public abstract boolean tryExpunge();

    public abstract boolean tryUnexpungeAndSet(java.lang.Object arg0);

    public abstract boolean tryUnexpungeAndCompute(int arg0, java.util.function.IntFunction arg1);

    public abstract boolean tryUnexpungeAndComputePrimitive(int arg0, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectFunction arg1);

    public abstract boolean tryUnexpungeAndCompute(int arg0, java.util.function.BiFunction arg1);

}
