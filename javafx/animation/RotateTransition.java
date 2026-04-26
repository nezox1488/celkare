package javafx.animation;

// Декомпилировано с демаппингом из: javafx/animation/RotateTransition.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class RotateTransition extends javafx.animation.Transition {

    // ========== ПОЛЯ ==========
    private static final double EPSILON = 1.0E-12;
    private double start;
    private double delta;
    private javafx.beans.property.ObjectProperty node;
    private static final javafx.scene.Node DEFAULT_NODE;
    private javafx.scene.Node cachedNode;
    private javafx.beans.property.ObjectProperty duration;
    private static final javafx.util.Duration DEFAULT_DURATION;
    private javafx.beans.property.ObjectProperty axis;
    private static final javafx.geometry.Point3D DEFAULT_AXIS;
    private javafx.beans.property.DoubleProperty fromAngle;
    private static final double DEFAULT_FROM_ANGLE = NaN;
    private javafx.beans.property.DoubleProperty toAngle;
    private static final double DEFAULT_TO_ANGLE = NaN;
    private javafx.beans.property.DoubleProperty byAngle;
    private static final double DEFAULT_BY_ANGLE = 0.0;

    // ========== МЕТОДЫ ==========

    public final void setNode(javafx.scene.Node arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.animation.RotateTransition.nodeProperty, javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.animation.RotateTransition.node
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.Node getNode() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.animation.RotateTransition.node, javafx.animation.RotateTransition.DEFAULT_NODE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty nodeProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "node"
        // Вызовы методов: javafx.beans.property.SimpleObjectProperty.<init>
        // Доступ к полям: javafx.animation.RotateTransition.node, javafx.animation.RotateTransition.DEFAULT_NODE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setDuration(javafx.util.Duration arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.util.Duration.equals, javafx.animation.RotateTransition.durationProperty, javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.animation.RotateTransition.duration, javafx.animation.RotateTransition.DEFAULT_DURATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.util.Duration getDuration() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.animation.RotateTransition.duration, javafx.animation.RotateTransition.DEFAULT_DURATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty durationProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.animation.RotateTransition$1.<init>
        // Доступ к полям: javafx.animation.RotateTransition.duration, javafx.animation.RotateTransition.DEFAULT_DURATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setAxis(javafx.geometry.Point3D arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.animation.RotateTransition.axisProperty, javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.animation.RotateTransition.axis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.geometry.Point3D getAxis() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.animation.RotateTransition.axis, javafx.animation.RotateTransition.DEFAULT_AXIS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty axisProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "axis"
        // Вызовы методов: javafx.beans.property.SimpleObjectProperty.<init>
        // Доступ к полям: javafx.animation.RotateTransition.axis, javafx.animation.RotateTransition.DEFAULT_AXIS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setFromAngle(double arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Double.isNaN, javafx.animation.RotateTransition.fromAngleProperty, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.animation.RotateTransition.fromAngle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getFromAngle() {
        // Байткод инструкций: 11
        // Числовые константы: NaN
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.animation.RotateTransition.fromAngle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty fromAngleProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "fromAngle"
        // Числовые константы: NaN
        // Вызовы методов: javafx.beans.property.SimpleDoubleProperty.<init>
        // Доступ к полям: javafx.animation.RotateTransition.fromAngle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setToAngle(double arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Double.isNaN, javafx.animation.RotateTransition.toAngleProperty, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.animation.RotateTransition.toAngle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getToAngle() {
        // Байткод инструкций: 11
        // Числовые константы: NaN
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.animation.RotateTransition.toAngle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty toAngleProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "toAngle"
        // Числовые константы: NaN
        // Вызовы методов: javafx.beans.property.SimpleDoubleProperty.<init>
        // Доступ к полям: javafx.animation.RotateTransition.toAngle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setByAngle(double arg0) {
        // Байткод инструкций: 17
        // Числовые константы: 1.0E-12
        // Вызовы методов: java.lang.Math.abs, javafx.animation.RotateTransition.byAngleProperty, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.animation.RotateTransition.byAngle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getByAngle() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.animation.RotateTransition.byAngle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty byAngleProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "byAngle"
        // Вызовы методов: javafx.beans.property.SimpleDoubleProperty.<init>
        // Доступ к полям: javafx.animation.RotateTransition.byAngle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public RotateTransition(javafx.util.Duration arg0, javafx.scene.Node arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.animation.Transition.<init>, javafx.animation.RotateTransition.setDuration, javafx.animation.RotateTransition.setNode, javafx.animation.RotateTransition.setCycleDuration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RotateTransition(javafx.util.Duration arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.animation.RotateTransition.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RotateTransition() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.animation.RotateTransition.<init>
        // Доступ к полям: javafx.animation.RotateTransition.DEFAULT_DURATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void interpolate(double arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.Node.setRotate
        // Доступ к полям: javafx.animation.RotateTransition.cachedNode, javafx.animation.RotateTransition.start, javafx.animation.RotateTransition.delta
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private javafx.scene.Node getTargetNode() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.animation.RotateTransition.getNode, javafx.animation.RotateTransition.getParentTargetNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean startable(boolean arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: javafx.animation.Transition.startable, javafx.animation.RotateTransition.getTargetNode
        // Доступ к полям: javafx.animation.RotateTransition.cachedNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void sync(boolean arg0) {
        // Байткод инструкций: 58
        // Вызовы методов: javafx.animation.Transition.sync, javafx.animation.RotateTransition.getTargetNode, javafx.animation.RotateTransition.getFromAngle, javafx.animation.RotateTransition.getToAngle, java.lang.Double.isNaN и другие...
        // Доступ к полям: javafx.animation.RotateTransition.cachedNode, javafx.animation.RotateTransition.start, javafx.animation.RotateTransition.delta, javafx.animation.RotateTransition.node
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
