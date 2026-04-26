package com.google.common.cache;

// Декомпилировано с демаппингом из: com/google/common/cache/LocalCache$StrongEntry.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class LocalCache$StrongEntry extends com.google.common.cache.LocalCache$AbstractReferenceEntry {

    // ========== ПОЛЯ ==========
    final java.lang.Object key;
    final int hash;
    final com.google.common.cache.LocalCache$ReferenceEntry next;
    volatile com.google.common.cache.LocalCache$ValueReference valueReference;

    // ========== МЕТОДЫ ==========

    LocalCache$StrongEntry(java.lang.Object arg0, int arg1, com.google.common.cache.LocalCache$ReferenceEntry arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.cache.LocalCache$AbstractReferenceEntry.<init>, com.google.common.cache.LocalCache.unset
        // Доступ к полям: com.google.common.cache.LocalCache$StrongEntry.valueReference, com.google.common.cache.LocalCache$StrongEntry.key, com.google.common.cache.LocalCache$StrongEntry.hash, com.google.common.cache.LocalCache$StrongEntry.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getKey() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.cache.LocalCache$StrongEntry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.cache.LocalCache$ValueReference getValueReference() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.cache.LocalCache$StrongEntry.valueReference
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setValueReference(com.google.common.cache.LocalCache$ValueReference arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.cache.LocalCache$StrongEntry.valueReference
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getHash() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.cache.LocalCache$StrongEntry.hash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.google.common.cache.LocalCache$ReferenceEntry getNext() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.cache.LocalCache$StrongEntry.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
