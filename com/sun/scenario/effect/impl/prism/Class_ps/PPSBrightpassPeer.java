package com.sun.scenario.effect.impl.prism.ps;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/impl/prism/ps/PPSBrightpassPeer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class PPSBrightpassPeer extends com.sun.scenario.effect.impl.prism.ps.PPSOneSamplerPeer {

    // ========== МЕТОДЫ ==========

    public PPSBrightpassPeer(com.sun.scenario.effect.FilterContext arg0, com.sun.scenario.effect.impl.Renderer arg1, java.lang.String arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSOneSamplerPeer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final com.sun.scenario.effect.Brightpass getEffect() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSOneSamplerPeer.getEffect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private float getThreshold() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSBrightpassPeer.getEffect, com.sun.scenario.effect.Brightpass.getThreshold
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
        // Байткод инструкций: 29
        // Строковые константы: "baseImg", "threshold"
        // Вызовы методов: java.util.HashMap.<init>, java.lang.Integer.valueOf, java.util.HashMap.put, com.sun.scenario.effect.impl.prism.ps.PPSBrightpassPeer.getRenderer, com.sun.scenario.effect.impl.prism.ps.PPSBrightpassPeer.getShaderName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void updateShader(com.sun.prism.ps.Shader arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "threshold"
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSBrightpassPeer.getThreshold, com.sun.prism.ps.Shader.setConstant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.sun.scenario.effect.Effect getEffect() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSBrightpassPeer.getEffect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
