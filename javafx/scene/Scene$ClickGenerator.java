package javafx.scene;

// Декомпилировано с демаппингом из: javafx/scene/Scene$ClickGenerator.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class Scene$ClickGenerator {

    // ========== ПОЛЯ ==========
    private javafx.scene.Scene$ClickCounter lastPress;
    private java.util.Map counters;
    private java.util.List pressedTargets;
    private java.util.List releasedTargets;

    // ========== МЕТОДЫ ==========

    public Scene$ClickGenerator() {
        // Байткод инструкций: 52
        // Вызовы методов: java.lang.Object.<init>, java.util.EnumMap.<init>, java.util.ArrayList.<init>, javafx.scene.input.MouseButton.values, javafx.scene.Scene$ClickCounter.<init> и другие...
        // Доступ к полям: javafx.scene.Scene$ClickGenerator.lastPress, javafx.scene.Scene$ClickGenerator.counters, javafx.scene.Scene$ClickGenerator.pressedTargets, javafx.scene.Scene$ClickGenerator.releasedTargets, javafx.scene.input.MouseButton.NONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private javafx.scene.input.MouseEvent preProcess(javafx.scene.input.MouseEvent arg0) {
        // Байткод инструкций: 160
        // Вызовы методов: java.util.Map.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, javafx.scene.input.MouseEvent.getSceneX и другие...
        // Доступ к полям: javafx.scene.Scene$ClickGenerator.counters, javafx.scene.Scene$ClickGenerator.lastPress, javafx.scene.input.MouseEvent.MOUSE_PRESSED, javafx.scene.input.MouseButton.PRIMARY, javafx.scene.input.MouseButton.SECONDARY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void postProcess(javafx.scene.input.MouseEvent arg0, javafx.scene.Scene$TargetWrapper arg1, javafx.scene.Scene$TargetWrapper arg2) {
        // Байткод инструкций: 119
        // Вызовы методов: javafx.scene.input.MouseEvent.getEventType, javafx.scene.input.MouseEvent.getButton, java.util.Map.get, javafx.scene.Scene$TargetWrapper.fillHierarchy, java.util.List.size и другие...
        // Доступ к полям: javafx.scene.input.MouseEvent.MOUSE_RELEASED, javafx.scene.Scene$ClickGenerator.counters, javafx.scene.Scene$ClickGenerator.pressedTargets, javafx.scene.Scene$ClickGenerator.releasedTargets, javafx.scene.Scene$ClickGenerator.lastPress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
