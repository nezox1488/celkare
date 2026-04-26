package javafx.scene.layout;

// Декомпилировано с демаппингом из: javafx/scene/layout/BorderPane.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class BorderPane extends javafx.scene.layout.Pane {

    // ========== ПОЛЯ ==========
    private static final java.lang.String MARGIN = "borderpane-margin";
    private static final java.lang.String ALIGNMENT = "borderpane-alignment";
    private javafx.beans.property.ObjectProperty center;
    private javafx.beans.property.ObjectProperty top;
    private javafx.beans.property.ObjectProperty bottom;
    private javafx.beans.property.ObjectProperty left;
    private javafx.beans.property.ObjectProperty right;

    // ========== МЕТОДЫ ==========

    public static void setAlignment(javafx.scene.Node arg0, javafx.geometry.Pos arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "borderpane-alignment"
        // Вызовы методов: javafx.scene.layout.BorderPane.setConstraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static javafx.geometry.Pos getAlignment(javafx.scene.Node arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "borderpane-alignment"
        // Вызовы методов: javafx.scene.layout.BorderPane.getConstraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setMargin(javafx.scene.Node arg0, javafx.geometry.Insets arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "borderpane-margin"
        // Вызовы методов: javafx.scene.layout.BorderPane.setConstraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static javafx.geometry.Insets getMargin(javafx.scene.Node arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "borderpane-margin"
        // Вызовы методов: javafx.scene.layout.BorderPane.getConstraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static javafx.geometry.Insets getNodeMargin(javafx.scene.Node arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.layout.BorderPane.getMargin
        // Доступ к полям: javafx.geometry.Insets.EMPTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void clearConstraints(javafx.scene.Node arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.scene.layout.BorderPane.setAlignment, javafx.scene.layout.BorderPane.setMargin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BorderPane() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.layout.Pane.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BorderPane(javafx.scene.Node arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.layout.Pane.<init>, javafx.scene.layout.BorderPane.setCenter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BorderPane(javafx.scene.Node arg0, javafx.scene.Node arg1, javafx.scene.Node arg2, javafx.scene.Node arg3, javafx.scene.Node arg4) {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.scene.layout.Pane.<init>, javafx.scene.layout.BorderPane.setCenter, javafx.scene.layout.BorderPane.setTop, javafx.scene.layout.BorderPane.setRight, javafx.scene.layout.BorderPane.setBottom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.beans.property.ObjectProperty centerProperty() {
        // Байткод инструкций: 14
        // Строковые константы: "center"
        // Вызовы методов: javafx.scene.layout.BorderPane$BorderPositionProperty.<init>
        // Доступ к полям: javafx.scene.layout.BorderPane.center
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setCenter(javafx.scene.Node arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.BorderPane.centerProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.Node getCenter() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.layout.BorderPane.center
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty topProperty() {
        // Байткод инструкций: 14
        // Строковые константы: "top"
        // Вызовы методов: javafx.scene.layout.BorderPane$BorderPositionProperty.<init>
        // Доступ к полям: javafx.scene.layout.BorderPane.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setTop(javafx.scene.Node arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.BorderPane.topProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.Node getTop() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.layout.BorderPane.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty bottomProperty() {
        // Байткод инструкций: 14
        // Строковые константы: "bottom"
        // Вызовы методов: javafx.scene.layout.BorderPane$BorderPositionProperty.<init>
        // Доступ к полям: javafx.scene.layout.BorderPane.bottom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setBottom(javafx.scene.Node arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.BorderPane.bottomProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.Node getBottom() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.layout.BorderPane.bottom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty leftProperty() {
        // Байткод инструкций: 14
        // Строковые константы: "left"
        // Вызовы методов: javafx.scene.layout.BorderPane$BorderPositionProperty.<init>
        // Доступ к полям: javafx.scene.layout.BorderPane.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setLeft(javafx.scene.Node arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.BorderPane.leftProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.Node getLeft() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.layout.BorderPane.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty rightProperty() {
        // Байткод инструкций: 14
        // Строковые константы: "right"
        // Вызовы методов: javafx.scene.layout.BorderPane$BorderPositionProperty.<init>
        // Доступ к полям: javafx.scene.layout.BorderPane.right
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setRight(javafx.scene.Node arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.BorderPane.rightProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.Node getRight() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.layout.BorderPane.right
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Orientation getContentBias() {
        // Байткод инструкций: 81
        // Вызовы методов: javafx.scene.layout.BorderPane.getCenter, javafx.scene.Node.isManaged, javafx.scene.Node.getContentBias, javafx.scene.layout.BorderPane.getRight, javafx.scene.layout.BorderPane.getLeft и другие...
        // Доступ к полям: javafx.geometry.Orientation.VERTICAL, javafx.geometry.Orientation.HORIZONTAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected double computeMinWidth(double arg0) {
        // Байткод инструкций: 123
        // Числовые константы: -1.0, -1.0, -1.0, -1.0, -1.0 и еще 3
        // Вызовы методов: javafx.scene.layout.BorderPane.getTop, javafx.scene.layout.BorderPane.getAreaWidth, javafx.scene.layout.BorderPane.getBottom, javafx.scene.layout.BorderPane.getLeft, javafx.scene.layout.BorderPane.childHasContentBias и другие...
        // Доступ к полям: javafx.geometry.Orientation.VERTICAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected double computeMinHeight(double arg0) {
        // Байткод инструкций: 96
        // Числовые константы: -1.0, -1.0, -1.0, -1.0, -1.0 и еще 1
        // Вызовы методов: javafx.scene.layout.BorderPane.getInsets, javafx.scene.layout.BorderPane.getTop, javafx.scene.layout.BorderPane.getAreaHeight, javafx.scene.layout.BorderPane.getBottom, javafx.scene.layout.BorderPane.getLeft и другие...
        // Доступ к полям: javafx.geometry.Orientation.HORIZONTAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected double computePrefWidth(double arg0) {
        // Байткод инструкций: 123
        // Числовые константы: -1.0, -1.0, -1.0, -1.0, -1.0 и еще 3
        // Вызовы методов: javafx.scene.layout.BorderPane.getTop, javafx.scene.layout.BorderPane.getAreaWidth, javafx.scene.layout.BorderPane.getBottom, javafx.scene.layout.BorderPane.getLeft, javafx.scene.layout.BorderPane.childHasContentBias и другие...
        // Доступ к полям: javafx.geometry.Orientation.VERTICAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected double computePrefHeight(double arg0) {
        // Байткод инструкций: 96
        // Числовые константы: -1.0, -1.0, -1.0, -1.0, -1.0 и еще 1
        // Вызовы методов: javafx.scene.layout.BorderPane.getInsets, javafx.scene.layout.BorderPane.getTop, javafx.scene.layout.BorderPane.getAreaHeight, javafx.scene.layout.BorderPane.getBottom, javafx.scene.layout.BorderPane.getLeft и другие...
        // Доступ к полям: javafx.geometry.Orientation.HORIZONTAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected void layoutChildren() {
        // Байткод инструкций: 589
        // Числовые константы: -1.0, -1.0, -1.0, -1.0
        // Вызовы методов: javafx.scene.layout.BorderPane.getInsets, javafx.scene.layout.BorderPane.getWidth, javafx.scene.layout.BorderPane.getHeight, javafx.scene.layout.BorderPane.getContentBias, javafx.scene.layout.BorderPane.minWidth и другие...
        // Доступ к полям: javafx.geometry.Orientation.HORIZONTAL, javafx.scene.layout.BorderPane.TEMP_VEC2D, com.sun.javafx.geom.Vec2d.y, com.sun.javafx.geom.Vec2d.x, javafx.geometry.HPos.LEFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private double getAreaWidth(javafx.scene.Node arg0, double arg1, boolean arg2) {
        // Байткод инструкций: 31
        // Числовые константы: -1.0, -1.0
        // Вызовы методов: javafx.scene.Node.isManaged, javafx.scene.layout.BorderPane.getNodeMargin, javafx.scene.layout.BorderPane.computeChildMinAreaWidth, javafx.scene.layout.BorderPane.computeChildPrefAreaWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double getAreaHeight(javafx.scene.Node arg0, double arg1, boolean arg2) {
        // Байткод инструкций: 29
        // Числовые константы: -1.0, -1.0
        // Вызовы методов: javafx.scene.Node.isManaged, javafx.scene.layout.BorderPane.getNodeMargin, javafx.scene.layout.BorderPane.computeChildMinAreaHeight, javafx.scene.layout.BorderPane.computeChildPrefAreaHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private boolean childHasContentBias(javafx.scene.Node arg0, javafx.geometry.Orientation arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.scene.Node.isManaged, javafx.scene.Node.getContentBias
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
