package javafx.scene.input;

// Декомпилировано с демаппингом из: javafx/scene/input/MouseEvent.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class MouseEvent extends javafx.scene.input.InputEvent {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 20121107;
    public static final javafx.event.EventType ANY;
    public static final javafx.event.EventType MOUSE_PRESSED;
    public static final javafx.event.EventType MOUSE_RELEASED;
    public static final javafx.event.EventType MOUSE_CLICKED;
    public static final javafx.event.EventType MOUSE_ENTERED_TARGET;
    public static final javafx.event.EventType MOUSE_ENTERED;
    public static final javafx.event.EventType MOUSE_EXITED_TARGET;
    public static final javafx.event.EventType MOUSE_EXITED;
    public static final javafx.event.EventType MOUSE_MOVED;
    public static final javafx.event.EventType MOUSE_DRAGGED;
    public static final javafx.event.EventType DRAG_DETECTED;
    private final javafx.scene.input.MouseEvent$Flags flags;
    private transient double x;
    private transient double y;
    private transient double z;
    private final double screenX;
    private final double screenY;
    private final double sceneX;
    private final double sceneY;
    private final javafx.scene.input.MouseButton button;
    private final int clickCount;
    private final boolean stillSincePress;
    private final boolean shiftDown;
    private final boolean controlDown;
    private final boolean altDown;
    private final boolean metaDown;
    private final boolean synthesized;
    private final boolean popupTrigger;
    private final boolean primaryButtonDown;
    private final boolean secondaryButtonDown;
    private final boolean middleButtonDown;
    private final boolean backButtonDown;
    private final boolean forwardButtonDown;
    private javafx.scene.input.PickResult pickResult;

    // ========== МЕТОДЫ ==========

    void recomputeCoordinatesToSource(javafx.scene.input.MouseEvent arg0, java.lang.Object arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.javafx.scene.input.InputEventUtils.recomputeCoordinates, javafx.geometry.Point3D.getX, javafx.geometry.Point3D.getY, javafx.geometry.Point3D.getZ
        // Доступ к полям: javafx.scene.input.MouseEvent.pickResult, javafx.scene.input.MouseEvent.x, javafx.scene.input.MouseEvent.y, javafx.scene.input.MouseEvent.z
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

    public javafx.scene.input.MouseEvent copyFor(java.lang.Object arg0, javafx.event.EventTarget arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.input.InputEvent.copyFor, javafx.scene.input.MouseEvent.recomputeCoordinatesToSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.input.MouseEvent copyFor(java.lang.Object arg0, javafx.event.EventTarget arg1, javafx.event.EventType arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.scene.input.MouseEvent.copyFor
        // Доступ к полям: javafx.scene.input.MouseEvent.eventType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public MouseEvent(javafx.event.EventType arg0, double arg1, double arg2, double arg3, double arg4, javafx.scene.input.MouseButton arg5, int arg6, boolean arg7, boolean arg8, boolean arg9, boolean arg10, boolean arg11, boolean arg12, boolean arg13, boolean arg14, boolean arg15, boolean arg16, javafx.scene.input.PickResult arg17) {
        // Байткод инструкций: 23
        // Вызовы методов: javafx.scene.input.MouseEvent.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MouseEvent(javafx.event.EventType arg0, double arg1, double arg2, double arg3, double arg4, javafx.scene.input.MouseButton arg5, int arg6, boolean arg7, boolean arg8, boolean arg9, boolean arg10, boolean arg11, boolean arg12, boolean arg13, boolean arg14, boolean arg15, boolean arg16, boolean arg17, boolean arg18, javafx.scene.input.PickResult arg19) {
        // Байткод инструкций: 25
        // Вызовы методов: javafx.scene.input.MouseEvent.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MouseEvent(java.lang.Object arg0, javafx.event.EventTarget arg1, javafx.event.EventType arg2, double arg3, double arg4, double arg5, double arg6, javafx.scene.input.MouseButton arg7, int arg8, boolean arg9, boolean arg10, boolean arg11, boolean arg12, boolean arg13, boolean arg14, boolean arg15, boolean arg16, boolean arg17, boolean arg18, javafx.scene.input.PickResult arg19) {
        // Байткод инструкций: 25
        // Вызовы методов: javafx.scene.input.MouseEvent.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MouseEvent(java.lang.Object arg0, javafx.event.EventTarget arg1, javafx.event.EventType arg2, double arg3, double arg4, double arg5, double arg6, javafx.scene.input.MouseButton arg7, int arg8, boolean arg9, boolean arg10, boolean arg11, boolean arg12, boolean arg13, boolean arg14, boolean arg15, boolean arg16, boolean arg17, boolean arg18, boolean arg19, boolean arg20, javafx.scene.input.PickResult arg21) {
        // Байткод инструкций: 105
        // Вызовы методов: javafx.scene.input.InputEvent.<init>, javafx.scene.input.MouseEvent$Flags.<init>, javafx.scene.input.PickResult.<init>, com.sun.javafx.scene.input.InputEventUtils.recomputeCoordinates, javafx.geometry.Point3D.getX и другие...
        // Доступ к полям: javafx.scene.input.MouseEvent.flags, javafx.scene.input.MouseEvent.x, javafx.scene.input.MouseEvent.y, javafx.scene.input.MouseEvent.screenX, javafx.scene.input.MouseEvent.screenY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static javafx.scene.input.MouseDragEvent copyForMouseDragEvent(javafx.scene.input.MouseEvent arg0, java.lang.Object arg1, javafx.event.EventTarget arg2, javafx.event.EventType arg3, java.lang.Object arg4, javafx.scene.input.PickResult arg5) {
        // Байткод инструкций: 49
        // Вызовы методов: javafx.scene.input.MouseDragEvent.<init>, javafx.scene.input.MouseDragEvent.recomputeCoordinatesToSource
        // Доступ к полям: javafx.scene.input.MouseEvent.sceneX, javafx.scene.input.MouseEvent.sceneY, javafx.scene.input.MouseEvent.screenX, javafx.scene.input.MouseEvent.screenY, javafx.scene.input.MouseEvent.button
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isDragDetect() {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.scene.input.MouseEvent.flags, javafx.scene.input.MouseEvent$Flags.dragDetect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setDragDetect(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: javafx.scene.input.MouseEvent.flags, javafx.scene.input.MouseEvent$Flags.dragDetect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getX() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.MouseEvent.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getY() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.MouseEvent.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getZ() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.MouseEvent.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getScreenX() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.MouseEvent.screenX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getScreenY() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.MouseEvent.screenY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getSceneX() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.MouseEvent.sceneX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getSceneY() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.MouseEvent.sceneY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.scene.input.MouseButton getButton() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.MouseEvent.button
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int getClickCount() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.MouseEvent.clickCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final boolean isStillSincePress() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.MouseEvent.stillSincePress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isShiftDown() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.MouseEvent.shiftDown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isControlDown() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.MouseEvent.controlDown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isAltDown() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.MouseEvent.altDown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isMetaDown() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.MouseEvent.metaDown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isSynthesized() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.MouseEvent.synthesized
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isShortcutDown() {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.getPlatformShortcutKey, javafx.scene.input.KeyCode.ordinal
        // Доступ к полям: javafx.scene.input.MouseEvent$1.$SwitchMap$javafx$scene$input$KeyCode, javafx.scene.input.MouseEvent.shiftDown, javafx.scene.input.MouseEvent.controlDown, javafx.scene.input.MouseEvent.altDown, javafx.scene.input.MouseEvent.metaDown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isPopupTrigger() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.MouseEvent.popupTrigger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isPrimaryButtonDown() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.MouseEvent.primaryButtonDown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isSecondaryButtonDown() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.MouseEvent.secondaryButtonDown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isMiddleButtonDown() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.MouseEvent.middleButtonDown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isBackButtonDown() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.MouseEvent.backButtonDown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isForwardButtonDown() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.MouseEvent.forwardButtonDown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 173
        // Строковые константы: "MouseEvent [", "source = ", ", target = " и еще 20
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, javafx.scene.input.MouseEvent.getSource, javafx.scene.input.MouseEvent.getTarget, javafx.scene.input.MouseEvent.getEventType и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.scene.input.PickResult getPickResult() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.MouseEvent.pickResult
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 11
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject
        // Доступ к полям: javafx.scene.input.MouseEvent.sceneX, javafx.scene.input.MouseEvent.x, javafx.scene.input.MouseEvent.sceneY, javafx.scene.input.MouseEvent.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.event.Event copyFor(java.lang.Object arg0, javafx.event.EventTarget arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.input.MouseEvent.copyFor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
