package com.sun.scenario.effect;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/Offset.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class Offset extends com.sun.scenario.effect.Effect {

    // ========== ПОЛЯ ==========
    private int xoff;
    private int yoff;

    // ========== МЕТОДЫ ==========

    public Offset(int arg0, int arg1, com.sun.scenario.effect.Effect arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.scenario.effect.Effect.<init>
        // Доступ к полям: com.sun.scenario.effect.Offset.xoff, com.sun.scenario.effect.Offset.yoff
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final com.sun.scenario.effect.Effect getInput() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.Offset.getInputs, java.util.List.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setInput(com.sun.scenario.effect.Effect arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.Offset.setInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getX() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.Offset.xoff
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setX(int arg0) {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.scenario.effect.Offset.xoff
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getY() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.Offset.yoff
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setY(int arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: com.sun.scenario.effect.Offset.yoff
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.sun.javafx.geom.transform.BaseTransform getOffsetTransform(com.sun.javafx.geom.transform.BaseTransform arg0, double arg1, double arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.isIdentity, com.sun.javafx.geom.transform.Translate2D.getInstance, com.sun.javafx.geom.transform.BaseTransform.copy, com.sun.javafx.geom.transform.BaseTransform.deriveWithTranslation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.BaseBounds getBounds(com.sun.javafx.geom.transform.BaseTransform arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.scenario.effect.Offset.getOffsetTransform, com.sun.scenario.effect.Offset.getDefaultedInput, com.sun.scenario.effect.Effect.getBounds
        // Доступ к полям: com.sun.scenario.effect.Offset.xoff, com.sun.scenario.effect.Offset.yoff
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.ImageData filter(com.sun.scenario.effect.FilterContext arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.javafx.geom.Rectangle arg2, java.lang.Object arg3, com.sun.scenario.effect.Effect arg4) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.scenario.effect.Offset.getOffsetTransform, com.sun.scenario.effect.Offset.getDefaultedInput, com.sun.scenario.effect.Effect.filter
        // Доступ к полям: com.sun.scenario.effect.Offset.xoff, com.sun.scenario.effect.Offset.yoff
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Point2D transform(com.sun.javafx.geom.Point2D arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: com.sun.scenario.effect.Offset.getDefaultedInput, com.sun.scenario.effect.Effect.transform, com.sun.javafx.geom.Point2D.<init>
        // Доступ к полям: com.sun.javafx.geom.Point2D.x, com.sun.scenario.effect.Offset.xoff, com.sun.javafx.geom.Point2D.y, com.sun.scenario.effect.Offset.yoff
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Point2D untransform(com.sun.javafx.geom.Point2D arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: com.sun.javafx.geom.Point2D.<init>, com.sun.scenario.effect.Offset.getDefaultedInput, com.sun.scenario.effect.Effect.untransform
        // Доступ к полям: com.sun.javafx.geom.Point2D.x, com.sun.scenario.effect.Offset.xoff, com.sun.javafx.geom.Point2D.y, com.sun.scenario.effect.Offset.yoff
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.Effect$AccelType getAccelType(com.sun.scenario.effect.FilterContext arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.scenario.effect.Offset.getInputs, java.util.List.get, com.sun.scenario.effect.Effect.getAccelType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean reducesOpaquePixels() {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.scenario.effect.Offset.getX, com.sun.scenario.effect.Offset.getY, com.sun.scenario.effect.Offset.getInput, com.sun.scenario.effect.Effect.reducesOpaquePixels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.javafx.geom.DirtyRegionContainer getDirtyRegions(com.sun.scenario.effect.Effect arg0, com.sun.javafx.geom.DirtyRegionPool arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: com.sun.scenario.effect.Offset.getDefaultedInput, com.sun.scenario.effect.Effect.getDirtyRegions, com.sun.javafx.geom.DirtyRegionContainer.size, com.sun.javafx.geom.DirtyRegionContainer.getDirtyRegion, com.sun.javafx.geom.RectBounds.translate
        // Доступ к полям: com.sun.scenario.effect.Offset.xoff, com.sun.scenario.effect.Offset.yoff
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
