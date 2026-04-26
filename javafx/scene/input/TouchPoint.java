package javafx.scene.input;

// Декомпилировано с демаппингом из: javafx/scene/input/TouchPoint.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class TouchPoint implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private transient javafx.event.EventTarget target;
    private transient java.lang.Object source;
    private javafx.event.EventTarget grabbed;
    private int field4;
    private javafx.scene.input.TouchPoint$State state;
    private transient double x;
    private transient double y;
    private transient double z;
    private double screenX;
    private double screenY;
    private double sceneX;
    private double sceneY;
    private javafx.scene.input.PickResult pickResult;

    // ========== МЕТОДЫ ==========

    public TouchPoint(int arg0, javafx.scene.input.TouchPoint$State arg1, double arg2, double arg3, double arg4, double arg5, javafx.event.EventTarget arg6, javafx.scene.input.PickResult arg7) {
        // Байткод инструкций: 64
        // Вызовы методов: java.lang.Object.<init>, javafx.scene.input.PickResult.<init>, com.sun.javafx.scene.input.InputEventUtils.recomputeCoordinates, javafx.geometry.Point3D.getX, javafx.geometry.Point3D.getY и другие...
        // Доступ к полям: javafx.scene.input.TouchPoint.grabbed, javafx.scene.input.TouchPoint.target, javafx.scene.input.TouchPoint.id, javafx.scene.input.TouchPoint.state, javafx.scene.input.TouchPoint.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void recomputeToSource(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.javafx.scene.input.InputEventUtils.recomputeCoordinates, javafx.geometry.Point3D.getX, javafx.geometry.Point3D.getY, javafx.geometry.Point3D.getZ
        // Доступ к полям: javafx.scene.input.TouchPoint.pickResult, javafx.scene.input.TouchPoint.x, javafx.scene.input.TouchPoint.y, javafx.scene.input.TouchPoint.z, javafx.scene.input.TouchPoint.source
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean belongsTo(javafx.event.EventTarget arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: javafx.scene.Node.getScene, javafx.scene.Node.getParent
        // Доступ к полям: javafx.scene.input.TouchPoint.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void reset() {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.javafx.scene.input.InputEventUtils.recomputeCoordinates, javafx.geometry.Point3D.getX, javafx.geometry.Point3D.getY, javafx.geometry.Point3D.getZ
        // Доступ к полям: javafx.scene.input.TouchPoint.pickResult, javafx.scene.input.TouchPoint.x, javafx.scene.input.TouchPoint.y, javafx.scene.input.TouchPoint.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.event.EventTarget getGrabbed() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.TouchPoint.grabbed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void grab() {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: javafx.scene.input.TouchPoint.source, javafx.scene.input.TouchPoint.grabbed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void grab(javafx.event.EventTarget arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.scene.input.TouchPoint.grabbed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void ungrab() {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.scene.input.TouchPoint.grabbed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int getId() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.TouchPoint.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final javafx.scene.input.TouchPoint$State getState() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.TouchPoint.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final double getX() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.TouchPoint.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getY() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.TouchPoint.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getZ() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.TouchPoint.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getScreenX() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.TouchPoint.screenX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getScreenY() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.TouchPoint.screenY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getSceneX() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.TouchPoint.sceneX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getSceneY() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.TouchPoint.sceneY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.scene.input.PickResult getPickResult() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.TouchPoint.pickResult
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.event.EventTarget getTarget() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.TouchPoint.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 55
        // Строковые константы: "TouchPoint [", "state = ", ", id = " и еще 6
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, javafx.scene.input.TouchPoint.getState, javafx.scene.input.TouchPoint.getId, javafx.scene.input.TouchPoint.getTarget и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 11
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject
        // Доступ к полям: javafx.scene.input.TouchPoint.sceneX, javafx.scene.input.TouchPoint.x, javafx.scene.input.TouchPoint.sceneY, javafx.scene.input.TouchPoint.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
