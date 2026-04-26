package com.google.common.cache;

// Декомпилировано с демаппингом из: com/google/common/cache/LocalCache$StrongWriteEntry.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class LocalCache$StrongWriteEntry extends com.google.common.cache.LocalCache$StrongEntry {

    // ========== ПОЛЯ ==========
    volatile long writeTime;
    com.google.common.cache.LocalCache$ReferenceEntry nextWrite;
    com.google.common.cache.LocalCache$ReferenceEntry previousWrite;

    // ========== МЕТОДЫ ==========

    LocalCache$StrongWriteEntry(java.lang.Object arg0, int arg1, com.google.common.cache.LocalCache$ReferenceEntry arg2) {
        // Байткод инструкций: 15
        // Числовые константы: 9223372036854775807
        // Вызовы методов: com.google.common.cache.LocalCache$StrongEntry.<init>, com.google.common.cache.LocalCache.nullEntry
        // Доступ к полям: com.google.common.cache.LocalCache$StrongWriteEntry.writeTime, com.google.common.cache.LocalCache$StrongWriteEntry.nextWrite, com.google.common.cache.LocalCache$StrongWriteEntry.previousWrite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getWriteTime() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.cache.LocalCache$StrongWriteEntry.writeTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setWriteTime(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.cache.LocalCache$StrongWriteEntry.writeTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.cache.LocalCache$ReferenceEntry getNextInWriteQueue() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.cache.LocalCache$StrongWriteEntry.nextWrite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setNextInWriteQueue(com.google.common.cache.LocalCache$ReferenceEntry arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.cache.LocalCache$StrongWriteEntry.nextWrite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.cache.LocalCache$ReferenceEntry getPreviousInWriteQueue() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.cache.LocalCache$StrongWriteEntry.previousWrite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPreviousInWriteQueue(com.google.common.cache.LocalCache$ReferenceEntry arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.cache.LocalCache$StrongWriteEntry.previousWrite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
