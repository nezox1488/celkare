package com.sun.scenario.effect.impl.prism;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/impl/prism/PrFilterContext.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class PrFilterContext extends com.sun.scenario.effect.FilterContext {

    // ========== ПОЛЯ ==========
    private static com.sun.glass.ui.Screen defaultScreen;
    private static final java.util.Map ctxMap;
    private static com.sun.scenario.effect.impl.prism.PrFilterContext printerFilterContext;
    private com.sun.scenario.effect.impl.prism.PrFilterContext swinstance;
    private boolean forceSW;

    // ========== МЕТОДЫ ==========

    public static com.sun.scenario.effect.impl.prism.PrFilterContext getPrinterContext(java.lang.Object arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.scenario.effect.impl.prism.PrFilterContext.<init>
        // Доступ к полям: com.sun.scenario.effect.impl.prism.PrFilterContext.printerFilterContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private PrFilterContext(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.FilterContext.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.sun.scenario.effect.impl.prism.PrFilterContext getInstance(com.sun.glass.ui.Screen arg0) {
        // Байткод инструкций: 28
        // Строковые константы: "Screen must be non-null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.util.Map.get, com.sun.scenario.effect.impl.prism.PrFilterContext.<init>, java.util.Map.put
        // Доступ к полям: com.sun.scenario.effect.impl.prism.PrFilterContext.ctxMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.scenario.effect.impl.prism.PrFilterContext getDefaultInstance() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.glass.ui.Screen.getMainScreen, com.sun.scenario.effect.impl.prism.PrFilterContext.getInstance
        // Доступ к полям: com.sun.scenario.effect.impl.prism.PrFilterContext.defaultScreen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.impl.prism.PrFilterContext getSoftwareInstance() {
        // Байткод инструкций: 26
        // Вызовы методов: com.sun.scenario.effect.impl.prism.PrFilterContext.getReferent, com.sun.scenario.effect.impl.prism.PrFilterContext.<init>
        // Доступ к полям: com.sun.scenario.effect.impl.prism.PrFilterContext.swinstance, com.sun.scenario.effect.impl.prism.PrFilterContext.forceSW
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isForceSoftware() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.impl.prism.PrFilterContext.forceSW
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static int hashCode(boolean arg0) {
        // Байткод инструкций: 8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int hashCode() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.scenario.effect.impl.prism.PrFilterContext.getReferent, java.lang.Object.hashCode, com.sun.scenario.effect.impl.prism.PrFilterContext.hashCode
        // Доступ к полям: com.sun.scenario.effect.impl.prism.PrFilterContext.forceSW
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: com.sun.scenario.effect.impl.prism.PrFilterContext.getReferent, java.lang.Object.equals
        // Доступ к полям: com.sun.scenario.effect.impl.prism.PrFilterContext.forceSW
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
