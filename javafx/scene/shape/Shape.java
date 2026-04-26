package javafx.scene.shape;

// Декомпилировано с демаппингом из: javafx/scene/shape/Shape.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class Shape extends javafx.scene.Node {

    // ========== ПОЛЯ ==========
    private com.sun.javafx.sg.prism.NGShape$Mode mode;
    private javafx.beans.property.ObjectProperty fill;
    javafx.scene.paint.Paint old_fill;
    private javafx.beans.property.ObjectProperty stroke;
    private final com.sun.javafx.beans.event.AbstractNotifyListener platformImageChangeListener;
    javafx.scene.paint.Paint old_stroke;
    private javafx.beans.property.BooleanProperty smooth;
    private static final double MIN_STROKE_WIDTH = 0.0;
    private static final double MIN_STROKE_MITER_LIMIT = 1.0;
    private java.lang.ref.Reference shapeChangeListener;
    private boolean strokeAttributesDirty;
    private javafx.scene.shape.Shape$StrokeAttributes strokeAttributes;
    private static final javafx.scene.shape.StrokeType DEFAULT_STROKE_TYPE;
    private static final double DEFAULT_STROKE_WIDTH = 1.0;
    private static final javafx.scene.shape.StrokeLineJoin DEFAULT_STROKE_LINE_JOIN;
    private static final javafx.scene.shape.StrokeLineCap DEFAULT_STROKE_LINE_CAP;
    private static final double DEFAULT_STROKE_MITER_LIMIT = 10.0;
    private static final double DEFAULT_STROKE_DASH_OFFSET = 0.0;
    private static final float[] DEFAULT_PG_STROKE_DASH_ARRAY;

    // ========== МЕТОДЫ ==========

    public Shape() {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.Node.<init>, javafx.scene.shape.Shape$3.<init>
        // Доступ к полям: com.sun.javafx.sg.prism.NGShape$Mode.FILL, javafx.scene.shape.Shape.mode, javafx.scene.shape.Shape.platformImageChangeListener, javafx.scene.shape.Shape.strokeAttributesDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    javafx.scene.shape.StrokeLineJoin convertLineJoin(javafx.scene.shape.StrokeLineJoin arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setStrokeType(javafx.scene.shape.StrokeType arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.shape.Shape.strokeTypeProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.shape.StrokeType getStrokeType() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.shape.Shape$StrokeAttributes.getType
        // Доступ к полям: javafx.scene.shape.Shape.strokeAttributes, javafx.scene.shape.Shape.DEFAULT_STROKE_TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty strokeTypeProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.shape.Shape.getStrokeAttributes, javafx.scene.shape.Shape$StrokeAttributes.typeProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setStrokeWidth(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.shape.Shape.strokeWidthProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getStrokeWidth() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.shape.Shape$StrokeAttributes.getWidth
        // Доступ к полям: javafx.scene.shape.Shape.strokeAttributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty strokeWidthProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.shape.Shape.getStrokeAttributes, javafx.scene.shape.Shape$StrokeAttributes.widthProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setStrokeLineJoin(javafx.scene.shape.StrokeLineJoin arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.shape.Shape.strokeLineJoinProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.shape.StrokeLineJoin getStrokeLineJoin() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.shape.Shape$StrokeAttributes.getLineJoin
        // Доступ к полям: javafx.scene.shape.Shape.strokeAttributes, javafx.scene.shape.Shape.DEFAULT_STROKE_LINE_JOIN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty strokeLineJoinProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.shape.Shape.getStrokeAttributes, javafx.scene.shape.Shape$StrokeAttributes.lineJoinProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setStrokeLineCap(javafx.scene.shape.StrokeLineCap arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.shape.Shape.strokeLineCapProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.shape.StrokeLineCap getStrokeLineCap() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.shape.Shape$StrokeAttributes.getLineCap
        // Доступ к полям: javafx.scene.shape.Shape.strokeAttributes, javafx.scene.shape.Shape.DEFAULT_STROKE_LINE_CAP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty strokeLineCapProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.shape.Shape.getStrokeAttributes, javafx.scene.shape.Shape$StrokeAttributes.lineCapProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setStrokeMiterLimit(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.shape.Shape.strokeMiterLimitProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getStrokeMiterLimit() {
        // Байткод инструкций: 11
        // Числовые константы: 10.0
        // Вызовы методов: javafx.scene.shape.Shape$StrokeAttributes.getMiterLimit
        // Доступ к полям: javafx.scene.shape.Shape.strokeAttributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty strokeMiterLimitProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.shape.Shape.getStrokeAttributes, javafx.scene.shape.Shape$StrokeAttributes.miterLimitProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setStrokeDashOffset(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.shape.Shape.strokeDashOffsetProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getStrokeDashOffset() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.shape.Shape$StrokeAttributes.getDashOffset
        // Доступ к полям: javafx.scene.shape.Shape.strokeAttributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty strokeDashOffsetProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.shape.Shape.getStrokeAttributes, javafx.scene.shape.Shape$StrokeAttributes.dashOffsetProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.collections.ObservableList getStrokeDashArray() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.shape.Shape.getStrokeAttributes, javafx.scene.shape.Shape$StrokeAttributes.dashArrayProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.sg.prism.NGShape$Mode computeMode() {
        // Байткод инструкций: 23
        // Вызовы методов: javafx.scene.shape.Shape.getFill, javafx.scene.shape.Shape.getStroke
        // Доступ к полям: com.sun.javafx.sg.prism.NGShape$Mode.STROKE_FILL, com.sun.javafx.sg.prism.NGShape$Mode.FILL, com.sun.javafx.sg.prism.NGShape$Mode.STROKE, com.sun.javafx.sg.prism.NGShape$Mode.EMPTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.javafx.sg.prism.NGShape$Mode getMode() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.shape.Shape.mode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void setMode(com.sun.javafx.sg.prism.NGShape$Mode arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkModeChanged() {
        // Байткод инструкций: 17
        // Вызовы методов: javafx.scene.shape.Shape.computeMode, com.sun.javafx.scene.NodeHelper.markDirty, com.sun.javafx.scene.NodeHelper.geomChanged
        // Доступ к полям: javafx.scene.shape.Shape.mode, com.sun.javafx.scene.DirtyBits.SHAPE_MODE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setFill(javafx.scene.paint.Paint arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.shape.Shape.fillProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.paint.Paint getFill() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.shape.Shape.fill, javafx.scene.paint.Color.BLACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty fillProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.shape.Shape$2.<init>
        // Доступ к полям: javafx.scene.shape.Shape.fill, javafx.scene.paint.Color.BLACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setStroke(javafx.scene.paint.Paint arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.shape.Shape.strokeProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.paint.Paint getStroke() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.shape.Shape.stroke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty strokeProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.shape.Shape$4.<init>
        // Доступ к полям: javafx.scene.shape.Shape.stroke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setSmooth(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.shape.Shape.smoothProperty, javafx.beans.property.BooleanProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isSmooth() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.BooleanProperty.get
        // Доступ к полям: javafx.scene.shape.Shape.smooth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.BooleanProperty smoothProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.shape.Shape$5.<init>
        // Доступ к полям: javafx.scene.shape.Shape.smooth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.scene.paint.Paint doCssGetFillInitialValue() {
        // Байткод инструкций: 2
        // Доступ к полям: javafx.scene.paint.Color.BLACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.scene.paint.Paint doCssGetStrokeInitialValue() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List getClassCssMetaData() {
        // Байткод инструкций: 2
        // Доступ к полям: javafx.scene.shape.Shape$StyleableProperties.STYLEABLES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getCssMetaData() {
        // Байткод инструкций: 2
        // Вызовы методов: javafx.scene.shape.Shape.getClassCssMetaData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.geom.BaseBounds doComputeGeomBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.scene.shape.ShapeHelper.configShape, javafx.scene.shape.Shape.computeShapeBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean doComputeContains(double arg0, double arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.scene.shape.ShapeHelper.configShape, javafx.scene.shape.Shape.computeShapeContains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void updatePGShape() {
        // Байткод инструкций: 106
        // Вызовы методов: com.sun.javafx.scene.NodeHelper.getPeer, javafx.scene.shape.Shape.getStroke, javafx.scene.shape.Shape.hasStrokeDashArray, javafx.scene.shape.Shape.getStrokeDashArray, javafx.scene.shape.Shape.toPGDashArray и другие...
        // Доступ к полям: javafx.scene.shape.Shape.strokeAttributesDirty, javafx.scene.shape.Shape.DEFAULT_PG_STROKE_DASH_ARRAY, com.sun.javafx.scene.DirtyBits.SHAPE_MODE, javafx.scene.shape.Shape.mode, com.sun.javafx.scene.DirtyBits.SHAPE_FILL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doMarkDirty(com.sun.javafx.scene.DirtyBits arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.ref.Reference.get, com.sun.javafx.scene.NodeHelper.isDirtyEmpty, java.lang.Runnable.run
        // Доступ к полям: javafx.scene.shape.Shape.shapeChangeListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setShapeChangeListener(java.lang.Runnable arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.ref.Reference.clear, java.lang.ref.WeakReference.<init>
        // Доступ к полям: javafx.scene.shape.Shape.shapeChangeListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doUpdatePeer() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.shape.Shape.updatePGShape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.javafx.geom.BaseBounds computeBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7) {
        // Байткод инструкций: 217
        // Числовые константы: 2.0, 2.0
        // Вызовы методов: com.sun.javafx.geom.BaseBounds.makeEmpty, com.sun.javafx.geom.transform.BaseTransform.isTranslateOrIdentity, com.sun.javafx.geom.transform.BaseTransform.getType, com.sun.javafx.geom.transform.BaseTransform.getMxt, com.sun.javafx.geom.transform.BaseTransform.getMyt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.javafx.geom.BaseBounds computeShapeBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.javafx.geom.Shape arg2) {
        // Байткод инструкций: 177
        // Числовые константы: Infinity, Infinity, -Infinity, -Infinity, 0.5 и еще 3
        // Вызовы методов: com.sun.javafx.geom.BaseBounds.makeEmpty, javafx.scene.shape.Shape.getStrokeType, javafx.scene.shape.Shape.getStrokeWidth, com.sun.javafx.util.Utils.clampMin, javafx.scene.shape.Shape.getStrokeLineCap и другие...
        // Доступ к полям: javafx.scene.shape.Shape.mode, com.sun.javafx.sg.prism.NGShape$Mode.EMPTY, com.sun.javafx.sg.prism.NGShape$Mode.STROKE, com.sun.javafx.sg.prism.NGShape$Mode.FILL, javafx.scene.shape.StrokeType.INSIDE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean computeShapeContains(double arg0, double arg1, com.sun.javafx.geom.Shape arg2) {
        // Байткод инструкций: 88
        // Вызовы методов: javafx.scene.shape.Shape.getStrokeType, com.sun.javafx.geom.Shape.contains, javafx.scene.shape.Shape.getStrokeWidth, com.sun.javafx.util.Utils.clampMin, javafx.scene.shape.Shape.getStrokeLineCap и другие...
        // Доступ к полям: javafx.scene.shape.Shape.mode, com.sun.javafx.sg.prism.NGShape$Mode.EMPTY, com.sun.javafx.sg.prism.NGShape$Mode.STROKE, com.sun.javafx.sg.prism.NGShape$Mode.FILL, javafx.scene.shape.StrokeType.INSIDE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private javafx.scene.shape.Shape$StrokeAttributes getStrokeAttributes() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.shape.Shape$StrokeAttributes.<init>
        // Доступ к полям: javafx.scene.shape.Shape.strokeAttributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean hasStrokeDashArray() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.shape.Shape$StrokeAttributes.hasDashArray
        // Доступ к полям: javafx.scene.shape.Shape.strokeAttributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static float[] toPGDashArray(java.util.List arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.List.size, java.util.List.get, java.lang.Double.floatValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.shape.Shape union(javafx.scene.shape.Shape arg0, javafx.scene.shape.Shape arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.scene.shape.Shape.getTransformedArea, com.sun.javafx.geom.Area.add, javafx.scene.shape.Shape.createFromGeomShape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.shape.Shape subtract(javafx.scene.shape.Shape arg0, javafx.scene.shape.Shape arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.scene.shape.Shape.getTransformedArea, com.sun.javafx.geom.Area.subtract, javafx.scene.shape.Shape.createFromGeomShape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.shape.Shape intersect(javafx.scene.shape.Shape arg0, javafx.scene.shape.Shape arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.scene.shape.Shape.getTransformedArea, com.sun.javafx.geom.Area.intersect, javafx.scene.shape.Shape.createFromGeomShape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.geom.Area getTransformedArea() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.shape.Shape.calculateNodeToSceneTransform, javafx.scene.shape.Shape.getTransformedArea
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.geom.Area getTransformedArea(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 100
        // Вызовы методов: com.sun.javafx.geom.Area.<init>, com.sun.javafx.scene.shape.ShapeHelper.configShape, javafx.scene.shape.Shape.getStrokeType, javafx.scene.shape.Shape.createTransformedArea, javafx.scene.shape.Shape.getStrokeWidth и другие...
        // Доступ к полям: javafx.scene.shape.Shape.mode, com.sun.javafx.sg.prism.NGShape$Mode.EMPTY, com.sun.javafx.sg.prism.NGShape$Mode.FILL, com.sun.javafx.sg.prism.NGShape$Mode.STROKE_FILL, javafx.scene.shape.StrokeType.INSIDE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.sun.javafx.geom.transform.BaseTransform calculateNodeToSceneTransform(javafx.scene.Node arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.javafx.geom.transform.Affine3D.<init>, com.sun.javafx.scene.NodeHelper.getLeafTransform, com.sun.javafx.geom.transform.Affine3D.preConcatenate, javafx.scene.Node.getParent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.sun.javafx.geom.Area createTransformedArea(com.sun.javafx.geom.Shape arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.isIdentity, com.sun.javafx.geom.Area.<init>, com.sun.javafx.geom.Shape.getPathIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static javafx.scene.shape.Path createFromGeomShape(com.sun.javafx.geom.Shape arg0) {
        // Байткод инструкций: 142
        // Вызовы методов: javafx.scene.shape.Path.<init>, javafx.scene.shape.Path.getElements, com.sun.javafx.geom.Shape.getPathIterator, com.sun.javafx.geom.PathIterator.isDone, com.sun.javafx.geom.PathIterator.currentSegment и другие...
        // Доступ к полям: javafx.scene.shape.FillRule.EVEN_ODD, javafx.scene.shape.FillRule.NON_ZERO, javafx.scene.paint.Color.BLACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
