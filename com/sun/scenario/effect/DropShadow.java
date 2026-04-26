package com.sun.scenario.effect;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/DropShadow.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class DropShadow extends com.sun.scenario.effect.DelegateEffect {

    // ========== ПОЛЯ ==========
    private com.sun.scenario.effect.AbstractShadow shadow;
    private final com.sun.scenario.effect.Offset offset;
    private final com.sun.scenario.effect.Merge merge;

    // ========== МЕТОДЫ ==========

    public DropShadow() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.DropShadow.<init>
        // Доступ к полям: com.sun.scenario.effect.DropShadow.DefaultInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DropShadow(com.sun.scenario.effect.Effect arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.DropShadow.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DropShadow(com.sun.scenario.effect.Effect arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 30
        // Числовые константы: 10.0
        // Вызовы методов: com.sun.scenario.effect.DelegateEffect.<init>, com.sun.scenario.effect.GaussianShadow.<init>, com.sun.scenario.effect.Offset.<init>, com.sun.scenario.effect.Merge.<init>
        // Доступ к полям: com.sun.scenario.effect.Color4f.BLACK, com.sun.scenario.effect.DropShadow.shadow, com.sun.scenario.effect.DropShadow.offset, com.sun.scenario.effect.DropShadow.merge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.scenario.effect.AbstractShadow$ShadowMode getShadowMode() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.AbstractShadow.getMode
        // Доступ к полям: com.sun.scenario.effect.DropShadow.shadow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setShadowMode(com.sun.scenario.effect.AbstractShadow$ShadowMode arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.scenario.effect.AbstractShadow.getMode, com.sun.scenario.effect.AbstractShadow.implFor, com.sun.scenario.effect.Offset.setInput
        // Доступ к полям: com.sun.scenario.effect.DropShadow.shadow, com.sun.scenario.effect.DropShadow.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.sun.scenario.effect.Effect getDelegate() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.DropShadow.merge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.sun.scenario.effect.Effect getShadowSourceInput() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.AbstractShadow.getInput
        // Доступ к полям: com.sun.scenario.effect.DropShadow.shadow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setShadowSourceInput(com.sun.scenario.effect.Effect arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.AbstractShadow.setInput
        // Доступ к полям: com.sun.scenario.effect.DropShadow.shadow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final com.sun.scenario.effect.Effect getContentInput() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.Merge.getTopInput
        // Доступ к полям: com.sun.scenario.effect.DropShadow.merge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setContentInput(com.sun.scenario.effect.Effect arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.Merge.setTopInput
        // Доступ к полям: com.sun.scenario.effect.DropShadow.merge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getRadius() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.AbstractShadow.getGaussianRadius
        // Доступ к полям: com.sun.scenario.effect.DropShadow.shadow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setRadius(float arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.scenario.effect.AbstractShadow.getGaussianRadius, com.sun.scenario.effect.AbstractShadow.setGaussianRadius
        // Доступ к полям: com.sun.scenario.effect.DropShadow.shadow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getGaussianRadius() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.AbstractShadow.getGaussianRadius
        // Доступ к полям: com.sun.scenario.effect.DropShadow.shadow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getGaussianWidth() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.AbstractShadow.getGaussianWidth
        // Доступ к полям: com.sun.scenario.effect.DropShadow.shadow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getGaussianHeight() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.AbstractShadow.getGaussianHeight
        // Доступ к полям: com.sun.scenario.effect.DropShadow.shadow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setGaussianRadius(float arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.DropShadow.setRadius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setGaussianWidth(float arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.scenario.effect.AbstractShadow.getGaussianWidth, com.sun.scenario.effect.AbstractShadow.setGaussianWidth
        // Доступ к полям: com.sun.scenario.effect.DropShadow.shadow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setGaussianHeight(float arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.scenario.effect.AbstractShadow.getGaussianHeight, com.sun.scenario.effect.AbstractShadow.setGaussianHeight
        // Доступ к полям: com.sun.scenario.effect.DropShadow.shadow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getSpread() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.AbstractShadow.getSpread
        // Доступ к полям: com.sun.scenario.effect.DropShadow.shadow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setSpread(float arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.scenario.effect.AbstractShadow.getSpread, com.sun.scenario.effect.AbstractShadow.setSpread
        // Доступ к полям: com.sun.scenario.effect.DropShadow.shadow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.scenario.effect.Color4f getColor() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.AbstractShadow.getColor
        // Доступ к полям: com.sun.scenario.effect.DropShadow.shadow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setColor(com.sun.scenario.effect.Color4f arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.scenario.effect.AbstractShadow.getColor, com.sun.scenario.effect.AbstractShadow.setColor
        // Доступ к полям: com.sun.scenario.effect.DropShadow.shadow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getOffsetX() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.Offset.getX
        // Доступ к полям: com.sun.scenario.effect.DropShadow.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setOffsetX(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.scenario.effect.Offset.getX, com.sun.scenario.effect.Offset.setX
        // Доступ к полям: com.sun.scenario.effect.DropShadow.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getOffsetY() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.Offset.getY
        // Доступ к полям: com.sun.scenario.effect.DropShadow.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setOffsetY(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.scenario.effect.Offset.getY, com.sun.scenario.effect.Offset.setY
        // Доступ к полям: com.sun.scenario.effect.DropShadow.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.scenario.effect.Effect$AccelType getAccelType(com.sun.scenario.effect.FilterContext arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.AbstractShadow.getAccelType
        // Доступ к полям: com.sun.scenario.effect.DropShadow.shadow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
