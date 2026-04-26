package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/MapMakerInternalMap$CleanupMapTask.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class MapMakerInternalMap$CleanupMapTask implements java.lang.Runnable {

    // ========== ПОЛЯ ==========
    final java.lang.ref.WeakReference mapReference;

    // ========== МЕТОДЫ ==========

    public MapMakerInternalMap$CleanupMapTask(com.google.common.collect.MapMakerInternalMap arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>, java.lang.ref.WeakReference.<init>
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$CleanupMapTask.mapReference
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void run() {
        // Байткод инструкций: 34
        // Вызовы методов: java.lang.ref.WeakReference.get, java.util.concurrent.CancellationException.<init>, com.google.common.collect.MapMakerInternalMap$Segment.runCleanup
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$CleanupMapTask.mapReference, com.google.common.collect.MapMakerInternalMap.segments
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
