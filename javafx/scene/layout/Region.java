package javafx.scene.layout;

// Декомпилировано с демаппингом из: javafx/scene/layout/Region.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class Region extends javafx.scene.Parent {

    // ========== ПОЛЯ ==========
    public static final double USE_PREF_SIZE = -Infinity;
    public static final double USE_COMPUTED_SIZE = -1.0;
    static com.sun.javafx.geom.Vec2d TEMP_VEC2D;
    private static final double EPSILON = 1.0E-14;
    private javafx.beans.InvalidationListener imageChangeListener;
    private javafx.beans.property.BooleanProperty snapToPixel;
    private boolean _snapToPixel;
    private javafx.beans.property.ObjectProperty padding;
    private final javafx.beans.property.ObjectProperty background;
    private final javafx.beans.property.ObjectProperty border;
    private javafx.beans.property.ObjectProperty opaqueInsets;
    private final javafx.scene.layout.Region$InsetsProperty insets;
    private double snappedTopInset;
    private double snappedRightInset;
    private double snappedBottomInset;
    private double snappedLeftInset;
    private double lastUsedSnapScaleY;
    private double lastUsedSnapScaleX;
    private javafx.beans.property.ReadOnlyDoubleWrapper width;
    private double _width;
    private javafx.beans.property.ReadOnlyDoubleWrapper height;
    private double _height;
    private javafx.beans.property.DoubleProperty minWidth;
    private double _minWidth;
    private javafx.beans.property.DoubleProperty minHeight;
    private double _minHeight;
    private javafx.beans.property.DoubleProperty prefWidth;
    private double _prefWidth;
    private javafx.beans.property.DoubleProperty prefHeight;
    private double _prefHeight;
    private javafx.beans.property.DoubleProperty maxWidth;
    private double _maxWidth;
    private javafx.beans.property.DoubleProperty maxHeight;
    private double _maxHeight;
    private javafx.beans.property.ObjectProperty shape;
    private javafx.scene.shape.Shape _shape;
    private javafx.beans.property.BooleanProperty scaleShape;
    private javafx.beans.property.BooleanProperty centerShape;
    private javafx.beans.property.BooleanProperty cacheShape;
    private boolean cornersValid;
    private java.util.List normalizedFillCorners;
    private java.util.List normalizedStrokeCorners;
    private javafx.geometry.Bounds boundingBox;

    // ========== МЕТОДЫ ==========

    static double boundedSize(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 30
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    double adjustWidthByMargin(double arg0, javafx.geometry.Insets arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: javafx.scene.layout.Region.isSnapToPixel, javafx.geometry.Insets.getLeft, javafx.scene.layout.Region.snapSpaceX, javafx.geometry.Insets.getRight
        // Доступ к полям: javafx.geometry.Insets.EMPTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    double adjustHeightByMargin(double arg0, javafx.geometry.Insets arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: javafx.scene.layout.Region.isSnapToPixel, javafx.geometry.Insets.getTop, javafx.scene.layout.Region.snapSpaceY, javafx.geometry.Insets.getBottom
        // Доступ к полям: javafx.geometry.Insets.EMPTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private static double getSnapScaleX(javafx.scene.Node arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getScene, javafx.scene.layout.Region._getSnapScaleXimpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private static double _getSnapScaleXimpl(javafx.scene.Scene arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: javafx.scene.Scene.getWindow, javafx.stage.Window.getRenderScaleX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private static double getSnapScaleY(javafx.scene.Node arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getScene, javafx.scene.layout.Region._getSnapScaleYimpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private static double _getSnapScaleYimpl(javafx.scene.Scene arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: javafx.scene.Scene.getWindow, javafx.stage.Window.getRenderScaleY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double getSnapScaleX() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.layout.Region.getScene, javafx.scene.layout.Region._getSnapScaleXimpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double getSnapScaleY() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.layout.Region.getScene, javafx.scene.layout.Region._getSnapScaleYimpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private static double scaledRound(double arg0, double arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Math.round
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private static double scaledFloor(double arg0, double arg1) {
        // Байткод инструкций: 9
        // Числовые константы: 1.0E-14
        // Вызовы методов: java.lang.Math.floor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private static double scaledCeil(double arg0, double arg1) {
        // Байткод инструкций: 9
        // Числовые константы: 1.0E-14
        // Вызовы методов: java.lang.Math.ceil
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double snapSpaceX(double arg0, boolean arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.layout.Region.getSnapScaleX, javafx.scene.layout.Region.scaledRound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double snapSpaceY(double arg0, boolean arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.layout.Region.getSnapScaleY, javafx.scene.layout.Region.scaledRound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private static double snapSpace(double arg0, boolean arg1, double arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.scene.layout.Region.scaledRound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double snapSizeX(double arg0, boolean arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.layout.Region.getSnapScaleX, javafx.scene.layout.Region.scaledCeil
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double snapSizeY(double arg0, boolean arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.layout.Region.getSnapScaleY, javafx.scene.layout.Region.scaledCeil
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private static double snapSize(double arg0, boolean arg1, double arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.scene.layout.Region.scaledCeil
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double snapPositionX(double arg0, boolean arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.layout.Region.getSnapScaleX, javafx.scene.layout.Region.scaledRound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double snapPositionY(double arg0, boolean arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.layout.Region.getSnapScaleY, javafx.scene.layout.Region.scaledRound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private static double snapPosition(double arg0, boolean arg1, double arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.scene.layout.Region.scaledRound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double snapPortionX(double arg0, boolean arg1) {
        // Байткод инструкций: 42
        // Числовые константы: 1.0E-14, -1.0, 1.0E-14
        // Вызовы методов: javafx.scene.layout.Region.getSnapScaleX, java.lang.Math.floor, java.lang.Math.max, java.lang.Math.ceil, java.lang.Math.min
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double snapPortionY(double arg0, boolean arg1) {
        // Байткод инструкций: 42
        // Числовые константы: 1.0E-14, -1.0, 1.0E-14
        // Вызовы методов: javafx.scene.layout.Region.getSnapScaleY, java.lang.Math.floor, java.lang.Math.max, java.lang.Math.ceil, java.lang.Math.min
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    double getAreaBaselineOffset(java.util.List arg0, javafx.util.Callback arg1, java.util.function.Function arg2, double arg3, boolean arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.scene.layout.Region.isSnapToPixel, javafx.scene.layout.Region.getAreaBaselineOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    static double getAreaBaselineOffset(java.util.List arg0, javafx.util.Callback arg1, java.util.function.Function arg2, double arg3, boolean arg4, boolean arg5) {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.scene.layout.Region.getMinBaselineComplement, javafx.scene.layout.Region.getAreaBaselineOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    double getAreaBaselineOffset(java.util.List arg0, javafx.util.Callback arg1, java.util.function.Function arg2, double arg3, boolean arg4, double arg5) {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.scene.layout.Region.isSnapToPixel, javafx.scene.layout.Region.getAreaBaselineOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    static double getAreaBaselineOffset(java.util.List arg0, javafx.util.Callback arg1, java.util.function.Function arg2, double arg3, boolean arg4, double arg5, boolean arg6) {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.scene.layout.Region.getAreaBaselineOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    double getAreaBaselineOffset(java.util.List arg0, javafx.util.Callback arg1, java.util.function.Function arg2, double arg3, java.util.function.Function arg4, double arg5) {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.scene.layout.Region.isSnapToPixel, javafx.scene.layout.Region.getAreaBaselineOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    static double getAreaBaselineOffset(java.util.List arg0, javafx.util.Callback arg1, java.util.function.Function arg2, double arg3, java.util.function.Function arg4, double arg5, boolean arg6) {
        // Байткод инструкций: 141
        // Числовые константы: -Infinity, -1.0
        // Вызовы методов: java.util.List.size, java.util.List.get, javafx.scene.Node.getParent, javafx.scene.layout.Region.getSnapScaleY, javafx.util.Callback.call и другие...
        // Доступ к полям: javafx.geometry.Orientation.HORIZONTAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    static double getMinBaselineComplement(java.util.List arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.Region.getBaselineComplement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    static double getPrefBaselineComplement(java.util.List arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.Region.getBaselineComplement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    static double getMaxBaselineComplement(java.util.List arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.Region.getBaselineComplement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private static double getBaselineComplement(java.util.List arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 63
        // Числовые константы: -Infinity, -1.0, -1.0, -1.0
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, javafx.scene.Node.getBaselineOffset, javafx.scene.Node.isResizable и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    static double computeXOffset(double arg0, double arg1, javafx.geometry.HPos arg2) {
        // Байткод инструкций: 26
        // Строковые константы: "Unhandled hPos"
        // Числовые константы: 2.0
        // Вызовы методов: javafx.geometry.HPos.ordinal, java.lang.AssertionError.<init>
        // Доступ к полям: javafx.scene.layout.Region$12.$SwitchMap$javafx$geometry$HPos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    static double computeYOffset(double arg0, double arg1, javafx.geometry.VPos arg2) {
        // Байткод инструкций: 26
        // Строковые константы: "Unhandled vPos"
        // Числовые константы: 2.0
        // Вызовы методов: javafx.geometry.VPos.ordinal, java.lang.AssertionError.<init>
        // Доступ к полям: javafx.scene.layout.Region$12.$SwitchMap$javafx$geometry$VPos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    static double[] createDoubleArray(int arg0, double arg1) {
        // Байткод инструкций: 18
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public Region() {
        // Байткод инструкций: 90
        // Числовые константы: -1.0, -1.0, -1.0, -1.0, -1.0 и еще 1
        // Вызовы методов: javafx.scene.Parent.<init>, com.sun.javafx.scene.layout.RegionHelper.initHelper, javafx.scene.layout.Region$3.<init>, javafx.scene.layout.Region$4.<init>, javafx.scene.layout.Region$5.<init> и другие...
        // Доступ к полям: javafx.scene.layout.Region.imageChangeListener, javafx.scene.layout.Region._snapToPixel, javafx.geometry.Insets.EMPTY, javafx.scene.layout.Region.padding, javafx.scene.layout.Region.background
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isSnapToPixel() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.layout.Region._snapToPixel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void setSnapToPixel(boolean arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: javafx.scene.layout.Region.updateSnappedInsets, javafx.scene.layout.Region.requestParentLayout, javafx.beans.property.BooleanProperty.set
        // Доступ к полям: javafx.scene.layout.Region.snapToPixel, javafx.scene.layout.Region._snapToPixel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.beans.property.BooleanProperty snapToPixelProperty() {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.layout.Region$2.<init>
        // Доступ к полям: javafx.scene.layout.Region.snapToPixel, javafx.scene.layout.Region._snapToPixel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setPadding(javafx.geometry.Insets arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.scene.layout.Region.padding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.geometry.Insets getPadding() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.layout.Region.padding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty paddingProperty() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.layout.Region.padding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setBackground(javafx.scene.layout.Background arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.scene.layout.Region.background
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.layout.Background getBackground() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.layout.Region.background
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty backgroundProperty() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.layout.Region.background
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setBorder(javafx.scene.layout.Border arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.scene.layout.Region.border
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.layout.Border getBorder() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.layout.Region.border
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty borderProperty() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.layout.Region.border
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void addImageListener(javafx.scene.image.Image arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getImageAccessor, com.sun.javafx.tk.Toolkit$ImageAccessor.getImageProperty, javafx.beans.property.ReadOnlyObjectProperty.addListener
        // Доступ к полям: javafx.scene.layout.Region.imageChangeListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void removeImageListener(javafx.scene.image.Image arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getImageAccessor, com.sun.javafx.tk.Toolkit$ImageAccessor.getImageProperty, javafx.beans.property.ReadOnlyObjectProperty.removeListener
        // Доступ к полям: javafx.scene.layout.Region.imageChangeListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.beans.property.ObjectProperty opaqueInsetsProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.layout.Region$6.<init>
        // Доступ к полям: javafx.scene.layout.Region.opaqueInsets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOpaqueInsets(javafx.geometry.Insets arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.Region.opaqueInsetsProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.geometry.Insets getOpaqueInsets() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.layout.Region.opaqueInsets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.geometry.Insets getInsets() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.layout.Region$InsetsProperty.get
        // Доступ к полям: javafx.scene.layout.Region.insets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ReadOnlyObjectProperty insetsProperty() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.layout.Region.insets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void updateSnappedInsets() {
        // Байткод инструкций: 43
        // Вызовы методов: javafx.scene.layout.Region.getSnapScaleX, javafx.scene.layout.Region.getSnapScaleY, javafx.scene.layout.Region.getInsets, javafx.scene.layout.Region.isSnapToPixel, javafx.geometry.Insets.getTop
        // Доступ к полям: javafx.scene.layout.Region.lastUsedSnapScaleX, javafx.scene.layout.Region.lastUsedSnapScaleY, javafx.scene.layout.Region.snappedTopInset, javafx.scene.layout.Region.snappedRightInset, javafx.scene.layout.Region.snappedBottomInset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void setWidth(double arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.layout.Region.widthChanged, javafx.beans.property.ReadOnlyDoubleWrapper.set
        // Доступ к полям: javafx.scene.layout.Region.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void widthChanged(double arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: com.sun.javafx.scene.NodeHelper.layoutBoundsChanged, com.sun.javafx.scene.NodeHelper.geomChanged, com.sun.javafx.scene.NodeHelper.markDirty, javafx.scene.layout.Region.setNeedsLayout, javafx.scene.layout.Region.requestParentLayout
        // Доступ к полям: javafx.scene.layout.Region._width, javafx.scene.layout.Region.cornersValid, javafx.scene.layout.Region.boundingBox, com.sun.javafx.scene.DirtyBits.NODE_GEOMETRY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getWidth() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ReadOnlyDoubleWrapper.get
        // Доступ к полям: javafx.scene.layout.Region.width, javafx.scene.layout.Region._width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.ReadOnlyDoubleProperty widthProperty() {
        // Байткод инструкций: 16
        // Вызовы методов: javafx.scene.layout.Region$7.<init>, javafx.beans.property.ReadOnlyDoubleWrapper.getReadOnlyProperty
        // Доступ к полям: javafx.scene.layout.Region.width, javafx.scene.layout.Region._width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void setHeight(double arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.layout.Region.heightChanged, javafx.beans.property.ReadOnlyDoubleWrapper.set
        // Доступ к полям: javafx.scene.layout.Region.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void heightChanged(double arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: com.sun.javafx.scene.NodeHelper.geomChanged, com.sun.javafx.scene.NodeHelper.layoutBoundsChanged, com.sun.javafx.scene.NodeHelper.markDirty, javafx.scene.layout.Region.setNeedsLayout, javafx.scene.layout.Region.requestParentLayout
        // Доступ к полям: javafx.scene.layout.Region._height, javafx.scene.layout.Region.cornersValid, javafx.scene.layout.Region.boundingBox, com.sun.javafx.scene.DirtyBits.NODE_GEOMETRY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getHeight() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ReadOnlyDoubleWrapper.get
        // Доступ к полям: javafx.scene.layout.Region.height, javafx.scene.layout.Region._height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.ReadOnlyDoubleProperty heightProperty() {
        // Байткод инструкций: 16
        // Вызовы методов: javafx.scene.layout.Region$8.<init>, javafx.beans.property.ReadOnlyDoubleWrapper.getReadOnlyProperty
        // Доступ к полям: javafx.scene.layout.Region.height, javafx.scene.layout.Region._height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setMinWidth(double arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: javafx.scene.layout.Region.requestParentLayout, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.scene.layout.Region.minWidth, javafx.scene.layout.Region._minWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getMinWidth() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.layout.Region.minWidth, javafx.scene.layout.Region._minWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty minWidthProperty() {
        // Байткод инструкций: 17
        // Строковые константы: "minWidth"
        // Вызовы методов: javafx.scene.layout.Region$MinPrefMaxProperty.<init>
        // Доступ к полям: javafx.scene.layout.Region.minWidth, javafx.scene.layout.Region._minWidth, javafx.scene.layout.Region$StyleableProperties.MIN_WIDTH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setMinHeight(double arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: javafx.scene.layout.Region.requestParentLayout, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.scene.layout.Region.minHeight, javafx.scene.layout.Region._minHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getMinHeight() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.layout.Region.minHeight, javafx.scene.layout.Region._minHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty minHeightProperty() {
        // Байткод инструкций: 17
        // Строковые константы: "minHeight"
        // Вызовы методов: javafx.scene.layout.Region$MinPrefMaxProperty.<init>
        // Доступ к полям: javafx.scene.layout.Region.minHeight, javafx.scene.layout.Region._minHeight, javafx.scene.layout.Region$StyleableProperties.MIN_HEIGHT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setMinSize(double arg0, double arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.scene.layout.Region.setMinWidth, javafx.scene.layout.Region.setMinHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setPrefWidth(double arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: javafx.scene.layout.Region.requestParentLayout, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.scene.layout.Region.prefWidth, javafx.scene.layout.Region._prefWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getPrefWidth() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.layout.Region.prefWidth, javafx.scene.layout.Region._prefWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty prefWidthProperty() {
        // Байткод инструкций: 17
        // Строковые константы: "prefWidth"
        // Вызовы методов: javafx.scene.layout.Region$MinPrefMaxProperty.<init>
        // Доступ к полям: javafx.scene.layout.Region.prefWidth, javafx.scene.layout.Region._prefWidth, javafx.scene.layout.Region$StyleableProperties.PREF_WIDTH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setPrefHeight(double arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: javafx.scene.layout.Region.requestParentLayout, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.scene.layout.Region.prefHeight, javafx.scene.layout.Region._prefHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getPrefHeight() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.layout.Region.prefHeight, javafx.scene.layout.Region._prefHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty prefHeightProperty() {
        // Байткод инструкций: 17
        // Строковые константы: "prefHeight"
        // Вызовы методов: javafx.scene.layout.Region$MinPrefMaxProperty.<init>
        // Доступ к полям: javafx.scene.layout.Region.prefHeight, javafx.scene.layout.Region._prefHeight, javafx.scene.layout.Region$StyleableProperties.PREF_HEIGHT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPrefSize(double arg0, double arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.scene.layout.Region.setPrefWidth, javafx.scene.layout.Region.setPrefHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setMaxWidth(double arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: javafx.scene.layout.Region.requestParentLayout, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.scene.layout.Region.maxWidth, javafx.scene.layout.Region._maxWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getMaxWidth() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.layout.Region.maxWidth, javafx.scene.layout.Region._maxWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty maxWidthProperty() {
        // Байткод инструкций: 17
        // Строковые константы: "maxWidth"
        // Вызовы методов: javafx.scene.layout.Region$MinPrefMaxProperty.<init>
        // Доступ к полям: javafx.scene.layout.Region.maxWidth, javafx.scene.layout.Region._maxWidth, javafx.scene.layout.Region$StyleableProperties.MAX_WIDTH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setMaxHeight(double arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: javafx.scene.layout.Region.requestParentLayout, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.scene.layout.Region.maxHeight, javafx.scene.layout.Region._maxHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getMaxHeight() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.layout.Region.maxHeight, javafx.scene.layout.Region._maxHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty maxHeightProperty() {
        // Байткод инструкций: 17
        // Строковые константы: "maxHeight"
        // Вызовы методов: javafx.scene.layout.Region$MinPrefMaxProperty.<init>
        // Доступ к полям: javafx.scene.layout.Region.maxHeight, javafx.scene.layout.Region._maxHeight, javafx.scene.layout.Region$StyleableProperties.MAX_HEIGHT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setMaxSize(double arg0, double arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.scene.layout.Region.setMaxWidth, javafx.scene.layout.Region.setMaxHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.shape.Shape getShape() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.layout.Region.shape, javafx.scene.layout.Region._shape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setShape(javafx.scene.shape.Shape arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.Region.shapeProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.beans.property.ObjectProperty shapeProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.layout.Region$ShapeProperty.<init>
        // Доступ к полям: javafx.scene.layout.Region.shape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setScaleShape(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.Region.scaleShapeProperty, javafx.beans.property.BooleanProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isScaleShape() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.BooleanProperty.get
        // Доступ к полям: javafx.scene.layout.Region.scaleShape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.BooleanProperty scaleShapeProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.layout.Region$9.<init>
        // Доступ к полям: javafx.scene.layout.Region.scaleShape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setCenterShape(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.Region.centerShapeProperty, javafx.beans.property.BooleanProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isCenterShape() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.BooleanProperty.get
        // Доступ к полям: javafx.scene.layout.Region.centerShape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.BooleanProperty centerShapeProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.layout.Region$10.<init>
        // Доступ к полям: javafx.scene.layout.Region.centerShape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setCacheShape(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.Region.cacheShapeProperty, javafx.beans.property.BooleanProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isCacheShape() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.BooleanProperty.get
        // Доступ к полям: javafx.scene.layout.Region.cacheShape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.BooleanProperty cacheShapeProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.layout.Region$11.<init>
        // Доступ к полям: javafx.scene.layout.Region.cacheShape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isResizable() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void resize(double arg0, double arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: javafx.scene.layout.Region.setWidth, javafx.scene.layout.Region.setHeight, com.sun.javafx.util.Logging.getLayoutLogger, com.sun.javafx.logging.PlatformLogger.isLoggable, javafx.scene.layout.Region.toString
        // Доступ к полям: com.sun.javafx.logging.PlatformLogger$Level.FINER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double minWidth(double arg0) {
        // Байткод инструкций: 35
        // Числовые константы: -1.0, -Infinity
        // Вызовы методов: javafx.scene.layout.Region.getMinWidth, javafx.scene.Parent.minWidth, javafx.scene.layout.Region.prefWidth, java.lang.Double.isNaN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double minHeight(double arg0) {
        // Байткод инструкций: 35
        // Числовые константы: -1.0, -Infinity
        // Вызовы методов: javafx.scene.layout.Region.getMinHeight, javafx.scene.Parent.minHeight, javafx.scene.layout.Region.prefHeight, java.lang.Double.isNaN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double prefWidth(double arg0) {
        // Байткод инструкций: 26
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.layout.Region.getPrefWidth, javafx.scene.Parent.prefWidth, java.lang.Double.isNaN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double prefHeight(double arg0) {
        // Байткод инструкций: 26
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.layout.Region.getPrefHeight, javafx.scene.Parent.prefHeight, java.lang.Double.isNaN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double maxWidth(double arg0) {
        // Байткод инструкций: 35
        // Числовые константы: -1.0, -Infinity
        // Вызовы методов: javafx.scene.layout.Region.getMaxWidth, javafx.scene.layout.Region.computeMaxWidth, javafx.scene.layout.Region.prefWidth, java.lang.Double.isNaN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double maxHeight(double arg0) {
        // Байткод инструкций: 35
        // Числовые константы: -1.0, -Infinity
        // Вызовы методов: javafx.scene.layout.Region.getMaxHeight, javafx.scene.layout.Region.computeMaxHeight, javafx.scene.layout.Region.prefHeight, java.lang.Double.isNaN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected double computeMinWidth(double arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.layout.Region.getInsets, javafx.geometry.Insets.getLeft, javafx.geometry.Insets.getRight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected double computeMinHeight(double arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.layout.Region.getInsets, javafx.geometry.Insets.getTop, javafx.geometry.Insets.getBottom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected double computePrefWidth(double arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.Parent.computePrefWidth, javafx.scene.layout.Region.getInsets, javafx.geometry.Insets.getLeft, javafx.geometry.Insets.getRight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected double computePrefHeight(double arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.Parent.computePrefHeight, javafx.scene.layout.Region.getInsets, javafx.geometry.Insets.getTop, javafx.geometry.Insets.getBottom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected double computeMaxWidth(double arg0) {
        // Байткод инструкций: 2
        // Числовые константы: 1.7976931348623157E308
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected double computeMaxHeight(double arg0) {
        // Байткод инструкций: 2
        // Числовые константы: 1.7976931348623157E308
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected double snapSpace(double arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.layout.Region.isSnapToPixel, javafx.scene.layout.Region.snapSpaceX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double snapSpaceX(double arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.layout.Region.isSnapToPixel, javafx.scene.layout.Region.snapSpaceX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double snapSpaceY(double arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.layout.Region.isSnapToPixel, javafx.scene.layout.Region.snapSpaceY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected double snapSize(double arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.layout.Region.isSnapToPixel, javafx.scene.layout.Region.snapSizeX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double snapSizeX(double arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.layout.Region.isSnapToPixel, javafx.scene.layout.Region.snapSizeX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double snapSizeY(double arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.layout.Region.isSnapToPixel, javafx.scene.layout.Region.snapSizeY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected double snapPosition(double arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.layout.Region.isSnapToPixel, javafx.scene.layout.Region.snapPositionX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double snapPositionX(double arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.layout.Region.isSnapToPixel, javafx.scene.layout.Region.snapPositionX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double snapPositionY(double arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.layout.Region.isSnapToPixel, javafx.scene.layout.Region.snapPositionY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    double snapPortionX(double arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.layout.Region.isSnapToPixel, javafx.scene.layout.Region.snapPortionX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    double snapPortionY(double arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.layout.Region.isSnapToPixel, javafx.scene.layout.Region.snapPortionY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double snappedTopInset() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.layout.Region.getSnapScaleY, javafx.scene.layout.Region.updateSnappedInsets
        // Доступ к полям: javafx.scene.layout.Region.lastUsedSnapScaleY, javafx.scene.layout.Region.snappedTopInset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double snappedBottomInset() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.layout.Region.getSnapScaleY, javafx.scene.layout.Region.updateSnappedInsets
        // Доступ к полям: javafx.scene.layout.Region.lastUsedSnapScaleY, javafx.scene.layout.Region.snappedBottomInset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double snappedLeftInset() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.layout.Region.getSnapScaleX, javafx.scene.layout.Region.updateSnappedInsets
        // Доступ к полям: javafx.scene.layout.Region.lastUsedSnapScaleX, javafx.scene.layout.Region.snappedLeftInset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double snappedRightInset() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.layout.Region.getSnapScaleX, javafx.scene.layout.Region.updateSnappedInsets
        // Доступ к полям: javafx.scene.layout.Region.lastUsedSnapScaleX, javafx.scene.layout.Region.snappedRightInset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    double computeChildMinAreaWidth(javafx.scene.Node arg0, javafx.geometry.Insets arg1) {
        // Байткод инструкций: 8
        // Числовые константы: -1.0, -1.0
        // Вызовы методов: javafx.scene.layout.Region.computeChildMinAreaWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    double computeChildMinAreaWidth(javafx.scene.Node arg0, double arg1, javafx.geometry.Insets arg2, double arg3, boolean arg4) {
        // Байткод инструкций: 132
        // Числовые константы: -1.0, -1.0, -Infinity, -1.0, -1.0 и еще 4
        // Вызовы методов: javafx.scene.layout.Region.isSnapToPixel, javafx.geometry.Insets.getLeft, javafx.scene.layout.Region.snapSpaceX, javafx.geometry.Insets.getRight, javafx.scene.Node.isResizable и другие...
        // Доступ к полям: javafx.geometry.Orientation.VERTICAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    double computeChildMinAreaHeight(javafx.scene.Node arg0, javafx.geometry.Insets arg1) {
        // Байткод инструкций: 7
        // Числовые константы: -1.0, -1.0
        // Вызовы методов: javafx.scene.layout.Region.computeChildMinAreaHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    double computeChildMinAreaHeight(javafx.scene.Node arg0, double arg1, javafx.geometry.Insets arg2, double arg3) {
        // Байткод инструкций: 128
        // Числовые константы: -1.0, -1.0, -1.0, -1.0, -1.0 и еще 2
        // Вызовы методов: javafx.scene.layout.Region.isSnapToPixel, javafx.geometry.Insets.getTop, javafx.scene.layout.Region.snapSpaceY, javafx.geometry.Insets.getBottom, javafx.scene.Node.isResizable и другие...
        // Доступ к полям: javafx.geometry.Orientation.HORIZONTAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    double computeChildPrefAreaWidth(javafx.scene.Node arg0, javafx.geometry.Insets arg1) {
        // Байткод инструкций: 8
        // Числовые константы: -1.0, -1.0
        // Вызовы методов: javafx.scene.layout.Region.computeChildPrefAreaWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    double computeChildPrefAreaWidth(javafx.scene.Node arg0, double arg1, javafx.geometry.Insets arg2, double arg3, boolean arg4) {
        // Байткод инструкций: 139
        // Числовые константы: -1.0, -1.0, -Infinity, -1.0, -1.0 и еще 4
        // Вызовы методов: javafx.scene.layout.Region.isSnapToPixel, javafx.geometry.Insets.getLeft, javafx.scene.layout.Region.snapSpaceX, javafx.geometry.Insets.getRight, javafx.scene.Node.isResizable и другие...
        // Доступ к полям: javafx.geometry.Orientation.VERTICAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    double computeChildPrefAreaHeight(javafx.scene.Node arg0, javafx.geometry.Insets arg1) {
        // Байткод инструкций: 7
        // Числовые константы: -1.0, -1.0
        // Вызовы методов: javafx.scene.layout.Region.computeChildPrefAreaHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    double computeChildPrefAreaHeight(javafx.scene.Node arg0, double arg1, javafx.geometry.Insets arg2, double arg3) {
        // Байткод инструкций: 146
        // Числовые константы: -1.0, -1.0, -1.0, -1.0, -1.0 и еще 2
        // Вызовы методов: javafx.scene.layout.Region.isSnapToPixel, javafx.geometry.Insets.getTop, javafx.scene.layout.Region.snapSpaceY, javafx.geometry.Insets.getBottom, javafx.scene.Node.isResizable и другие...
        // Доступ к полям: javafx.geometry.Orientation.HORIZONTAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    double computeChildMaxAreaWidth(javafx.scene.Node arg0, double arg1, javafx.geometry.Insets arg2, double arg3, boolean arg4) {
        // Байткод инструкций: 151
        // Числовые константы: -1.0, 1.7976931348623157E308, -1.0, -1.0, -Infinity и еще 7
        // Вызовы методов: javafx.scene.Node.maxWidth, javafx.scene.layout.Region.isSnapToPixel, javafx.geometry.Insets.getLeft, javafx.scene.layout.Region.snapSpaceX, javafx.geometry.Insets.getRight и другие...
        // Доступ к полям: javafx.geometry.Orientation.VERTICAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    double computeChildMaxAreaHeight(javafx.scene.Node arg0, double arg1, javafx.geometry.Insets arg2, double arg3) {
        // Байткод инструкций: 155
        // Числовые константы: -1.0, 1.7976931348623157E308, -1.0, -1.0, -1.0 и еще 6
        // Вызовы методов: javafx.scene.Node.maxHeight, javafx.scene.layout.Region.isSnapToPixel, javafx.geometry.Insets.getTop, javafx.scene.layout.Region.snapSpaceY, javafx.geometry.Insets.getBottom и другие...
        // Доступ к полям: javafx.geometry.Orientation.HORIZONTAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    double computeMaxMinAreaWidth(java.util.List arg0, javafx.util.Callback arg1) {
        // Байткод инструкций: 13
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.layout.Region.getMaxAreaWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    double computeMaxMinAreaWidth(java.util.List arg0, javafx.util.Callback arg1, double arg2, boolean arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.layout.Region.getMaxAreaWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    double computeMaxMinAreaWidth(java.util.List arg0, javafx.util.Callback arg1, double[] arg2, boolean arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.layout.Region.getMaxAreaWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    double computeMaxMinAreaHeight(java.util.List arg0, javafx.util.Callback arg1, javafx.geometry.VPos arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.layout.Region.getMaxAreaHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    double computeMaxMinAreaHeight(java.util.List arg0, javafx.util.Callback arg1, javafx.geometry.VPos arg2, double arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.layout.Region.getMaxAreaHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    double computeMaxMinAreaHeight(java.util.List arg0, javafx.util.Callback arg1, double[] arg2, javafx.geometry.VPos arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.layout.Region.getMaxAreaHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    double computeMaxPrefAreaWidth(java.util.List arg0, javafx.util.Callback arg1) {
        // Байткод инструкций: 13
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.layout.Region.getMaxAreaWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    double computeMaxPrefAreaWidth(java.util.List arg0, javafx.util.Callback arg1, double arg2, boolean arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.layout.Region.getMaxAreaWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    double computeMaxPrefAreaWidth(java.util.List arg0, javafx.util.Callback arg1, double[] arg2, boolean arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.layout.Region.getMaxAreaWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    double computeMaxPrefAreaHeight(java.util.List arg0, javafx.util.Callback arg1, javafx.geometry.VPos arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.layout.Region.getMaxAreaHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    double computeMaxPrefAreaHeight(java.util.List arg0, javafx.util.Callback arg1, double arg2, javafx.geometry.VPos arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.layout.Region.getMaxAreaHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    double computeMaxPrefAreaHeight(java.util.List arg0, javafx.util.Callback arg1, double[] arg2, javafx.geometry.VPos arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.layout.Region.getMaxAreaHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    static com.sun.javafx.geom.Vec2d boundedNodeSizeWithBias(javafx.scene.Node arg0, double arg1, double arg2, boolean arg3, boolean arg4, com.sun.javafx.geom.Vec2d arg5) {
        // Байткод инструкций: 144
        // Числовые константы: -1.0, -1.0, -1.0, -1.0, -1.0 и еще 7
        // Вызовы методов: com.sun.javafx.geom.Vec2d.<init>, javafx.scene.Node.getContentBias, javafx.scene.Node.minWidth, javafx.scene.Node.prefWidth, java.lang.Math.min и другие...
        // Доступ к полям: javafx.geometry.Orientation.HORIZONTAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private double getMaxAreaHeight(java.util.List arg0, javafx.util.Callback arg1, double[] arg2, javafx.geometry.VPos arg3, boolean arg4) {
        // Байткод инструкций: 203
        // Числовые константы: -1.0, NaN, -Infinity, -1.0, -1.0
        // Вызовы методов: java.util.List.size, java.util.List.get, java.lang.Double.isNaN, javafx.util.Callback.call, javafx.geometry.Insets.getTop и другие...
        // Доступ к полям: javafx.geometry.VPos.BASELINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double getMaxAreaWidth(java.util.List arg0, javafx.util.Callback arg1, double[] arg2, boolean arg3, boolean arg4) {
        // Байткод инструкций: 79
        // Числовые константы: -1.0, NaN, -1.0, -1.0
        // Вызовы методов: java.util.List.size, java.util.List.get, javafx.util.Callback.call, java.lang.Double.isNaN, javafx.scene.layout.Region.computeChildMinAreaWidth и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected void positionInArea(javafx.scene.Node arg0, double arg1, double arg2, double arg3, double arg4, double arg5, javafx.geometry.HPos arg6, javafx.geometry.VPos arg7) {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.layout.Region.isSnapToPixel, javafx.scene.layout.Region.positionInArea
        // Доступ к полям: javafx.geometry.Insets.EMPTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void positionInArea(javafx.scene.Node arg0, double arg1, double arg2, double arg3, double arg4, double arg5, javafx.geometry.Insets arg6, javafx.geometry.HPos arg7, javafx.geometry.VPos arg8, boolean arg9) {
        // Байткод инструкций: 57
        // Вызовы методов: javafx.scene.layout.Region.getSnapScaleX, javafx.scene.layout.Region.getSnapScaleY, javafx.geometry.Insets.getTop, javafx.scene.layout.Region.snapSpace, javafx.geometry.Insets.getRight и другие...
        // Доступ к полям: javafx.geometry.Insets.EMPTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void layoutInArea(javafx.scene.Node arg0, double arg1, double arg2, double arg3, double arg4, double arg5, javafx.geometry.HPos arg6, javafx.geometry.VPos arg7) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.layout.Region.layoutInArea
        // Доступ к полям: javafx.geometry.Insets.EMPTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void layoutInArea(javafx.scene.Node arg0, double arg1, double arg2, double arg3, double arg4, double arg5, javafx.geometry.Insets arg6, javafx.geometry.HPos arg7, javafx.geometry.VPos arg8) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.layout.Region.layoutInArea
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void layoutInArea(javafx.scene.Node arg0, double arg1, double arg2, double arg3, double arg4, double arg5, javafx.geometry.Insets arg6, boolean arg7, boolean arg8, javafx.geometry.HPos arg9, javafx.geometry.VPos arg10) {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.layout.Region.isSnapToPixel, javafx.scene.layout.Region.layoutInArea
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void layoutInArea(javafx.scene.Node arg0, double arg1, double arg2, double arg3, double arg4, double arg5, javafx.geometry.Insets arg6, boolean arg7, boolean arg8, javafx.geometry.HPos arg9, javafx.geometry.VPos arg10, boolean arg11) {
        // Байткод инструкций: 140
        // Числовые константы: -Infinity
        // Вызовы методов: javafx.scene.layout.Region.getSnapScaleX, javafx.scene.layout.Region.getSnapScaleY, javafx.geometry.Insets.getTop, javafx.scene.layout.Region.snapSpace, javafx.geometry.Insets.getBottom и другие...
        // Доступ к полям: javafx.geometry.Insets.EMPTY, javafx.geometry.VPos.BASELINE, javafx.scene.layout.Region.TEMP_VEC2D, com.sun.javafx.geom.Vec2d.x, com.sun.javafx.geom.Vec2d.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void position(javafx.scene.Node arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, javafx.geometry.HPos arg10, javafx.geometry.VPos arg11, boolean arg12) {
        // Байткод инструкций: 80
        // Числовые константы: -Infinity
        // Вызовы методов: javafx.scene.Node.getLayoutBounds, javafx.geometry.Bounds.getWidth, javafx.scene.layout.Region.computeXOffset, javafx.scene.Node.getBaselineOffset, javafx.geometry.Bounds.getHeight и другие...
        // Доступ к полям: javafx.geometry.VPos.BASELINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doUpdatePeer() {
        // Байткод инструкций: 284
        // Числовые константы: NaN, NaN, NaN, NaN, NaN и еще 3
        // Вызовы методов: com.sun.javafx.scene.NodeHelper.syncPeer, com.sun.javafx.scene.NodeHelper.getPeer, javafx.scene.layout.Region.validateCorners, com.sun.javafx.scene.NodeHelper.isDirty, javafx.scene.layout.Region.getWidth и другие...
        // Доступ к полям: javafx.scene.layout.Region._shape, javafx.scene.layout.Region.cornersValid, com.sun.javafx.scene.DirtyBits.NODE_GEOMETRY, com.sun.javafx.scene.DirtyBits.REGION_SHAPE, javafx.scene.layout.Region.normalizedFillCorners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.javafx.sg.prism.NGNode doCreatePeer() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.sg.prism.NGRegion.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean shapeContains(com.sun.javafx.geom.Shape arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6) {
        // Байткод инструкций: 201
        // Числовые константы: 2.0, 2.0
        // Вызовы методов: com.sun.javafx.geom.Shape.getBounds, javafx.scene.layout.Region.isScaleShape, com.sun.javafx.geom.RectBounds.getWidth, javafx.scene.layout.Region.getWidth, com.sun.javafx.geom.RectBounds.getHeight и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean doComputeContains(double arg0, double arg1) {
        // Байткод инструкций: 211
        // Числовые константы: 1.7976931348623157E308, 1.7976931348623157E308, 1.7976931348623157E308, 1.7976931348623157E308
        // Вызовы методов: javafx.scene.layout.Region.getWidth, javafx.scene.layout.Region.getHeight, javafx.scene.layout.Region.getBackground, javafx.scene.layout.Background.getFills, java.util.List.isEmpty и другие...
        // Доступ к полям: javafx.scene.layout.Region._shape, javafx.scene.layout.CornerRadii.EMPTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean contains(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, javafx.scene.layout.BorderWidths arg6, boolean arg7, javafx.geometry.Insets arg8, javafx.scene.layout.CornerRadii arg9) {
        // Байткод инструкций: 109
        // Вызовы методов: javafx.scene.layout.Region.contains, javafx.scene.layout.BorderWidths.isLeftAsPercentage, javafx.scene.layout.Region.getWidth, javafx.scene.layout.BorderWidths.getLeft, javafx.scene.layout.BorderWidths.isTopAsPercentage и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean contains(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, javafx.geometry.Insets arg6, javafx.scene.layout.CornerRadii arg7) {
        // Байткод инструкций: 212
        // Числовые константы: 1.0E-7
        // Вызовы методов: javafx.geometry.Insets.getLeft, javafx.geometry.Insets.getTop, javafx.geometry.Insets.getRight, javafx.geometry.Insets.getBottom, javafx.scene.layout.CornerRadii.getTopLeftHorizontalRadius и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private javafx.scene.layout.CornerRadii getNormalizedFillCorner(int arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: javafx.scene.layout.Region.validateCorners, javafx.scene.layout.Region.getBackground, javafx.scene.layout.Background.getFills, java.util.List.get, javafx.scene.layout.BackgroundFill.getRadii
        // Доступ к полям: javafx.scene.layout.Region.cornersValid, javafx.scene.layout.Region.normalizedFillCorners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.scene.layout.CornerRadii getNormalizedStrokeCorner(int arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: javafx.scene.layout.Region.validateCorners, javafx.scene.layout.Region.getBorder, javafx.scene.layout.Border.getStrokes, java.util.List.get, javafx.scene.layout.BorderStroke.getRadii
        // Доступ к полям: javafx.scene.layout.Region.cornersValid, javafx.scene.layout.Region.normalizedStrokeCorners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void validateCorners() {
        // Байткод инструкций: 192
        // Вызовы методов: javafx.scene.layout.Region.getWidth, javafx.scene.layout.Region.getHeight, javafx.scene.layout.Region.getBackground, javafx.scene.layout.Background.getFills, java.util.List.size и другие...
        // Доступ к полям: java.util.Collections.EMPTY_LIST, javafx.scene.layout.Region.normalizedFillCorners, javafx.scene.layout.Region.normalizedStrokeCorners, javafx.scene.layout.Region.cornersValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static javafx.scene.layout.CornerRadii normalize(javafx.scene.layout.CornerRadii arg0, javafx.geometry.Insets arg1, double arg2, double arg3) {
        // Байткод инструкций: 249
        // Вызовы методов: javafx.geometry.Insets.getLeft, javafx.geometry.Insets.getRight, javafx.geometry.Insets.getTop, javafx.geometry.Insets.getBottom, javafx.scene.layout.CornerRadii.getTopLeftVerticalRadius и другие...
        // Доступ к полям: javafx.scene.layout.CornerRadii.EMPTY, javafx.scene.layout.CornerRadii.hasPercentBasedRadii
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void doPickNodeLocal(com.sun.javafx.geom.PickRay arg0, com.sun.javafx.scene.input.PickResultChooser arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.javafx.scene.NodeHelper.intersectsBounds, java.lang.Double.isNaN, com.sun.javafx.scene.ParentHelper.pickChildrenNode, com.sun.javafx.scene.NodeHelper.intersects
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private javafx.geometry.Bounds doComputeLayoutBounds() {
        // Байткод инструкций: 20
        // Вызовы методов: javafx.scene.layout.Region.getWidth, javafx.scene.layout.Region.getHeight, javafx.geometry.BoundingBox.<init>
        // Доступ к полям: javafx.scene.layout.Region.boundingBox
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void doNotifyLayoutBoundsChanged() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.javafx.geom.BaseBounds computeShapeBounds(com.sun.javafx.geom.BaseBounds arg0) {
        // Байткод инструкций: 201
        // Числовые константы: Infinity, Infinity, -Infinity, -Infinity
        // Вызовы методов: com.sun.javafx.scene.shape.ShapeHelper.configShape, javafx.scene.layout.Region.getBackground, com.sun.javafx.geom.Shape.getBounds, javafx.scene.layout.Background.getOutsets, com.sun.javafx.geom.RectBounds.getMinX и другие...
        // Доступ к полям: javafx.scene.layout.Region._shape, javafx.scene.layout.BorderStrokeStyle.NONE, javafx.scene.layout.BorderWidths.top, com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.geom.BaseBounds doComputeGeomBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 185
        // Числовые константы: 2.0, 2.0
        // Вызовы методов: javafx.scene.layout.Region.getWidth, javafx.scene.layout.Region.getHeight, javafx.scene.layout.Region.isScaleShape, javafx.scene.layout.Region.computeShapeBounds, com.sun.javafx.geom.BaseBounds.getWidth и другие...
        // Доступ к полям: javafx.scene.layout.Region._shape, javafx.geometry.Insets.EMPTY, com.sun.javafx.util.TempState.bounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getUserAgentStylesheet() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List getClassCssMetaData() {
        // Байткод инструкций: 2
        // Доступ к полям: javafx.scene.layout.Region$StyleableProperties.STYLEABLES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getCssMetaData() {
        // Байткод инструкций: 2
        // Вызовы методов: javafx.scene.layout.Region.getClassCssMetaData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$new$1(javafx.beans.Observable arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: javafx.beans.property.ReadOnlyObjectPropertyBase.getBean, com.sun.javafx.tk.Toolkit.getImageAccessor, javafx.scene.image.Image.getProgress, com.sun.javafx.tk.Toolkit$ImageAccessor.isAnimation, javafx.scene.layout.Region.removeImageListener
        // Доступ к полям: com.sun.javafx.scene.DirtyBits.NODE_CONTENTS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.Boolean lambda$getAreaBaselineOffset$0(boolean arg0, java.lang.Integer arg1) {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Boolean.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$000(javafx.scene.layout.Region arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.layout.Region.requestParentLayout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$100(javafx.scene.layout.Region arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.layout.Region.requestParentLayout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
