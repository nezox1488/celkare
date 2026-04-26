package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/MapMakerInternalMap$InternalEntryHelper.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract interface MapMakerInternalMap$InternalEntryHelper {

    // ========== МЕТОДЫ ==========

    public abstract com.google.common.collect.MapMakerInternalMap$Strength keyStrength();

    public abstract com.google.common.collect.MapMakerInternalMap$Strength valueStrength();

    public abstract com.google.common.collect.MapMakerInternalMap$Segment newSegment(com.google.common.collect.MapMakerInternalMap arg0, int arg1, int arg2);

    public abstract com.google.common.collect.MapMakerInternalMap$InternalEntry newEntry(com.google.common.collect.MapMakerInternalMap$Segment arg0, java.lang.Object arg1, int arg2, com.google.common.collect.MapMakerInternalMap$InternalEntry arg3);

    public abstract com.google.common.collect.MapMakerInternalMap$InternalEntry copy(com.google.common.collect.MapMakerInternalMap$Segment arg0, com.google.common.collect.MapMakerInternalMap$InternalEntry arg1, com.google.common.collect.MapMakerInternalMap$InternalEntry arg2);

    public abstract void setValue(com.google.common.collect.MapMakerInternalMap$Segment arg0, com.google.common.collect.MapMakerInternalMap$InternalEntry arg1, java.lang.Object arg2);

}
