package javafx.scene.shape;

// Декомпилировано с демаппингом из: javafx/scene/shape/Rectangle.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class Rectangle extends javafx.scene.shape.Shape {

    // ========== ПОЛЯ ==========
    private final com.sun.javafx.geom.RoundRectangle2D shape;
    private static final int NON_RECTILINEAR_TYPE_MASK = -80;
    private javafx.beans.property.DoubleProperty x;
    private javafx.beans.property.DoubleProperty y;
    private final javafx.beans.property.DoubleProperty width;
    private final javafx.beans.property.DoubleProperty height;
    private javafx.beans.property.DoubleProperty arcWidth;
    private javafx.beans.property.DoubleProperty arcHeight;

    // ========== МЕТОДЫ ==========

    public Rectangle() {
        // Байткод инструкций: 22
        // Вызовы методов: javafx.scene.shape.Shape.<init>, com.sun.javafx.geom.RoundRectangle2D.<init>, com.sun.javafx.scene.shape.RectangleHelper.initHelper, javafx.scene.shape.Rectangle$4.<init>, javafx.scene.shape.Rectangle$5.<init>
        // Доступ к полям: javafx.scene.shape.Rectangle.shape, javafx.scene.shape.Rectangle.width, javafx.scene.shape.Rectangle.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Rectangle(double arg0, double arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: javafx.scene.shape.Shape.<init>, com.sun.javafx.geom.RoundRectangle2D.<init>, com.sun.javafx.scene.shape.RectangleHelper.initHelper, javafx.scene.shape.Rectangle$4.<init>, javafx.scene.shape.Rectangle$5.<init>
        // Доступ к полям: javafx.scene.shape.Rectangle.shape, javafx.scene.shape.Rectangle.width, javafx.scene.shape.Rectangle.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Rectangle(double arg0, double arg1, javafx.scene.paint.Paint arg2) {
        // Байткод инструкций: 31
        // Вызовы методов: javafx.scene.shape.Shape.<init>, com.sun.javafx.geom.RoundRectangle2D.<init>, com.sun.javafx.scene.shape.RectangleHelper.initHelper, javafx.scene.shape.Rectangle$4.<init>, javafx.scene.shape.Rectangle$5.<init>
        // Доступ к полям: javafx.scene.shape.Rectangle.shape, javafx.scene.shape.Rectangle.width, javafx.scene.shape.Rectangle.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Rectangle(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.shape.Rectangle.<init>, javafx.scene.shape.Rectangle.setX, javafx.scene.shape.Rectangle.setY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setX(double arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.shape.Rectangle.xProperty, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.scene.shape.Rectangle.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getX() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.shape.Rectangle.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty xProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.shape.Rectangle$2.<init>
        // Доступ к полям: javafx.scene.shape.Rectangle.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setY(double arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.shape.Rectangle.yProperty, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.scene.shape.Rectangle.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getY() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.shape.Rectangle.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty yProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.shape.Rectangle$3.<init>
        // Доступ к полям: javafx.scene.shape.Rectangle.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setWidth(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.scene.shape.Rectangle.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getWidth() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.shape.Rectangle.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty widthProperty() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.shape.Rectangle.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setHeight(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.scene.shape.Rectangle.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getHeight() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.shape.Rectangle.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty heightProperty() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.shape.Rectangle.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setArcWidth(double arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.shape.Rectangle.arcWidthProperty, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.scene.shape.Rectangle.arcWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getArcWidth() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.shape.Rectangle.arcWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty arcWidthProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.shape.Rectangle$6.<init>
        // Доступ к полям: javafx.scene.shape.Rectangle.arcWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setArcHeight(double arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.shape.Rectangle.arcHeightProperty, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.scene.shape.Rectangle.arcHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getArcHeight() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.shape.Rectangle.arcHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty arcHeightProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.shape.Rectangle$7.<init>
        // Доступ к полям: javafx.scene.shape.Rectangle.arcHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.sg.prism.NGNode doCreatePeer() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.sg.prism.NGRectangle.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List getClassCssMetaData() {
        // Байткод инструкций: 2
        // Доступ к полям: javafx.scene.shape.Rectangle$StyleableProperties.STYLEABLES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getCssMetaData() {
        // Байткод инструкций: 2
        // Вызовы методов: javafx.scene.shape.Rectangle.getClassCssMetaData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    javafx.scene.shape.StrokeLineJoin convertLineJoin(javafx.scene.shape.StrokeLineJoin arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.shape.Rectangle.getArcWidth, javafx.scene.shape.Rectangle.getArcHeight
        // Доступ к полям: javafx.scene.shape.StrokeLineJoin.BEVEL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.geom.BaseBounds doComputeGeomBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 76
        // Числовые константы: 2.0
        // Вызовы методов: javafx.scene.shape.Rectangle.getMode, com.sun.javafx.geom.BaseBounds.makeEmpty, javafx.scene.shape.Rectangle.getArcWidth, javafx.scene.shape.Rectangle.getArcHeight, com.sun.javafx.geom.transform.BaseTransform.getType и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGShape$Mode.EMPTY, com.sun.javafx.sg.prism.NGShape$Mode.FILL, javafx.scene.shape.StrokeType.INSIDE, javafx.scene.shape.StrokeType.CENTERED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.geom.RoundRectangle2D doConfigShape() {
        // Байткод инструкций: 54
        // Вызовы методов: javafx.scene.shape.Rectangle.getArcWidth, javafx.scene.shape.Rectangle.getArcHeight, javafx.scene.shape.Rectangle.getX, javafx.scene.shape.Rectangle.getY, javafx.scene.shape.Rectangle.getWidth и другие...
        // Доступ к полям: javafx.scene.shape.Rectangle.shape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void doUpdatePeer() {
        // Байткод инструкций: 30
        // Вызовы методов: com.sun.javafx.scene.NodeHelper.isDirty, com.sun.javafx.scene.NodeHelper.getPeer, javafx.scene.shape.Rectangle.getX, javafx.scene.shape.Rectangle.getY, javafx.scene.shape.Rectangle.getWidth
        // Доступ к полям: com.sun.javafx.scene.DirtyBits.NODE_GEOMETRY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 78
        // Строковые константы: "Rectangle[", "id=", ", " и еще 8
        // Вызовы методов: java.lang.StringBuilder.<init>, javafx.scene.shape.Rectangle.getId, java.lang.StringBuilder.append, javafx.scene.shape.Rectangle.getX, javafx.scene.shape.Rectangle.getY и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
