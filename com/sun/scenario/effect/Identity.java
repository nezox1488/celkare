package com.sun.scenario.effect;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/Identity.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class Identity extends com.sun.scenario.effect.Effect {

    // ========== ПОЛЯ ==========
    private com.sun.scenario.effect.Filterable src;
    private com.sun.javafx.geom.Point2D loc;
    private final java.util.Map datacache;

    // ========== МЕТОДЫ ==========

    public Identity(com.sun.scenario.effect.Filterable arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.scenario.effect.Effect.<init>, com.sun.javafx.geom.Point2D.<init>, java.util.HashMap.<init>
        // Доступ к полям: com.sun.scenario.effect.Identity.loc, com.sun.scenario.effect.Identity.datacache, com.sun.scenario.effect.Identity.src
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final com.sun.scenario.effect.Filterable getSource() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.Identity.src
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setSource(com.sun.scenario.effect.Filterable arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.scenario.effect.Identity.clearCache
        // Доступ к полям: com.sun.scenario.effect.Identity.src
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final com.sun.javafx.geom.Point2D getLocation() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.Identity.loc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setLocation(com.sun.javafx.geom.Point2D arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "Location must be non-null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.sun.javafx.geom.Point2D.setLocation
        // Доступ к полям: com.sun.scenario.effect.Identity.loc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.BaseBounds getBounds(com.sun.javafx.geom.transform.BaseTransform arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 58
        // Вызовы методов: com.sun.javafx.geom.RectBounds.<init>, com.sun.scenario.effect.Filterable.getPhysicalWidth, com.sun.scenario.effect.Filterable.getPixelScale, com.sun.scenario.effect.Filterable.getPhysicalHeight, com.sun.javafx.geom.transform.BaseTransform.isIdentity и другие...
        // Доступ к полям: com.sun.scenario.effect.Identity.src, com.sun.scenario.effect.Identity.loc, com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.ImageData filter(com.sun.scenario.effect.FilterContext arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.javafx.geom.Rectangle arg2, java.lang.Object arg3, com.sun.scenario.effect.Effect arg4) {
        // Байткод инструкций: 95
        // Вызовы методов: java.util.Map.get, com.sun.scenario.effect.ImageData.addref, com.sun.scenario.effect.ImageData.setReusable, java.util.Map.remove, com.sun.scenario.effect.ImageData.unref и другие...
        // Доступ к полям: com.sun.scenario.effect.Identity.datacache, com.sun.scenario.effect.Identity.src, com.sun.scenario.effect.Identity.loc, com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.Effect$AccelType getAccelType(com.sun.scenario.effect.FilterContext arg0) {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.scenario.effect.Effect$AccelType.INTRINSIC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void clearCache() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Map.clear
        // Доступ к полям: com.sun.scenario.effect.Identity.datacache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean reducesOpaquePixels() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.javafx.geom.DirtyRegionContainer getDirtyRegions(com.sun.scenario.effect.Effect arg0, com.sun.javafx.geom.DirtyRegionPool arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.geom.DirtyRegionPool.checkOut, com.sun.javafx.geom.DirtyRegionContainer.reset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
