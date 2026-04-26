package com.google.common.cache;

// Декомпилировано с демаппингом из: com/google/common/cache/LocalCache$WeakWriteEntry.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class LocalCache$WeakWriteEntry extends com.google.common.cache.LocalCache$WeakEntry {

    // ========== ПОЛЯ ==========
    volatile long writeTime;
    com.google.common.cache.LocalCache$ReferenceEntry nextWrite;
    com.google.common.cache.LocalCache$ReferenceEntry previousWrite;

    // ========== МЕТОДЫ ==========

    LocalCache$WeakWriteEntry(java.lang.ref.ReferenceQueue arg0, java.lang.Object arg1, int arg2, com.google.common.cache.LocalCache$ReferenceEntry arg3) {
        // Байткод инструкций: 16
        // Числовые константы: 9223372036854775807
        // Вызовы методов: com.google.common.cache.LocalCache$WeakEntry.<init>, com.google.common.cache.LocalCache.nullEntry
        // Доступ к полям: com.google.common.cache.LocalCache$WeakWriteEntry.writeTime, com.google.common.cache.LocalCache$WeakWriteEntry.nextWrite, com.google.common.cache.LocalCache$WeakWriteEntry.previousWrite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getWriteTime() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.cache.LocalCache$WeakWriteEntry.writeTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setWriteTime(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.cache.LocalCache$WeakWriteEntry.writeTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.cache.LocalCache$ReferenceEntry getNextInWriteQueue() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.cache.LocalCache$WeakWriteEntry.nextWrite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setNextInWriteQueue(com.google.common.cache.LocalCache$ReferenceEntry arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.cache.LocalCache$WeakWriteEntry.nextWrite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.cache.LocalCache$ReferenceEntry getPreviousInWriteQueue() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.cache.LocalCache$WeakWriteEntry.previousWrite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPreviousInWriteQueue(com.google.common.cache.LocalCache$ReferenceEntry arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.cache.LocalCache$WeakWriteEntry.previousWrite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
