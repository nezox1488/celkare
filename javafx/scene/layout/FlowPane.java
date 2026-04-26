package javafx.scene.layout;

// Декомпилировано с демаппингом из: javafx/scene/layout/FlowPane.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class FlowPane extends javafx.scene.layout.Pane {

    // ========== ПОЛЯ ==========
    private static final java.lang.String MARGIN_CONSTRAINT = "flowpane-margin";
    private static final javafx.util.Callback marginAccessor;
    private javafx.beans.property.ObjectProperty orientation;
    private javafx.beans.property.DoubleProperty hgap;
    private javafx.beans.property.DoubleProperty vgap;
    private javafx.beans.property.DoubleProperty prefWrapLength;
    private javafx.beans.property.ObjectProperty alignment;
    private javafx.beans.property.ObjectProperty columnHalignment;
    private javafx.beans.property.ObjectProperty rowValignment;
    private java.util.List runs;
    private double lastMaxRunLength;
    boolean computingRuns;

    // ========== МЕТОДЫ ==========

    public static void setMargin(javafx.scene.Node arg0, javafx.geometry.Insets arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "flowpane-margin"
        // Вызовы методов: javafx.scene.layout.FlowPane.setConstraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static javafx.geometry.Insets getMargin(javafx.scene.Node arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "flowpane-margin"
        // Вызовы методов: javafx.scene.layout.FlowPane.getConstraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void clearConstraints(javafx.scene.Node arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.layout.FlowPane.setMargin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FlowPane() {
        // Байткод инструкций: 12
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.layout.Pane.<init>
        // Доступ к полям: javafx.scene.layout.FlowPane.runs, javafx.scene.layout.FlowPane.lastMaxRunLength, javafx.scene.layout.FlowPane.computingRuns
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FlowPane(javafx.geometry.Orientation arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.layout.FlowPane.<init>, javafx.scene.layout.FlowPane.setOrientation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FlowPane(double arg0, double arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.scene.layout.FlowPane.<init>, javafx.scene.layout.FlowPane.setHgap, javafx.scene.layout.FlowPane.setVgap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FlowPane(javafx.geometry.Orientation arg0, double arg1, double arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.layout.FlowPane.<init>, javafx.scene.layout.FlowPane.setOrientation, javafx.scene.layout.FlowPane.setHgap, javafx.scene.layout.FlowPane.setVgap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FlowPane(javafx.scene.Node[] arg0) {
        // Байткод инструкций: 17
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.layout.Pane.<init>, javafx.scene.layout.FlowPane.getChildren, javafx.collections.ObservableList.addAll
        // Доступ к полям: javafx.scene.layout.FlowPane.runs, javafx.scene.layout.FlowPane.lastMaxRunLength, javafx.scene.layout.FlowPane.computingRuns
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FlowPane(javafx.geometry.Orientation arg0, javafx.scene.Node[] arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.layout.FlowPane.<init>, javafx.scene.layout.FlowPane.setOrientation, javafx.scene.layout.FlowPane.getChildren, javafx.collections.ObservableList.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FlowPane(double arg0, double arg1, javafx.scene.Node[] arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.layout.FlowPane.<init>, javafx.scene.layout.FlowPane.setHgap, javafx.scene.layout.FlowPane.setVgap, javafx.scene.layout.FlowPane.getChildren, javafx.collections.ObservableList.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FlowPane(javafx.geometry.Orientation arg0, double arg1, double arg2, javafx.scene.Node[] arg3) {
        // Байткод инструкций: 17
        // Вызовы методов: javafx.scene.layout.FlowPane.<init>, javafx.scene.layout.FlowPane.setOrientation, javafx.scene.layout.FlowPane.setHgap, javafx.scene.layout.FlowPane.setVgap, javafx.scene.layout.FlowPane.getChildren
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.beans.property.ObjectProperty orientationProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.layout.FlowPane$1.<init>
        // Доступ к полям: javafx.scene.layout.FlowPane.orientation, javafx.geometry.Orientation.HORIZONTAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOrientation(javafx.geometry.Orientation arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.FlowPane.orientationProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.geometry.Orientation getOrientation() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.layout.FlowPane.orientation, javafx.geometry.Orientation.HORIZONTAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.DoubleProperty hgapProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.layout.FlowPane$2.<init>
        // Доступ к полям: javafx.scene.layout.FlowPane.hgap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setHgap(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.FlowPane.hgapProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getHgap() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.layout.FlowPane.hgap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty vgapProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.layout.FlowPane$3.<init>
        // Доступ к полям: javafx.scene.layout.FlowPane.vgap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setVgap(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.FlowPane.vgapProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getVgap() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.layout.FlowPane.vgap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty prefWrapLengthProperty() {
        // Байткод инструкций: 14
        // Числовые константы: 400.0
        // Вызовы методов: javafx.scene.layout.FlowPane$4.<init>
        // Доступ к полям: javafx.scene.layout.FlowPane.prefWrapLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setPrefWrapLength(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.FlowPane.prefWrapLengthProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getPrefWrapLength() {
        // Байткод инструкций: 11
        // Числовые константы: 400.0
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.layout.FlowPane.prefWrapLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.ObjectProperty alignmentProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.layout.FlowPane$5.<init>
        // Доступ к полям: javafx.scene.layout.FlowPane.alignment, javafx.geometry.Pos.TOP_LEFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setAlignment(javafx.geometry.Pos arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.FlowPane.alignmentProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.geometry.Pos getAlignment() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.layout.FlowPane.alignment, javafx.geometry.Pos.TOP_LEFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.geometry.Pos getAlignmentInternal() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.layout.FlowPane.getAlignment
        // Доступ к полям: javafx.geometry.Pos.TOP_LEFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty columnHalignmentProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.layout.FlowPane$6.<init>
        // Доступ к полям: javafx.scene.layout.FlowPane.columnHalignment, javafx.geometry.HPos.LEFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setColumnHalignment(javafx.geometry.HPos arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.FlowPane.columnHalignmentProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.geometry.HPos getColumnHalignment() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.layout.FlowPane.columnHalignment, javafx.geometry.HPos.LEFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.geometry.HPos getColumnHalignmentInternal() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.layout.FlowPane.getColumnHalignment
        // Доступ к полям: javafx.geometry.HPos.LEFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty rowValignmentProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.layout.FlowPane$7.<init>
        // Доступ к полям: javafx.scene.layout.FlowPane.rowValignment, javafx.geometry.VPos.CENTER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setRowValignment(javafx.geometry.VPos arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.FlowPane.rowValignmentProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.geometry.VPos getRowValignment() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.layout.FlowPane.rowValignment, javafx.geometry.VPos.CENTER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.geometry.VPos getRowValignmentInternal() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.layout.FlowPane.getRowValignment
        // Доступ к полям: javafx.geometry.VPos.CENTER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Orientation getContentBias() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.layout.FlowPane.getOrientation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected double computeMinWidth(double arg0) {
        // Байткод инструкций: 54
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.layout.FlowPane.getContentBias, javafx.scene.layout.FlowPane.getChildren, java.util.List.size, java.util.List.get, javafx.scene.Node.isManaged и другие...
        // Доступ к полям: javafx.geometry.Orientation.HORIZONTAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected double computeMinHeight(double arg0) {
        // Байткод инструкций: 54
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.layout.FlowPane.getContentBias, javafx.scene.layout.FlowPane.getChildren, java.util.List.size, java.util.List.get, javafx.scene.Node.isManaged и другие...
        // Доступ к полям: javafx.geometry.Orientation.VERTICAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected double computePrefWidth(double arg0) {
        // Байткод инструкций: 72
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.layout.FlowPane.getInsets, javafx.scene.layout.FlowPane.getOrientation, javafx.scene.layout.FlowPane.getPrefWrapLength, javafx.scene.layout.FlowPane.getRuns, javafx.scene.layout.FlowPane.computeContentWidth и другие...
        // Доступ к полям: javafx.geometry.Orientation.HORIZONTAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected double computePrefHeight(double arg0) {
        // Байткод инструкций: 72
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.layout.FlowPane.getInsets, javafx.scene.layout.FlowPane.getOrientation, javafx.geometry.Insets.getLeft, javafx.geometry.Insets.getRight, javafx.scene.layout.FlowPane.getPrefWrapLength и другие...
        // Доступ к полям: javafx.geometry.Orientation.HORIZONTAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public void requestLayout() {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.scene.layout.Pane.requestLayout
        // Доступ к полям: javafx.scene.layout.FlowPane.computingRuns, javafx.scene.layout.FlowPane.runs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.util.List getRuns(double arg0) {
        // Байткод инструкций: 191
        // Вызовы методов: java.util.ArrayList.<init>, javafx.scene.layout.FlowPane$Run.<init>, javafx.scene.layout.FlowPane.getVgap, javafx.scene.layout.FlowPane.snapSpaceY, javafx.scene.layout.FlowPane.getHgap и другие...
        // Доступ к полям: javafx.scene.layout.FlowPane.runs, javafx.scene.layout.FlowPane.lastMaxRunLength, javafx.scene.layout.FlowPane.computingRuns, javafx.scene.layout.FlowPane$LayoutRect.node, javafx.scene.layout.FlowPane$LayoutRect.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void normalizeRun(javafx.scene.layout.FlowPane$Run arg0, double arg1) {
        // Байткод инструкций: 142
        // Вызовы методов: javafx.scene.layout.FlowPane.getOrientation, java.util.ArrayList.<init>, java.util.ArrayList.size, javafx.scene.layout.FlowPane.getHgap, javafx.scene.layout.FlowPane.snapSpaceX и другие...
        // Доступ к полям: javafx.geometry.Orientation.HORIZONTAL, javafx.scene.layout.FlowPane$Run.rects, javafx.scene.layout.FlowPane$Run.width, javafx.scene.layout.FlowPane$LayoutRect.node, javafx.scene.layout.FlowPane$LayoutRect.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private double computeContentWidth(java.util.List arg0) {
        // Байткод инструкций: 55
        // Вызовы методов: javafx.scene.layout.FlowPane.getOrientation, java.util.List.size, javafx.scene.layout.FlowPane.getHgap, javafx.scene.layout.FlowPane.snapSpaceX, java.util.List.get и другие...
        // Доступ к полям: javafx.geometry.Orientation.HORIZONTAL, javafx.scene.layout.FlowPane$Run.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double computeContentHeight(java.util.List arg0) {
        // Байткод инструкций: 55
        // Вызовы методов: javafx.scene.layout.FlowPane.getOrientation, java.util.List.size, javafx.scene.layout.FlowPane.getVgap, javafx.scene.layout.FlowPane.snapSpaceY, java.util.List.get и другие...
        // Доступ к полям: javafx.geometry.Orientation.VERTICAL, javafx.scene.layout.FlowPane$Run.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected void layoutChildren() {
        // Байткод инструкций: 167
        // Вызовы методов: javafx.scene.layout.FlowPane.getInsets, javafx.scene.layout.FlowPane.getWidth, javafx.scene.layout.FlowPane.getHeight, javafx.geometry.Insets.getTop, javafx.geometry.Insets.getLeft и другие...
        // Доступ к полям: javafx.geometry.Orientation.HORIZONTAL, javafx.scene.layout.FlowPane$Run.width, javafx.geometry.Orientation.VERTICAL, javafx.scene.layout.FlowPane$Run.height, javafx.scene.layout.FlowPane$Run.rects
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.List getClassCssMetaData() {
        // Байткод инструкций: 2
        // Доступ к полям: javafx.scene.layout.FlowPane$StyleableProperties.STYLEABLES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getCssMetaData() {
        // Байткод инструкций: 2
        // Вызовы методов: javafx.scene.layout.FlowPane.getClassCssMetaData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Double lambda$normalizeRun$1(javafx.scene.layout.FlowPane$Run arg0, java.lang.Integer arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Integer.intValue, java.util.ArrayList.get, java.lang.Double.valueOf
        // Доступ к полям: javafx.scene.layout.FlowPane$Run.rects, javafx.scene.layout.FlowPane$LayoutRect.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static javafx.geometry.Insets lambda$static$0(javafx.scene.Node arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.layout.FlowPane.getMargin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
