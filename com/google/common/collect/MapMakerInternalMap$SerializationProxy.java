package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/MapMakerInternalMap$SerializationProxy.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class MapMakerInternalMap$SerializationProxy extends com.google.common.collect.MapMakerInternalMap$AbstractSerializationProxy {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 3;

    // ========== МЕТОДЫ ==========

    MapMakerInternalMap$SerializationProxy(com.google.common.collect.MapMakerInternalMap$Strength arg0, com.google.common.collect.MapMakerInternalMap$Strength arg1, com.google.common.base.Equivalence arg2, com.google.common.base.Equivalence arg3, int arg4, java.util.concurrent.ConcurrentMap arg5) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$AbstractSerializationProxy.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, com.google.common.collect.MapMakerInternalMap$SerializationProxy.writeMapTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 14
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, com.google.common.collect.MapMakerInternalMap$SerializationProxy.readMapMaker, com.google.common.collect.MapMaker.makeMap, com.google.common.collect.MapMakerInternalMap$SerializationProxy.readEntries
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$SerializationProxy.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Object readResolve() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$SerializationProxy.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
