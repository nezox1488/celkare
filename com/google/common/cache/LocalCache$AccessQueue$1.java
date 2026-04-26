package com.google.common.cache;

// Декомпилировано с демаппингом из: com/google/common/cache/LocalCache$AccessQueue$1.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class LocalCache$AccessQueue$1 extends com.google.common.cache.LocalCache$AbstractReferenceEntry {

    // ========== ПОЛЯ ==========
    com.google.common.cache.LocalCache$ReferenceEntry nextAccess;
    com.google.common.cache.LocalCache$ReferenceEntry previousAccess;
    final com.google.common.cache.LocalCache$AccessQueue this$0;

    // ========== МЕТОДЫ ==========

    LocalCache$AccessQueue$1(com.google.common.cache.LocalCache$AccessQueue arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.cache.LocalCache$AbstractReferenceEntry.<init>
        // Доступ к полям: com.google.common.cache.LocalCache$AccessQueue$1.this$0, com.google.common.cache.LocalCache$AccessQueue$1.nextAccess, com.google.common.cache.LocalCache$AccessQueue$1.previousAccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getAccessTime() {
        // Байткод инструкций: 2
        // Числовые константы: 9223372036854775807
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setAccessTime(long arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.cache.LocalCache$ReferenceEntry getNextInAccessQueue() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.cache.LocalCache$AccessQueue$1.nextAccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setNextInAccessQueue(com.google.common.cache.LocalCache$ReferenceEntry arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.cache.LocalCache$AccessQueue$1.nextAccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.cache.LocalCache$ReferenceEntry getPreviousInAccessQueue() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.cache.LocalCache$AccessQueue$1.previousAccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPreviousInAccessQueue(com.google.common.cache.LocalCache$ReferenceEntry arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.cache.LocalCache$AccessQueue$1.previousAccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
