package com.sun.javafx.geom;

// Декомпилировано с демаппингом из: com/sun/javafx/geom/Path2D$Iterator.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

abstract class Path2D$Iterator implements com.sun.javafx.geom.PathIterator {

    // ========== ПОЛЯ ==========
    int typeIdx;
    int pointIdx;
    com.sun.javafx.geom.Path2D path;

    // ========== МЕТОДЫ ==========

    Path2D$Iterator(com.sun.javafx.geom.Path2D arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.javafx.geom.Path2D$Iterator.path
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getWindingRule() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.geom.Path2D.getWindingRule
        // Доступ к полям: com.sun.javafx.geom.Path2D$Iterator.path
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isDone() {
        // Байткод инструкций: 12
        // Доступ к полям: com.sun.javafx.geom.Path2D$Iterator.typeIdx, com.sun.javafx.geom.Path2D$Iterator.path, com.sun.javafx.geom.Path2D.numTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void next() {
        // Байткод инструкций: 21
        // Доступ к полям: com.sun.javafx.geom.Path2D$Iterator.path, com.sun.javafx.geom.Path2D.pointTypes, com.sun.javafx.geom.Path2D$Iterator.typeIdx, com.sun.javafx.geom.Path2D$Iterator.pointIdx, com.sun.javafx.geom.Path2D.curvecoords
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
