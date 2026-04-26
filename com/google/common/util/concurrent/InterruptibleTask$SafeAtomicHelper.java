package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/InterruptibleTask$SafeAtomicHelper.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class InterruptibleTask$SafeAtomicHelper extends com.google.common.util.concurrent.InterruptibleTask$AtomicHelper {

    // ========== ПОЛЯ ==========
    final java.util.concurrent.atomic.AtomicReferenceFieldUpdater runnerUpdater;

    // ========== МЕТОДЫ ==========

    InterruptibleTask$SafeAtomicHelper(java.util.concurrent.atomic.AtomicReferenceFieldUpdater arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.util.concurrent.InterruptibleTask$AtomicHelper.<init>
        // Доступ к полям: com.google.common.util.concurrent.InterruptibleTask$SafeAtomicHelper.runnerUpdater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean compareAndSetRunner(com.google.common.util.concurrent.InterruptibleTask arg0, java.lang.Thread arg1, java.lang.Thread arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.concurrent.atomic.AtomicReferenceFieldUpdater.compareAndSet
        // Доступ к полям: com.google.common.util.concurrent.InterruptibleTask$SafeAtomicHelper.runnerUpdater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
