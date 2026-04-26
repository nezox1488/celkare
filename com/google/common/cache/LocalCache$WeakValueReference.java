package com.google.common.cache;

// Декомпилировано с демаппингом из: com/google/common/cache/LocalCache$WeakValueReference.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class LocalCache$WeakValueReference extends java.lang.ref.WeakReference implements com.google.common.cache.LocalCache$ValueReference {

    // ========== ПОЛЯ ==========
    final com.google.common.cache.LocalCache$ReferenceEntry entry;

    // ========== МЕТОДЫ ==========

    LocalCache$WeakValueReference(java.lang.ref.ReferenceQueue arg0, java.lang.Object arg1, com.google.common.cache.LocalCache$ReferenceEntry arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.ref.WeakReference.<init>
        // Доступ к полям: com.google.common.cache.LocalCache$WeakValueReference.entry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getWeight() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.google.common.cache.LocalCache$ReferenceEntry getEntry() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.cache.LocalCache$WeakValueReference.entry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void notifyNewValue(java.lang.Object arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.cache.LocalCache$ValueReference copyFor(java.lang.ref.ReferenceQueue arg0, java.lang.Object arg1, com.google.common.cache.LocalCache$ReferenceEntry arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.cache.LocalCache$WeakValueReference.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isLoading() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isActive() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object waitForValue() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.cache.LocalCache$WeakValueReference.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
