package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/Striped$SmallLazyStriped.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Striped$SmallLazyStriped extends com.google.common.util.concurrent.Striped$PowerOfTwoStriped {

    // ========== ПОЛЯ ==========
    final java.util.concurrent.atomic.AtomicReferenceArray locks;
    final com.google.common.base.Supplier supplier;
    final int size;
    final java.lang.ref.ReferenceQueue queue;

    // ========== МЕТОДЫ ==========

    Striped$SmallLazyStriped(int arg0, com.google.common.base.Supplier arg1) {
        // Байткод инструкций: 33
        // Числовые константы: 2147483647
        // Вызовы методов: com.google.common.util.concurrent.Striped$PowerOfTwoStriped.<init>, java.lang.ref.ReferenceQueue.<init>, java.util.concurrent.atomic.AtomicReferenceArray.<init>
        // Доступ к полям: com.google.common.util.concurrent.Striped$SmallLazyStriped.queue, com.google.common.util.concurrent.Striped$SmallLazyStriped.mask, com.google.common.util.concurrent.Striped$SmallLazyStriped.size, com.google.common.util.concurrent.Striped$SmallLazyStriped.locks, com.google.common.util.concurrent.Striped$SmallLazyStriped.supplier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getAt(int arg0) {
        // Байткод инструкций: 74
        // Числовые константы: 2147483647
        // Вызовы методов: com.google.common.util.concurrent.Striped$SmallLazyStriped.size, com.google.common.base.Preconditions.checkElementIndex, java.util.concurrent.atomic.AtomicReferenceArray.get, com.google.common.util.concurrent.Striped$SmallLazyStriped$ArrayReference.get, com.google.common.base.Supplier.get и другие...
        // Доступ к полям: com.google.common.util.concurrent.Striped$SmallLazyStriped.size, com.google.common.util.concurrent.Striped$SmallLazyStriped.locks, com.google.common.util.concurrent.Striped$SmallLazyStriped.supplier, com.google.common.util.concurrent.Striped$SmallLazyStriped.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void drainQueue() {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.ref.ReferenceQueue.poll, java.util.concurrent.atomic.AtomicReferenceArray.compareAndSet
        // Доступ к полям: com.google.common.util.concurrent.Striped$SmallLazyStriped.queue, com.google.common.util.concurrent.Striped$SmallLazyStriped.locks, com.google.common.util.concurrent.Striped$SmallLazyStriped$ArrayReference.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.util.concurrent.Striped$SmallLazyStriped.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
