package javafx.scene.layout;

// Декомпилировано с демаппингом из: javafx/scene/layout/StackPane.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class StackPane extends javafx.scene.layout.Pane {

    // ========== ПОЛЯ ==========
    private boolean biasDirty;
    private javafx.geometry.Orientation bias;
    private static final java.lang.String MARGIN_CONSTRAINT = "stackpane-margin";
    private static final java.lang.String ALIGNMENT_CONSTRAINT = "stackpane-alignment";
    private static final javafx.util.Callback marginAccessor;
    private javafx.beans.property.ObjectProperty alignment;

    // ========== МЕТОДЫ ==========

    public static void setAlignment(javafx.scene.Node arg0, javafx.geometry.Pos arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "stackpane-alignment"
        // Вызовы методов: javafx.scene.layout.StackPane.setConstraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static javafx.geometry.Pos getAlignment(javafx.scene.Node arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "stackpane-alignment"
        // Вызовы методов: javafx.scene.layout.StackPane.getConstraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setMargin(javafx.scene.Node arg0, javafx.geometry.Insets arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "stackpane-margin"
        // Вызовы методов: javafx.scene.layout.StackPane.setConstraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static javafx.geometry.Insets getMargin(javafx.scene.Node arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "stackpane-margin"
        // Вызовы методов: javafx.scene.layout.StackPane.getConstraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void clearConstraints(javafx.scene.Node arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.scene.layout.StackPane.setAlignment, javafx.scene.layout.StackPane.setMargin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StackPane() {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.layout.Pane.<init>
        // Доступ к полям: javafx.scene.layout.StackPane.biasDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StackPane(javafx.scene.Node[] arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.layout.Pane.<init>, javafx.scene.layout.StackPane.getChildren, javafx.collections.ObservableList.addAll
        // Доступ к полям: javafx.scene.layout.StackPane.biasDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.beans.property.ObjectProperty alignmentProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.layout.StackPane$1.<init>
        // Доступ к полям: javafx.scene.layout.StackPane.alignment, javafx.geometry.Pos.CENTER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setAlignment(javafx.geometry.Pos arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.StackPane.alignmentProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.geometry.Pos getAlignment() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.layout.StackPane.alignment, javafx.geometry.Pos.CENTER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.geometry.Pos getAlignmentInternal() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.layout.StackPane.getAlignment
        // Доступ к полям: javafx.geometry.Pos.CENTER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Orientation getContentBias() {
        // Байткод инструкций: 42
        // Вызовы методов: javafx.scene.layout.StackPane.getManagedChildren, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, javafx.scene.Node.getContentBias
        // Доступ к полям: javafx.scene.layout.StackPane.biasDirty, javafx.scene.layout.StackPane.bias, javafx.geometry.Orientation.HORIZONTAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected double computeMinWidth(double arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.scene.layout.StackPane.getManagedChildren, javafx.scene.layout.StackPane.getInsets, javafx.geometry.Insets.getLeft, javafx.scene.layout.StackPane.computeMaxMinAreaWidth, javafx.geometry.Insets.getRight
        // Доступ к полям: javafx.scene.layout.StackPane.marginAccessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected double computeMinHeight(double arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: javafx.scene.layout.StackPane.getManagedChildren, javafx.scene.layout.StackPane.getInsets, javafx.geometry.Insets.getTop, javafx.scene.layout.StackPane.getAlignmentInternal, javafx.geometry.Pos.getVpos
        // Доступ к полям: javafx.scene.layout.StackPane.marginAccessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected double computePrefWidth(double arg0) {
        // Байткод инструкций: 33
        // Числовые константы: -1.0, -1.0
        // Вызовы методов: javafx.scene.layout.StackPane.getManagedChildren, javafx.scene.layout.StackPane.getInsets, javafx.geometry.Insets.getLeft, javafx.geometry.Insets.getTop, javafx.geometry.Insets.getBottom
        // Доступ к полям: javafx.scene.layout.StackPane.marginAccessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected double computePrefHeight(double arg0) {
        // Байткод инструкций: 35
        // Числовые константы: -1.0, -1.0
        // Вызовы методов: javafx.scene.layout.StackPane.getManagedChildren, javafx.scene.layout.StackPane.getInsets, javafx.geometry.Insets.getTop, javafx.geometry.Insets.getLeft, javafx.geometry.Insets.getRight
        // Доступ к полям: javafx.scene.layout.StackPane.marginAccessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public void requestLayout() {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.scene.layout.Pane.requestLayout
        // Доступ к полям: javafx.scene.layout.StackPane.biasDirty, javafx.scene.layout.StackPane.bias
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void layoutChildren() {
        // Байткод инструкций: 109
        // Вызовы методов: javafx.scene.layout.StackPane.getManagedChildren, javafx.scene.layout.StackPane.getAlignmentInternal, javafx.geometry.Pos.getHpos, javafx.geometry.Pos.getVpos, javafx.scene.layout.StackPane.getWidth и другие...
        // Доступ к полям: javafx.geometry.VPos.BASELINE, javafx.scene.layout.StackPane.marginAccessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.List getClassCssMetaData() {
        // Байткод инструкций: 2
        // Доступ к полям: javafx.scene.layout.StackPane$StyleableProperties.STYLEABLES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getCssMetaData() {
        // Байткод инструкций: 2
        // Вызовы методов: javafx.scene.layout.StackPane.getClassCssMetaData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Double lambda$layoutChildren$1(double arg0, java.lang.Integer arg1) {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Double.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static javafx.geometry.Insets lambda$static$0(javafx.scene.Node arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.layout.StackPane.getMargin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
