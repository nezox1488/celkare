package com.sun.javafx.geom;

// Декомпилировано с демаппингом из: com/sun/javafx/geom/FlatteningPathIterator.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class FlatteningPathIterator implements com.sun.javafx.geom.PathIterator {

    // ========== ПОЛЯ ==========
    static final int GROW_SIZE = 24;
    com.sun.javafx.geom.PathIterator src;
    float squareflat;
    int limit;
    volatile float[] hold;
    float curx;
    float cury;
    float movx;
    float movy;
    int holdType;
    int holdEnd;
    int holdIndex;
    int[] levels;
    int levelIndex;
    boolean done;

    // ========== МЕТОДЫ ==========

    public FlatteningPathIterator(com.sun.javafx.geom.PathIterator arg0, float arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.geom.FlatteningPathIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FlatteningPathIterator(com.sun.javafx.geom.PathIterator arg0, float arg1, int arg2) {
        // Байткод инструкций: 45
        // Строковые константы: "flatness must be >= 0", "limit must be >= 0"
        // Вызовы методов: java.lang.Object.<init>, java.lang.IllegalArgumentException.<init>, com.sun.javafx.geom.FlatteningPathIterator.next
        // Доступ к полям: com.sun.javafx.geom.FlatteningPathIterator.hold, com.sun.javafx.geom.FlatteningPathIterator.src, com.sun.javafx.geom.FlatteningPathIterator.squareflat, com.sun.javafx.geom.FlatteningPathIterator.limit, com.sun.javafx.geom.FlatteningPathIterator.levels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getFlatness() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Math.sqrt
        // Доступ к полям: com.sun.javafx.geom.FlatteningPathIterator.squareflat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public int getRecursionLimit() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.FlatteningPathIterator.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getWindingRule() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.geom.PathIterator.getWindingRule
        // Доступ к полям: com.sun.javafx.geom.FlatteningPathIterator.src
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isDone() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.FlatteningPathIterator.done
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void ensureHoldCapacity(int arg0) {
        // Байткод инструкций: 49
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: com.sun.javafx.geom.FlatteningPathIterator.holdIndex, com.sun.javafx.geom.FlatteningPathIterator.hold, com.sun.javafx.geom.FlatteningPathIterator.holdEnd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void next() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.geom.FlatteningPathIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void next(boolean arg0) {
        // Байткод инструкций: 448
        // Вызовы методов: com.sun.javafx.geom.PathIterator.next, com.sun.javafx.geom.PathIterator.isDone, com.sun.javafx.geom.PathIterator.currentSegment, com.sun.javafx.geom.QuadCurve2D.getFlatnessSq, com.sun.javafx.geom.FlatteningPathIterator.ensureHoldCapacity и другие...
        // Доступ к полям: com.sun.javafx.geom.FlatteningPathIterator.holdIndex, com.sun.javafx.geom.FlatteningPathIterator.holdEnd, com.sun.javafx.geom.FlatteningPathIterator.src, com.sun.javafx.geom.FlatteningPathIterator.done, com.sun.javafx.geom.FlatteningPathIterator.hold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int currentSegment(float[] arg0) {
        // Байткод инструкций: 42
        // Строковые константы: "flattening iterator out of bou..."
        // Вызовы методов: com.sun.javafx.geom.FlatteningPathIterator.isDone, java.util.NoSuchElementException.<init>
        // Доступ к полям: com.sun.javafx.geom.FlatteningPathIterator.holdType, com.sun.javafx.geom.FlatteningPathIterator.hold, com.sun.javafx.geom.FlatteningPathIterator.holdIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
