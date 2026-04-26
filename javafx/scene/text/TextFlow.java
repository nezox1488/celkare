package javafx.scene.text;

// Декомпилировано с демаппингом из: javafx/scene/text/TextFlow.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class TextFlow extends javafx.scene.layout.Pane {

    // ========== ПОЛЯ ==========
    private com.sun.javafx.scene.text.TextLayout layout;
    private boolean needsContent;
    private boolean inLayout;
    private javafx.beans.property.ObjectProperty textAlignment;
    private javafx.beans.property.DoubleProperty lineSpacing;
    private javafx.beans.property.IntegerProperty tabSize;

    // ========== МЕТОДЫ ==========

    public TextFlow() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.layout.Pane.<init>, javafx.scene.text.TextFlow.effectiveNodeOrientationProperty, javafx.beans.property.ReadOnlyObjectProperty.addListener, javafx.scene.text.TextFlow.setAccessibleRole
        // Доступ к полям: javafx.scene.AccessibleRole.TEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TextFlow(javafx.scene.Node[] arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.text.TextFlow.<init>, javafx.scene.text.TextFlow.getChildren, javafx.collections.ObservableList.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkOrientation() {
        // Байткод инструкций: 31
        // Вызовы методов: javafx.scene.text.TextFlow.getEffectiveNodeOrientation, javafx.scene.text.TextFlow.getTextLayout, com.sun.javafx.scene.text.TextLayout.setDirection, javafx.scene.text.TextFlow.requestLayout
        // Доступ к полям: javafx.geometry.NodeOrientation.RIGHT_TO_LEFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.text.HitInfo hitTest(javafx.geometry.Point2D arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: javafx.scene.text.TextFlow.getTextLayout, javafx.geometry.Point2D.getX, javafx.geometry.Point2D.getY, com.sun.javafx.scene.text.TextLayout.getHitInfo, com.sun.javafx.scene.text.TextLayout$Hit.getCharIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.shape.PathElement[] caretShape(int arg0, boolean arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.text.TextFlow.getTextLayout, com.sun.javafx.scene.text.TextLayout.getCaretShape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.scene.shape.PathElement[] rangeShape(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.text.TextFlow.getRange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean usesMirroring() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void setWidth(double arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: javafx.scene.text.TextFlow.getWidth, javafx.scene.text.TextFlow.getTextLayout, javafx.scene.text.TextFlow.getInsets, javafx.geometry.Insets.getLeft, javafx.scene.text.TextFlow.snapSpaceX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected double computePrefWidth(double arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: javafx.scene.text.TextFlow.getTextLayout, com.sun.javafx.scene.text.TextLayout.setWrapWidth, com.sun.javafx.scene.text.TextLayout.getBounds, com.sun.javafx.geom.BaseBounds.getWidth, javafx.scene.text.TextFlow.getInsets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected double computePrefHeight(double arg0) {
        // Байткод инструкций: 75
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.text.TextFlow.getTextLayout, javafx.scene.text.TextFlow.getInsets, javafx.geometry.Insets.getLeft, javafx.scene.text.TextFlow.snapSpaceX, javafx.geometry.Insets.getRight и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected double computeMinHeight(double arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.text.TextFlow.computePrefHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public void requestLayout() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.layout.Pane.requestLayout
        // Доступ к полям: javafx.scene.text.TextFlow.inLayout, javafx.scene.text.TextFlow.needsContent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.geometry.Orientation getContentBias() {
        // Байткод инструкций: 2
        // Доступ к полям: javafx.geometry.Orientation.HORIZONTAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void layoutChildren() {
        // Байткод инструкций: 124
        // Вызовы методов: javafx.scene.text.TextFlow.getInsets, javafx.geometry.Insets.getTop, javafx.scene.text.TextFlow.snapSpaceY, javafx.geometry.Insets.getLeft, javafx.scene.text.TextFlow.snapSpaceX и другие...
        // Доступ к полям: javafx.scene.text.TextFlow.inLayout, com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y, javafx.geometry.HPos.CENTER, javafx.geometry.VPos.BASELINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private javafx.scene.shape.PathElement[] getRange(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.text.TextFlow.getTextLayout, com.sun.javafx.scene.text.TextLayout.getRange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.javafx.scene.text.TextLayout getTextLayout() {
        // Байткод инструкций: 101
        // Числовые константы: -Infinity
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.getTextLayoutFactory, com.sun.javafx.scene.text.TextLayoutFactory.createLayout, javafx.scene.text.TextFlow.getTabSize, com.sun.javafx.scene.text.TextLayout.setTabSize и другие...
        // Доступ к полям: javafx.scene.text.TextFlow.layout, javafx.scene.text.TextFlow.needsContent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setTextAlignment(javafx.scene.text.TextAlignment arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.text.TextFlow.textAlignmentProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.text.TextAlignment getTextAlignment() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.text.TextFlow.textAlignment, javafx.scene.text.TextAlignment.LEFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty textAlignmentProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.text.TextFlow$1.<init>
        // Доступ к полям: javafx.scene.text.TextFlow.textAlignment, javafx.scene.text.TextAlignment.LEFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setLineSpacing(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.text.TextFlow.lineSpacingProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getLineSpacing() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.text.TextFlow.lineSpacing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty lineSpacingProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.text.TextFlow$2.<init>
        // Доступ к полям: javafx.scene.text.TextFlow.lineSpacing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.IntegerProperty tabSizeProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.text.TextFlow$3.<init>
        // Доступ к полям: javafx.scene.text.TextFlow.tabSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int getTabSize() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.IntegerProperty.get
        // Доступ к полям: javafx.scene.text.TextFlow.tabSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final void setTabSize(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.text.TextFlow.tabSizeProperty, javafx.beans.property.IntegerProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getBaselineOffset() {
        // Байткод инструкций: 16
        // Вызовы методов: javafx.scene.text.TextFlow.getInsets, javafx.geometry.Insets.getTop, javafx.scene.text.TextFlow.snapSpaceY, javafx.scene.text.TextFlow.getTextLayout, com.sun.javafx.scene.text.TextLayout.getBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static java.util.List getClassCssMetaData() {
        // Байткод инструкций: 2
        // Доступ к полям: javafx.scene.text.TextFlow$StyleableProperties.STYLEABLES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getCssMetaData() {
        // Байткод инструкций: 2
        // Вызовы методов: javafx.scene.text.TextFlow.getClassCssMetaData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static double boundedSize(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 30
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    double computeChildPrefAreaWidth(javafx.scene.Node arg0, javafx.geometry.Insets arg1) {
        // Байткод инструкций: 6
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.text.TextFlow.computeChildPrefAreaWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    double computeChildPrefAreaWidth(javafx.scene.Node arg0, javafx.geometry.Insets arg1, double arg2) {
        // Байткод инструкций: 93
        // Числовые константы: -1.0, -1.0, -1.0, -1.0, -1.0
        // Вызовы методов: javafx.geometry.Insets.getTop, javafx.scene.text.TextFlow.snapSpaceY, javafx.geometry.Insets.getBottom, javafx.geometry.Insets.getLeft, javafx.scene.text.TextFlow.snapSpaceX и другие...
        // Доступ к полям: javafx.geometry.Orientation.VERTICAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    double computeChildPrefAreaHeight(javafx.scene.Node arg0, javafx.geometry.Insets arg1) {
        // Байткод инструкций: 6
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.text.TextFlow.computeChildPrefAreaHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    double computeChildPrefAreaHeight(javafx.scene.Node arg0, javafx.geometry.Insets arg1, double arg2) {
        // Байткод инструкций: 93
        // Числовые константы: -1.0, -1.0, -1.0, -1.0, -1.0
        // Вызовы методов: javafx.geometry.Insets.getTop, javafx.scene.text.TextFlow.snapSpaceY, javafx.geometry.Insets.getBottom, javafx.geometry.Insets.getLeft, javafx.scene.text.TextFlow.snapSpaceX и другие...
        // Доступ к полям: javafx.geometry.Orientation.HORIZONTAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public java.lang.Object queryAccessibleAttribute(javafx.scene.AccessibleAttribute arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 57
        // Вызовы методов: javafx.scene.AccessibleAttribute.ordinal, javafx.scene.text.TextFlow.getAccessibleText, java.lang.String.isEmpty, java.lang.StringBuilder.<init>, javafx.scene.text.TextFlow.getChildren и другие...
        // Доступ к полям: javafx.scene.text.TextFlow$4.$SwitchMap$javafx$scene$AccessibleAttribute, javafx.scene.AccessibleAttribute.TEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$new$0(javafx.beans.Observable arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.text.TextFlow.checkOrientation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
