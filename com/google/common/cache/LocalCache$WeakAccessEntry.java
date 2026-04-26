package com.google.common.cache;

// Декомпилировано с демаппингом из: com/google/common/cache/LocalCache$WeakAccessEntry.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class LocalCache$WeakAccessEntry extends com.google.common.cache.LocalCache$WeakEntry {

    // ========== ПОЛЯ ==========
    volatile long accessTime;
    com.google.common.cache.LocalCache$ReferenceEntry nextAccess;
    com.google.common.cache.LocalCache$ReferenceEntry previousAccess;

    // ========== МЕТОДЫ ==========

    LocalCache$WeakAccessEntry(java.lang.ref.ReferenceQueue arg0, java.lang.Object arg1, int arg2, com.google.common.cache.LocalCache$ReferenceEntry arg3) {
        // Байткод инструкций: 16
        // Числовые константы: 9223372036854775807
        // Вызовы методов: com.google.common.cache.LocalCache$WeakEntry.<init>, com.google.common.cache.LocalCache.nullEntry
        // Доступ к полям: com.google.common.cache.LocalCache$WeakAccessEntry.accessTime, com.google.common.cache.LocalCache$WeakAccessEntry.nextAccess, com.google.common.cache.LocalCache$WeakAccessEntry.previousAccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getAccessTime() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.cache.LocalCache$WeakAccessEntry.accessTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setAccessTime(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.cache.LocalCache$WeakAccessEntry.accessTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.cache.LocalCache$ReferenceEntry getNextInAccessQueue() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.cache.LocalCache$WeakAccessEntry.nextAccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setNextInAccessQueue(com.google.common.cache.LocalCache$ReferenceEntry arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.cache.LocalCache$WeakAccessEntry.nextAccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.cache.LocalCache$ReferenceEntry getPreviousInAccessQueue() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.cache.LocalCache$WeakAccessEntry.previousAccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPreviousInAccessQueue(com.google.common.cache.LocalCache$ReferenceEntry arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.cache.LocalCache$WeakAccessEntry.previousAccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
