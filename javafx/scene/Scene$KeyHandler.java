package javafx.scene;

// Декомпилировано с демаппингом из: javafx/scene/Scene$KeyHandler.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class Scene$KeyHandler {

    // ========== ПОЛЯ ==========
    private boolean windowFocused;
    private final javafx.beans.InvalidationListener sceneWindowFocusedListener;
    final javafx.scene.Scene this$0;

    // ========== МЕТОДЫ ==========

    Scene$KeyHandler(javafx.scene.Scene arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: javafx.scene.Scene$KeyHandler.this$0, javafx.scene.Scene$KeyHandler.sceneWindowFocusedListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setFocusOwner(javafx.scene.Node arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: javafx.scene.Node.getScene, javafx.scene.Scene.getPeer, com.sun.javafx.tk.TKScene.finishInputMethodComposition, javafx.beans.property.ReadOnlyObjectWrapper.set
        // Доступ к полям: javafx.scene.Scene$KeyHandler.this$0, javafx.scene.Scene.oldFocusOwner, javafx.scene.Scene.focusOwner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean isWindowFocused() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.Scene$KeyHandler.windowFocused
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void setWindowFocused(boolean arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: javafx.scene.Scene.getFocusOwner, javafx.scene.Node.setFocused, com.sun.glass.ui.Accessible.sendNotification
        // Доступ к полям: javafx.scene.Scene$KeyHandler.windowFocused, javafx.scene.Scene$KeyHandler.this$0, javafx.scene.Scene.accessible, javafx.scene.AccessibleAttribute.FOCUS_NODE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void windowForSceneChanged(javafx.stage.Window arg0, javafx.stage.Window arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: javafx.stage.Window.focusedProperty, javafx.beans.property.ReadOnlyBooleanProperty.removeListener, javafx.beans.property.ReadOnlyBooleanProperty.addListener, javafx.stage.Window.isFocused, javafx.scene.Scene$KeyHandler.setWindowFocused
        // Доступ к полям: javafx.scene.Scene$KeyHandler.sceneWindowFocusedListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void process(javafx.scene.input.KeyEvent arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: javafx.scene.Scene.getFocusOwner, javafx.scene.Node.getScene, javafx.event.Event.fireEvent
        // Доступ к полям: javafx.scene.Scene$KeyHandler.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void requestFocus(javafx.scene.Node arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: javafx.scene.Scene.getFocusOwner, javafx.scene.Node.isCanReceiveFocus, javafx.scene.Scene$KeyHandler.setFocusOwner
        // Доступ к полям: javafx.scene.Scene$KeyHandler.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$new$0(javafx.beans.Observable arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.beans.property.ReadOnlyBooleanProperty.get, javafx.scene.Scene$KeyHandler.setWindowFocused
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
