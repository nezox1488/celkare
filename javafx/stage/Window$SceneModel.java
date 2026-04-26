package javafx.stage;

// Декомпилировано с демаппингом из: javafx/stage/Window$SceneModel.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class Window$SceneModel extends javafx.beans.property.ReadOnlyObjectWrapper {

    // ========== ПОЛЯ ==========
    private javafx.scene.Scene oldScene;
    final javafx.stage.Window this$0;

    // ========== МЕТОДЫ ==========

    private Window$SceneModel(javafx.stage.Window arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.beans.property.ReadOnlyObjectWrapper.<init>
        // Доступ к полям: javafx.stage.Window$SceneModel.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void invalidated() {
        // Байткод инструкций: 80
        // Вызовы методов: javafx.stage.Window$SceneModel.get, com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.checkFxUserThread, javafx.stage.Window$SceneModel.updatePeerScene, com.sun.javafx.scene.SceneHelper.setWindow и другие...
        // Доступ к полям: javafx.stage.Window$SceneModel.oldScene, javafx.stage.Window$SceneModel.this$0, javafx.stage.Window.peer, javafx.stage.Window.widthExplicit, javafx.stage.Window.heightExplicit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getBean() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.stage.Window$SceneModel.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 2
        // Строковые константы: "scene"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void updatePeerScene(com.sun.javafx.tk.TKScene arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.tk.TKStage.setScene
        // Доступ к полям: javafx.stage.Window$SceneModel.this$0, javafx.stage.Window.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
