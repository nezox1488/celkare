package com.google.common.cache;

// Декомпилировано с демаппингом из: com/google/common/cache/LocalCache$ValueReference.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract interface LocalCache$ValueReference {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.Object get();

    public abstract java.lang.Object waitForValue() throws java.util.concurrent.ExecutionException;

    public abstract int getWeight();

    public abstract com.google.common.cache.LocalCache$ReferenceEntry getEntry();

    public abstract com.google.common.cache.LocalCache$ValueReference copyFor(java.lang.ref.ReferenceQueue arg0, java.lang.Object arg1, com.google.common.cache.LocalCache$ReferenceEntry arg2);

    public abstract void notifyNewValue(java.lang.Object arg0);

    public abstract boolean isLoading();

    public abstract boolean isActive();

}
