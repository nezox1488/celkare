package javafx.scene.effect;

// Декомпилировано с демаппингом из: javafx/scene/effect/MotionBlur.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class MotionBlur extends javafx.scene.effect.Effect {

    // ========== ПОЛЯ ==========
    private javafx.beans.property.ObjectProperty input;
    private javafx.beans.property.DoubleProperty radius;
    private javafx.beans.property.DoubleProperty angle;

    // ========== МЕТОДЫ ==========

    public MotionBlur() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.effect.Effect.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MotionBlur(double arg0, double arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.scene.effect.Effect.<init>, javafx.scene.effect.MotionBlur.setAngle, javafx.scene.effect.MotionBlur.setRadius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.scenario.effect.MotionBlur createPeer() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.MotionBlur.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setInput(javafx.scene.effect.Effect arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.MotionBlur.inputProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.effect.Effect getInput() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.effect.MotionBlur.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty inputProperty() {
        // Байткод инструкций: 14
        // Строковые константы: "input"
        // Вызовы методов: javafx.scene.effect.Effect$EffectInputProperty.<init>
        // Доступ к полям: javafx.scene.effect.MotionBlur.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean checkChainContains(javafx.scene.effect.Effect arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.scene.effect.MotionBlur.getInput, javafx.scene.effect.Effect.checkChainContains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void setRadius(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.MotionBlur.radiusProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getRadius() {
        // Байткод инструкций: 11
        // Числовые константы: 10.0
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.effect.MotionBlur.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty radiusProperty() {
        // Байткод инструкций: 14
        // Числовые константы: 10.0
        // Вызовы методов: javafx.scene.effect.MotionBlur$1.<init>
        // Доступ к полям: javafx.scene.effect.MotionBlur.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setAngle(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.MotionBlur.angleProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getAngle() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.effect.MotionBlur.angle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty angleProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.effect.MotionBlur$2.<init>
        // Доступ к полям: javafx.scene.effect.MotionBlur.angle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private float getClampedRadius() {
        // Байткод инструкций: 7
        // Числовые константы: 63.0
        // Вызовы методов: javafx.scene.effect.MotionBlur.getRadius, com.sun.javafx.util.Utils.clamp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    void update() {
        // Байткод инструкций: 33
        // Вызовы методов: javafx.scene.effect.MotionBlur.getInput, javafx.scene.effect.Effect.sync, javafx.scene.effect.MotionBlur.getPeer, javafx.scene.effect.Effect.getPeer, com.sun.scenario.effect.MotionBlur.setInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int getHPad() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.effect.MotionBlur.getAngle, java.lang.Math.toRadians, java.lang.Math.cos, java.lang.Math.abs, javafx.scene.effect.MotionBlur.getClampedRadius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getVPad() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.effect.MotionBlur.getAngle, java.lang.Math.toRadians, java.lang.Math.sin, java.lang.Math.abs, javafx.scene.effect.MotionBlur.getClampedRadius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    com.sun.javafx.geom.BaseBounds getBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1, javafx.scene.Node arg2, com.sun.javafx.scene.BoundsAccessor arg3) {
        // Байткод инструкций: 26
        // Вызовы методов: javafx.scene.effect.MotionBlur.getInput, javafx.scene.effect.MotionBlur.getInputBounds, javafx.scene.effect.MotionBlur.getHPad, javafx.scene.effect.MotionBlur.getVPad, com.sun.javafx.geom.BaseBounds.deriveWithPadding
        // Доступ к полям: com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    javafx.scene.effect.Effect copy() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.effect.MotionBlur.getAngle, javafx.scene.effect.MotionBlur.getRadius, javafx.scene.effect.MotionBlur.<init>, javafx.scene.effect.MotionBlur.getInput, javafx.scene.effect.MotionBlur.setInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.scenario.effect.Effect createPeer() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.effect.MotionBlur.createPeer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
