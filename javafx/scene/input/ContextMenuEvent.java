package javafx.scene.input;

// Декомпилировано с демаппингом из: javafx/scene/input/ContextMenuEvent.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class ContextMenuEvent extends javafx.scene.input.InputEvent {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 20121107;
    public static final javafx.event.EventType CONTEXT_MENU_REQUESTED;
    public static final javafx.event.EventType ANY;
    private final boolean keyboardTrigger;
    private transient double x;
    private transient double y;
    private transient double z;
    private final double screenX;
    private final double screenY;
    private final double sceneX;
    private final double sceneY;
    private javafx.scene.input.PickResult pickResult;

    // ========== МЕТОДЫ ==========

    public ContextMenuEvent(java.lang.Object arg0, javafx.event.EventTarget arg1, javafx.event.EventType arg2, double arg3, double arg4, double arg5, double arg6, boolean arg7, javafx.scene.input.PickResult arg8) {
        // Байткод инструкций: 58
        // Вызовы методов: javafx.scene.input.InputEvent.<init>, javafx.scene.input.PickResult.<init>, com.sun.javafx.scene.input.InputEventUtils.recomputeCoordinates, javafx.geometry.Point3D.getX, javafx.geometry.Point3D.getY и другие...
        // Доступ к полям: javafx.scene.input.ContextMenuEvent.screenX, javafx.scene.input.ContextMenuEvent.screenY, javafx.scene.input.ContextMenuEvent.sceneX, javafx.scene.input.ContextMenuEvent.sceneY, javafx.scene.input.ContextMenuEvent.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ContextMenuEvent(javafx.event.EventType arg0, double arg1, double arg2, double arg3, double arg4, boolean arg5, javafx.scene.input.PickResult arg6) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.input.ContextMenuEvent.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void recomputeCoordinatesToSource(javafx.scene.input.ContextMenuEvent arg0, java.lang.Object arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.javafx.scene.input.InputEventUtils.recomputeCoordinates, javafx.geometry.Point3D.getX, javafx.geometry.Point3D.getY, javafx.geometry.Point3D.getZ
        // Доступ к полям: javafx.scene.input.ContextMenuEvent.pickResult, javafx.scene.input.ContextMenuEvent.x, javafx.scene.input.ContextMenuEvent.y, javafx.scene.input.ContextMenuEvent.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.scene.input.ContextMenuEvent copyFor(java.lang.Object arg0, javafx.event.EventTarget arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.input.InputEvent.copyFor, javafx.scene.input.ContextMenuEvent.recomputeCoordinatesToSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.event.EventType getEventType() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.input.InputEvent.getEventType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isKeyboardTrigger() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.ContextMenuEvent.keyboardTrigger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final double getX() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.ContextMenuEvent.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getY() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.ContextMenuEvent.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getZ() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.ContextMenuEvent.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getScreenX() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.ContextMenuEvent.screenX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getScreenY() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.ContextMenuEvent.screenY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getSceneX() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.ContextMenuEvent.sceneX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getSceneY() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.ContextMenuEvent.sceneY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.scene.input.PickResult getPickResult() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.ContextMenuEvent.pickResult
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 62
        // Строковые константы: "ContextMenuEvent [", "source = ", ", target = " и еще 7
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, javafx.scene.input.ContextMenuEvent.getSource, javafx.scene.input.ContextMenuEvent.getTarget, javafx.scene.input.ContextMenuEvent.getEventType и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 11
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject
        // Доступ к полям: javafx.scene.input.ContextMenuEvent.sceneX, javafx.scene.input.ContextMenuEvent.x, javafx.scene.input.ContextMenuEvent.sceneY, javafx.scene.input.ContextMenuEvent.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.event.Event copyFor(java.lang.Object arg0, javafx.event.EventTarget arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.input.ContextMenuEvent.copyFor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
