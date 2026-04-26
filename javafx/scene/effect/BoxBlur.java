package javafx.scene.effect;

// Декомпилировано с демаппингом из: javafx/scene/effect/BoxBlur.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class BoxBlur extends javafx.scene.effect.Effect {

    // ========== ПОЛЯ ==========
    private javafx.beans.property.ObjectProperty input;
    private javafx.beans.property.DoubleProperty width;
    private javafx.beans.property.DoubleProperty height;
    private javafx.beans.property.IntegerProperty iterations;

    // ========== МЕТОДЫ ==========

    public BoxBlur() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.effect.Effect.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BoxBlur(double arg0, double arg1, int arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.effect.Effect.<init>, javafx.scene.effect.BoxBlur.setWidth, javafx.scene.effect.BoxBlur.setHeight, javafx.scene.effect.BoxBlur.setIterations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.scenario.effect.BoxBlur createPeer() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.BoxBlur.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setInput(javafx.scene.effect.Effect arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.BoxBlur.inputProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.effect.Effect getInput() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.effect.BoxBlur.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty inputProperty() {
        // Байткод инструкций: 14
        // Строковые константы: "input"
        // Вызовы методов: javafx.scene.effect.Effect$EffectInputProperty.<init>
        // Доступ к полям: javafx.scene.effect.BoxBlur.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean checkChainContains(javafx.scene.effect.Effect arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.scene.effect.BoxBlur.getInput, javafx.scene.effect.Effect.checkChainContains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void setWidth(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.BoxBlur.widthProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getWidth() {
        // Байткод инструкций: 11
        // Числовые константы: 5.0
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.effect.BoxBlur.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty widthProperty() {
        // Байткод инструкций: 14
        // Числовые константы: 5.0
        // Вызовы методов: javafx.scene.effect.BoxBlur$1.<init>
        // Доступ к полям: javafx.scene.effect.BoxBlur.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setHeight(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.BoxBlur.heightProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getHeight() {
        // Байткод инструкций: 11
        // Числовые константы: 5.0
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.effect.BoxBlur.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty heightProperty() {
        // Байткод инструкций: 14
        // Числовые константы: 5.0
        // Вызовы методов: javafx.scene.effect.BoxBlur$2.<init>
        // Доступ к полям: javafx.scene.effect.BoxBlur.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setIterations(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.BoxBlur.iterationsProperty, javafx.beans.property.IntegerProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int getIterations() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.IntegerProperty.get
        // Доступ к полям: javafx.scene.effect.BoxBlur.iterations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final javafx.beans.property.IntegerProperty iterationsProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.effect.BoxBlur$3.<init>
        // Доступ к полям: javafx.scene.effect.BoxBlur.iterations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int getClampedWidth() {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.scene.effect.BoxBlur.getWidth, com.sun.javafx.util.Utils.clamp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getClampedHeight() {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.scene.effect.BoxBlur.getHeight, com.sun.javafx.util.Utils.clamp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getClampedIterations() {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.effect.BoxBlur.getIterations, com.sun.javafx.util.Utils.clamp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void update() {
        // Байткод инструкций: 35
        // Вызовы методов: javafx.scene.effect.BoxBlur.getInput, javafx.scene.effect.Effect.sync, javafx.scene.effect.BoxBlur.getPeer, javafx.scene.effect.Effect.getPeer, com.sun.scenario.effect.BoxBlur.setInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.javafx.geom.BaseBounds getBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1, javafx.scene.Node arg2, com.sun.javafx.scene.BoundsAccessor arg3) {
        // Байткод инструкций: 35
        // Вызовы методов: javafx.scene.effect.BoxBlur.getInput, javafx.scene.effect.BoxBlur.getInputBounds, javafx.scene.effect.BoxBlur.getClampedIterations, javafx.scene.effect.BoxBlur.getClampedWidth, javafx.scene.effect.BoxBlur.getKernelSize
        // Доступ к полям: com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    javafx.scene.effect.Effect copy() {
        // Байткод инструкций: 16
        // Вызовы методов: javafx.scene.effect.BoxBlur.getWidth, javafx.scene.effect.BoxBlur.getHeight, javafx.scene.effect.BoxBlur.getIterations, javafx.scene.effect.BoxBlur.<init>, javafx.scene.effect.BoxBlur.getInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.scenario.effect.Effect createPeer() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.effect.BoxBlur.createPeer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
