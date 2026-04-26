package com.sun.javafx.scene.traversal;

// Декомпилировано с демаппингом из: com/sun/javafx/scene/traversal/TraversalEngine.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class TraversalEngine {

    // ========== ПОЛЯ ==========
    static final com.sun.javafx.scene.traversal.Algorithm DEFAULT_ALGORITHM;
    private final com.sun.javafx.scene.traversal.TraversalContext context;
    private final com.sun.javafx.scene.traversal.TraversalEngine$TempEngineContext tempEngineContext;
    protected final com.sun.javafx.scene.traversal.Algorithm algorithm;
    private final javafx.geometry.Bounds initialBounds;
    private final java.util.ArrayList listeners;

    // ========== МЕТОДЫ ==========

    protected TraversalEngine(com.sun.javafx.scene.traversal.Algorithm arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.scene.traversal.TraversalEngine$EngineContext.<init>, com.sun.javafx.scene.traversal.TraversalEngine$TempEngineContext.<init>, javafx.geometry.BoundingBox.<init>, java.util.ArrayList.<init>
        // Доступ к полям: com.sun.javafx.scene.traversal.TraversalEngine.context, com.sun.javafx.scene.traversal.TraversalEngine.tempEngineContext, com.sun.javafx.scene.traversal.TraversalEngine.initialBounds, com.sun.javafx.scene.traversal.TraversalEngine.listeners, com.sun.javafx.scene.traversal.TraversalEngine.algorithm
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected TraversalEngine() {
        // Байткод инструкций: 32
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.scene.traversal.TraversalEngine$EngineContext.<init>, com.sun.javafx.scene.traversal.TraversalEngine$TempEngineContext.<init>, javafx.geometry.BoundingBox.<init>, java.util.ArrayList.<init>
        // Доступ к полям: com.sun.javafx.scene.traversal.TraversalEngine.context, com.sun.javafx.scene.traversal.TraversalEngine.tempEngineContext, com.sun.javafx.scene.traversal.TraversalEngine.initialBounds, com.sun.javafx.scene.traversal.TraversalEngine.listeners, com.sun.javafx.scene.traversal.TraversalEngine.algorithm
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void addTraverseListener(com.sun.javafx.scene.traversal.TraverseListener arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.ArrayList.add
        // Доступ к полям: com.sun.javafx.scene.traversal.TraversalEngine.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void notifyTraversedTo(javafx.scene.Node arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.ArrayList.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.sun.javafx.scene.traversal.TraversalEngine.getRoot, com.sun.javafx.scene.traversal.TraversalEngine.getLayoutBounds
        // Доступ к полям: com.sun.javafx.scene.traversal.TraversalEngine.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.Node select(javafx.scene.Node arg0, com.sun.javafx.scene.traversal.Direction arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.scene.traversal.Algorithm.select
        // Доступ к полям: com.sun.javafx.scene.traversal.TraversalEngine.algorithm, com.sun.javafx.scene.traversal.TraversalEngine.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.scene.Node selectFirst() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.scene.traversal.Algorithm.selectFirst
        // Доступ к полям: com.sun.javafx.scene.traversal.TraversalEngine.algorithm, com.sun.javafx.scene.traversal.TraversalEngine.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.scene.Node selectLast() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.scene.traversal.Algorithm.selectLast
        // Доступ к полям: com.sun.javafx.scene.traversal.TraversalEngine.algorithm, com.sun.javafx.scene.traversal.TraversalEngine.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract javafx.scene.Parent getRoot();

    public final boolean canTraverse() {
        // Байткод инструкций: 9
        // Доступ к полям: com.sun.javafx.scene.traversal.TraversalEngine.algorithm
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private javafx.geometry.Bounds getLayoutBounds(javafx.scene.Node arg0, javafx.scene.Parent arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: javafx.scene.Node.getLayoutBounds, javafx.scene.Node.localToScene, javafx.scene.Parent.sceneToLocal
        // Доступ к полям: com.sun.javafx.scene.traversal.TraversalEngine.initialBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
