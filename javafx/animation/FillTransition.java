package javafx.animation;

// Декомпилировано с демаппингом из: javafx/animation/FillTransition.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class FillTransition extends javafx.animation.Transition {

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
        // Вызовы методов: javafx.animation.FillTransition.shapeProperty, javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.animation.FillTransition.shape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.shape.Shape getShape() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.animation.FillTransition.shape, javafx.animation.FillTransition.DEFAULT_SHAPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty shapeProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "shape"
        // Вызовы методов: javafx.beans.property.SimpleObjectProperty.<init>
        // Доступ к полям: javafx.animation.FillTransition.shape, javafx.animation.FillTransition.DEFAULT_SHAPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setDuration(javafx.util.Duration arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.util.Duration.equals, javafx.animation.FillTransition.durationProperty, javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.animation.FillTransition.duration, javafx.animation.FillTransition.DEFAULT_DURATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.util.Duration getDuration() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.animation.FillTransition.duration, javafx.animation.FillTransition.DEFAULT_DURATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty durationProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.animation.FillTransition$1.<init>
        // Доступ к полям: javafx.animation.FillTransition.duration, javafx.animation.FillTransition.DEFAULT_DURATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setFromValue(javafx.scene.paint.Color arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.animation.FillTransition.fromValueProperty, javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.animation.FillTransition.fromValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.paint.Color getFromValue() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.animation.FillTransition.fromValue, javafx.animation.FillTransition.DEFAULT_FROM_VALUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty fromValueProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "fromValue"
        // Вызовы методов: javafx.beans.property.SimpleObjectProperty.<init>
        // Доступ к полям: javafx.animation.FillTransition.fromValue, javafx.animation.FillTransition.DEFAULT_FROM_VALUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setToValue(javafx.scene.paint.Color arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.animation.FillTransition.toValueProperty, javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.animation.FillTransition.toValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.paint.Color getToValue() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.animation.FillTransition.toValue, javafx.animation.FillTransition.DEFAULT_TO_VALUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty toValueProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "toValue"
        // Вызовы методов: javafx.beans.property.SimpleObjectProperty.<init>
        // Доступ к полям: javafx.animation.FillTransition.toValue, javafx.animation.FillTransition.DEFAULT_TO_VALUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public FillTransition(javafx.util.Duration arg0, javafx.scene.shape.Shape arg1, javafx.scene.paint.Color arg2, javafx.scene.paint.Color arg3) {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.animation.Transition.<init>, javafx.animation.FillTransition.setDuration, javafx.animation.FillTransition.setShape, javafx.animation.FillTransition.setFromValue, javafx.animation.FillTransition.setToValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FillTransition(javafx.util.Duration arg0, javafx.scene.paint.Color arg1, javafx.scene.paint.Color arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.animation.FillTransition.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FillTransition(javafx.util.Duration arg0, javafx.scene.shape.Shape arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.animation.FillTransition.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FillTransition(javafx.util.Duration arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.animation.FillTransition.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FillTransition() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.animation.FillTransition.<init>
        // Доступ к полям: javafx.animation.FillTransition.DEFAULT_DURATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void interpolate(double arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.paint.Color.interpolate, javafx.scene.shape.Shape.setFill
        // Доступ к полям: javafx.animation.FillTransition.start, javafx.animation.FillTransition.end, javafx.animation.FillTransition.cachedShape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private javafx.scene.shape.Shape getTargetShape() {
        // Байткод инструкций: 17
        // Вызовы методов: javafx.animation.FillTransition.getShape, javafx.animation.FillTransition.getParentTargetNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean startable(boolean arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: javafx.animation.Transition.startable, javafx.animation.FillTransition.getTargetShape, javafx.animation.FillTransition.getFromValue, javafx.scene.shape.Shape.getFill, javafx.animation.FillTransition.getToValue
        // Доступ к полям: javafx.animation.FillTransition.cachedShape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void sync(boolean arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: javafx.animation.Transition.sync, javafx.animation.FillTransition.getTargetShape, javafx.animation.FillTransition.getFromValue, javafx.scene.shape.Shape.getFill, javafx.animation.FillTransition.getToValue
        // Доступ к полям: javafx.animation.FillTransition.cachedShape, javafx.animation.FillTransition.start, javafx.animation.FillTransition.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
