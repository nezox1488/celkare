package javafx.scene.input;

// Декомпилировано с демаппингом из: javafx/scene/input/GestureEvent.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class GestureEvent extends javafx.scene.input.InputEvent {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 20121107;
    public static final javafx.event.EventType ANY;
    private transient double x;
    private transient double y;
    private transient double z;
    private final double screenX;
    private final double screenY;
    private final double sceneX;
    private final double sceneY;
    private final boolean shiftDown;
    private final boolean controlDown;
    private final boolean altDown;
    private final boolean metaDown;
    private final boolean direct;
    private final boolean inertia;
    private javafx.scene.input.PickResult pickResult;

    // ========== МЕТОДЫ ==========

    protected GestureEvent(javafx.event.EventType arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.input.GestureEvent.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected GestureEvent(java.lang.Object arg0, javafx.event.EventTarget arg1, javafx.event.EventType arg2) {
        // Байткод инструкций: 42
        // Вызовы методов: javafx.scene.input.InputEvent.<init>
        // Доступ к полям: javafx.scene.input.GestureEvent.sceneY, javafx.scene.input.GestureEvent.sceneX, javafx.scene.input.GestureEvent.screenY, javafx.scene.input.GestureEvent.screenX, javafx.scene.input.GestureEvent.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected GestureEvent(java.lang.Object arg0, javafx.event.EventTarget arg1, javafx.event.EventType arg2, double arg3, double arg4, double arg5, double arg6, boolean arg7, boolean arg8, boolean arg9, boolean arg10, boolean arg11, boolean arg12, javafx.scene.input.PickResult arg13) {
        // Байткод инструкций: 73
        // Вызовы методов: javafx.scene.input.InputEvent.<init>, javafx.scene.input.PickResult.<init>, com.sun.javafx.scene.input.InputEventUtils.recomputeCoordinates, javafx.geometry.Point3D.getX, javafx.geometry.Point3D.getY и другие...
        // Доступ к полям: javafx.scene.input.GestureEvent.x, javafx.scene.input.GestureEvent.y, javafx.scene.input.GestureEvent.screenX, javafx.scene.input.GestureEvent.screenY, javafx.scene.input.GestureEvent.sceneX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected GestureEvent(javafx.event.EventType arg0, double arg1, double arg2, double arg3, double arg4, boolean arg5, boolean arg6, boolean arg7, boolean arg8, boolean arg9, boolean arg10, javafx.scene.input.PickResult arg11) {
        // Байткод инструкций: 17
        // Вызовы методов: javafx.scene.input.GestureEvent.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void recomputeCoordinatesToSource(javafx.scene.input.GestureEvent arg0, java.lang.Object arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.javafx.scene.input.InputEventUtils.recomputeCoordinates, javafx.geometry.Point3D.getX, javafx.geometry.Point3D.getY, javafx.geometry.Point3D.getZ
        // Доступ к полям: javafx.scene.input.GestureEvent.pickResult, javafx.scene.input.GestureEvent.x, javafx.scene.input.GestureEvent.y, javafx.scene.input.GestureEvent.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.scene.input.GestureEvent copyFor(java.lang.Object arg0, javafx.event.EventTarget arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.input.InputEvent.copyFor, javafx.scene.input.GestureEvent.recomputeCoordinatesToSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final double getX() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.GestureEvent.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getY() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.GestureEvent.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getZ() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.GestureEvent.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getScreenX() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.GestureEvent.screenX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getScreenY() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.GestureEvent.screenY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getSceneX() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.GestureEvent.sceneX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getSceneY() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.GestureEvent.sceneY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final boolean isShiftDown() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.GestureEvent.shiftDown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isControlDown() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.GestureEvent.controlDown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isAltDown() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.GestureEvent.altDown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isMetaDown() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.GestureEvent.metaDown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isDirect() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.GestureEvent.direct
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isInertia() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.GestureEvent.inertia
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.scene.input.PickResult getPickResult() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.GestureEvent.pickResult
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean isShortcutDown() {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.getPlatformShortcutKey, javafx.scene.input.KeyCode.ordinal
        // Доступ к полям: javafx.scene.input.GestureEvent$1.$SwitchMap$javafx$scene$input$KeyCode, javafx.scene.input.GestureEvent.shiftDown, javafx.scene.input.GestureEvent.controlDown, javafx.scene.input.GestureEvent.altDown, javafx.scene.input.GestureEvent.metaDown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 121
        // Строковые константы: "GestureEvent [", "source = ", ", target = " и еще 15
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, javafx.scene.input.GestureEvent.getSource, javafx.scene.input.GestureEvent.getTarget, javafx.scene.input.GestureEvent.getEventType и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 11
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject
        // Доступ к полям: javafx.scene.input.GestureEvent.sceneX, javafx.scene.input.GestureEvent.x, javafx.scene.input.GestureEvent.sceneY, javafx.scene.input.GestureEvent.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.event.EventType getEventType() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.input.InputEvent.getEventType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.event.Event copyFor(java.lang.Object arg0, javafx.event.EventTarget arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.input.GestureEvent.copyFor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
