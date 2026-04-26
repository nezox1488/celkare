package javafx.animation;

// Декомпилировано с демаппингом из: javafx/animation/StrokeTransition.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class StrokeTransition extends javafx.animation.Transition {

    // ========== ПОЛЯ ==========
    private javafx.scene.paint.Color start;
    private javafx.scene.paint.Color end;
    private javafx.beans.property.ObjectProperty shape;
    private static final javafx.scene.shape.Shape DEFAULT_SHAPE;
    private javafx.scene.shape.Shape cachedShape;
    private javafx.beans.property.ObjectProperty duration;
    private static final javafx.util.Duration DEFAULT_DURATION;
    private javafx.beans.property.ObjectProperty fromValue;
    private static final javafx.scene.paint.Color DEFAULT_FROM_VALUE;
    private javafx.beans.property.ObjectProperty toValue;
    private static final javafx.scene.paint.Color DEFAULT_TO_VALUE;

    // ========== МЕТОДЫ ==========

    public final void setShape(javafx.scene.shape.Shape arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.animation.StrokeTransition.shapeProperty, javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.animation.StrokeTransition.shape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.shape.Shape getShape() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.animation.StrokeTransition.shape, javafx.animation.StrokeTransition.DEFAULT_SHAPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty shapeProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "shape"
        // Вызовы методов: javafx.beans.property.SimpleObjectProperty.<init>
        // Доступ к полям: javafx.animation.StrokeTransition.shape, javafx.animation.StrokeTransition.DEFAULT_SHAPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setDuration(javafx.util.Duration arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.util.Duration.equals, javafx.animation.StrokeTransition.durationProperty, javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.animation.StrokeTransition.duration, javafx.animation.StrokeTransition.DEFAULT_DURATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.util.Duration getDuration() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.animation.StrokeTransition.duration, javafx.animation.StrokeTransition.DEFAULT_DURATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty durationProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.animation.StrokeTransition$1.<init>
        // Доступ к полям: javafx.animation.StrokeTransition.duration, javafx.animation.StrokeTransition.DEFAULT_DURATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setFromValue(javafx.scene.paint.Color arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.animation.StrokeTransition.fromValueProperty, javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.animation.StrokeTransition.fromValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.paint.Color getFromValue() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.animation.StrokeTransition.fromValue, javafx.animation.StrokeTransition.DEFAULT_FROM_VALUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty fromValueProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "fromValue"
        // Вызовы методов: javafx.beans.property.SimpleObjectProperty.<init>
        // Доступ к полям: javafx.animation.StrokeTransition.fromValue, javafx.animation.StrokeTransition.DEFAULT_FROM_VALUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setToValue(javafx.scene.paint.Color arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.animation.StrokeTransition.toValueProperty, javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.animation.StrokeTransition.toValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.paint.Color getToValue() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.animation.StrokeTransition.toValue, javafx.animation.StrokeTransition.DEFAULT_TO_VALUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty toValueProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "toValue"
        // Вызовы методов: javafx.beans.property.SimpleObjectProperty.<init>
        // Доступ к полям: javafx.animation.StrokeTransition.toValue, javafx.animation.StrokeTransition.DEFAULT_TO_VALUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public StrokeTransition(javafx.util.Duration arg0, javafx.scene.shape.Shape arg1, javafx.scene.paint.Color arg2, javafx.scene.paint.Color arg3) {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.animation.Transition.<init>, javafx.animation.StrokeTransition.setDuration, javafx.animation.StrokeTransition.setShape, javafx.animation.StrokeTransition.setFromValue, javafx.animation.StrokeTransition.setToValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StrokeTransition(javafx.util.Duration arg0, javafx.scene.paint.Color arg1, javafx.scene.paint.Color arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.animation.StrokeTransition.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StrokeTransition(javafx.util.Duration arg0, javafx.scene.shape.Shape arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.animation.StrokeTransition.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StrokeTransition(javafx.util.Duration arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.animation.StrokeTransition.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StrokeTransition() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.animation.StrokeTransition.<init>
        // Доступ к полям: javafx.animation.StrokeTransition.DEFAULT_DURATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void interpolate(double arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.paint.Color.interpolate, javafx.scene.shape.Shape.setStroke
        // Доступ к полям: javafx.animation.StrokeTransition.start, javafx.animation.StrokeTransition.end, javafx.animation.StrokeTransition.cachedShape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private javafx.scene.shape.Shape getTargetShape() {
        // Байткод инструкций: 17
        // Вызовы методов: javafx.animation.StrokeTransition.getShape, javafx.animation.StrokeTransition.getParentTargetNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean startable(boolean arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: javafx.animation.Transition.startable, javafx.animation.StrokeTransition.getTargetShape, javafx.animation.StrokeTransition.getFromValue, javafx.scene.shape.Shape.getStroke, javafx.animation.StrokeTransition.getToValue
        // Доступ к полям: javafx.animation.StrokeTransition.cachedShape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void sync(boolean arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: javafx.animation.Transition.sync, javafx.animation.StrokeTransition.getTargetShape, javafx.animation.StrokeTransition.getFromValue, javafx.scene.shape.Shape.getStroke, javafx.animation.StrokeTransition.getToValue
        // Доступ к полям: javafx.animation.StrokeTransition.cachedShape, javafx.animation.StrokeTransition.start, javafx.animation.StrokeTransition.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
