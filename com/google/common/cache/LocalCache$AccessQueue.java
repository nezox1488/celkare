package com.google.common.cache;

// Декомпилировано с демаппингом из: com/google/common/cache/LocalCache$AccessQueue.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class LocalCache$AccessQueue extends java.util.AbstractQueue {

    // ========== ПОЛЯ ==========
    final com.google.common.cache.LocalCache$ReferenceEntry head;

    // ========== МЕТОДЫ ==========

    LocalCache$AccessQueue() {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.AbstractQueue.<init>, com.google.common.cache.LocalCache$AccessQueue$1.<init>
        // Доступ к полям: com.google.common.cache.LocalCache$AccessQueue.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean offer(com.google.common.cache.LocalCache$ReferenceEntry arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.cache.LocalCache$ReferenceEntry.getPreviousInAccessQueue, com.google.common.cache.LocalCache$ReferenceEntry.getNextInAccessQueue, com.google.common.cache.LocalCache.connectAccessOrder
        // Доступ к полям: com.google.common.cache.LocalCache$AccessQueue.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.google.common.cache.LocalCache$ReferenceEntry peek() {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.cache.LocalCache$ReferenceEntry.getNextInAccessQueue
        // Доступ к полям: com.google.common.cache.LocalCache$AccessQueue.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.cache.LocalCache$ReferenceEntry poll() {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.cache.LocalCache$ReferenceEntry.getNextInAccessQueue, com.google.common.cache.LocalCache$AccessQueue.remove
        // Доступ к полям: com.google.common.cache.LocalCache$AccessQueue.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.google.common.cache.LocalCache$ReferenceEntry.getPreviousInAccessQueue, com.google.common.cache.LocalCache$ReferenceEntry.getNextInAccessQueue, com.google.common.cache.LocalCache.connectAccessOrder, com.google.common.cache.LocalCache.nullifyAccessOrder
        // Доступ к полям: com.google.common.cache.LocalCache$NullEntry.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.cache.LocalCache$ReferenceEntry.getNextInAccessQueue
        // Доступ к полям: com.google.common.cache.LocalCache$NullEntry.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.cache.LocalCache$ReferenceEntry.getNextInAccessQueue
        // Доступ к полям: com.google.common.cache.LocalCache$AccessQueue.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.cache.LocalCache$ReferenceEntry.getNextInAccessQueue
        // Доступ к полям: com.google.common.cache.LocalCache$AccessQueue.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 29
        // Вызовы методов: com.google.common.cache.LocalCache$ReferenceEntry.getNextInAccessQueue, com.google.common.cache.LocalCache.nullifyAccessOrder, com.google.common.cache.LocalCache$ReferenceEntry.setNextInAccessQueue, com.google.common.cache.LocalCache$ReferenceEntry.setPreviousInAccessQueue
        // Доступ к полям: com.google.common.cache.LocalCache$AccessQueue.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.cache.LocalCache$AccessQueue.peek, com.google.common.cache.LocalCache$AccessQueue$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object peek() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.cache.LocalCache$AccessQueue.peek
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object poll() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.cache.LocalCache$AccessQueue.poll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean offer(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.cache.LocalCache$AccessQueue.offer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
