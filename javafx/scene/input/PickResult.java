package javafx.scene.input;

// Декомпилировано с демаппингом из: javafx/scene/input/PickResult.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class PickResult {

    // ========== ПОЛЯ ==========
    public static final int FACE_UNDEFINED = -1;
    private javafx.scene.Node node;
    private javafx.geometry.Point3D point;
    private double distance;
    private int face;
    private javafx.geometry.Point3D normal;
    private javafx.geometry.Point2D texCoord;

    // ========== МЕТОДЫ ==========

    public PickResult(javafx.scene.Node arg0, javafx.geometry.Point3D arg1, double arg2, int arg3, javafx.geometry.Point2D arg4) {
        // Байткод инструкций: 27
        // Числовые константы: Infinity
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: javafx.scene.input.PickResult.distance, javafx.scene.input.PickResult.face, javafx.scene.input.PickResult.node, javafx.scene.input.PickResult.point, javafx.scene.input.PickResult.normal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PickResult(javafx.scene.Node arg0, javafx.geometry.Point3D arg1, double arg2, int arg3, javafx.geometry.Point3D arg4, javafx.geometry.Point2D arg5) {
        // Байткод инструкций: 27
        // Числовые константы: Infinity
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: javafx.scene.input.PickResult.distance, javafx.scene.input.PickResult.face, javafx.scene.input.PickResult.node, javafx.scene.input.PickResult.point, javafx.scene.input.PickResult.normal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PickResult(javafx.scene.Node arg0, javafx.geometry.Point3D arg1, double arg2) {
        // Байткод инструкций: 27
        // Числовые константы: Infinity
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: javafx.scene.input.PickResult.distance, javafx.scene.input.PickResult.face, javafx.scene.input.PickResult.node, javafx.scene.input.PickResult.point, javafx.scene.input.PickResult.normal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PickResult(javafx.event.EventTarget arg0, double arg1, double arg2) {
        // Байткод инструкций: 31
        // Вызовы методов: javafx.scene.Node.sceneToLocal, javafx.geometry.Point3D.<init>, javafx.scene.input.PickResult.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.Node getIntersectedNode() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.PickResult.node
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.geometry.Point3D getIntersectedPoint() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.PickResult.point
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final double getIntersectedDistance() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.PickResult.distance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final int getIntersectedFace() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.PickResult.face
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final javafx.geometry.Point3D getIntersectedNormal() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.PickResult.normal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.geometry.Point2D getIntersectedTexCoord() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.PickResult.texCoord
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 63
        // Строковые константы: "PickResult [", "node = ", ", point = " и еще 5
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, javafx.scene.input.PickResult.getIntersectedNode, javafx.scene.input.PickResult.getIntersectedPoint, javafx.scene.input.PickResult.getIntersectedDistance и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
