package javafx.scene.shape;

// Декомпилировано с демаппингом из: javafx/scene/shape/Polyline.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class Polyline extends javafx.scene.shape.Shape {

    // ========== ПОЛЯ ==========
    private final com.sun.javafx.geom.Path2D shape;
    private final javafx.collections.ObservableList points;

    // ========== МЕТОДЫ ==========

    public Polyline() {
        // Байткод инструкций: 28
        // Вызовы методов: javafx.scene.shape.Shape.<init>, com.sun.javafx.geom.Path2D.<init>, com.sun.javafx.scene.shape.PolylineHelper.initHelper, javafx.scene.shape.Polyline.fillProperty, javafx.css.StyleableProperty.applyStyle
        // Доступ к полям: javafx.scene.shape.Polyline.shape, javafx.scene.paint.Color.BLACK, javafx.scene.shape.Polyline.points
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Polyline(double[] arg0) {
        // Байткод инструкций: 54
        // Вызовы методов: javafx.scene.shape.Shape.<init>, com.sun.javafx.geom.Path2D.<init>, com.sun.javafx.scene.shape.PolylineHelper.initHelper, javafx.scene.shape.Polyline.fillProperty, javafx.css.StyleableProperty.applyStyle и другие...
        // Доступ к полям: javafx.scene.shape.Polyline.shape, javafx.scene.paint.Color.BLACK, javafx.scene.shape.Polyline.points
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.collections.ObservableList getPoints() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.shape.Polyline.points
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.sg.prism.NGNode doCreatePeer() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.sg.prism.NGPolyline.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.geom.BaseBounds doComputeGeomBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 73
        // Числовые константы: 2.0, 0.5
        // Вызовы методов: javafx.scene.shape.Polyline.getMode, javafx.scene.shape.Polyline.getPoints, javafx.collections.ObservableList.size, com.sun.javafx.geom.BaseBounds.makeEmpty, javafx.scene.shape.Polyline.getStrokeType и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGShape$Mode.EMPTY, com.sun.javafx.sg.prism.NGShape$Mode.FILL, javafx.scene.shape.StrokeType.INSIDE, javafx.scene.shape.StrokeType.CENTERED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.geom.Path2D doConfigShape() {
        // Байткод инструкций: 65
        // Вызовы методов: javafx.scene.shape.Polyline.getPoints, javafx.collections.ObservableList.get, java.lang.Double.doubleValue, com.sun.javafx.geom.Path2D.reset, com.sun.javafx.geom.Path2D.moveTo и другие...
        // Доступ к полям: javafx.scene.shape.Polyline.shape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void doUpdatePeer() {
        // Байткод инструкций: 41
        // Вызовы методов: com.sun.javafx.scene.NodeHelper.isDirty, javafx.scene.shape.Polyline.getPoints, javafx.collections.ObservableList.size, javafx.collections.ObservableList.get, java.lang.Double.doubleValue
        // Доступ к полям: com.sun.javafx.scene.DirtyBits.NODE_GEOMETRY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private javafx.scene.paint.Paint doCssGetFillInitialValue() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.scene.paint.Paint doCssGetStrokeInitialValue() {
        // Байткод инструкций: 2
        // Доступ к полям: javafx.scene.paint.Color.BLACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 57
        // Строковые константы: "Polyline[", "id=", ", " и еще 5
        // Вызовы методов: java.lang.StringBuilder.<init>, javafx.scene.shape.Polyline.getId, java.lang.StringBuilder.append, javafx.scene.shape.Polyline.getPoints, javafx.scene.shape.Polyline.getFill и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
