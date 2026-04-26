package com.sun.scenario.effect.impl.prism;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/impl/prism/PrDrawable.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class PrDrawable extends com.sun.scenario.effect.impl.prism.PrTexture implements com.sun.scenario.effect.impl.PoolFilterable {

    // ========== ПОЛЯ ==========
    private java.lang.ref.WeakReference pool;

    // ========== МЕТОДЫ ==========

    public static com.sun.scenario.effect.impl.prism.PrDrawable create(com.sun.scenario.effect.FilterContext arg0, com.sun.prism.RTTexture arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.impl.Renderer.getRenderer, com.sun.scenario.effect.impl.prism.PrRenderer.createDrawable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected PrDrawable(com.sun.prism.RTTexture arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.impl.prism.PrTexture.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setImagePool(com.sun.scenario.effect.impl.ImagePool arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.ref.WeakReference.<init>
        // Доступ к полям: com.sun.scenario.effect.impl.prism.PrDrawable.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.scenario.effect.impl.ImagePool getImagePool() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.ref.WeakReference.get
        // Доступ к полям: com.sun.scenario.effect.impl.prism.PrDrawable.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float getPixelScale() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public int getMaxContentWidth() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.impl.prism.PrDrawable.getTextureObject, com.sun.prism.RTTexture.getMaxContentWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMaxContentHeight() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.impl.prism.PrDrawable.getTextureObject, com.sun.prism.RTTexture.getMaxContentHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setContentWidth(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.impl.prism.PrDrawable.getTextureObject, com.sun.prism.RTTexture.setContentWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setContentHeight(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.impl.prism.PrDrawable.getTextureObject, com.sun.prism.RTTexture.setContentHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract com.sun.prism.Graphics createGraphics();

    public void clear() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.impl.prism.PrDrawable.createGraphics, com.sun.prism.Graphics.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
