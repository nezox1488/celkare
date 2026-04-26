package com.google.common.cache;

// Декомпилировано с демаппингом из: com/google/common/cache/LocalCache$StrongAccessEntry.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class LocalCache$StrongAccessEntry extends com.google.common.cache.LocalCache$StrongEntry {

    // ========== ПОЛЯ ==========
    volatile long accessTime;
    com.google.common.cache.LocalCache$ReferenceEntry nextAccess;
    com.google.common.cache.LocalCache$ReferenceEntry previousAccess;

    // ========== МЕТОДЫ ==========

    LocalCache$StrongAccessEntry(java.lang.Object arg0, int arg1, com.google.common.cache.LocalCache$ReferenceEntry arg2) {
        // Байткод инструкций: 15
        // Числовые константы: 9223372036854775807
        // Вызовы методов: com.google.common.cache.LocalCache$StrongEntry.<init>, com.google.common.cache.LocalCache.nullEntry
        // Доступ к полям: com.google.common.cache.LocalCache$StrongAccessEntry.accessTime, com.google.common.cache.LocalCache$StrongAccessEntry.nextAccess, com.google.common.cache.LocalCache$StrongAccessEntry.previousAccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getAccessTime() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.cache.LocalCache$StrongAccessEntry.accessTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setAccessTime(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.cache.LocalCache$StrongAccessEntry.accessTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.cache.LocalCache$ReferenceEntry getNextInAccessQueue() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.cache.LocalCache$StrongAccessEntry.nextAccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setNextInAccessQueue(com.google.common.cache.LocalCache$ReferenceEntry arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.cache.LocalCache$StrongAccessEntry.nextAccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.cache.LocalCache$ReferenceEntry getPreviousInAccessQueue() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.cache.LocalCache$StrongAccessEntry.previousAccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPreviousInAccessQueue(com.google.common.cache.LocalCache$ReferenceEntry arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.cache.LocalCache$StrongAccessEntry.previousAccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
