package javafx.animation;

// Декомпилировано с демаппингом из: javafx/animation/FadeTransition.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class FadeTransition extends javafx.animation.Transition {

    // ========== ПОЛЯ ==========
    private static final double EPSILON = 1.0E-12;
    private double start;
    private double delta;
    private javafx.beans.property.ObjectProperty node;
    private static final javafx.scene.Node DEFAULT_NODE;
    private javafx.scene.Node cachedNode;
    private javafx.beans.property.ObjectProperty duration;
    private static final javafx.util.Duration DEFAULT_DURATION;
    private javafx.beans.property.DoubleProperty fromValue;
    private static final double DEFAULT_FROM_VALUE = NaN;
    private javafx.beans.property.DoubleProperty toValue;
    private static final double DEFAULT_TO_VALUE = NaN;
    private javafx.beans.property.DoubleProperty byValue;
    private static final double DEFAULT_BY_VALUE = 0.0;

    // ========== МЕТОДЫ ==========

    public final void setNode(javafx.scene.Node arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.animation.FadeTransition.nodeProperty, javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.animation.FadeTransition.node
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.Node getNode() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.animation.FadeTransition.node, javafx.animation.FadeTransition.DEFAULT_NODE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty nodeProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "node"
        // Вызовы методов: javafx.beans.property.SimpleObjectProperty.<init>
        // Доступ к полям: javafx.animation.FadeTransition.node, javafx.animation.FadeTransition.DEFAULT_NODE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setDuration(javafx.util.Duration arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.util.Duration.equals, javafx.animation.FadeTransition.durationProperty, javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.animation.FadeTransition.duration, javafx.animation.FadeTransition.DEFAULT_DURATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.util.Duration getDuration() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.animation.FadeTransition.duration, javafx.animation.FadeTransition.DEFAULT_DURATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty durationProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.animation.FadeTransition$1.<init>
        // Доступ к полям: javafx.animation.FadeTransition.duration, javafx.animation.FadeTransition.DEFAULT_DURATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setFromValue(double arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Double.isNaN, javafx.animation.FadeTransition.fromValueProperty, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.animation.FadeTransition.fromValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getFromValue() {
        // Байткод инструкций: 11
        // Числовые константы: NaN
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.animation.FadeTransition.fromValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty fromValueProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "fromValue"
        // Числовые константы: NaN
        // Вызовы методов: javafx.beans.property.SimpleDoubleProperty.<init>
        // Доступ к полям: javafx.animation.FadeTransition.fromValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setToValue(double arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Double.isNaN, javafx.animation.FadeTransition.toValueProperty, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.animation.FadeTransition.toValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getToValue() {
        // Байткод инструкций: 11
        // Числовые константы: NaN
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.animation.FadeTransition.toValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty toValueProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "toValue"
        // Числовые константы: NaN
        // Вызовы методов: javafx.beans.property.SimpleDoubleProperty.<init>
        // Доступ к полям: javafx.animation.FadeTransition.toValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setByValue(double arg0) {
        // Байткод инструкций: 17
        // Числовые константы: 1.0E-12
        // Вызовы методов: java.lang.Math.abs, javafx.animation.FadeTransition.byValueProperty, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.animation.FadeTransition.byValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getByValue() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.animation.FadeTransition.byValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty byValueProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "byValue"
        // Вызовы методов: javafx.beans.property.SimpleDoubleProperty.<init>
        // Доступ к полям: javafx.animation.FadeTransition.byValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public FadeTransition(javafx.util.Duration arg0, javafx.scene.Node arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.animation.Transition.<init>, javafx.animation.FadeTransition.setDuration, javafx.animation.FadeTransition.setNode, javafx.animation.FadeTransition.setCycleDuration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FadeTransition(javafx.util.Duration arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.animation.FadeTransition.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FadeTransition() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.animation.FadeTransition.<init>
        // Доступ к полям: javafx.animation.FadeTransition.DEFAULT_DURATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void interpolate(double arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Math.min, java.lang.Math.max, javafx.scene.Node.setOpacity
        // Доступ к полям: javafx.animation.FadeTransition.start, javafx.animation.FadeTransition.delta, javafx.animation.FadeTransition.cachedNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private javafx.scene.Node getTargetNode() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.animation.FadeTransition.getNode, javafx.animation.FadeTransition.getParentTargetNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean startable(boolean arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: javafx.animation.Transition.startable, javafx.animation.FadeTransition.getTargetNode
        // Доступ к полям: javafx.animation.FadeTransition.cachedNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void sync(boolean arg0) {
        // Байткод инструкций: 80
        // Вызовы методов: javafx.animation.Transition.sync, javafx.animation.FadeTransition.getTargetNode, javafx.animation.FadeTransition.getFromValue, javafx.animation.FadeTransition.getToValue, java.lang.Double.isNaN и другие...
        // Доступ к полям: javafx.animation.FadeTransition.cachedNode, javafx.animation.FadeTransition.start, javafx.animation.FadeTransition.delta
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
