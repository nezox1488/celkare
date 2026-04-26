package javafx.scene.effect;

// Декомпилировано с демаппингом из: javafx/scene/effect/Blend.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class Blend extends javafx.scene.effect.Effect {

    // ========== ПОЛЯ ==========
    private javafx.beans.property.ObjectProperty mode;
    private javafx.beans.property.DoubleProperty opacity;
    private javafx.beans.property.ObjectProperty bottomInput;
    private javafx.beans.property.ObjectProperty topInput;

    // ========== МЕТОДЫ ==========

    private static com.sun.scenario.effect.Blend$Mode toPGMode(javafx.scene.effect.BlendMode arg0) {
        // Байткод инструкций: 112
        // Строковые константы: "Unrecognized blend mode: {mode..."
        // Вызовы методов: java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.sun.scenario.effect.Blend$Mode.SRC_OVER, javafx.scene.effect.BlendMode.SRC_OVER, javafx.scene.effect.BlendMode.SRC_ATOP, com.sun.scenario.effect.Blend$Mode.SRC_ATOP, javafx.scene.effect.BlendMode.ADD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.sun.scenario.effect.Blend$Mode getToolkitMode(javafx.scene.effect.BlendMode arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.effect.Blend.toPGMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public Blend() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.effect.Effect.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Blend(javafx.scene.effect.BlendMode arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.effect.Effect.<init>, javafx.scene.effect.Blend.setMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Blend(javafx.scene.effect.BlendMode arg0, javafx.scene.effect.Effect arg1, javafx.scene.effect.Effect arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.effect.Effect.<init>, javafx.scene.effect.Blend.setMode, javafx.scene.effect.Blend.setBottomInput, javafx.scene.effect.Blend.setTopInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.scenario.effect.Blend createPeer() {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.effect.Blend.toPGMode, com.sun.scenario.effect.Blend.<init>
        // Доступ к полям: javafx.scene.effect.BlendMode.SRC_OVER, com.sun.scenario.effect.Effect.DefaultInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setMode(javafx.scene.effect.BlendMode arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.Blend.modeProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.effect.BlendMode getMode() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.effect.Blend.mode, javafx.scene.effect.BlendMode.SRC_OVER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty modeProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.effect.Blend$1.<init>
        // Доступ к полям: javafx.scene.effect.Blend.mode, javafx.scene.effect.BlendMode.SRC_OVER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOpacity(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.Blend.opacityProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getOpacity() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.effect.Blend.opacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty opacityProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.effect.Blend$2.<init>
        // Доступ к полям: javafx.scene.effect.Blend.opacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setBottomInput(javafx.scene.effect.Effect arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.Blend.bottomInputProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.effect.Effect getBottomInput() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.effect.Blend.bottomInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty bottomInputProperty() {
        // Байткод инструкций: 14
        // Строковые константы: "bottomInput"
        // Вызовы методов: javafx.scene.effect.Effect$EffectInputProperty.<init>
        // Доступ к полям: javafx.scene.effect.Blend.bottomInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setTopInput(javafx.scene.effect.Effect arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.Blend.topInputProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.effect.Effect getTopInput() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.effect.Blend.topInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty topInputProperty() {
        // Байткод инструкций: 14
        // Строковые константы: "topInput"
        // Вызовы методов: javafx.scene.effect.Effect$EffectInputProperty.<init>
        // Доступ к полям: javafx.scene.effect.Blend.topInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean checkChainContains(javafx.scene.effect.Effect arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: javafx.scene.effect.Blend.getTopInput, javafx.scene.effect.Blend.getBottomInput, javafx.scene.effect.Effect.checkChainContains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void update() {
        // Байткод инструкций: 54
        // Вызовы методов: javafx.scene.effect.Blend.getBottomInput, javafx.scene.effect.Blend.getTopInput, javafx.scene.effect.Effect.sync, javafx.scene.effect.Blend.getPeer, javafx.scene.effect.Effect.getPeer и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.javafx.geom.BaseBounds getBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1, javafx.scene.Node arg2, com.sun.javafx.scene.BoundsAccessor arg3) {
        // Байткод инструкций: 30
        // Вызовы методов: com.sun.javafx.geom.RectBounds.<init>, javafx.scene.effect.Blend.getBottomInput, javafx.scene.effect.Blend.getInputBounds, javafx.scene.effect.Blend.getTopInput, com.sun.javafx.geom.BaseBounds.deriveWithUnion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    javafx.scene.effect.Effect copy() {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.scene.effect.Blend.getMode, javafx.scene.effect.Blend.getBottomInput, javafx.scene.effect.Blend.getTopInput, javafx.scene.effect.Blend.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.scenario.effect.Effect createPeer() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.effect.Blend.createPeer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
