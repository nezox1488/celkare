package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/MapMakerInternalMap$WeakKeyWeakValueSegment.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class MapMakerInternalMap$WeakKeyWeakValueSegment extends com.google.common.collect.MapMakerInternalMap$Segment {

    // ========== ПОЛЯ ==========
    private final java.lang.ref.ReferenceQueue queueForKeys;
    private final java.lang.ref.ReferenceQueue queueForValues;

    // ========== МЕТОДЫ ==========

    MapMakerInternalMap$WeakKeyWeakValueSegment(com.google.common.collect.MapMakerInternalMap arg0, int arg1, int arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$Segment.<init>, java.lang.ref.ReferenceQueue.<init>
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$WeakKeyWeakValueSegment.queueForKeys, com.google.common.collect.MapMakerInternalMap$WeakKeyWeakValueSegment.queueForValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.google.common.collect.MapMakerInternalMap$WeakKeyWeakValueSegment self() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.ref.ReferenceQueue getKeyReferenceQueueForTesting() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$WeakKeyWeakValueSegment.queueForKeys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.ref.ReferenceQueue getValueReferenceQueueForTesting() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$WeakKeyWeakValueSegment.queueForValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.MapMakerInternalMap$WeakKeyWeakValueEntry castForTesting(com.google.common.collect.MapMakerInternalMap$InternalEntry arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.MapMakerInternalMap$WeakValueReference getWeakValueReferenceForTesting(com.google.common.collect.MapMakerInternalMap$InternalEntry arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$WeakKeyWeakValueSegment.castForTesting, com.google.common.collect.MapMakerInternalMap$WeakKeyWeakValueEntry.getValueReference
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.MapMakerInternalMap$WeakValueReference newWeakValueReferenceForTesting(com.google.common.collect.MapMakerInternalMap$InternalEntry arg0, java.lang.Object arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$WeakKeyWeakValueSegment.castForTesting, com.google.common.collect.MapMakerInternalMap$WeakValueReferenceImpl.<init>
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$WeakKeyWeakValueSegment.queueForValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setWeakValueReferenceForTesting(com.google.common.collect.MapMakerInternalMap$InternalEntry arg0, com.google.common.collect.MapMakerInternalMap$WeakValueReference arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$WeakKeyWeakValueSegment.castForTesting, com.google.common.collect.MapMakerInternalMap$WeakKeyWeakValueEntry.access$600, com.google.common.collect.MapMakerInternalMap$WeakKeyWeakValueEntry.access$602, com.google.common.collect.MapMakerInternalMap$WeakValueReference.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void maybeDrainReferenceQueues() {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$WeakKeyWeakValueSegment.drainKeyReferenceQueue, com.google.common.collect.MapMakerInternalMap$WeakKeyWeakValueSegment.drainValueReferenceQueue
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$WeakKeyWeakValueSegment.queueForKeys, com.google.common.collect.MapMakerInternalMap$WeakKeyWeakValueSegment.queueForValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void maybeClearReferenceQueues() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$WeakKeyWeakValueSegment.clearReferenceQueue
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$WeakKeyWeakValueSegment.queueForKeys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.collect.MapMakerInternalMap$InternalEntry castForTesting(com.google.common.collect.MapMakerInternalMap$InternalEntry arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$WeakKeyWeakValueSegment.castForTesting
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.MapMakerInternalMap$Segment self() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$WeakKeyWeakValueSegment.self
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.ref.ReferenceQueue access$300(com.google.common.collect.MapMakerInternalMap$WeakKeyWeakValueSegment arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$WeakKeyWeakValueSegment.queueForKeys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.ref.ReferenceQueue access$400(com.google.common.collect.MapMakerInternalMap$WeakKeyWeakValueSegment arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$WeakKeyWeakValueSegment.queueForValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
