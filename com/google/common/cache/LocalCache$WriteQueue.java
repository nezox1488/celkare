package com.google.common.cache;

// Декомпилировано с демаппингом из: com/google/common/cache/LocalCache$WriteQueue.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class LocalCache$WriteQueue extends java.util.AbstractQueue {

    // ========== ПОЛЯ ==========
    final com.google.common.cache.LocalCache$ReferenceEntry head;

    // ========== МЕТОДЫ ==========

    LocalCache$WriteQueue() {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.AbstractQueue.<init>, com.google.common.cache.LocalCache$WriteQueue$1.<init>
        // Доступ к полям: com.google.common.cache.LocalCache$WriteQueue.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean offer(com.google.common.cache.LocalCache$ReferenceEntry arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.cache.LocalCache$ReferenceEntry.getPreviousInWriteQueue, com.google.common.cache.LocalCache$ReferenceEntry.getNextInWriteQueue, com.google.common.cache.LocalCache.connectWriteOrder
        // Доступ к полям: com.google.common.cache.LocalCache$WriteQueue.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.google.common.cache.LocalCache$ReferenceEntry peek() {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.cache.LocalCache$ReferenceEntry.getNextInWriteQueue
        // Доступ к полям: com.google.common.cache.LocalCache$WriteQueue.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.cache.LocalCache$ReferenceEntry poll() {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.cache.LocalCache$ReferenceEntry.getNextInWriteQueue, com.google.common.cache.LocalCache$WriteQueue.remove
        // Доступ к полям: com.google.common.cache.LocalCache$WriteQueue.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.google.common.cache.LocalCache$ReferenceEntry.getPreviousInWriteQueue, com.google.common.cache.LocalCache$ReferenceEntry.getNextInWriteQueue, com.google.common.cache.LocalCache.connectWriteOrder, com.google.common.cache.LocalCache.nullifyWriteOrder
        // Доступ к полям: com.google.common.cache.LocalCache$NullEntry.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.cache.LocalCache$ReferenceEntry.getNextInWriteQueue
        // Доступ к полям: com.google.common.cache.LocalCache$NullEntry.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.cache.LocalCache$ReferenceEntry.getNextInWriteQueue
        // Доступ к полям: com.google.common.cache.LocalCache$WriteQueue.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.cache.LocalCache$ReferenceEntry.getNextInWriteQueue
        // Доступ к полям: com.google.common.cache.LocalCache$WriteQueue.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 29
        // Вызовы методов: com.google.common.cache.LocalCache$ReferenceEntry.getNextInWriteQueue, com.google.common.cache.LocalCache.nullifyWriteOrder, com.google.common.cache.LocalCache$ReferenceEntry.setNextInWriteQueue, com.google.common.cache.LocalCache$ReferenceEntry.setPreviousInWriteQueue
        // Доступ к полям: com.google.common.cache.LocalCache$WriteQueue.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.cache.LocalCache$WriteQueue.peek, com.google.common.cache.LocalCache$WriteQueue$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object peek() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.cache.LocalCache$WriteQueue.peek
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object poll() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.cache.LocalCache$WriteQueue.poll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean offer(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.cache.LocalCache$WriteQueue.offer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
