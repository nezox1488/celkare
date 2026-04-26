package com.sun.javafx.scene.traversal;

// Декомпилировано с демаппингом из: com/sun/javafx/scene/traversal/TraversalEngine$BaseEngineContext.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

abstract class TraversalEngine$BaseEngineContext implements com.sun.javafx.scene.traversal.TraversalContext {

    // ========== ПОЛЯ ==========
    final com.sun.javafx.scene.traversal.TraversalEngine this$0;

    // ========== МЕТОДЫ ==========

    private TraversalEngine$BaseEngineContext(com.sun.javafx.scene.traversal.TraversalEngine arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.javafx.scene.traversal.TraversalEngine$BaseEngineContext.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List getAllTargetNodes() {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.ArrayList.<init>, com.sun.javafx.scene.traversal.TraversalEngine$BaseEngineContext.getRoot, com.sun.javafx.scene.traversal.TraversalEngine$BaseEngineContext.addFocusableChildrenToList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Bounds getSceneLayoutBounds(javafx.scene.Node arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.scene.traversal.TraversalEngine.getLayoutBounds
        // Доступ к полям: com.sun.javafx.scene.traversal.TraversalEngine$BaseEngineContext.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void addFocusableChildrenToList(java.util.List arg0, javafx.scene.Parent arg1) {
        // Байткод инструкций: 43
        // Вызовы методов: javafx.scene.Parent.getChildrenUnmodifiable, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, javafx.scene.Node.isFocusTraversable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.scene.Node selectFirstInParent(javafx.scene.Parent arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.scene.traversal.TraversalEngine$TempEngineContext.setRoot, com.sun.javafx.scene.traversal.Algorithm.selectFirst
        // Доступ к полям: com.sun.javafx.scene.traversal.TraversalEngine$BaseEngineContext.this$0, com.sun.javafx.scene.traversal.TraversalEngine.tempEngineContext, com.sun.javafx.scene.traversal.TraversalEngine.DEFAULT_ALGORITHM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.Node selectLastInParent(javafx.scene.Parent arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.scene.traversal.TraversalEngine$TempEngineContext.setRoot, com.sun.javafx.scene.traversal.Algorithm.selectLast
        // Доступ к полям: com.sun.javafx.scene.traversal.TraversalEngine$BaseEngineContext.this$0, com.sun.javafx.scene.traversal.TraversalEngine.tempEngineContext, com.sun.javafx.scene.traversal.TraversalEngine.DEFAULT_ALGORITHM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.Node selectInSubtree(javafx.scene.Parent arg0, javafx.scene.Node arg1, com.sun.javafx.scene.traversal.Direction arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.scene.traversal.TraversalEngine$TempEngineContext.setRoot, com.sun.javafx.scene.traversal.Algorithm.select
        // Доступ к полям: com.sun.javafx.scene.traversal.TraversalEngine$BaseEngineContext.this$0, com.sun.javafx.scene.traversal.TraversalEngine.tempEngineContext, com.sun.javafx.scene.traversal.TraversalEngine.DEFAULT_ALGORITHM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
