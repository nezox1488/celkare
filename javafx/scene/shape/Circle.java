package javafx.scene.shape;

// Декомпилировано с демаппингом из: javafx/scene/shape/Circle.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class Circle extends javafx.scene.shape.Shape {

    // ========== ПОЛЯ ==========
    private final com.sun.javafx.geom.Ellipse2D shape;
    private javafx.beans.property.DoubleProperty centerX;
    private javafx.beans.property.DoubleProperty centerY;
    private final javafx.beans.property.DoubleProperty radius;

    // ========== МЕТОДЫ ==========

    public Circle(double arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: javafx.scene.shape.Shape.<init>, com.sun.javafx.geom.Ellipse2D.<init>, com.sun.javafx.scene.shape.CircleHelper.initHelper, javafx.scene.shape.Circle$4.<init>, javafx.scene.shape.Circle.setRadius
        // Доступ к полям: javafx.scene.shape.Circle.shape, javafx.scene.shape.Circle.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Circle(double arg0, javafx.scene.paint.Paint arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: javafx.scene.shape.Shape.<init>, com.sun.javafx.geom.Ellipse2D.<init>, com.sun.javafx.scene.shape.CircleHelper.initHelper, javafx.scene.shape.Circle$4.<init>, javafx.scene.shape.Circle.setRadius
        // Доступ к полям: javafx.scene.shape.Circle.shape, javafx.scene.shape.Circle.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Circle() {
        // Байткод инструкций: 16
        // Вызовы методов: javafx.scene.shape.Shape.<init>, com.sun.javafx.geom.Ellipse2D.<init>, com.sun.javafx.scene.shape.CircleHelper.initHelper, javafx.scene.shape.Circle$4.<init>
        // Доступ к полям: javafx.scene.shape.Circle.shape, javafx.scene.shape.Circle.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Circle(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: javafx.scene.shape.Shape.<init>, com.sun.javafx.geom.Ellipse2D.<init>, com.sun.javafx.scene.shape.CircleHelper.initHelper, javafx.scene.shape.Circle$4.<init>, javafx.scene.shape.Circle.setCenterX
        // Доступ к полям: javafx.scene.shape.Circle.shape, javafx.scene.shape.Circle.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Circle(double arg0, double arg1, double arg2, javafx.scene.paint.Paint arg3) {
        // Байткод инструкций: 28
        // Вызовы методов: javafx.scene.shape.Shape.<init>, com.sun.javafx.geom.Ellipse2D.<init>, com.sun.javafx.scene.shape.CircleHelper.initHelper, javafx.scene.shape.Circle$4.<init>, javafx.scene.shape.Circle.setCenterX
        // Доступ к полям: javafx.scene.shape.Circle.shape, javafx.scene.shape.Circle.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setCenterX(double arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.shape.Circle.centerXProperty, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.scene.shape.Circle.centerX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getCenterX() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.shape.Circle.centerX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty centerXProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.shape.Circle$2.<init>
        // Доступ к полям: javafx.scene.shape.Circle.centerX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setCenterY(double arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.shape.Circle.centerYProperty, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.scene.shape.Circle.centerY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getCenterY() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.shape.Circle.centerY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty centerYProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.shape.Circle$3.<init>
        // Доступ к полям: javafx.scene.shape.Circle.centerY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setRadius(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.scene.shape.Circle.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getRadius() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.shape.Circle.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty radiusProperty() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.shape.Circle.radius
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

    private com.sun.javafx.sg.prism.NGNode doCreatePeer() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.sg.prism.NGCircle.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.geom.BaseBounds doComputeGeomBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 155
        // Числовые константы: 2.0, 2.0
        // Вызовы методов: javafx.scene.shape.Circle.getMode, com.sun.javafx.geom.BaseBounds.makeEmpty, javafx.scene.shape.Circle.getCenterX, javafx.scene.shape.Circle.getCenterY, com.sun.javafx.geom.transform.BaseTransform.getType и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGShape$Mode.EMPTY, com.sun.javafx.sg.prism.NGShape$Mode.FILL, javafx.scene.shape.StrokeType.INSIDE, javafx.scene.shape.StrokeType.CENTERED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.geom.Ellipse2D doConfigShape() {
        // Байткод инструкций: 27
        // Числовые константы: 2.0, 2.0
        // Вызовы методов: javafx.scene.shape.Circle.getRadius, javafx.scene.shape.Circle.getCenterX, javafx.scene.shape.Circle.getCenterY, com.sun.javafx.geom.Ellipse2D.setFrame
        // Доступ к полям: javafx.scene.shape.Circle.shape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void doUpdatePeer() {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.javafx.scene.NodeHelper.isDirty, com.sun.javafx.scene.NodeHelper.getPeer, javafx.scene.shape.Circle.getCenterX, javafx.scene.shape.Circle.getCenterY, javafx.scene.shape.Circle.getRadius
        // Доступ к полям: com.sun.javafx.scene.DirtyBits.NODE_GEOMETRY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 71
        // Строковые константы: "Circle[", "id=", ", " и еще 7
        // Вызовы методов: java.lang.StringBuilder.<init>, javafx.scene.shape.Circle.getId, java.lang.StringBuilder.append, javafx.scene.shape.Circle.getCenterX, javafx.scene.shape.Circle.getCenterY и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
