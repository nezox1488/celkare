package com.sun.javafx.scene.traversal;

// Декомпилировано с демаппингом из: com/sun/javafx/scene/traversal/ContainerTabOrder.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class ContainerTabOrder implements com.sun.javafx.scene.traversal.Algorithm {

    // ========== МЕТОДЫ ==========

    ContainerTabOrder() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.scene.Node select(javafx.scene.Node arg0, com.sun.javafx.scene.traversal.Direction arg1, com.sun.javafx.scene.traversal.TraversalContext arg2) {
        // Байткод инструкций: 49
        // Вызовы методов: com.sun.javafx.scene.traversal.Direction.ordinal, com.sun.javafx.scene.traversal.TraversalContext.getRoot, com.sun.javafx.scene.traversal.TabOrderHelper.findNextFocusablePeer, com.sun.javafx.scene.traversal.TabOrderHelper.findPreviousFocusablePeer, com.sun.javafx.scene.traversal.TraversalContext.getAllTargetNodes
        // Доступ к полям: com.sun.javafx.scene.traversal.ContainerTabOrder$1.$SwitchMap$com$sun$javafx$scene$traversal$Direction, com.sun.javafx.scene.traversal.Direction.NEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.Node selectFirst(com.sun.javafx.scene.traversal.TraversalContext arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.scene.traversal.TraversalContext.getRoot, com.sun.javafx.scene.traversal.TabOrderHelper.getFirstTargetNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.Node selectLast(com.sun.javafx.scene.traversal.TraversalContext arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.scene.traversal.TraversalContext.getRoot, com.sun.javafx.scene.traversal.TabOrderHelper.getLastTargetNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int trav2D(javafx.geometry.Bounds arg0, com.sun.javafx.scene.traversal.Direction arg1, java.util.List arg2, com.sun.javafx.scene.traversal.TraversalContext arg3) {
        // Байткод инструкций: 88
        // Числовые константы: 100.0, 100000.0, 9.0
        // Вызовы методов: java.util.List.size, java.util.List.get, com.sun.javafx.scene.traversal.TraversalContext.getSceneLayoutBounds, com.sun.javafx.scene.traversal.ContainerTabOrder.outDistance, com.sun.javafx.scene.traversal.ContainerTabOrder.isOnAxis и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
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

}
