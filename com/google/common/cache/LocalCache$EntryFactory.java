package com.google.common.cache;

// Декомпилировано с демаппингом из: com/google/common/cache/LocalCache$EntryFactory.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract enum LocalCache$EntryFactory extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final com.google.common.cache.LocalCache$EntryFactory STRONG;
    public static final com.google.common.cache.LocalCache$EntryFactory STRONG_ACCESS;
    public static final com.google.common.cache.LocalCache$EntryFactory STRONG_WRITE;
    public static final com.google.common.cache.LocalCache$EntryFactory STRONG_ACCESS_WRITE;
    public static final com.google.common.cache.LocalCache$EntryFactory WEAK;
    public static final com.google.common.cache.LocalCache$EntryFactory WEAK_ACCESS;
    public static final com.google.common.cache.LocalCache$EntryFactory WEAK_WRITE;
    public static final com.google.common.cache.LocalCache$EntryFactory WEAK_ACCESS_WRITE;
    static final int ACCESS_MASK = 1;
    static final int WRITE_MASK = 2;
    static final int WEAK_MASK = 4;
    static final com.google.common.cache.LocalCache$EntryFactory[] factories;
    private static final com.google.common.cache.LocalCache$EntryFactory[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static com.google.common.cache.LocalCache$EntryFactory[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lcom.google.common.cache.LocalCache$EntryFactory;.clone
        // Доступ к полям: com.google.common.cache.LocalCache$EntryFactory.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.cache.LocalCache$EntryFactory valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private LocalCache$EntryFactory(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.google.common.cache.LocalCache$EntryFactory getFactory(com.google.common.cache.LocalCache$Strength arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 29
        // Доступ к полям: com.google.common.cache.LocalCache$Strength.WEAK, com.google.common.cache.LocalCache$EntryFactory.factories
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract com.google.common.cache.LocalCache$ReferenceEntry newEntry(com.google.common.cache.LocalCache$Segment arg0, java.lang.Object arg1, int arg2, com.google.common.cache.LocalCache$ReferenceEntry arg3);

    com.google.common.cache.LocalCache$ReferenceEntry copyEntry(com.google.common.cache.LocalCache$Segment arg0, com.google.common.cache.LocalCache$ReferenceEntry arg1, com.google.common.cache.LocalCache$ReferenceEntry arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.cache.LocalCache$ReferenceEntry.getKey, com.google.common.cache.LocalCache$ReferenceEntry.getHash, com.google.common.cache.LocalCache$EntryFactory.newEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void copyAccessEntry(com.google.common.cache.LocalCache$ReferenceEntry arg0, com.google.common.cache.LocalCache$ReferenceEntry arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.cache.LocalCache$ReferenceEntry.getAccessTime, com.google.common.cache.LocalCache$ReferenceEntry.setAccessTime, com.google.common.cache.LocalCache$ReferenceEntry.getPreviousInAccessQueue, com.google.common.cache.LocalCache.connectAccessOrder, com.google.common.cache.LocalCache$ReferenceEntry.getNextInAccessQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void copyWriteEntry(com.google.common.cache.LocalCache$ReferenceEntry arg0, com.google.common.cache.LocalCache$ReferenceEntry arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.cache.LocalCache$ReferenceEntry.getWriteTime, com.google.common.cache.LocalCache$ReferenceEntry.setWriteTime, com.google.common.cache.LocalCache$ReferenceEntry.getPreviousInWriteQueue, com.google.common.cache.LocalCache.connectWriteOrder, com.google.common.cache.LocalCache$ReferenceEntry.getNextInWriteQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    LocalCache$EntryFactory(java.lang.String arg0, int arg1, com.google.common.cache.LocalCache$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.cache.LocalCache$EntryFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
