package com.sun.javafx.scene.traversal;

// Декомпилировано с демаппингом из: com/sun/javafx/scene/traversal/WeightedClosestCorner.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class WeightedClosestCorner implements com.sun.javafx.scene.traversal.Algorithm {

    // ========== МЕТОДЫ ==========

    WeightedClosestCorner() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isOnAxis(com.sun.javafx.scene.traversal.Direction arg0, javafx.geometry.Bounds arg1, javafx.geometry.Bounds arg2) {
        // Байткод инструкций: 48
        // Вызовы методов: javafx.geometry.Bounds.getMinX, javafx.geometry.Bounds.getMaxX, javafx.geometry.Bounds.getMinY, javafx.geometry.Bounds.getMaxY
        // Доступ к полям: com.sun.javafx.scene.traversal.Direction.UP, com.sun.javafx.scene.traversal.Direction.DOWN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private double outDistance(com.sun.javafx.scene.traversal.Direction arg0, javafx.geometry.Bounds arg1, javafx.geometry.Bounds arg2) {
        // Байткод инструкций: 42
        // Вызовы методов: javafx.geometry.Bounds.getMinY, javafx.geometry.Bounds.getMaxY, javafx.geometry.Bounds.getMinX, javafx.geometry.Bounds.getMaxX
        // Доступ к полям: com.sun.javafx.scene.traversal.Direction.UP, com.sun.javafx.scene.traversal.Direction.DOWN, com.sun.javafx.scene.traversal.Direction.LEFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double centerSideDistance(com.sun.javafx.scene.traversal.Direction arg0, javafx.geometry.Bounds arg1, javafx.geometry.Bounds arg2) {
        // Байткод инструкций: 47
        // Числовые константы: 2.0, 2.0, 2.0, 2.0
        // Вызовы методов: javafx.geometry.Bounds.getMinX, javafx.geometry.Bounds.getWidth, javafx.geometry.Bounds.getMinY, javafx.geometry.Bounds.getHeight, java.lang.Math.abs
        // Доступ к полям: com.sun.javafx.scene.traversal.Direction.UP, com.sun.javafx.scene.traversal.Direction.DOWN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double cornerSideDistance(com.sun.javafx.scene.traversal.Direction arg0, javafx.geometry.Bounds arg1, javafx.geometry.Bounds arg2) {
        // Байткод инструкций: 52
        // Вызовы методов: javafx.geometry.Bounds.getMinX, javafx.geometry.Bounds.getMaxX, javafx.geometry.Bounds.getMinY, javafx.geometry.Bounds.getMaxY и другие...
        // Доступ к полям: com.sun.javafx.scene.traversal.Direction.UP, com.sun.javafx.scene.traversal.Direction.DOWN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public javafx.scene.Node select(javafx.scene.Node arg0, com.sun.javafx.scene.traversal.Direction arg1, com.sun.javafx.scene.traversal.TraversalContext arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.javafx.scene.traversal.TraversalContext.getAllTargetNodes, com.sun.javafx.scene.traversal.TraversalContext.getSceneLayoutBounds, com.sun.javafx.scene.traversal.WeightedClosestCorner.traverse, java.util.List.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.Node selectFirst(com.sun.javafx.scene.traversal.TraversalContext arg0) {
        // Байткод инструкций: 78
        // Вызовы методов: com.sun.javafx.scene.traversal.TraversalContext.getAllTargetNodes, javafx.geometry.Point2D.<init>, java.util.List.size, java.util.List.get, com.sun.javafx.scene.traversal.TraversalContext.getSceneLayoutBounds и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.Node selectLast(com.sun.javafx.scene.traversal.TraversalContext arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int traverse(javafx.geometry.Bounds arg0, com.sun.javafx.scene.traversal.Direction arg1, java.util.List arg2, com.sun.javafx.scene.traversal.TraversalContext arg3) {
        // Байткод инструкций: 29
        // Вызовы методов: com.sun.javafx.scene.traversal.WeightedClosestCorner.trav1D, com.sun.javafx.scene.traversal.WeightedClosestCorner.trav2D
        // Доступ к полям: com.sun.javafx.scene.traversal.Direction.NEXT, com.sun.javafx.scene.traversal.Direction.NEXT_IN_LINE, com.sun.javafx.scene.traversal.Direction.PREVIOUS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int trav2D(javafx.geometry.Bounds arg0, com.sun.javafx.scene.traversal.Direction arg1, java.util.List arg2, com.sun.javafx.scene.traversal.TraversalContext arg3) {
        // Байткод инструкций: 88
        // Числовые константы: 100.0, 100000.0, 9.0
        // Вызовы методов: java.util.List.size, java.util.List.get, com.sun.javafx.scene.traversal.TraversalContext.getSceneLayoutBounds, com.sun.javafx.scene.traversal.WeightedClosestCorner.outDistance, com.sun.javafx.scene.traversal.WeightedClosestCorner.isOnAxis и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int compare1D(javafx.geometry.Bounds arg0, javafx.geometry.Bounds arg1) {
        // Байткод инструкций: 91
        // Числовые константы: 2.0, 2.0, 2.0, 2.0
        // Вызовы методов: javafx.geometry.Bounds.getMinY, javafx.geometry.Bounds.getMaxY, javafx.geometry.Bounds.getMinX, javafx.geometry.Bounds.getMaxX, java.lang.Object.hashCode и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int compare1D(javafx.geometry.Bounds arg0, javafx.geometry.Bounds arg1, com.sun.javafx.scene.traversal.Direction arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.javafx.scene.traversal.WeightedClosestCorner.compare1D
        // Доступ к полям: com.sun.javafx.scene.traversal.Direction.PREVIOUS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int trav1D(javafx.geometry.Bounds arg0, com.sun.javafx.scene.traversal.Direction arg1, java.util.List arg2, com.sun.javafx.scene.traversal.TraversalContext arg3) {
        // Байткод инструкций: 82
        // Вызовы методов: java.util.List.size, java.util.List.get, com.sun.javafx.scene.traversal.TraversalContext.getSceneLayoutBounds, com.sun.javafx.scene.traversal.WeightedClosestCorner.compare1D и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
