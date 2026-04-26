package com.google.common.cache;

// Декомпилировано с демаппингом из: com/google/common/cache/LocalCache$WeakAccessWriteEntry.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class LocalCache$WeakAccessWriteEntry extends com.google.common.cache.LocalCache$WeakEntry {

    // ========== ПОЛЯ ==========
    volatile long accessTime;
    com.google.common.cache.LocalCache$ReferenceEntry nextAccess;
    com.google.common.cache.LocalCache$ReferenceEntry previousAccess;
    volatile long writeTime;
    com.google.common.cache.LocalCache$ReferenceEntry nextWrite;
    com.google.common.cache.LocalCache$ReferenceEntry previousWrite;

    // ========== МЕТОДЫ ==========

    LocalCache$WeakAccessWriteEntry(java.lang.ref.ReferenceQueue arg0, java.lang.Object arg1, int arg2, com.google.common.cache.LocalCache$ReferenceEntry arg3) {
        // Байткод инструкций: 25
        // Числовые константы: 9223372036854775807, 9223372036854775807
        // Вызовы методов: com.google.common.cache.LocalCache$WeakEntry.<init>, com.google.common.cache.LocalCache.nullEntry
        // Доступ к полям: com.google.common.cache.LocalCache$WeakAccessWriteEntry.accessTime, com.google.common.cache.LocalCache$WeakAccessWriteEntry.nextAccess, com.google.common.cache.LocalCache$WeakAccessWriteEntry.previousAccess, com.google.common.cache.LocalCache$WeakAccessWriteEntry.writeTime, com.google.common.cache.LocalCache$WeakAccessWriteEntry.nextWrite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getAccessTime() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.cache.LocalCache$WeakAccessWriteEntry.accessTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setAccessTime(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.cache.LocalCache$WeakAccessWriteEntry.accessTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.cache.LocalCache$ReferenceEntry getNextInAccessQueue() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.cache.LocalCache$WeakAccessWriteEntry.nextAccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setNextInAccessQueue(com.google.common.cache.LocalCache$ReferenceEntry arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.cache.LocalCache$WeakAccessWriteEntry.nextAccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.cache.LocalCache$ReferenceEntry getPreviousInAccessQueue() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.cache.LocalCache$WeakAccessWriteEntry.previousAccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPreviousInAccessQueue(com.google.common.cache.LocalCache$ReferenceEntry arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.cache.LocalCache$WeakAccessWriteEntry.previousAccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getWriteTime() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.cache.LocalCache$WeakAccessWriteEntry.writeTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setWriteTime(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.cache.LocalCache$WeakAccessWriteEntry.writeTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.cache.LocalCache$ReferenceEntry getNextInWriteQueue() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.cache.LocalCache$WeakAccessWriteEntry.nextWrite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setNextInWriteQueue(com.google.common.cache.LocalCache$ReferenceEntry arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.cache.LocalCache$WeakAccessWriteEntry.nextWrite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.cache.LocalCache$ReferenceEntry getPreviousInWriteQueue() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.cache.LocalCache$WeakAccessWriteEntry.previousWrite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPreviousInWriteQueue(com.google.common.cache.LocalCache$ReferenceEntry arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.cache.LocalCache$WeakAccessWriteEntry.previousWrite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
