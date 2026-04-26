package com.sun.javafx.geom;

// Декомпилировано с демаппингом из: com/sun/javafx/geom/DirtyRegionPool.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class DirtyRegionPool {

    // ========== ПОЛЯ ==========
    private static final int POOL_SIZE_MIN = 4;
    private static final int EXPIRATION_TIME = 3000;
    private static final int COUNT_BETWEEN_EXPIRATION_CHECK = 90;
    private final int containerSize;
    private int clearCounter;
    private final java.util.Deque fixed;
    private final java.util.Deque unlocked;
    private final java.util.Deque locked;

    // ========== МЕТОДЫ ==========

    public DirtyRegionPool(int arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.Object.<init>, java.util.LinkedList.<init>, com.sun.javafx.geom.DirtyRegionContainer.<init>, java.util.Deque.add
        // Доступ к полям: com.sun.javafx.geom.DirtyRegionPool.clearCounter, com.sun.javafx.geom.DirtyRegionPool.containerSize, com.sun.javafx.geom.DirtyRegionPool.fixed, com.sun.javafx.geom.DirtyRegionPool.unlocked, com.sun.javafx.geom.DirtyRegionPool.locked
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.DirtyRegionContainer checkOut() {
        // Байткод инструкций: 46
        // Числовые константы: -1
        // Вызовы методов: com.sun.javafx.geom.DirtyRegionPool.clearExpired, java.util.Deque.isEmpty, java.util.Deque.pop, java.util.Deque.push, com.sun.javafx.geom.DirtyRegionContainer.<init>
        // Доступ к полям: com.sun.javafx.geom.DirtyRegionPool.fixed, com.sun.javafx.geom.DirtyRegionPool.unlocked, com.sun.javafx.geom.DirtyRegionPool.locked, com.sun.javafx.geom.DirtyRegionPool$PoolItem.container, com.sun.javafx.geom.DirtyRegionPool.containerSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void checkIn(com.sun.javafx.geom.DirtyRegionContainer arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: com.sun.javafx.geom.DirtyRegionContainer.reset, java.util.Deque.isEmpty, java.util.Deque.push, java.util.Deque.pop, java.lang.System.currentTimeMillis
        // Доступ к полям: com.sun.javafx.geom.DirtyRegionPool.locked, com.sun.javafx.geom.DirtyRegionPool.fixed, com.sun.javafx.geom.DirtyRegionPool$PoolItem.container, com.sun.javafx.geom.DirtyRegionPool$PoolItem.timeStamp, com.sun.javafx.geom.DirtyRegionPool.unlocked
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void clearExpired() {
        // Байткод инструкций: 46
        // Числовые константы: 3000
        // Вызовы методов: java.util.Deque.isEmpty, java.util.Deque.peekLast, java.lang.System.currentTimeMillis, java.util.Deque.removeLast
        // Доступ к полям: com.sun.javafx.geom.DirtyRegionPool.unlocked, com.sun.javafx.geom.DirtyRegionPool.clearCounter, com.sun.javafx.geom.DirtyRegionPool$PoolItem.timeStamp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
