package com.sun.scenario.effect;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/AbstractShadow.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class AbstractShadow extends com.sun.scenario.effect.LinearConvolveCoreEffect {

    // ========== МЕТОДЫ ==========

    public AbstractShadow(com.sun.scenario.effect.Effect arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.LinearConvolveCoreEffect.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract com.sun.scenario.effect.AbstractShadow$ShadowMode getMode();

    public abstract com.sun.scenario.effect.AbstractShadow implFor(com.sun.scenario.effect.AbstractShadow$ShadowMode arg0);

    public abstract float getGaussianRadius();

    public abstract void setGaussianRadius(float arg0);

    public abstract float getGaussianWidth();

    public abstract void setGaussianWidth(float arg0);

    public abstract float getGaussianHeight();

    public abstract void setGaussianHeight(float arg0);

    public abstract float getSpread();

    public abstract void setSpread(float arg0);

    public abstract com.sun.scenario.effect.Color4f getColor();

    public abstract void setColor(com.sun.scenario.effect.Color4f arg0);

    public abstract com.sun.scenario.effect.Effect getInput();

    public abstract void setInput(com.sun.scenario.effect.Effect arg0);

}
