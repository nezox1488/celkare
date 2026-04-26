package javafx.scene.shape;

// Декомпилировано с демаппингом из: javafx/scene/shape/Polygon.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class Polygon extends javafx.scene.shape.Shape {

    // ========== ПОЛЯ ==========
    private final com.sun.javafx.geom.Path2D shape;
    private final javafx.collections.ObservableList points;

    // ========== МЕТОДЫ ==========

    public Polygon() {
        // Байткод инструкций: 16
        // Вызовы методов: javafx.scene.shape.Shape.<init>, com.sun.javafx.geom.Path2D.<init>, com.sun.javafx.scene.shape.PolygonHelper.initHelper, javafx.scene.shape.Polygon$2.<init>
        // Доступ к полям: javafx.scene.shape.Polygon.shape, javafx.scene.shape.Polygon.points
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Polygon(double[] arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: javafx.scene.shape.Shape.<init>, com.sun.javafx.geom.Path2D.<init>, com.sun.javafx.scene.shape.PolygonHelper.initHelper, javafx.scene.shape.Polygon$2.<init>, javafx.scene.shape.Polygon.getPoints
        // Доступ к полям: javafx.scene.shape.Polygon.shape, javafx.scene.shape.Polygon.points
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.collections.ObservableList getPoints() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.shape.Polygon.points
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.sg.prism.NGNode doCreatePeer() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.sg.prism.NGPolygon.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.geom.BaseBounds doComputeGeomBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 73
        // Числовые константы: 2.0, 0.5
        // Вызовы методов: javafx.scene.shape.Polygon.getMode, javafx.scene.shape.Polygon.getPoints, javafx.collections.ObservableList.size, com.sun.javafx.geom.BaseBounds.makeEmpty, javafx.scene.shape.Polygon.getStrokeType и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGShape$Mode.EMPTY, com.sun.javafx.sg.prism.NGShape$Mode.FILL, javafx.scene.shape.StrokeType.INSIDE, javafx.scene.shape.StrokeType.CENTERED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.geom.Path2D doConfigShape() {
        // Байткод инструкций: 68
        // Вызовы методов: javafx.scene.shape.Polygon.getPoints, javafx.collections.ObservableList.get, java.lang.Double.doubleValue, com.sun.javafx.geom.Path2D.reset, com.sun.javafx.geom.Path2D.moveTo и другие...
        // Доступ к полям: javafx.scene.shape.Polygon.shape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void doUpdatePeer() {
        // Байткод инструкций: 41
        // Вызовы методов: com.sun.javafx.scene.NodeHelper.isDirty, javafx.scene.shape.Polygon.getPoints, javafx.collections.ObservableList.size, javafx.collections.ObservableList.get, java.lang.Double.doubleValue
        // Доступ к полям: com.sun.javafx.scene.DirtyBits.NODE_GEOMETRY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 57
        // Строковые константы: "Polygon[", "id=", ", " и еще 5
        // Вызовы методов: java.lang.StringBuilder.<init>, javafx.scene.shape.Polygon.getId, java.lang.StringBuilder.append, javafx.scene.shape.Polygon.getPoints, javafx.scene.shape.Polygon.getFill и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
