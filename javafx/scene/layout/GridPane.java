package javafx.scene.layout;

// Декомпилировано с демаппингом из: javafx/scene/layout/GridPane.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class GridPane extends javafx.scene.layout.Pane {

    // ========== ПОЛЯ ==========
    public static final int REMAINING = 2147483647;
    private static final java.lang.String MARGIN_CONSTRAINT = "gridpane-margin";
    private static final java.lang.String HALIGNMENT_CONSTRAINT = "gridpane-halignment";
    private static final java.lang.String VALIGNMENT_CONSTRAINT = "gridpane-valignment";
    private static final java.lang.String HGROW_CONSTRAINT = "gridpane-hgrow";
    private static final java.lang.String VGROW_CONSTRAINT = "gridpane-vgrow";
    private static final java.lang.String ROW_INDEX_CONSTRAINT = "gridpane-row";
    private static final java.lang.String COLUMN_INDEX_CONSTRAINT = "gridpane-column";
    private static final java.lang.String ROW_SPAN_CONSTRAINT = "gridpane-row-span";
    private static final java.lang.String COLUMN_SPAN_CONSTRAINT = "gridpane-column-span";
    private static final java.lang.String FILL_WIDTH_CONSTRAINT = "gridpane-fill-width";
    private static final java.lang.String FILL_HEIGHT_CONSTRAINT = "gridpane-fill-height";
    private static final javafx.util.Callback marginAccessor;
    private static final javafx.scene.paint.Color GRID_LINE_COLOR;
    private static final double GRID_LINE_DASH = 3.0;
    private javafx.beans.property.DoubleProperty hgap;
    private javafx.beans.property.DoubleProperty vgap;
    private javafx.beans.property.ObjectProperty alignment;
    private javafx.beans.property.BooleanProperty gridLinesVisible;
    private final javafx.collections.ObservableList rowConstraints;
    private final javafx.collections.ObservableList columnConstraints;
    private javafx.scene.Group gridLines;
    private javafx.geometry.Orientation bias;
    private double[] rowPercentHeight;
    private double rowPercentTotal;
    private javafx.scene.layout.GridPane$CompositeSize rowMinHeight;
    private javafx.scene.layout.GridPane$CompositeSize rowPrefHeight;
    private javafx.scene.layout.GridPane$CompositeSize rowMaxHeight;
    private java.util.List[] rowBaseline;
    private double[] rowMinBaselineComplement;
    private double[] rowPrefBaselineComplement;
    private double[] rowMaxBaselineComplement;
    private javafx.scene.layout.Priority[] rowGrow;
    private double[] columnPercentWidth;
    private double columnPercentTotal;
    private javafx.scene.layout.GridPane$CompositeSize columnMinWidth;
    private javafx.scene.layout.GridPane$CompositeSize columnPrefWidth;
    private javafx.scene.layout.GridPane$CompositeSize columnMaxWidth;
    private javafx.scene.layout.Priority[] columnGrow;
    private boolean metricsDirty;
    private boolean performingLayout;
    private int numRows;
    private int numColumns;
    private javafx.scene.layout.GridPane$CompositeSize currentHeights;
    private javafx.scene.layout.GridPane$CompositeSize currentWidths;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public static void setRowIndex(javafx.scene.Node arg0, java.lang.Integer arg1) {
        // Байткод инструкций: 17
        // Строковые константы: "gridpane-row"
        // Вызовы методов: java.lang.Integer.intValue, java.lang.IllegalArgumentException.<init>, javafx.scene.layout.GridPane.setConstraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.Integer getRowIndex(javafx.scene.Node arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "gridpane-row"
        // Вызовы методов: javafx.scene.layout.GridPane.getConstraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setColumnIndex(javafx.scene.Node arg0, java.lang.Integer arg1) {
        // Байткод инструкций: 17
        // Строковые константы: "gridpane-column"
        // Вызовы методов: java.lang.Integer.intValue, java.lang.IllegalArgumentException.<init>, javafx.scene.layout.GridPane.setConstraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.Integer getColumnIndex(javafx.scene.Node arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "gridpane-column"
        // Вызовы методов: javafx.scene.layout.GridPane.getConstraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setRowSpan(javafx.scene.Node arg0, java.lang.Integer arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "gridpane-row-span"
        // Вызовы методов: java.lang.Integer.intValue, java.lang.IllegalArgumentException.<init>, javafx.scene.layout.GridPane.setConstraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.Integer getRowSpan(javafx.scene.Node arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "gridpane-row-span"
        // Вызовы методов: javafx.scene.layout.GridPane.getConstraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setColumnSpan(javafx.scene.Node arg0, java.lang.Integer arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "gridpane-column-span"
        // Вызовы методов: java.lang.Integer.intValue, java.lang.IllegalArgumentException.<init>, javafx.scene.layout.GridPane.setConstraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.Integer getColumnSpan(javafx.scene.Node arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "gridpane-column-span"
        // Вызовы методов: javafx.scene.layout.GridPane.getConstraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setMargin(javafx.scene.Node arg0, javafx.geometry.Insets arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "gridpane-margin"
        // Вызовы методов: javafx.scene.layout.GridPane.setConstraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static javafx.geometry.Insets getMargin(javafx.scene.Node arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "gridpane-margin"
        // Вызовы методов: javafx.scene.layout.GridPane.getConstraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private double getBaselineComplementForChild(javafx.scene.Node arg0) {
        // Байткод инструкций: 13
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.layout.GridPane.isNodePositionedByBaseline, javafx.scene.layout.GridPane.getNodeRowIndex
        // Доступ к полям: javafx.scene.layout.GridPane.rowMinBaselineComplement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static void setHalignment(javafx.scene.Node arg0, javafx.geometry.HPos arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "gridpane-halignment"
        // Вызовы методов: javafx.scene.layout.GridPane.setConstraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static javafx.geometry.HPos getHalignment(javafx.scene.Node arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "gridpane-halignment"
        // Вызовы методов: javafx.scene.layout.GridPane.getConstraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setValignment(javafx.scene.Node arg0, javafx.geometry.VPos arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "gridpane-valignment"
        // Вызовы методов: javafx.scene.layout.GridPane.setConstraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static javafx.geometry.VPos getValignment(javafx.scene.Node arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "gridpane-valignment"
        // Вызовы методов: javafx.scene.layout.GridPane.getConstraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setHgrow(javafx.scene.Node arg0, javafx.scene.layout.Priority arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "gridpane-hgrow"
        // Вызовы методов: javafx.scene.layout.GridPane.setConstraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static javafx.scene.layout.Priority getHgrow(javafx.scene.Node arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "gridpane-hgrow"
        // Вызовы методов: javafx.scene.layout.GridPane.getConstraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setVgrow(javafx.scene.Node arg0, javafx.scene.layout.Priority arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "gridpane-vgrow"
        // Вызовы методов: javafx.scene.layout.GridPane.setConstraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static javafx.scene.layout.Priority getVgrow(javafx.scene.Node arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "gridpane-vgrow"
        // Вызовы методов: javafx.scene.layout.GridPane.getConstraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setFillWidth(javafx.scene.Node arg0, java.lang.Boolean arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "gridpane-fill-width"
        // Вызовы методов: javafx.scene.layout.GridPane.setConstraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.Boolean isFillWidth(javafx.scene.Node arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "gridpane-fill-width"
        // Вызовы методов: javafx.scene.layout.GridPane.getConstraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setFillHeight(javafx.scene.Node arg0, java.lang.Boolean arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "gridpane-fill-height"
        // Вызовы методов: javafx.scene.layout.GridPane.setConstraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.Boolean isFillHeight(javafx.scene.Node arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "gridpane-fill-height"
        // Вызовы методов: javafx.scene.layout.GridPane.getConstraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setConstraints(javafx.scene.Node arg0, int arg1, int arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Integer.valueOf, javafx.scene.layout.GridPane.setRowIndex, javafx.scene.layout.GridPane.setColumnIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void setConstraints(javafx.scene.Node arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Integer.valueOf, javafx.scene.layout.GridPane.setRowIndex, javafx.scene.layout.GridPane.setColumnIndex, javafx.scene.layout.GridPane.setRowSpan, javafx.scene.layout.GridPane.setColumnSpan
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void setConstraints(javafx.scene.Node arg0, int arg1, int arg2, int arg3, int arg4, javafx.geometry.HPos arg5, javafx.geometry.VPos arg6) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.Integer.valueOf, javafx.scene.layout.GridPane.setRowIndex, javafx.scene.layout.GridPane.setColumnIndex, javafx.scene.layout.GridPane.setRowSpan, javafx.scene.layout.GridPane.setColumnSpan
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void setConstraints(javafx.scene.Node arg0, int arg1, int arg2, int arg3, int arg4, javafx.geometry.HPos arg5, javafx.geometry.VPos arg6, javafx.scene.layout.Priority arg7, javafx.scene.layout.Priority arg8) {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.Integer.valueOf, javafx.scene.layout.GridPane.setRowIndex, javafx.scene.layout.GridPane.setColumnIndex, javafx.scene.layout.GridPane.setRowSpan, javafx.scene.layout.GridPane.setColumnSpan
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void setConstraints(javafx.scene.Node arg0, int arg1, int arg2, int arg3, int arg4, javafx.geometry.HPos arg5, javafx.geometry.VPos arg6, javafx.scene.layout.Priority arg7, javafx.scene.layout.Priority arg8, javafx.geometry.Insets arg9) {
        // Байткод инструкций: 32
        // Вызовы методов: java.lang.Integer.valueOf, javafx.scene.layout.GridPane.setRowIndex, javafx.scene.layout.GridPane.setColumnIndex, javafx.scene.layout.GridPane.setRowSpan, javafx.scene.layout.GridPane.setColumnSpan
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void clearConstraints(javafx.scene.Node arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: javafx.scene.layout.GridPane.setRowIndex, javafx.scene.layout.GridPane.setColumnIndex, javafx.scene.layout.GridPane.setRowSpan, javafx.scene.layout.GridPane.setColumnSpan, javafx.scene.layout.GridPane.setHalignment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void createRow(int arg0, int arg1, javafx.scene.Node[] arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: javafx.scene.layout.GridPane.setConstraints
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void createColumn(int arg0, int arg1, javafx.scene.Node[] arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: javafx.scene.layout.GridPane.setConstraints
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int getNodeRowIndex(javafx.scene.Node arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.layout.GridPane.getRowIndex, java.lang.Integer.intValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int getNodeRowSpan(javafx.scene.Node arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.layout.GridPane.getRowSpan, java.lang.Integer.intValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int getNodeRowEnd(javafx.scene.Node arg0) {
        // Байткод инструкций: 17
        // Числовые константы: 2147483647, 2147483647
        // Вызовы методов: javafx.scene.layout.GridPane.getNodeRowSpan, javafx.scene.layout.GridPane.getNodeRowIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int getNodeColumnIndex(javafx.scene.Node arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.layout.GridPane.getColumnIndex, java.lang.Integer.intValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int getNodeColumnSpan(javafx.scene.Node arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.layout.GridPane.getColumnSpan, java.lang.Integer.intValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int getNodeColumnEnd(javafx.scene.Node arg0) {
        // Байткод инструкций: 17
        // Числовые константы: 2147483647, 2147483647
        // Вызовы методов: javafx.scene.layout.GridPane.getNodeColumnSpan, javafx.scene.layout.GridPane.getNodeColumnIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static javafx.scene.layout.Priority getNodeHgrow(javafx.scene.Node arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.layout.GridPane.getHgrow
        // Доступ к полям: javafx.scene.layout.Priority.NEVER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static javafx.scene.layout.Priority getNodeVgrow(javafx.scene.Node arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.layout.GridPane.getVgrow
        // Доступ к полям: javafx.scene.layout.Priority.NEVER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static javafx.scene.layout.Priority[] createPriorityArray(int arg0, javafx.scene.layout.Priority arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Arrays.fill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public GridPane() {
        // Байткод инструкций: 32
        // Вызовы методов: javafx.scene.layout.Pane.<init>, javafx.scene.layout.GridPane$5.<init>, javafx.scene.layout.GridPane$6.<init>, javafx.scene.layout.GridPane.getChildren, javafx.collections.ObservableList.addListener
        // Доступ к полям: javafx.scene.layout.GridPane.rowConstraints, javafx.scene.layout.GridPane.columnConstraints, javafx.scene.layout.GridPane.rowPercentTotal, javafx.scene.layout.GridPane.columnPercentTotal, javafx.scene.layout.GridPane.metricsDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.beans.property.DoubleProperty hgapProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.layout.GridPane$1.<init>
        // Доступ к полям: javafx.scene.layout.GridPane.hgap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setHgap(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.GridPane.hgapProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getHgap() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.layout.GridPane.hgap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty vgapProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.layout.GridPane$2.<init>
        // Доступ к полям: javafx.scene.layout.GridPane.vgap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setVgap(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.GridPane.vgapProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getVgap() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.layout.GridPane.vgap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.ObjectProperty alignmentProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.layout.GridPane$3.<init>
        // Доступ к полям: javafx.scene.layout.GridPane.alignment, javafx.geometry.Pos.TOP_LEFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setAlignment(javafx.geometry.Pos arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.GridPane.alignmentProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.geometry.Pos getAlignment() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.layout.GridPane.alignment, javafx.geometry.Pos.TOP_LEFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.geometry.Pos getAlignmentInternal() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.layout.GridPane.getAlignment
        // Доступ к полям: javafx.geometry.Pos.TOP_LEFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.BooleanProperty gridLinesVisibleProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.layout.GridPane$4.<init>
        // Доступ к полям: javafx.scene.layout.GridPane.gridLinesVisible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setGridLinesVisible(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.GridPane.gridLinesVisibleProperty, javafx.beans.property.BooleanProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isGridLinesVisible() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.BooleanProperty.get
        // Доступ к полям: javafx.scene.layout.GridPane.gridLinesVisible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.collections.ObservableList getRowConstraints() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.layout.GridPane.rowConstraints
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.collections.ObservableList getColumnConstraints() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.layout.GridPane.columnConstraints
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void add(javafx.scene.Node arg0, int arg1, int arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.scene.layout.GridPane.setConstraints, javafx.scene.layout.GridPane.getChildren, javafx.collections.ObservableList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(javafx.scene.Node arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.layout.GridPane.setConstraints, javafx.scene.layout.GridPane.getChildren, javafx.collections.ObservableList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addRow(int arg0, javafx.scene.Node[] arg1) {
        // Байткод инструкций: 68
        // Числовые константы: 2147483647, 2147483647
        // Вызовы методов: javafx.scene.layout.GridPane.getManagedChildren, java.util.List.size, java.util.List.get, javafx.scene.layout.GridPane.getNodeRowIndex, javafx.scene.layout.GridPane.getNodeRowEnd и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addColumn(int arg0, javafx.scene.Node[] arg1) {
        // Байткод инструкций: 68
        // Числовые константы: 2147483647, 2147483647
        // Вызовы методов: javafx.scene.layout.GridPane.getManagedChildren, java.util.List.size, java.util.List.get, javafx.scene.layout.GridPane.getNodeColumnIndex, javafx.scene.layout.GridPane.getNodeColumnEnd и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int getNumberOfRows() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.GridPane.computeGridMetrics
        // Доступ к полям: javafx.scene.layout.GridPane.numRows
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getNumberOfColumns() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.GridPane.computeGridMetrics
        // Доступ к полям: javafx.scene.layout.GridPane.numColumns
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private boolean isNodePositionedByBaseline(javafx.scene.Node arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: javafx.scene.layout.GridPane.getNodeRowIndex, javafx.scene.layout.GridPane.getRowValignment, javafx.scene.layout.GridPane.getValignment
        // Доступ к полям: javafx.geometry.VPos.BASELINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void computeGridMetrics() {
        // Байткод инструкций: 511
        // Числовые константы: 2147483647, 2147483647, -1.0, -1.0, -1.0 и еще 8
        // Вызовы методов: javafx.collections.ObservableList.size, javafx.scene.layout.GridPane.getManagedChildren, java.util.List.size, java.util.List.get, javafx.scene.layout.GridPane.getNodeRowIndex и другие...
        // Доступ к полям: javafx.scene.layout.GridPane.metricsDirty, javafx.scene.layout.GridPane.rowConstraints, javafx.scene.layout.GridPane.numRows, javafx.scene.layout.GridPane.columnConstraints, javafx.scene.layout.GridPane.numColumns
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected double computeMinWidth(double arg0) {
        // Байткод инструкций: 50
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.layout.GridPane.computeGridMetrics, javafx.scene.layout.GridPane.computeHeightsToFit, javafx.scene.layout.GridPane$CompositeSize.asArray, javafx.scene.layout.GridPane.getInsets, javafx.geometry.Insets.getLeft
        // Доступ к полям: javafx.scene.layout.GridPane.performingLayout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected double computeMinHeight(double arg0) {
        // Байткод инструкций: 50
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.layout.GridPane.computeGridMetrics, javafx.scene.layout.GridPane.computeWidthsToFit, javafx.scene.layout.GridPane$CompositeSize.asArray, javafx.scene.layout.GridPane.getInsets, javafx.geometry.Insets.getTop
        // Доступ к полям: javafx.scene.layout.GridPane.performingLayout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected double computePrefWidth(double arg0) {
        // Байткод инструкций: 50
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.layout.GridPane.computeGridMetrics, javafx.scene.layout.GridPane.computeHeightsToFit, javafx.scene.layout.GridPane$CompositeSize.asArray, javafx.scene.layout.GridPane.getInsets, javafx.geometry.Insets.getLeft
        // Доступ к полям: javafx.scene.layout.GridPane.performingLayout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected double computePrefHeight(double arg0) {
        // Байткод инструкций: 50
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.layout.GridPane.computeGridMetrics, javafx.scene.layout.GridPane.computeWidthsToFit, javafx.scene.layout.GridPane$CompositeSize.asArray, javafx.scene.layout.GridPane.getInsets, javafx.geometry.Insets.getTop
        // Доступ к полям: javafx.scene.layout.GridPane.performingLayout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private javafx.geometry.VPos getRowValignment(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: javafx.scene.layout.GridPane.getRowConstraints, javafx.collections.ObservableList.size, javafx.collections.ObservableList.get, javafx.scene.layout.RowConstraints.getValignment
        // Доступ к полям: javafx.geometry.VPos.CENTER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.geometry.HPos getColumnHalignment(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: javafx.scene.layout.GridPane.getColumnConstraints, javafx.collections.ObservableList.size, javafx.collections.ObservableList.get, javafx.scene.layout.ColumnConstraints.getHalignment
        // Доступ к полям: javafx.geometry.HPos.LEFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private double getColumnMinWidth(int arg0) {
        // Байткод инструкций: 17
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.layout.GridPane.getColumnConstraints, javafx.collections.ObservableList.size, javafx.collections.ObservableList.get, javafx.scene.layout.ColumnConstraints.getMinWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double getRowMinHeight(int arg0) {
        // Байткод инструкций: 17
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.layout.GridPane.getRowConstraints, javafx.collections.ObservableList.size, javafx.collections.ObservableList.get, javafx.scene.layout.RowConstraints.getMinHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double getColumnMaxWidth(int arg0) {
        // Байткод инструкций: 17
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.layout.GridPane.getColumnConstraints, javafx.collections.ObservableList.size, javafx.collections.ObservableList.get, javafx.scene.layout.ColumnConstraints.getMaxWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double getColumnPrefWidth(int arg0) {
        // Байткод инструкций: 17
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.layout.GridPane.getColumnConstraints, javafx.collections.ObservableList.size, javafx.collections.ObservableList.get, javafx.scene.layout.ColumnConstraints.getPrefWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double getRowPrefHeight(int arg0) {
        // Байткод инструкций: 17
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.layout.GridPane.getRowConstraints, javafx.collections.ObservableList.size, javafx.collections.ObservableList.get, javafx.scene.layout.RowConstraints.getPrefHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double getRowMaxHeight(int arg0) {
        // Байткод инструкций: 17
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.layout.GridPane.getRowConstraints, javafx.collections.ObservableList.size, javafx.collections.ObservableList.get, javafx.scene.layout.RowConstraints.getMaxHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private boolean shouldRowFillHeight(int arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.layout.GridPane.getRowConstraints, javafx.collections.ObservableList.size, javafx.collections.ObservableList.get, javafx.scene.layout.RowConstraints.isFillHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean shouldColumnFillWidth(int arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.layout.GridPane.getColumnConstraints, javafx.collections.ObservableList.size, javafx.collections.ObservableList.get, javafx.scene.layout.ColumnConstraints.isFillWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private double getTotalWidthOfNodeColumns(javafx.scene.Node arg0, double[] arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: javafx.scene.layout.GridPane.getNodeColumnSpan, javafx.scene.layout.GridPane.getNodeColumnIndex, javafx.scene.layout.GridPane.getNodeColumnEndConvertRemaining
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private javafx.scene.layout.GridPane$CompositeSize computeMaxHeights() {
        // Байткод инструкций: 90
        // Числовые константы: 1.7976931348623157E308, -Infinity, -1.0
        // Вызовы методов: javafx.scene.layout.GridPane.createCompositeRows, javafx.scene.layout.GridPane.getRowConstraints, javafx.collections.ObservableList.size, javafx.collections.ObservableList.get, javafx.scene.layout.RowConstraints.getMaxHeight и другие...
        // Доступ к полям: javafx.scene.layout.GridPane.rowMaxHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.scene.layout.GridPane$CompositeSize computePrefHeights(double[] arg0) {
        // Байткод инструкций: 227
        // Числовые константы: -1.0, Infinity, -1.0, -1.0, 1.7976931348623157E308
        // Вызовы методов: javafx.scene.layout.GridPane.createCompositeRows, javafx.scene.layout.GridPane.getRowConstraints, javafx.collections.ObservableList.size, javafx.collections.ObservableList.get, javafx.scene.layout.RowConstraints.getMinHeight и другие...
        // Доступ к полям: javafx.scene.layout.GridPane.rowPrefHeight, javafx.scene.layout.GridPane.rowPrefBaselineComplement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.scene.layout.GridPane$CompositeSize computeMinHeights(double[] arg0) {
        // Байткод инструкций: 156
        // Числовые константы: -Infinity, -1.0, -1.0, -1.0
        // Вызовы методов: javafx.scene.layout.GridPane.createCompositeRows, javafx.scene.layout.GridPane.getRowConstraints, javafx.collections.ObservableList.size, javafx.collections.ObservableList.get, javafx.scene.layout.RowConstraints.getMinHeight и другие...
        // Доступ к полям: javafx.scene.layout.GridPane.rowMinHeight, javafx.scene.layout.GridPane.rowMinBaselineComplement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private double getTotalHeightOfNodeRows(javafx.scene.Node arg0, double[] arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: javafx.scene.layout.GridPane.getNodeRowSpan, javafx.scene.layout.GridPane.getNodeRowIndex, javafx.scene.layout.GridPane.getNodeRowEndConvertRemaining
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private javafx.scene.layout.GridPane$CompositeSize computeMaxWidths() {
        // Байткод инструкций: 89
        // Числовые константы: 1.7976931348623157E308, -Infinity, -1.0
        // Вызовы методов: javafx.scene.layout.GridPane.createCompositeColumns, javafx.scene.layout.GridPane.getColumnConstraints, javafx.collections.ObservableList.size, javafx.collections.ObservableList.get, javafx.scene.layout.ColumnConstraints.getMaxWidth и другие...
        // Доступ к полям: javafx.scene.layout.GridPane.columnMaxWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.scene.layout.GridPane$CompositeSize computePrefWidths(double[] arg0) {
        // Байткод инструкций: 251
        // Числовые константы: -1.0, Infinity, Infinity, -1.0, 1.7976931348623157E308 и еще 1
        // Вызовы методов: javafx.scene.layout.GridPane.createCompositeColumns, javafx.scene.layout.GridPane.getColumnConstraints, javafx.collections.ObservableList.size, javafx.collections.ObservableList.get, javafx.scene.layout.ColumnConstraints.getPrefWidth и другие...
        // Доступ к полям: javafx.scene.layout.GridPane.columnPrefWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.scene.layout.GridPane$CompositeSize computeMinWidths(double[] arg0) {
        // Байткод инструкций: 164
        // Числовые константы: -Infinity, -1.0, -1.0, -1.0
        // Вызовы методов: javafx.scene.layout.GridPane.createCompositeColumns, javafx.scene.layout.GridPane.getColumnConstraints, javafx.collections.ObservableList.size, javafx.collections.ObservableList.get, javafx.scene.layout.ColumnConstraints.getMinWidth и другие...
        // Доступ к полям: javafx.scene.layout.GridPane.columnMinWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.scene.layout.GridPane$CompositeSize computeHeightsToFit(double arg0) {
        // Байткод инструкций: 36
        // Числовые константы: -1.0, 100.0
        // Вызовы методов: java.lang.AssertionError.<init>, javafx.scene.layout.GridPane.createCompositeRows, javafx.scene.layout.GridPane.computePrefHeights, javafx.scene.layout.GridPane$CompositeSize.clone, javafx.scene.layout.GridPane.adjustRowHeights
        // Доступ к полям: javafx.scene.layout.GridPane.$assertionsDisabled, javafx.scene.layout.GridPane.rowPercentTotal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.scene.layout.GridPane$CompositeSize computeWidthsToFit(double arg0) {
        // Байткод инструкций: 36
        // Числовые константы: -1.0, 100.0
        // Вызовы методов: java.lang.AssertionError.<init>, javafx.scene.layout.GridPane.createCompositeColumns, javafx.scene.layout.GridPane.computePrefWidths, javafx.scene.layout.GridPane$CompositeSize.clone, javafx.scene.layout.GridPane.adjustColumnWidths
        // Доступ к полям: javafx.scene.layout.GridPane.$assertionsDisabled, javafx.scene.layout.GridPane.columnPercentTotal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Orientation getContentBias() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.GridPane.computeGridMetrics
        // Доступ к полям: javafx.scene.layout.GridPane.bias
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void requestLayout() {
        // Байткод инструкций: 54
        // Вызовы методов: javafx.scene.layout.Pane.requestLayout и другие...
        // Доступ к полям: javafx.scene.layout.GridPane.performingLayout, javafx.scene.layout.GridPane.metricsDirty, javafx.scene.layout.GridPane.bias, javafx.scene.layout.GridPane.rowGrow, javafx.scene.layout.GridPane.rowMaxHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void layoutChildren() {
        // Байткод инструкций: 425
        // Числовые константы: -1.0, 2147483647, 2147483647, -1.0
        // Вызовы методов: javafx.scene.layout.GridPane.getHgap, javafx.scene.layout.GridPane.snapSpaceX, javafx.scene.layout.GridPane.getVgap, javafx.scene.layout.GridPane.snapSpaceY, javafx.scene.layout.GridPane.getInsets и другие...
        // Доступ к полям: javafx.scene.layout.GridPane.performingLayout, javafx.geometry.Orientation.HORIZONTAL, javafx.scene.layout.GridPane.numRows, javafx.geometry.VPos.BASELINE, javafx.scene.layout.GridPane.rowBaseline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private double adjustRowHeights(javafx.scene.layout.GridPane$CompositeSize arg0, double arg1) {
        // Байткод инструкций: 153
        // Числовые константы: -1.0, 100.0, 0.5, -1.0, 100.0
        // Вызовы методов: java.lang.AssertionError.<init>, javafx.scene.layout.GridPane.getVgap, javafx.scene.layout.GridPane.snapSpaceY, javafx.scene.layout.GridPane.getInsets, javafx.geometry.Insets.getTop и другие...
        // Доступ к полям: javafx.scene.layout.GridPane.$assertionsDisabled, javafx.scene.layout.GridPane.rowPercentTotal, javafx.scene.layout.GridPane.rowPercentHeight, javafx.scene.layout.Priority.ALWAYS, javafx.scene.layout.Priority.SOMETIMES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double growToMultiSpanPreferredHeights(javafx.scene.layout.GridPane$CompositeSize arg0, double arg1) {
        // Байткод инструкций: 583
        // Числовые константы: -Infinity, -Infinity, -Infinity
        // Вызовы методов: java.util.TreeSet.<init>, javafx.scene.layout.GridPane$CompositeSize.multiSizes, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: javafx.scene.layout.GridPane$Interval.begin, javafx.scene.layout.GridPane$Interval.end, javafx.scene.layout.GridPane.rowPercentHeight, javafx.scene.layout.GridPane$7.$SwitchMap$javafx$scene$layout$Priority, javafx.scene.layout.GridPane.rowGrow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double growOrShrinkRowHeights(javafx.scene.layout.GridPane$CompositeSize arg0, javafx.scene.layout.Priority arg1, double arg2) {
        // Байткод инструкций: 230
        // Числовые константы: -1.0
        // Вызовы методов: java.util.ArrayList.<init>, java.lang.Integer.valueOf, java.util.List.add, javafx.scene.layout.GridPane.computeMinHeights, javafx.scene.layout.GridPane.computeMaxHeights и другие...
        // Доступ к полям: javafx.scene.layout.GridPane.rowGrow, javafx.scene.layout.GridPane.rowPercentHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double adjustColumnWidths(javafx.scene.layout.GridPane$CompositeSize arg0, double arg1) {
        // Байткод инструкций: 153
        // Числовые константы: -1.0, 100.0, 0.5, -1.0, 100.0
        // Вызовы методов: java.lang.AssertionError.<init>, javafx.scene.layout.GridPane.getHgap, javafx.scene.layout.GridPane.snapSpaceX, javafx.scene.layout.GridPane.getInsets, javafx.geometry.Insets.getLeft и другие...
        // Доступ к полям: javafx.scene.layout.GridPane.$assertionsDisabled, javafx.scene.layout.GridPane.columnPercentTotal, javafx.scene.layout.GridPane.columnPercentWidth, javafx.scene.layout.Priority.ALWAYS, javafx.scene.layout.Priority.SOMETIMES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double growToMultiSpanPreferredWidths(javafx.scene.layout.GridPane$CompositeSize arg0, double arg1) {
        // Байткод инструкций: 583
        // Числовые константы: -Infinity, -Infinity, -Infinity
        // Вызовы методов: java.util.TreeSet.<init>, javafx.scene.layout.GridPane$CompositeSize.multiSizes, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: javafx.scene.layout.GridPane$Interval.begin, javafx.scene.layout.GridPane$Interval.end, javafx.scene.layout.GridPane.columnPercentWidth, javafx.scene.layout.GridPane$7.$SwitchMap$javafx$scene$layout$Priority, javafx.scene.layout.GridPane.columnGrow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double growOrShrinkColumnWidths(javafx.scene.layout.GridPane$CompositeSize arg0, javafx.scene.layout.Priority arg1, double arg2) {
        // Байткод инструкций: 237
        // Числовые константы: -1.0
        // Вызовы методов: java.util.ArrayList.<init>, java.lang.Integer.valueOf, java.util.List.add, javafx.scene.layout.GridPane.computeMinWidths, javafx.scene.layout.GridPane.computeMaxWidths и другие...
        // Доступ к полям: javafx.scene.layout.GridPane.columnGrow, javafx.scene.layout.GridPane.columnPercentWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private void layoutGridLines(javafx.scene.layout.GridPane$CompositeSize arg0, javafx.scene.layout.GridPane$CompositeSize arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 156
        // Вызовы методов: javafx.scene.layout.GridPane.isGridLinesVisible, javafx.scene.Group.getChildren, javafx.collections.ObservableList.isEmpty, javafx.collections.ObservableList.clear, javafx.scene.layout.GridPane.getHgap и другие...
        // Доступ к полям: javafx.scene.layout.GridPane.gridLines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private javafx.scene.shape.Line createGridLine(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 24
        // Числовые константы: 3.0
        // Вызовы методов: javafx.scene.shape.Line.<init>, javafx.scene.shape.Line.setStartX, javafx.scene.shape.Line.setStartY, javafx.scene.shape.Line.setEndX, javafx.scene.shape.Line.setEndY
        // Доступ к полям: javafx.scene.layout.GridPane.GRID_LINE_COLOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.layout.GridPane.getHgap, javafx.scene.layout.GridPane.getVgap, javafx.scene.layout.GridPane.getAlignment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.scene.layout.GridPane$CompositeSize createCompositeRows(double arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.layout.GridPane.getNumberOfRows, javafx.scene.layout.GridPane.getVgap, javafx.scene.layout.GridPane.snapSpaceY, javafx.scene.layout.GridPane$CompositeSize.<init>
        // Доступ к полям: javafx.scene.layout.GridPane.rowPercentHeight, javafx.scene.layout.GridPane.rowPercentTotal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.scene.layout.GridPane$CompositeSize createCompositeColumns(double arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.layout.GridPane.getNumberOfColumns, javafx.scene.layout.GridPane.getHgap, javafx.scene.layout.GridPane.snapSpaceX, javafx.scene.layout.GridPane$CompositeSize.<init>
        // Доступ к полям: javafx.scene.layout.GridPane.columnPercentWidth, javafx.scene.layout.GridPane.columnPercentTotal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int getNodeRowEndConvertRemaining(javafx.scene.Node arg0) {
        // Байткод инструкций: 20
        // Числовые константы: 2147483647
        // Вызовы методов: javafx.scene.layout.GridPane.getNodeRowSpan, javafx.scene.layout.GridPane.getNodeRowIndex, javafx.scene.layout.GridPane.getNumberOfRows
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getNodeColumnEndConvertRemaining(javafx.scene.Node arg0) {
        // Байткод инструкций: 20
        // Числовые константы: 2147483647
        // Вызовы методов: javafx.scene.layout.GridPane.getNodeColumnSpan, javafx.scene.layout.GridPane.getNodeColumnIndex, javafx.scene.layout.GridPane.getNumberOfColumns
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    double[][] getGrid() {
        // Байткод инструкций: 25
        // Вызовы методов: javafx.scene.layout.GridPane$CompositeSize.asArray
        // Доступ к полям: javafx.scene.layout.GridPane.currentHeights, javafx.scene.layout.GridPane.currentWidths
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List getClassCssMetaData() {
        // Байткод инструкций: 2
        // Доступ к полям: javafx.scene.layout.GridPane$StyleableProperties.STYLEABLES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getCssMetaData() {
        // Байткод инструкций: 2
        // Вызовы методов: javafx.scene.layout.GridPane.getClassCssMetaData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int getRowCount() {
        // Байткод инструкций: 46
        // Числовые константы: 2147483647
        // Вызовы методов: javafx.scene.layout.GridPane.getRowConstraints, javafx.collections.ObservableList.size, javafx.scene.layout.GridPane.getChildren, javafx.collections.ObservableList.get, javafx.scene.Node.isManaged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getColumnCount() {
        // Байткод инструкций: 46
        // Числовые константы: 2147483647
        // Вызовы методов: javafx.scene.layout.GridPane.getColumnConstraints, javafx.collections.ObservableList.size, javafx.scene.layout.GridPane.getChildren, javafx.collections.ObservableList.get, javafx.scene.Node.isManaged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final javafx.geometry.Bounds getCellBounds(int arg0, int arg1) {
        // Байткод инструкций: 210
        // Вызовы методов: javafx.scene.layout.GridPane.getHgap, javafx.scene.layout.GridPane.snapSpaceX, javafx.scene.layout.GridPane.getVgap, javafx.scene.layout.GridPane.snapSpaceY, javafx.scene.layout.GridPane.getInsets и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Boolean lambda$layoutChildren$3(javafx.scene.Node arg0, java.lang.Integer arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.layout.GridPane.isFillHeight, javafx.scene.layout.GridPane.getNodeRowIndex, javafx.scene.layout.GridPane.shouldRowFillHeight, java.lang.Boolean.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Double lambda$layoutChildren$2(int arg0, javafx.scene.layout.GridPane$CompositeSize arg1, double arg2, java.lang.Integer arg3) {
        // Байткод инструкций: 52
        // Числовые константы: 2147483647
        // Вызовы методов: java.lang.Integer.intValue, java.util.List.get, javafx.scene.layout.GridPane.getNodeColumnIndex, javafx.scene.layout.GridPane.getNodeColumnSpan, javafx.scene.layout.GridPane$CompositeSize.getLength и другие...
        // Доступ к полям: javafx.scene.layout.GridPane.rowBaseline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$new$1(javafx.beans.Observable arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.layout.GridPane.requestLayout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static javafx.geometry.Insets lambda$static$0(javafx.scene.Node arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.layout.GridPane.getMargin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
