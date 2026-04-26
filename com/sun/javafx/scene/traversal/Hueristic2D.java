package com.sun.javafx.scene.traversal;

// Декомпилировано с демаппингом из: com/sun/javafx/scene/traversal/Hueristic2D.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class Hueristic2D implements com.sun.javafx.scene.traversal.Algorithm {

    // ========== ПОЛЯ ==========
    protected javafx.scene.Node cacheStartTraversalNode;
    protected com.sun.javafx.scene.traversal.Direction cacheStartTraversalDirection;
    protected boolean reverseDirection;
    protected javafx.scene.Node cacheLastTraversalNode;
    protected java.util.Stack traversalNodeStack;
    private static final java.util.function.Function BOUNDS_TOP_SIDE;
    private static final java.util.function.Function BOUNDS_BOTTOM_SIDE;
    private static final java.util.function.Function BOUNDS_LEFT_SIDE;
    private static final java.util.function.Function BOUNDS_RIGHT_SIDE;

    // ========== МЕТОДЫ ==========

    Hueristic2D() {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.<init>, java.util.Stack.<init>
        // Доступ к полям: com.sun.javafx.scene.traversal.Hueristic2D.cacheStartTraversalNode, com.sun.javafx.scene.traversal.Hueristic2D.cacheStartTraversalDirection, com.sun.javafx.scene.traversal.Hueristic2D.reverseDirection, com.sun.javafx.scene.traversal.Hueristic2D.cacheLastTraversalNode, com.sun.javafx.scene.traversal.Hueristic2D.traversalNodeStack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.scene.Node select(javafx.scene.Node arg0, com.sun.javafx.scene.traversal.Direction arg1, com.sun.javafx.scene.traversal.TraversalContext arg2) {
        // Байткод инструкций: 140
        // Вызовы методов: com.sun.javafx.scene.traversal.Hueristic2D.cacheTraversal, com.sun.javafx.scene.traversal.Direction.equals, com.sun.javafx.scene.traversal.TraversalContext.getRoot, com.sun.javafx.scene.traversal.TabOrderHelper.findNextFocusablePeer, com.sun.javafx.scene.traversal.TabOrderHelper.findPreviousFocusablePeer и другие...
        // Доступ к полям: com.sun.javafx.scene.traversal.Direction.NEXT, com.sun.javafx.scene.traversal.Direction.NEXT_IN_LINE, com.sun.javafx.scene.traversal.Direction.PREVIOUS, com.sun.javafx.scene.traversal.Direction.UP, com.sun.javafx.scene.traversal.Direction.DOWN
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

    private void cacheTraversal(javafx.scene.Node arg0, com.sun.javafx.scene.traversal.Direction arg1) {
        // Байткод инструкций: 95
        // Вызовы методов: java.util.Stack.empty, java.util.Stack.clear и другие...
        // Доступ к полям: com.sun.javafx.scene.traversal.Hueristic2D.traversalNodeStack, com.sun.javafx.scene.traversal.Hueristic2D.cacheLastTraversalNode, com.sun.javafx.scene.traversal.Direction.NEXT, com.sun.javafx.scene.traversal.Direction.PREVIOUS, com.sun.javafx.scene.traversal.Hueristic2D.reverseDirection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected javafx.scene.Node getNearestNodeUpOrDown(javafx.geometry.Bounds arg0, javafx.geometry.Bounds arg1, com.sun.javafx.scene.traversal.TraversalContext arg2, com.sun.javafx.scene.traversal.Direction arg3) {
        // Байткод инструкций: 1142
        // Числовые константы: 2.0, 2.0, 100.0, 100000.0, 9.0 и еще 11
        // Вызовы методов: com.sun.javafx.scene.traversal.TraversalContext.getAllTargetNodes, javafx.geometry.Bounds.getMinX, javafx.geometry.Bounds.getMinY, javafx.geometry.Bounds.getWidth, javafx.geometry.Bounds.getHeight и другие...
        // Доступ к полям: com.sun.javafx.scene.traversal.Direction.DOWN, com.sun.javafx.scene.traversal.Hueristic2D.BOUNDS_BOTTOM_SIDE, com.sun.javafx.scene.traversal.Hueristic2D.BOUNDS_TOP_SIDE, com.sun.javafx.scene.traversal.Direction.UP, com.sun.javafx.scene.traversal.Hueristic2D$TargetNode.node
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected javafx.scene.Node getNearestNodeLeftOrRight(javafx.geometry.Bounds arg0, javafx.geometry.Bounds arg1, com.sun.javafx.scene.traversal.TraversalContext arg2, com.sun.javafx.scene.traversal.Direction arg3) {
        // Байткод инструкций: 1106
        // Числовые константы: 2.0, 2.0, 100.0, 100000.0, 9.0 и еще 15
        // Вызовы методов: com.sun.javafx.scene.traversal.TraversalContext.getAllTargetNodes, javafx.geometry.Bounds.getMinX, javafx.geometry.Bounds.getMinY, javafx.geometry.Bounds.getWidth, javafx.geometry.Bounds.getHeight и другие...
        // Доступ к полям: com.sun.javafx.scene.traversal.Direction.LEFT, com.sun.javafx.scene.traversal.Hueristic2D.BOUNDS_LEFT_SIDE, com.sun.javafx.scene.traversal.Hueristic2D.BOUNDS_RIGHT_SIDE, com.sun.javafx.scene.traversal.Hueristic2D$TargetNode.node, com.sun.javafx.scene.traversal.Hueristic2D$TargetNode.bounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double findMin(double[] arg0) {
        // Байткод инструкций: 28
        // Числовые константы: 1.7976931348623157E308
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private static java.lang.Double lambda$static$3(javafx.geometry.Bounds arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.geometry.Bounds.getMaxX, java.lang.Double.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Double lambda$static$2(javafx.geometry.Bounds arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.geometry.Bounds.getMinX, java.lang.Double.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Double lambda$static$1(javafx.geometry.Bounds arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.geometry.Bounds.getMaxY, java.lang.Double.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Double lambda$static$0(javafx.geometry.Bounds arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.geometry.Bounds.getMinY, java.lang.Double.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
