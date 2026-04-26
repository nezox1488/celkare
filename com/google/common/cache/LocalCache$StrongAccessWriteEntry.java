package com.google.common.cache;

// Декомпилировано с демаппингом из: com/google/common/cache/LocalCache$StrongAccessWriteEntry.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class LocalCache$StrongAccessWriteEntry extends com.google.common.cache.LocalCache$StrongEntry {

    // ========== ПОЛЯ ==========
    volatile long accessTime;
    com.google.common.cache.LocalCache$ReferenceEntry nextAccess;
    com.google.common.cache.LocalCache$ReferenceEntry previousAccess;
    volatile long writeTime;
    com.google.common.cache.LocalCache$ReferenceEntry nextWrite;
    com.google.common.cache.LocalCache$ReferenceEntry previousWrite;

    // ========== МЕТОДЫ ==========

    LocalCache$StrongAccessWriteEntry(java.lang.Object arg0, int arg1, com.google.common.cache.LocalCache$ReferenceEntry arg2) {
        // Байткод инструкций: 24
        // Числовые константы: 9223372036854775807, 9223372036854775807
        // Вызовы методов: com.google.common.cache.LocalCache$StrongEntry.<init>, com.google.common.cache.LocalCache.nullEntry
        // Доступ к полям: com.google.common.cache.LocalCache$StrongAccessWriteEntry.accessTime, com.google.common.cache.LocalCache$StrongAccessWriteEntry.nextAccess, com.google.common.cache.LocalCache$StrongAccessWriteEntry.previousAccess, com.google.common.cache.LocalCache$StrongAccessWriteEntry.writeTime, com.google.common.cache.LocalCache$StrongAccessWriteEntry.nextWrite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getAccessTime() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.cache.LocalCache$StrongAccessWriteEntry.accessTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setAccessTime(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.cache.LocalCache$StrongAccessWriteEntry.accessTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.cache.LocalCache$ReferenceEntry getNextInAccessQueue() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.cache.LocalCache$StrongAccessWriteEntry.nextAccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setNextInAccessQueue(com.google.common.cache.LocalCache$ReferenceEntry arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.cache.LocalCache$StrongAccessWriteEntry.nextAccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.cache.LocalCache$ReferenceEntry getPreviousInAccessQueue() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.cache.LocalCache$StrongAccessWriteEntry.previousAccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPreviousInAccessQueue(com.google.common.cache.LocalCache$ReferenceEntry arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.cache.LocalCache$StrongAccessWriteEntry.previousAccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getWriteTime() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.cache.LocalCache$StrongAccessWriteEntry.writeTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setWriteTime(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.cache.LocalCache$StrongAccessWriteEntry.writeTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.cache.LocalCache$ReferenceEntry getNextInWriteQueue() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.cache.LocalCache$StrongAccessWriteEntry.nextWrite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setNextInWriteQueue(com.google.common.cache.LocalCache$ReferenceEntry arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.cache.LocalCache$StrongAccessWriteEntry.nextWrite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.cache.LocalCache$ReferenceEntry getPreviousInWriteQueue() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.cache.LocalCache$StrongAccessWriteEntry.previousWrite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPreviousInWriteQueue(com.google.common.cache.LocalCache$ReferenceEntry arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.cache.LocalCache$StrongAccessWriteEntry.previousWrite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
