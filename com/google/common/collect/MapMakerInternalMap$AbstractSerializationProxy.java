package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/MapMakerInternalMap$AbstractSerializationProxy.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class MapMakerInternalMap$AbstractSerializationProxy extends com.google.common.collect.ForwardingConcurrentMap implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 3;
    final com.google.common.collect.MapMakerInternalMap$Strength keyStrength;
    final com.google.common.collect.MapMakerInternalMap$Strength valueStrength;
    final com.google.common.base.Equivalence keyEquivalence;
    final com.google.common.base.Equivalence valueEquivalence;
    final int concurrencyLevel;
    transient java.util.concurrent.ConcurrentMap delegate;

    // ========== МЕТОДЫ ==========

    MapMakerInternalMap$AbstractSerializationProxy(com.google.common.collect.MapMakerInternalMap$Strength arg0, com.google.common.collect.MapMakerInternalMap$Strength arg1, com.google.common.base.Equivalence arg2, com.google.common.base.Equivalence arg3, int arg4, java.util.concurrent.ConcurrentMap arg5) {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.collect.ForwardingConcurrentMap.<init>
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$AbstractSerializationProxy.keyStrength, com.google.common.collect.MapMakerInternalMap$AbstractSerializationProxy.valueStrength, com.google.common.collect.MapMakerInternalMap$AbstractSerializationProxy.keyEquivalence, com.google.common.collect.MapMakerInternalMap$AbstractSerializationProxy.valueEquivalence, com.google.common.collect.MapMakerInternalMap$AbstractSerializationProxy.concurrencyLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.util.concurrent.ConcurrentMap delegate() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$AbstractSerializationProxy.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void writeMapTo(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 32
        // Вызовы методов: java.util.concurrent.ConcurrentMap.size, java.io.ObjectOutputStream.writeInt, java.util.concurrent.ConcurrentMap.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$AbstractSerializationProxy.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.google.common.collect.MapMaker readMapMaker(java.io.ObjectInputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: java.io.ObjectInputStream.readInt, com.google.common.collect.MapMaker.<init>, com.google.common.collect.MapMaker.initialCapacity, com.google.common.collect.MapMaker.setKeyStrength, com.google.common.collect.MapMaker.setValueStrength
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$AbstractSerializationProxy.keyStrength, com.google.common.collect.MapMakerInternalMap$AbstractSerializationProxy.valueStrength, com.google.common.collect.MapMakerInternalMap$AbstractSerializationProxy.keyEquivalence, com.google.common.collect.MapMakerInternalMap$AbstractSerializationProxy.concurrencyLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void readEntries(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 20
        // Вызовы методов: java.io.ObjectInputStream.readObject, java.util.concurrent.ConcurrentMap.put
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$AbstractSerializationProxy.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.util.Map delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$AbstractSerializationProxy.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$AbstractSerializationProxy.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
