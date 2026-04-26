package com.viaversion.viaversion.libs.fastutil;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/PriorityQueue.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface PriorityQueue {

    // ========== МЕТОДЫ ==========

    public abstract void enqueue(java.lang.Object arg0);

    public abstract java.lang.Object dequeue();

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.PriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract int size();

    public abstract void clear();

    public abstract java.lang.Object first();

    public java.lang.Object last() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void changed() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract java.util.Comparator comparator();

}
