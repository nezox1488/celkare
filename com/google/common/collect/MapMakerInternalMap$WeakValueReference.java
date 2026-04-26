package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/MapMakerInternalMap$WeakValueReference.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract interface MapMakerInternalMap$WeakValueReference {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.Object get();

    public abstract com.google.common.collect.MapMakerInternalMap$InternalEntry getEntry();

    public abstract void clear();

    public abstract com.google.common.collect.MapMakerInternalMap$WeakValueReference copyFor(java.lang.ref.ReferenceQueue arg0, com.google.common.collect.MapMakerInternalMap$InternalEntry arg1);

}
