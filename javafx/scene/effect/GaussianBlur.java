package javafx.scene.effect;

// Декомпилировано с демаппингом из: javafx/scene/effect/GaussianBlur.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class GaussianBlur extends javafx.scene.effect.Effect {

    // ========== ПОЛЯ ==========
    private javafx.beans.property.ObjectProperty input;
    private javafx.beans.property.DoubleProperty radius;

    // ========== МЕТОДЫ ==========

    public GaussianBlur() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.effect.Effect.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public GaussianBlur(double arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.effect.Effect.<init>, javafx.scene.effect.GaussianBlur.setRadius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.scenario.effect.GaussianBlur createPeer() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.GaussianBlur.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setInput(javafx.scene.effect.Effect arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.GaussianBlur.inputProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.effect.Effect getInput() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.effect.GaussianBlur.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty inputProperty() {
        // Байткод инструкций: 14
        // Строковые константы: "input"
        // Вызовы методов: javafx.scene.effect.Effect$EffectInputProperty.<init>
        // Доступ к полям: javafx.scene.effect.GaussianBlur.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean checkChainContains(javafx.scene.effect.Effect arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.scene.effect.GaussianBlur.getInput, javafx.scene.effect.Effect.checkChainContains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void setRadius(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.GaussianBlur.radiusProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getRadius() {
        // Байткод инструкций: 11
        // Числовые константы: 10.0
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.effect.GaussianBlur.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty radiusProperty() {
        // Байткод инструкций: 14
        // Числовые константы: 10.0
        // Вызовы методов: javafx.scene.effect.GaussianBlur$1.<init>
        // Доступ к полям: javafx.scene.effect.GaussianBlur.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private float getClampedRadius() {
        // Байткод инструкций: 7
        // Числовые константы: 63.0
        // Вызовы методов: javafx.scene.effect.GaussianBlur.getRadius, com.sun.javafx.util.Utils.clamp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    void update() {
        // Байткод инструкций: 27
        // Вызовы методов: javafx.scene.effect.GaussianBlur.getInput, javafx.scene.effect.Effect.sync, javafx.scene.effect.GaussianBlur.getPeer, javafx.scene.effect.GaussianBlur.getClampedRadius, com.sun.scenario.effect.GaussianBlur.setRadius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.javafx.geom.BaseBounds getBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1, javafx.scene.Node arg2, com.sun.javafx.scene.BoundsAccessor arg3) {
        // Байткод инструкций: 21
        // Вызовы методов: javafx.scene.effect.GaussianBlur.getInput, javafx.scene.effect.GaussianBlur.getInputBounds, javafx.scene.effect.GaussianBlur.getClampedRadius, com.sun.javafx.geom.BaseBounds.deriveWithPadding, javafx.scene.effect.GaussianBlur.transformBounds
        // Доступ к полям: com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    javafx.scene.effect.Effect copy() {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.effect.GaussianBlur.getRadius, javafx.scene.effect.GaussianBlur.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.scenario.effect.Effect createPeer() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.effect.GaussianBlur.createPeer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
