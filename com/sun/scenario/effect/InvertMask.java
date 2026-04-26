package com.sun.scenario.effect;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/InvertMask.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class InvertMask extends com.sun.scenario.effect.CoreEffect {

    // ========== ПОЛЯ ==========
    private int pad;
    private int xoff;
    private int yoff;

    // ========== МЕТОДЫ ==========

    public InvertMask() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.InvertMask.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public InvertMask(com.sun.scenario.effect.Effect arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.InvertMask.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public InvertMask(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.InvertMask.<init>
        // Доступ к полям: com.sun.scenario.effect.InvertMask.DefaultInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public InvertMask(int arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 10
        // Строковые константы: "InvertMask"
        // Вызовы методов: com.sun.scenario.effect.CoreEffect.<init>, com.sun.scenario.effect.InvertMask.setPad, com.sun.scenario.effect.InvertMask.updatePeerKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final com.sun.scenario.effect.Effect getInput() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.InvertMask.getInputs, java.util.List.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setInput(com.sun.scenario.effect.Effect arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.InvertMask.setInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getPad() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.InvertMask.pad
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setPad(int arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "Pad value must be non-negative"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.scenario.effect.InvertMask.pad
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getOffsetX() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.InvertMask.xoff
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setOffsetX(int arg0) {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.scenario.effect.InvertMask.xoff
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getOffsetY() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.InvertMask.yoff
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setOffsetY(int arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: com.sun.scenario.effect.InvertMask.yoff
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.BaseBounds getBounds(com.sun.javafx.geom.transform.BaseTransform arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: com.sun.scenario.effect.CoreEffect.getBounds, com.sun.javafx.geom.BaseBounds.getMinX, com.sun.javafx.geom.BaseBounds.getMinY, com.sun.javafx.geom.BaseBounds.getMaxX, com.sun.javafx.geom.BaseBounds.getMaxY
        // Доступ к полям: com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM, com.sun.scenario.effect.InvertMask.pad
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Rectangle getResultBounds(com.sun.javafx.geom.transform.BaseTransform arg0, com.sun.javafx.geom.Rectangle arg1, com.sun.scenario.effect.ImageData[] arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.scenario.effect.CoreEffect.getResultBounds, com.sun.javafx.geom.Rectangle.<init>, com.sun.javafx.geom.Rectangle.grow
        // Доступ к полям: com.sun.scenario.effect.InvertMask.pad
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.impl.state.RenderState getRenderState(com.sun.scenario.effect.FilterContext arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.javafx.geom.Rectangle arg2, java.lang.Object arg3, com.sun.scenario.effect.Effect arg4) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.InvertMask$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean reducesOpaquePixels() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.javafx.geom.DirtyRegionContainer getDirtyRegions(com.sun.scenario.effect.Effect arg0, com.sun.javafx.geom.DirtyRegionPool arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: com.sun.scenario.effect.InvertMask.getDefaultedInput, com.sun.scenario.effect.Effect.getDirtyRegions, com.sun.javafx.geom.DirtyRegionContainer.size, com.sun.javafx.geom.DirtyRegionContainer.getDirtyRegion, com.sun.javafx.geom.RectBounds.translate
        // Доступ к полям: com.sun.scenario.effect.InvertMask.xoff, com.sun.scenario.effect.InvertMask.yoff
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.Effect$AccelType getAccelType(com.sun.scenario.effect.FilterContext arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.CoreEffect.getAccelType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.ImageData filterImageDatas(com.sun.scenario.effect.FilterContext arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.javafx.geom.Rectangle arg2, com.sun.scenario.effect.impl.state.RenderState arg3, com.sun.scenario.effect.ImageData[] arg4) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.scenario.effect.CoreEffect.filterImageDatas
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
