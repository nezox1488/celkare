package javafx.scene.layout;

// Декомпилировано с демаппингом из: javafx/scene/layout/VBox.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class VBox extends javafx.scene.layout.Pane {

    // ========== ПОЛЯ ==========
    private boolean biasDirty;
    private javafx.geometry.Orientation bias;
    private double[][] tempArray;
    private static final java.lang.String MARGIN_CONSTRAINT = "vbox-margin";
    private static final java.lang.String VGROW_CONSTRAINT = "vbox-vgrow";
    private static final javafx.util.Callback marginAccessor;
    private javafx.beans.property.DoubleProperty spacing;
    private javafx.beans.property.ObjectProperty alignment;
    private javafx.beans.property.BooleanProperty fillWidth;

    // ========== МЕТОДЫ ==========

    public static void setVgrow(javafx.scene.Node arg0, javafx.scene.layout.Priority arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "vbox-vgrow"
        // Вызовы методов: javafx.scene.layout.VBox.setConstraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static javafx.scene.layout.Priority getVgrow(javafx.scene.Node arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "vbox-vgrow"
        // Вызовы методов: javafx.scene.layout.VBox.getConstraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setMargin(javafx.scene.Node arg0, javafx.geometry.Insets arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "vbox-margin"
        // Вызовы методов: javafx.scene.layout.VBox.setConstraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static javafx.geometry.Insets getMargin(javafx.scene.Node arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "vbox-margin"
        // Вызовы методов: javafx.scene.layout.VBox.getConstraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void clearConstraints(javafx.scene.Node arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.scene.layout.VBox.setVgrow, javafx.scene.layout.VBox.setMargin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public VBox() {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.layout.Pane.<init>
        // Доступ к полям: javafx.scene.layout.VBox.biasDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public VBox(double arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.layout.VBox.<init>, javafx.scene.layout.VBox.setSpacing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public VBox(javafx.scene.Node[] arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.layout.Pane.<init>, javafx.scene.layout.VBox.getChildren, javafx.collections.ObservableList.addAll
        // Доступ к полям: javafx.scene.layout.VBox.biasDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public VBox(double arg0, javafx.scene.Node[] arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.layout.VBox.<init>, javafx.scene.layout.VBox.setSpacing, javafx.scene.layout.VBox.getChildren, javafx.collections.ObservableList.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.beans.property.DoubleProperty spacingProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.layout.VBox$1.<init>
        // Доступ к полям: javafx.scene.layout.VBox.spacing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setSpacing(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.VBox.spacingProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getSpacing() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.layout.VBox.spacing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.ObjectProperty alignmentProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.layout.VBox$2.<init>
        // Доступ к полям: javafx.scene.layout.VBox.alignment, javafx.geometry.Pos.TOP_LEFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setAlignment(javafx.geometry.Pos arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.VBox.alignmentProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.geometry.Pos getAlignment() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.layout.VBox.alignment, javafx.geometry.Pos.TOP_LEFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.geometry.Pos getAlignmentInternal() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.layout.VBox.getAlignment
        // Доступ к полям: javafx.geometry.Pos.TOP_LEFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.BooleanProperty fillWidthProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.layout.VBox$3.<init>
        // Доступ к полям: javafx.scene.layout.VBox.fillWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setFillWidth(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.VBox.fillWidthProperty, javafx.beans.property.BooleanProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isFillWidth() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.BooleanProperty.get
        // Доступ к полям: javafx.scene.layout.VBox.fillWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public javafx.geometry.Orientation getContentBias() {
        // Байткод инструкций: 42
        // Вызовы методов: javafx.scene.layout.VBox.getManagedChildren, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, javafx.scene.Node.getContentBias
        // Доступ к полям: javafx.scene.layout.VBox.biasDirty, javafx.scene.layout.VBox.bias, javafx.geometry.Orientation.HORIZONTAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected double computeMinWidth(double arg0) {
        // Байткод инструкций: 57
        // Числовые константы: -1.0, -1.0, -1.0
        // Вызовы методов: javafx.scene.layout.VBox.getInsets, javafx.scene.layout.VBox.getManagedChildren, javafx.scene.layout.VBox.getContentBias, javafx.scene.layout.VBox.getAreaHeights, javafx.scene.layout.VBox.adjustAreaHeights и другие...
        // Доступ к полям: javafx.scene.layout.VBox.marginAccessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected double computeMinHeight(double arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: javafx.scene.layout.VBox.getInsets, javafx.geometry.Insets.getTop, javafx.scene.layout.VBox.snapSpaceY, javafx.scene.layout.VBox.getManagedChildren, javafx.scene.layout.VBox.computeContentHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected double computePrefWidth(double arg0) {
        // Байткод инструкций: 57
        // Числовые константы: -1.0, -1.0, -1.0
        // Вызовы методов: javafx.scene.layout.VBox.getInsets, javafx.scene.layout.VBox.getManagedChildren, javafx.scene.layout.VBox.getContentBias, javafx.scene.layout.VBox.getAreaHeights, javafx.scene.layout.VBox.adjustAreaHeights и другие...
        // Доступ к полям: javafx.scene.layout.VBox.marginAccessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected double computePrefHeight(double arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: javafx.scene.layout.VBox.getInsets, javafx.geometry.Insets.getTop, javafx.scene.layout.VBox.snapSpaceY, javafx.scene.layout.VBox.getManagedChildren, javafx.scene.layout.VBox.computeContentHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double[][] getAreaHeights(java.util.List arg0, double arg1, boolean arg2) {
        // Байткод инструкций: 117
        // Числовые константы: -1.0, -1.0, -1.0, -1.0, -1.0 и еще 5
        // Вызовы методов: java.util.List.size, javafx.scene.layout.VBox.getTempArray, javafx.scene.layout.VBox.getInsets, javafx.geometry.Insets.getLeft, javafx.scene.layout.VBox.snapSpaceX и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private double adjustAreaHeights(java.util.List arg0, double[][] arg1, double arg2, double arg3) {
        // Байткод инструкций: 91
        // Числовые константы: -1.0, -1.0
        // Вызовы методов: javafx.scene.layout.VBox.getInsets, javafx.geometry.Insets.getLeft, javafx.scene.layout.VBox.snapSpaceX, javafx.geometry.Insets.getRight, java.util.List.size и другие...
        // Доступ к полям: javafx.scene.layout.Priority.ALWAYS, javafx.scene.layout.Priority.SOMETIMES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double growOrShrinkAreaHeights(java.util.List arg0, double[][] arg1, javafx.scene.layout.Priority arg2, double arg3, double arg4) {
        // Байткод инструкций: 184
        // Числовые константы: -1.0, -1.0, -1.0, -1.0, -1.0
        // Вызовы методов: java.util.List.size, java.util.List.get, javafx.scene.layout.VBox.getMargin, javafx.scene.layout.VBox.computeChildMinAreaHeight, javafx.scene.layout.VBox.getVgrow и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double computeContentHeight(java.util.List arg0, double arg1, boolean arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: javafx.scene.layout.VBox.getAreaHeights, java.util.List.size, javafx.scene.layout.VBox.sum, javafx.scene.layout.VBox.getSpacing, javafx.scene.layout.VBox.snapSpaceY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private static double sum(double[] arg0, int arg1) {
        // Байткод инструкций: 19
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public void requestLayout() {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.scene.layout.Pane.requestLayout
        // Доступ к полям: javafx.scene.layout.VBox.biasDirty, javafx.scene.layout.VBox.bias
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void layoutChildren() {
        // Байткод инструкций: 130
        // Вызовы методов: javafx.scene.layout.VBox.getManagedChildren, javafx.scene.layout.VBox.getInsets, javafx.scene.layout.VBox.getWidth, javafx.scene.layout.VBox.getHeight, javafx.geometry.Insets.getTop и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private double[][] getTempArray(int arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: java.lang.Math.max
        // Доступ к полям: javafx.scene.layout.VBox.tempArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List getClassCssMetaData() {
        // Байткод инструкций: 2
        // Доступ к полям: javafx.scene.layout.VBox$StyleableProperties.STYLEABLES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getCssMetaData() {
        // Байткод инструкций: 2
        // Вызовы методов: javafx.scene.layout.VBox.getClassCssMetaData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static javafx.geometry.Insets lambda$static$0(javafx.scene.Node arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.layout.VBox.getMargin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
