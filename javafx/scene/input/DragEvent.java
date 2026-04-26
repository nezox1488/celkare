package javafx.scene.input;

// Декомпилировано с демаппингом из: javafx/scene/input/DragEvent.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class DragEvent extends javafx.scene.input.InputEvent {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 20121107;
    public static final javafx.event.EventType ANY;
    public static final javafx.event.EventType DRAG_ENTERED_TARGET;
    public static final javafx.event.EventType DRAG_ENTERED;
    public static final javafx.event.EventType DRAG_EXITED_TARGET;
    public static final javafx.event.EventType DRAG_EXITED;
    public static final javafx.event.EventType DRAG_OVER;
    public static final javafx.event.EventType DRAG_DROPPED;
    public static final javafx.event.EventType DRAG_DONE;
    private transient double x;
    private transient double y;
    private transient double z;
    private final double screenX;
    private final double screenY;
    private final double sceneX;
    private final double sceneY;
    private javafx.scene.input.PickResult pickResult;
    private java.lang.Object gestureSource;
    private java.lang.Object gestureTarget;
    private javafx.scene.input.TransferMode transferMode;
    private final javafx.scene.input.DragEvent$State state;
    private transient javafx.scene.input.Dragboard dragboard;

    // ========== МЕТОДЫ ==========

    public javafx.scene.input.DragEvent copyFor(java.lang.Object arg0, javafx.event.EventTarget arg1, java.lang.Object arg2, java.lang.Object arg3, javafx.event.EventType arg4) {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.scene.input.DragEvent.copyFor, javafx.scene.input.DragEvent.recomputeCoordinatesToSource
        // Доступ к полям: javafx.scene.input.DragEvent.gestureSource, javafx.scene.input.DragEvent.gestureTarget
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public DragEvent(java.lang.Object arg0, javafx.event.EventTarget arg1, javafx.event.EventType arg2, javafx.scene.input.Dragboard arg3, double arg4, double arg5, double arg6, double arg7, javafx.scene.input.TransferMode arg8, java.lang.Object arg9, java.lang.Object arg10, javafx.scene.input.PickResult arg11) {
        // Байткод инструкций: 113
        // Вызовы методов: javafx.scene.input.InputEvent.<init>, javafx.scene.input.DragEvent$State.<init>, javafx.scene.input.PickResult.<init>, com.sun.javafx.scene.input.InputEventUtils.recomputeCoordinates, javafx.geometry.Point3D.getX и другие...
        // Доступ к полям: javafx.scene.input.DragEvent.state, javafx.scene.input.DragEvent.gestureSource, javafx.scene.input.DragEvent.gestureTarget, javafx.scene.input.DragEvent.x, javafx.scene.input.DragEvent.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DragEvent(javafx.event.EventType arg0, javafx.scene.input.Dragboard arg1, double arg2, double arg3, double arg4, double arg5, javafx.scene.input.TransferMode arg6, java.lang.Object arg7, java.lang.Object arg8, javafx.scene.input.PickResult arg9) {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.input.DragEvent.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void recomputeCoordinatesToSource(javafx.scene.input.DragEvent arg0, java.lang.Object arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: javafx.scene.input.DragEvent.getEventType, com.sun.javafx.scene.input.InputEventUtils.recomputeCoordinates, javafx.geometry.Point3D.getX, javafx.geometry.Point3D.getY, javafx.geometry.Point3D.getZ
        // Доступ к полям: javafx.scene.input.DragEvent.DRAG_DONE, javafx.scene.input.DragEvent.pickResult, javafx.scene.input.DragEvent.x, javafx.scene.input.DragEvent.y, javafx.scene.input.DragEvent.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.scene.input.DragEvent copyFor(java.lang.Object arg0, javafx.event.EventTarget arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.input.InputEvent.copyFor, javafx.scene.input.DragEvent.recomputeCoordinatesToSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.input.DragEvent copyFor(java.lang.Object arg0, javafx.event.EventTarget arg1, javafx.event.EventType arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.scene.input.DragEvent.copyFor
        // Доступ к полям: javafx.scene.input.DragEvent.eventType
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

    public final double getX() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.DragEvent.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getY() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.DragEvent.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getZ() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.DragEvent.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getScreenX() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.DragEvent.screenX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getScreenY() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.DragEvent.screenY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getSceneX() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.DragEvent.sceneX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getSceneY() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.DragEvent.sceneY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.scene.input.PickResult getPickResult() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.DragEvent.pickResult
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.Object getGestureSource() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.DragEvent.gestureSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.Object getGestureTarget() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.DragEvent.gestureTarget
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.scene.input.TransferMode getTransferMode() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.DragEvent.transferMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean isAccepted() {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.scene.input.DragEvent.state, javafx.scene.input.DragEvent$State.accepted
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.scene.input.TransferMode getAcceptedTransferMode() {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.scene.input.DragEvent.state, javafx.scene.input.DragEvent$State.acceptedTransferMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.Object getAcceptingObject() {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.scene.input.DragEvent.state, javafx.scene.input.DragEvent$State.acceptingObject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.scene.input.Dragboard getDragboard() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.DragEvent.dragboard
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static javafx.scene.input.TransferMode chooseTransferMode(java.util.Set arg0, javafx.scene.input.TransferMode[] arg1, javafx.scene.input.TransferMode arg2) {
        // Байткод инструкций: 61
        // Вызовы методов: java.util.EnumSet.noneOf, com.sun.javafx.scene.input.InputEventUtils.safeTransferModes, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: javafx.scene.input.TransferMode.MOVE, javafx.scene.input.TransferMode.COPY, javafx.scene.input.TransferMode.LINK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void acceptTransferModes(javafx.scene.input.TransferMode[] arg0) {
        // Байткод инструкций: 65
        // Строковые константы: "Accepting unsupported transfer..."
        // Вызовы методов: javafx.scene.input.Dragboard.getTransferModes, javafx.scene.input.DragEvent.chooseTransferMode, javafx.scene.input.DragEvent.getEventType, java.lang.IllegalStateException.<init> и другие...
        // Доступ к полям: javafx.scene.input.DragEvent.dragboard, javafx.scene.input.DragEvent.transferMode, javafx.scene.input.DragEvent.state, javafx.scene.input.DragEvent$State.accepted, javafx.scene.input.DragEvent.DRAG_DROPPED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setDropCompleted(boolean arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "setDropCompleted can be called..."
        // Вызовы методов: javafx.scene.input.DragEvent.getEventType, java.lang.IllegalStateException.<init>
        // Доступ к полям: javafx.scene.input.DragEvent.DRAG_DROPPED, javafx.scene.input.DragEvent.state, javafx.scene.input.DragEvent$State.dropCompleted
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isDropCompleted() {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.scene.input.DragEvent.state, javafx.scene.input.DragEvent$State.dropCompleted
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 11
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject
        // Доступ к полям: javafx.scene.input.DragEvent.sceneX, javafx.scene.input.DragEvent.x, javafx.scene.input.DragEvent.sceneY, javafx.scene.input.DragEvent.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.event.Event copyFor(java.lang.Object arg0, javafx.event.EventTarget arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.input.DragEvent.copyFor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
