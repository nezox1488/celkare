package javafx.scene.shape;

// Декомпилировано с демаппингом из: javafx/scene/shape/Ellipse.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class Ellipse extends javafx.scene.shape.Shape {

    // ========== ПОЛЯ ==========
    private final com.sun.javafx.geom.Ellipse2D shape;
    private static final int NON_RECTILINEAR_TYPE_MASK = -80;
    private javafx.beans.property.DoubleProperty centerX;
    private javafx.beans.property.DoubleProperty centerY;
    private final javafx.beans.property.DoubleProperty radiusX;
    private final javafx.beans.property.DoubleProperty radiusY;

    // ========== МЕТОДЫ ==========

    public Ellipse() {
        // Байткод инструкций: 22
        // Вызовы методов: javafx.scene.shape.Shape.<init>, com.sun.javafx.geom.Ellipse2D.<init>, com.sun.javafx.scene.shape.EllipseHelper.initHelper, javafx.scene.shape.Ellipse$4.<init>, javafx.scene.shape.Ellipse$5.<init>
        // Доступ к полям: javafx.scene.shape.Ellipse.shape, javafx.scene.shape.Ellipse.radiusX, javafx.scene.shape.Ellipse.radiusY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Ellipse(double arg0, double arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: javafx.scene.shape.Shape.<init>, com.sun.javafx.geom.Ellipse2D.<init>, com.sun.javafx.scene.shape.EllipseHelper.initHelper, javafx.scene.shape.Ellipse$4.<init>, javafx.scene.shape.Ellipse$5.<init>
        // Доступ к полям: javafx.scene.shape.Ellipse.shape, javafx.scene.shape.Ellipse.radiusX, javafx.scene.shape.Ellipse.radiusY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Ellipse(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.shape.Ellipse.<init>, javafx.scene.shape.Ellipse.setCenterX, javafx.scene.shape.Ellipse.setCenterY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setCenterX(double arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.shape.Ellipse.centerXProperty, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.scene.shape.Ellipse.centerX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getCenterX() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.shape.Ellipse.centerX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty centerXProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.shape.Ellipse$2.<init>
        // Доступ к полям: javafx.scene.shape.Ellipse.centerX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setCenterY(double arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.shape.Ellipse.centerYProperty, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.scene.shape.Ellipse.centerY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getCenterY() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.shape.Ellipse.centerY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty centerYProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.shape.Ellipse$3.<init>
        // Доступ к полям: javafx.scene.shape.Ellipse.centerY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setRadiusX(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.scene.shape.Ellipse.radiusX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getRadiusX() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.shape.Ellipse.radiusX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty radiusXProperty() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.shape.Ellipse.radiusX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setRadiusY(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.scene.shape.Ellipse.radiusY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getRadiusY() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.shape.Ellipse.radiusY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty radiusYProperty() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.shape.Ellipse.radiusY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.sg.prism.NGNode doCreatePeer() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.sg.prism.NGEllipse.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    javafx.scene.shape.StrokeLineJoin convertLineJoin(javafx.scene.shape.StrokeLineJoin arg0) {
        // Байткод инструкций: 2
        // Доступ к полям: javafx.scene.shape.StrokeLineJoin.BEVEL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.geom.BaseBounds doComputeGeomBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 84
        // Числовые константы: 2.0, 2.0, 2.0
        // Вызовы методов: javafx.scene.shape.Ellipse.getMode, com.sun.javafx.geom.BaseBounds.makeEmpty, com.sun.javafx.geom.transform.BaseTransform.getType, com.sun.javafx.scene.shape.ShapeHelper.configShape, javafx.scene.shape.Ellipse.computeShapeBounds и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGShape$Mode.EMPTY, com.sun.javafx.sg.prism.NGShape$Mode.FILL, javafx.scene.shape.StrokeType.INSIDE, javafx.scene.shape.StrokeType.CENTERED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.geom.Ellipse2D doConfigShape() {
        // Байткод инструкций: 28
        // Числовые константы: 2.0, 2.0
        // Вызовы методов: javafx.scene.shape.Ellipse.getCenterX, javafx.scene.shape.Ellipse.getRadiusX, javafx.scene.shape.Ellipse.getCenterY, javafx.scene.shape.Ellipse.getRadiusY, com.sun.javafx.geom.Ellipse2D.setFrame
        // Доступ к полям: javafx.scene.shape.Ellipse.shape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void doUpdatePeer() {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.javafx.scene.NodeHelper.isDirty, com.sun.javafx.scene.NodeHelper.getPeer, javafx.scene.shape.Ellipse.getCenterX, javafx.scene.shape.Ellipse.getCenterY, javafx.scene.shape.Ellipse.getRadiusX
        // Доступ к полям: com.sun.javafx.scene.DirtyBits.NODE_GEOMETRY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 78
        // Строковые константы: "Ellipse[", "id=", ", " и еще 8
        // Вызовы методов: java.lang.StringBuilder.<init>, javafx.scene.shape.Ellipse.getId, java.lang.StringBuilder.append, javafx.scene.shape.Ellipse.getCenterX, javafx.scene.shape.Ellipse.getCenterY и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
