package javafx.scene.layout;

// Декомпилировано с демаппингом из: javafx/scene/layout/HBox.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class HBox extends javafx.scene.layout.Pane {

    // ========== ПОЛЯ ==========
    private boolean biasDirty;
    private double minBaselineComplement;
    private double prefBaselineComplement;
    private javafx.geometry.Orientation bias;
    private double[][] tempArray;
    private static final java.lang.String MARGIN_CONSTRAINT = "hbox-margin";
    private static final java.lang.String HGROW_CONSTRAINT = "hbox-hgrow";
    private static final javafx.util.Callback marginAccessor;
    private javafx.beans.property.DoubleProperty spacing;
    private javafx.beans.property.ObjectProperty alignment;
    private javafx.beans.property.BooleanProperty fillHeight;
    private double baselineOffset;

    // ========== МЕТОДЫ ==========

    public static void setHgrow(javafx.scene.Node arg0, javafx.scene.layout.Priority arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "hbox-hgrow"
        // Вызовы методов: javafx.scene.layout.HBox.setConstraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static javafx.scene.layout.Priority getHgrow(javafx.scene.Node arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "hbox-hgrow"
        // Вызовы методов: javafx.scene.layout.HBox.getConstraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setMargin(javafx.scene.Node arg0, javafx.geometry.Insets arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "hbox-margin"
        // Вызовы методов: javafx.scene.layout.HBox.setConstraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static javafx.geometry.Insets getMargin(javafx.scene.Node arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "hbox-margin"
        // Вызовы методов: javafx.scene.layout.HBox.getConstraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void clearConstraints(javafx.scene.Node arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.scene.layout.HBox.setHgrow, javafx.scene.layout.HBox.setMargin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HBox() {
        // Байткод инструкций: 15
        // Числовые константы: NaN, NaN, NaN
        // Вызовы методов: javafx.scene.layout.Pane.<init>
        // Доступ к полям: javafx.scene.layout.HBox.biasDirty, javafx.scene.layout.HBox.minBaselineComplement, javafx.scene.layout.HBox.prefBaselineComplement, javafx.scene.layout.HBox.baselineOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HBox(double arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.layout.HBox.<init>, javafx.scene.layout.HBox.setSpacing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HBox(javafx.scene.Node[] arg0) {
        // Байткод инструкций: 20
        // Числовые константы: NaN, NaN, NaN
        // Вызовы методов: javafx.scene.layout.Pane.<init>, javafx.scene.layout.HBox.getChildren, javafx.collections.ObservableList.addAll
        // Доступ к полям: javafx.scene.layout.HBox.biasDirty, javafx.scene.layout.HBox.minBaselineComplement, javafx.scene.layout.HBox.prefBaselineComplement, javafx.scene.layout.HBox.baselineOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HBox(double arg0, javafx.scene.Node[] arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.layout.HBox.<init>, javafx.scene.layout.HBox.setSpacing, javafx.scene.layout.HBox.getChildren, javafx.collections.ObservableList.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.beans.property.DoubleProperty spacingProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.layout.HBox$1.<init>
        // Доступ к полям: javafx.scene.layout.HBox.spacing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setSpacing(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.HBox.spacingProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getSpacing() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.layout.HBox.spacing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.ObjectProperty alignmentProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.layout.HBox$2.<init>
        // Доступ к полям: javafx.scene.layout.HBox.alignment, javafx.geometry.Pos.TOP_LEFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setAlignment(javafx.geometry.Pos arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.HBox.alignmentProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.geometry.Pos getAlignment() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.layout.HBox.alignment, javafx.geometry.Pos.TOP_LEFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.geometry.Pos getAlignmentInternal() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.layout.HBox.getAlignment
        // Доступ к полям: javafx.geometry.Pos.TOP_LEFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.BooleanProperty fillHeightProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.layout.HBox$3.<init>
        // Доступ к полям: javafx.scene.layout.HBox.fillHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setFillHeight(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.HBox.fillHeightProperty, javafx.beans.property.BooleanProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isFillHeight() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.BooleanProperty.get
        // Доступ к полям: javafx.scene.layout.HBox.fillHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean shouldFillHeight() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.layout.HBox.isFillHeight, javafx.scene.layout.HBox.getAlignmentInternal, javafx.geometry.Pos.getVpos
        // Доступ к полям: javafx.geometry.VPos.BASELINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public javafx.geometry.Orientation getContentBias() {
        // Байткод инструкций: 42
        // Вызовы методов: javafx.scene.layout.HBox.getManagedChildren, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, javafx.scene.Node.getContentBias
        // Доступ к полям: javafx.scene.layout.HBox.biasDirty, javafx.scene.layout.HBox.bias, javafx.geometry.Orientation.HORIZONTAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected double computeMinWidth(double arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: javafx.scene.layout.HBox.getInsets, javafx.geometry.Insets.getLeft, javafx.scene.layout.HBox.snapSpaceX, javafx.scene.layout.HBox.getManagedChildren, javafx.scene.layout.HBox.computeContentWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected double computeMinHeight(double arg0) {
        // Байткод инструкций: 62
        // Числовые константы: -1.0, -1.0, -1.0
        // Вызовы методов: javafx.scene.layout.HBox.getInsets, javafx.scene.layout.HBox.getManagedChildren, javafx.scene.layout.HBox.getContentBias, javafx.scene.layout.HBox.getAreaWidths, javafx.scene.layout.HBox.adjustAreaWidths и другие...
        // Доступ к полям: javafx.scene.layout.HBox.marginAccessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected double computePrefWidth(double arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: javafx.scene.layout.HBox.getInsets, javafx.geometry.Insets.getLeft, javafx.scene.layout.HBox.snapSpaceX, javafx.scene.layout.HBox.getManagedChildren, javafx.scene.layout.HBox.computeContentWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected double computePrefHeight(double arg0) {
        // Байткод инструкций: 62
        // Числовые константы: -1.0, -1.0, -1.0
        // Вызовы методов: javafx.scene.layout.HBox.getInsets, javafx.scene.layout.HBox.getManagedChildren, javafx.scene.layout.HBox.getContentBias, javafx.scene.layout.HBox.getAreaWidths, javafx.scene.layout.HBox.adjustAreaWidths и другие...
        // Доступ к полям: javafx.scene.layout.HBox.marginAccessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double[][] getAreaWidths(java.util.List arg0, double arg1, boolean arg2) {
        // Байткод инструкций: 83
        // Числовые константы: -1.0, -1.0
        // Вызовы методов: java.util.List.size, javafx.scene.layout.HBox.getTempArray, javafx.scene.layout.HBox.getInsets, javafx.geometry.Insets.getTop, javafx.scene.layout.HBox.snapSpaceY и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private double adjustAreaWidths(java.util.List arg0, double[][] arg1, double arg2, double arg3) {
        // Байткод инструкций: 91
        // Числовые константы: -1.0, -1.0
        // Вызовы методов: javafx.scene.layout.HBox.getInsets, javafx.geometry.Insets.getTop, javafx.scene.layout.HBox.snapSpaceY, javafx.geometry.Insets.getBottom, java.util.List.size и другие...
        // Доступ к полям: javafx.scene.layout.Priority.ALWAYS, javafx.scene.layout.Priority.SOMETIMES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double growOrShrinkAreaWidths(java.util.List arg0, double[][] arg1, javafx.scene.layout.Priority arg2, double arg3, double arg4) {
        // Байткод инструкций: 191
        // Числовые константы: -1.0, -1.0, -1.0
        // Вызовы методов: javafx.scene.layout.HBox.shouldFillHeight, java.util.List.size, java.util.List.get, javafx.scene.layout.HBox.getMinBaselineComplement, javafx.scene.layout.HBox.getMargin и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double computeContentWidth(java.util.List arg0, double arg1, boolean arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: javafx.scene.layout.HBox.getAreaWidths, java.util.List.size, javafx.scene.layout.HBox.sum, javafx.scene.layout.HBox.getSpacing, javafx.scene.layout.HBox.snapSpaceX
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
        // Байткод инструкций: 18
        // Числовые константы: NaN, NaN, NaN
        // Вызовы методов: javafx.scene.layout.Pane.requestLayout
        // Доступ к полям: javafx.scene.layout.HBox.biasDirty, javafx.scene.layout.HBox.bias, javafx.scene.layout.HBox.minBaselineComplement, javafx.scene.layout.HBox.prefBaselineComplement, javafx.scene.layout.HBox.baselineOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private double getMinBaselineComplement() {
        // Байткод инструкций: 23
        // Числовые константы: -1.0
        // Вызовы методов: java.lang.Double.isNaN, javafx.scene.layout.HBox.getAlignmentInternal, javafx.geometry.Pos.getVpos, javafx.scene.layout.HBox.getManagedChildren, javafx.scene.layout.HBox.getMinBaselineComplement
        // Доступ к полям: javafx.scene.layout.HBox.minBaselineComplement, javafx.geometry.VPos.BASELINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double getPrefBaselineComplement() {
        // Байткод инструкций: 23
        // Числовые константы: -1.0
        // Вызовы методов: java.lang.Double.isNaN, javafx.scene.layout.HBox.getAlignmentInternal, javafx.geometry.Pos.getVpos, javafx.scene.layout.HBox.getManagedChildren, javafx.scene.layout.HBox.getPrefBaselineComplement
        // Доступ к полям: javafx.scene.layout.HBox.prefBaselineComplement, javafx.geometry.VPos.BASELINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getBaselineOffset() {
        // Байткод инструкций: 88
        // Числовые константы: -Infinity, -Infinity, -Infinity, -Infinity
        // Вызовы методов: javafx.scene.layout.HBox.getManagedChildren, java.util.List.isEmpty, java.lang.Double.isNaN, javafx.scene.layout.HBox.getAlignmentInternal, javafx.geometry.Pos.getVpos и другие...
        // Доступ к полям: javafx.scene.layout.HBox.baselineOffset, javafx.geometry.VPos.BASELINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected void layoutChildren() {
        // Байткод инструкций: 149
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.layout.HBox.getManagedChildren, javafx.scene.layout.HBox.getInsets, javafx.scene.layout.HBox.getAlignmentInternal, javafx.geometry.Pos.getHpos, javafx.geometry.Pos.getVpos и другие...
        // Доступ к полям: javafx.geometry.VPos.BASELINE, javafx.scene.layout.HBox.marginAccessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private double[][] getTempArray(int arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: java.lang.Math.max
        // Доступ к полям: javafx.scene.layout.HBox.tempArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List getClassCssMetaData() {
        // Байткод инструкций: 2
        // Доступ к полям: javafx.scene.layout.HBox$StyleableProperties.STYLEABLES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getCssMetaData() {
        // Байткод инструкций: 2
        // Вызовы методов: javafx.scene.layout.HBox.getClassCssMetaData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Double lambda$layoutChildren$1(double[][] arg0, java.lang.Integer arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Integer.intValue, java.lang.Double.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static javafx.geometry.Insets lambda$static$0(javafx.scene.Node arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.layout.HBox.getMargin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
