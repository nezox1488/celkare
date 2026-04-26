package com.sun.scenario.effect.impl.prism.ps;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/impl/prism/ps/PPSBlend_COLOR_DODGEPeer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class PPSBlend_COLOR_DODGEPeer extends com.sun.scenario.effect.impl.prism.ps.PPSTwoSamplerPeer {

    // ========== МЕТОДЫ ==========

    public PPSBlend_COLOR_DODGEPeer(com.sun.scenario.effect.FilterContext arg0, com.sun.scenario.effect.impl.Renderer arg1, java.lang.String arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSTwoSamplerPeer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final com.sun.scenario.effect.Blend getEffect() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSTwoSamplerPeer.getEffect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private float getOpacity() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSBlend_COLOR_DODGEPeer.getEffect, com.sun.scenario.effect.Blend.getOpacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    protected boolean isSamplerLinear(int arg0) {
        // Байткод инструкций: 5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected com.sun.prism.ps.Shader createShader() {
        // Байткод инструкций: 35
        // Строковые константы: "botImg", "topImg", "opacity"
        // Вызовы методов: java.util.HashMap.<init>, java.lang.Integer.valueOf, java.util.HashMap.put, com.sun.scenario.effect.impl.prism.ps.PPSBlend_COLOR_DODGEPeer.getRenderer, com.sun.scenario.effect.impl.prism.ps.PPSBlend_COLOR_DODGEPeer.getShaderName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void updateShader(com.sun.prism.ps.Shader arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "opacity"
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSBlend_COLOR_DODGEPeer.getOpacity, com.sun.prism.ps.Shader.setConstant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.sun.scenario.effect.Effect getEffect() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSBlend_COLOR_DODGEPeer.getEffect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
