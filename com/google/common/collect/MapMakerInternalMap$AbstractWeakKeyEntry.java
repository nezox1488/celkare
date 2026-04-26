package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/MapMakerInternalMap$AbstractWeakKeyEntry.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class MapMakerInternalMap$AbstractWeakKeyEntry extends java.lang.ref.WeakReference implements com.google.common.collect.MapMakerInternalMap$InternalEntry {

    // ========== ПОЛЯ ==========
    final int hash;
    final com.google.common.collect.MapMakerInternalMap$InternalEntry next;

    // ========== МЕТОДЫ ==========

    MapMakerInternalMap$AbstractWeakKeyEntry(java.lang.ref.ReferenceQueue arg0, java.lang.Object arg1, int arg2, com.google.common.collect.MapMakerInternalMap$InternalEntry arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.ref.WeakReference.<init>
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$AbstractWeakKeyEntry.hash, com.google.common.collect.MapMakerInternalMap$AbstractWeakKeyEntry.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getKey() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$AbstractWeakKeyEntry.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getHash() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$AbstractWeakKeyEntry.hash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.google.common.collect.MapMakerInternalMap$InternalEntry getNext() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$AbstractWeakKeyEntry.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
