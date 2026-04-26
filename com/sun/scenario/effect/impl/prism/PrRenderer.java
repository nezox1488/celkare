package com.sun.scenario.effect.impl.prism;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/impl/prism/PrRenderer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class PrRenderer extends com.sun.scenario.effect.impl.Renderer {

    // ========== ПОЛЯ ==========
    private static final java.util.Set INTRINSIC_PEER_NAMES;

    // ========== МЕТОДЫ ==========

    protected PrRenderer() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.scenario.effect.impl.Renderer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract com.sun.scenario.effect.impl.prism.PrDrawable createDrawable(com.sun.prism.RTTexture arg0);

    public static com.sun.scenario.effect.impl.Renderer createRenderer(com.sun.scenario.effect.FilterContext arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: com.sun.scenario.effect.FilterContext.getReferent, com.sun.scenario.effect.impl.prism.PrFilterContext.isForceSoftware, com.sun.prism.GraphicsPipeline.getPipeline, com.sun.prism.GraphicsPipeline.supportsShaderModel, com.sun.scenario.effect.impl.prism.PrRenderer.createRenderer
        // Доступ к полям: com.sun.prism.GraphicsPipeline$ShaderModel.SM3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.sun.scenario.effect.impl.prism.PrRenderer createRenderer(com.sun.scenario.effect.FilterContext arg0, boolean arg1) {
        // Байткод инструкций: 38
        // Строковые константы: "com.sun.scenario.effect.impl.p...", "com.sun.scenario.effect.impl.p...", "createRenderer"
        // Вызовы методов: java.lang.Class.forName, java.lang.Class.getMethod, java.lang.reflect.Method.invoke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isIntrinsicPeer(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Set.contains
        // Доступ к полям: com.sun.scenario.effect.impl.prism.PrRenderer.INTRINSIC_PEER_NAMES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
