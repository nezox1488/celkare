package com.sun.scenario.effect.impl.prism;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/impl/prism/PrTexture.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class PrTexture implements com.sun.scenario.effect.LockableResource {

    // ========== ПОЛЯ ==========
    private final com.sun.prism.Texture tex;
    private final com.sun.javafx.geom.Rectangle bounds;

    // ========== МЕТОДЫ ==========

    public PrTexture(com.sun.prism.Texture arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "Texture must be non-null"
        // Вызовы методов: java.lang.Object.<init>, java.lang.IllegalArgumentException.<init>, com.sun.prism.Texture.getPhysicalWidth, com.sun.prism.Texture.getPhysicalHeight, com.sun.javafx.geom.Rectangle.<init>
        // Доступ к полям: com.sun.scenario.effect.impl.prism.PrTexture.tex, com.sun.scenario.effect.impl.prism.PrTexture.bounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void lock() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.prism.Texture.lock
        // Доступ к полям: com.sun.scenario.effect.impl.prism.PrTexture.tex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void unlock() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.prism.Texture.unlock
        // Доступ к полям: com.sun.scenario.effect.impl.prism.PrTexture.tex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isLost() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.Texture.isSurfaceLost
        // Доступ к полям: com.sun.scenario.effect.impl.prism.PrTexture.tex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.javafx.geom.Rectangle getNativeBounds() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.impl.prism.PrTexture.bounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.Texture getTextureObject() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.impl.prism.PrTexture.tex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
