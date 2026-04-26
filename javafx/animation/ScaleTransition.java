package javafx.animation;

// Декомпилировано с демаппингом из: javafx/animation/ScaleTransition.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class ScaleTransition extends javafx.animation.Transition {

    // ========== ПОЛЯ ==========
    private static final double EPSILON = 1.0E-12;
    private double startX;
    private double startY;
    private double startZ;
    private double deltaX;
    private double deltaY;
    private double deltaZ;
    private javafx.beans.property.ObjectProperty node;
    private static final javafx.scene.Node DEFAULT_NODE;
    private javafx.scene.Node cachedNode;
    private javafx.beans.property.ObjectProperty duration;
    private static final javafx.util.Duration DEFAULT_DURATION;
    private javafx.beans.property.DoubleProperty fromX;
    private static final double DEFAULT_FROM_X = NaN;
    private javafx.beans.property.DoubleProperty fromY;
    private static final double DEFAULT_FROM_Y = NaN;
    private javafx.beans.property.DoubleProperty fromZ;
    private static final double DEFAULT_FROM_Z = NaN;
    private javafx.beans.property.DoubleProperty toX;
    private static final double DEFAULT_TO_X = NaN;
    private javafx.beans.property.DoubleProperty toY;
    private static final double DEFAULT_TO_Y = NaN;
    private javafx.beans.property.DoubleProperty toZ;
    private static final double DEFAULT_TO_Z = NaN;
    private javafx.beans.property.DoubleProperty byX;
    private static final double DEFAULT_BY_X = 0.0;
    private javafx.beans.property.DoubleProperty byY;
    private static final double DEFAULT_BY_Y = 0.0;
    private javafx.beans.property.DoubleProperty byZ;
    private static final double DEFAULT_BY_Z = 0.0;

    // ========== МЕТОДЫ ==========

    public final void setNode(javafx.scene.Node arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.animation.ScaleTransition.nodeProperty, javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.animation.ScaleTransition.node
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.Node getNode() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.animation.ScaleTransition.node, javafx.animation.ScaleTransition.DEFAULT_NODE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty nodeProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "node"
        // Вызовы методов: javafx.beans.property.SimpleObjectProperty.<init>
        // Доступ к полям: javafx.animation.ScaleTransition.node, javafx.animation.ScaleTransition.DEFAULT_NODE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setDuration(javafx.util.Duration arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.util.Duration.equals, javafx.animation.ScaleTransition.durationProperty, javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.animation.ScaleTransition.duration, javafx.animation.ScaleTransition.DEFAULT_DURATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.util.Duration getDuration() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.animation.ScaleTransition.duration, javafx.animation.ScaleTransition.DEFAULT_DURATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty durationProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.animation.ScaleTransition$1.<init>
        // Доступ к полям: javafx.animation.ScaleTransition.duration, javafx.animation.ScaleTransition.DEFAULT_DURATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setFromX(double arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Double.isNaN, javafx.animation.ScaleTransition.fromXProperty, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.animation.ScaleTransition.fromX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getFromX() {
        // Байткод инструкций: 11
        // Числовые константы: NaN
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.animation.ScaleTransition.fromX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty fromXProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "fromX"
        // Числовые константы: NaN
        // Вызовы методов: javafx.beans.property.SimpleDoubleProperty.<init>
        // Доступ к полям: javafx.animation.ScaleTransition.fromX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setFromY(double arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Double.isNaN, javafx.animation.ScaleTransition.fromYProperty, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.animation.ScaleTransition.fromY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getFromY() {
        // Байткод инструкций: 11
        // Числовые константы: NaN
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.animation.ScaleTransition.fromY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty fromYProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "fromY"
        // Числовые константы: NaN
        // Вызовы методов: javafx.beans.property.SimpleDoubleProperty.<init>
        // Доступ к полям: javafx.animation.ScaleTransition.fromY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setFromZ(double arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Double.isNaN, javafx.animation.ScaleTransition.fromZProperty, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.animation.ScaleTransition.fromZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getFromZ() {
        // Байткод инструкций: 11
        // Числовые константы: NaN
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.animation.ScaleTransition.fromZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty fromZProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "fromZ"
        // Числовые константы: NaN
        // Вызовы методов: javafx.beans.property.SimpleDoubleProperty.<init>
        // Доступ к полям: javafx.animation.ScaleTransition.fromZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setToX(double arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Double.isNaN, javafx.animation.ScaleTransition.toXProperty, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.animation.ScaleTransition.toX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getToX() {
        // Байткод инструкций: 11
        // Числовые константы: NaN
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.animation.ScaleTransition.toX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty toXProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "toX"
        // Числовые константы: NaN
        // Вызовы методов: javafx.beans.property.SimpleDoubleProperty.<init>
        // Доступ к полям: javafx.animation.ScaleTransition.toX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setToY(double arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Double.isNaN, javafx.animation.ScaleTransition.toYProperty, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.animation.ScaleTransition.toY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getToY() {
        // Байткод инструкций: 11
        // Числовые константы: NaN
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.animation.ScaleTransition.toY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty toYProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "toY"
        // Числовые константы: NaN
        // Вызовы методов: javafx.beans.property.SimpleDoubleProperty.<init>
        // Доступ к полям: javafx.animation.ScaleTransition.toY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setToZ(double arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Double.isNaN, javafx.animation.ScaleTransition.toZProperty, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.animation.ScaleTransition.toZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getToZ() {
        // Байткод инструкций: 11
        // Числовые константы: NaN
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.animation.ScaleTransition.toZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty toZProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "toZ"
        // Числовые константы: NaN
        // Вызовы методов: javafx.beans.property.SimpleDoubleProperty.<init>
        // Доступ к полям: javafx.animation.ScaleTransition.toZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setByX(double arg0) {
        // Байткод инструкций: 17
        // Числовые константы: 1.0E-12
        // Вызовы методов: java.lang.Math.abs, javafx.animation.ScaleTransition.byXProperty, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.animation.ScaleTransition.byX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getByX() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.animation.ScaleTransition.byX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty byXProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "byX"
        // Вызовы методов: javafx.beans.property.SimpleDoubleProperty.<init>
        // Доступ к полям: javafx.animation.ScaleTransition.byX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setByY(double arg0) {
        // Байткод инструкций: 17
        // Числовые константы: 1.0E-12
        // Вызовы методов: java.lang.Math.abs, javafx.animation.ScaleTransition.byYProperty, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.animation.ScaleTransition.byY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getByY() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.animation.ScaleTransition.byY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty byYProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "byY"
        // Вызовы методов: javafx.beans.property.SimpleDoubleProperty.<init>
        // Доступ к полям: javafx.animation.ScaleTransition.byY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setByZ(double arg0) {
        // Байткод инструкций: 17
        // Числовые константы: 1.0E-12
        // Вызовы методов: java.lang.Math.abs, javafx.animation.ScaleTransition.byZProperty, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.animation.ScaleTransition.byZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getByZ() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.animation.ScaleTransition.byZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty byZProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "byZ"
        // Вызовы методов: javafx.beans.property.SimpleDoubleProperty.<init>
        // Доступ к полям: javafx.animation.ScaleTransition.byZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public ScaleTransition(javafx.util.Duration arg0, javafx.scene.Node arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.animation.Transition.<init>, javafx.animation.ScaleTransition.setDuration, javafx.animation.ScaleTransition.setNode, javafx.animation.ScaleTransition.setCycleDuration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ScaleTransition(javafx.util.Duration arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.animation.ScaleTransition.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ScaleTransition() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.animation.ScaleTransition.<init>
        // Доступ к полям: javafx.animation.ScaleTransition.DEFAULT_DURATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void interpolate(double arg0) {
        // Байткод инструкций: 46
        // Вызовы методов: java.lang.Double.isNaN, javafx.scene.Node.setScaleX, javafx.scene.Node.setScaleY, javafx.scene.Node.setScaleZ
        // Доступ к полям: javafx.animation.ScaleTransition.startX, javafx.animation.ScaleTransition.cachedNode, javafx.animation.ScaleTransition.deltaX, javafx.animation.ScaleTransition.startY, javafx.animation.ScaleTransition.deltaY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private javafx.scene.Node getTargetNode() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.animation.ScaleTransition.getNode, javafx.animation.ScaleTransition.getParentTargetNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean startable(boolean arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: javafx.animation.Transition.startable, javafx.animation.ScaleTransition.getTargetNode
        // Доступ к полям: javafx.animation.ScaleTransition.cachedNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void sync(boolean arg0) {
        // Байткод инструкций: 170
        // Числовые константы: 1.0E-12, NaN, 1.0E-12, NaN, 1.0E-12 и еще 1
        // Вызовы методов: javafx.animation.Transition.sync, javafx.animation.ScaleTransition.getTargetNode, javafx.animation.ScaleTransition.getFromX, javafx.animation.ScaleTransition.getFromY, javafx.animation.ScaleTransition.getFromZ и другие...
        // Доступ к полям: javafx.animation.ScaleTransition.cachedNode, javafx.animation.ScaleTransition.startX, javafx.animation.ScaleTransition.deltaX, javafx.animation.ScaleTransition.startY, javafx.animation.ScaleTransition.deltaY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
