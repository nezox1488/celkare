package org.lwjgl.system.jemalloc;

// Декомпилировано с демаппингом из: org/lwjgl/system/jemalloc/JEmallocAllocator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class JEmallocAllocator implements org.lwjgl.system.MemoryUtil$MemoryAllocator {

    // ========== МЕТОДЫ ==========

    public JEmallocAllocator() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getMalloc() {
        // Байткод инструкций: 2
        // Доступ к полям: org.lwjgl.system.jemalloc.JEmalloc$Functions.malloc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getCalloc() {
        // Байткод инструкций: 2
        // Доступ к полям: org.lwjgl.system.jemalloc.JEmalloc$Functions.calloc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getRealloc() {
        // Байткод инструкций: 2
        // Доступ к полям: org.lwjgl.system.jemalloc.JEmalloc$Functions.realloc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getFree() {
        // Байткод инструкций: 2
        // Доступ к полям: org.lwjgl.system.jemalloc.JEmalloc$Functions.free
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getAlignedAlloc() {
        // Байткод инструкций: 2
        // Доступ к полям: org.lwjgl.system.jemalloc.JEmalloc$Functions.aligned_alloc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getAlignedFree() {
        // Байткод инструкций: 2
        // Доступ к полям: org.lwjgl.system.jemalloc.JEmalloc$Functions.free
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long malloc(long arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.lwjgl.system.jemalloc.JEmalloc.nje_malloc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long calloc(long arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.jemalloc.JEmalloc.nje_calloc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long realloc(long arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.jemalloc.JEmalloc.nje_realloc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void free(long arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.lwjgl.system.jemalloc.JEmalloc.nje_free
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long aligned_alloc(long arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.jemalloc.JEmalloc.nje_aligned_alloc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void aligned_free(long arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.lwjgl.system.jemalloc.JEmalloc.nje_free
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
