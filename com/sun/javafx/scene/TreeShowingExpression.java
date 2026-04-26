package com.sun.javafx.scene;

// Декомпилировано с демаппингом из: com/sun/javafx/scene/TreeShowingExpression.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class TreeShowingExpression extends javafx.beans.binding.BooleanExpression {

    // ========== ПОЛЯ ==========
    private final javafx.beans.value.ChangeListener windowShowingChangedListener;
    private final javafx.beans.value.ChangeListener sceneWindowChangedListener;
    private final javafx.beans.value.ChangeListener nodeSceneChangedListener;
    private final javafx.scene.Node node;
    private com.sun.javafx.binding.ExpressionHelper helper;
    private boolean valid;
    private boolean treeShowing;

    // ========== МЕТОДЫ ==========

    public TreeShowingExpression(javafx.scene.Node arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: javafx.beans.binding.BooleanExpression.<init>, javafx.scene.Node.sceneProperty, javafx.beans.property.ReadOnlyObjectProperty.addListener, com.sun.javafx.scene.NodeHelper.treeVisibleProperty, javafx.beans.binding.BooleanExpression.addListener
        // Доступ к полям: com.sun.javafx.scene.TreeShowingExpression.windowShowingChangedListener, com.sun.javafx.scene.TreeShowingExpression.sceneWindowChangedListener, com.sun.javafx.scene.TreeShowingExpression.nodeSceneChangedListener, com.sun.javafx.scene.TreeShowingExpression.node
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void dispose() {
        // Байткод инструкций: 22
        // Вызовы методов: javafx.scene.Node.sceneProperty, javafx.beans.property.ReadOnlyObjectProperty.removeListener, com.sun.javafx.scene.NodeHelper.treeVisibleProperty, javafx.beans.binding.BooleanExpression.removeListener, javafx.scene.Node.getScene
        // Доступ к полям: com.sun.javafx.scene.TreeShowingExpression.node, com.sun.javafx.scene.TreeShowingExpression.nodeSceneChangedListener, com.sun.javafx.scene.TreeShowingExpression.windowShowingChangedListener, com.sun.javafx.scene.TreeShowingExpression.valid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addListener(javafx.beans.InvalidationListener arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.binding.ExpressionHelper.addListener
        // Доступ к полям: com.sun.javafx.scene.TreeShowingExpression.helper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeListener(javafx.beans.InvalidationListener arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.binding.ExpressionHelper.removeListener
        // Доступ к полям: com.sun.javafx.scene.TreeShowingExpression.helper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addListener(javafx.beans.value.ChangeListener arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.binding.ExpressionHelper.addListener
        // Доступ к полям: com.sun.javafx.scene.TreeShowingExpression.helper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeListener(javafx.beans.value.ChangeListener arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.binding.ExpressionHelper.removeListener
        // Доступ к полям: com.sun.javafx.scene.TreeShowingExpression.helper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void invalidate() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.binding.ExpressionHelper.fireValueChangedEvent
        // Доступ к полям: com.sun.javafx.scene.TreeShowingExpression.valid, com.sun.javafx.scene.TreeShowingExpression.helper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean get() {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.scene.TreeShowingExpression.updateTreeShowing
        // Доступ к полям: com.sun.javafx.scene.TreeShowingExpression.valid, com.sun.javafx.scene.TreeShowingExpression.treeShowing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void sceneChanged(javafx.scene.Scene arg0, javafx.scene.Scene arg1) {
        // Байткод инструкций: 35
        // Вызовы методов: javafx.scene.Scene.windowProperty, javafx.beans.property.ReadOnlyObjectProperty.removeListener, javafx.beans.property.ReadOnlyObjectProperty.addListener, javafx.scene.Scene.getWindow, com.sun.javafx.scene.TreeShowingExpression.windowChanged
        // Доступ к полям: com.sun.javafx.scene.TreeShowingExpression.sceneWindowChangedListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void windowChanged(javafx.stage.Window arg0, javafx.stage.Window arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: javafx.stage.Window.showingProperty, javafx.beans.property.ReadOnlyBooleanProperty.removeListener, javafx.beans.property.ReadOnlyBooleanProperty.addListener, com.sun.javafx.scene.TreeShowingExpression.updateTreeShowing
        // Доступ к полям: com.sun.javafx.scene.TreeShowingExpression.windowShowingChangedListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void updateTreeShowing() {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.scene.NodeHelper.isTreeShowing, com.sun.javafx.scene.TreeShowingExpression.invalidate
        // Доступ к полям: com.sun.javafx.scene.TreeShowingExpression.node, com.sun.javafx.scene.TreeShowingExpression.treeShowing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$new$2(javafx.beans.value.ObservableValue arg0, javafx.scene.Scene arg1, javafx.scene.Scene arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.scene.TreeShowingExpression.sceneChanged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$new$1(javafx.beans.value.ObservableValue arg0, javafx.stage.Window arg1, javafx.stage.Window arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.scene.TreeShowingExpression.windowChanged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$new$0(javafx.beans.value.ObservableValue arg0, java.lang.Boolean arg1, java.lang.Boolean arg2) {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.scene.TreeShowingExpression.updateTreeShowing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
