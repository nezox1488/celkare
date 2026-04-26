package com.sun.scenario.effect.impl.prism.ps;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/impl/prism/ps/PPSColorAdjustPeer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class PPSColorAdjustPeer extends com.sun.scenario.effect.impl.prism.ps.PPSOneSamplerPeer {

    // ========== МЕТОДЫ ==========

    public PPSColorAdjustPeer(com.sun.scenario.effect.FilterContext arg0, com.sun.scenario.effect.impl.Renderer arg1, java.lang.String arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSOneSamplerPeer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final com.sun.scenario.effect.ColorAdjust getEffect() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSOneSamplerPeer.getEffect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private float getHue() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSColorAdjustPeer.getEffect, com.sun.scenario.effect.ColorAdjust.getHue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private float getSaturation() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSColorAdjustPeer.getEffect, com.sun.scenario.effect.ColorAdjust.getSaturation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private float getBrightness() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSColorAdjustPeer.getEffect, com.sun.scenario.effect.ColorAdjust.getBrightness
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private float getContrast() {
        // Байткод инструкций: 17
        // Числовые константы: 3.0
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSColorAdjustPeer.getEffect, com.sun.scenario.effect.ColorAdjust.getContrast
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
        // Байткод инструкций: 47
        // Строковые константы: "baseImg", "saturation", "brightness" и еще 2
        // Вызовы методов: java.util.HashMap.<init>, java.lang.Integer.valueOf, java.util.HashMap.put, com.sun.scenario.effect.impl.prism.ps.PPSColorAdjustPeer.getRenderer, com.sun.scenario.effect.impl.prism.ps.PPSColorAdjustPeer.getShaderName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void updateShader(com.sun.prism.ps.Shader arg0) {
        // Байткод инструкций: 21
        // Строковые константы: "saturation", "brightness", "contrast" и еще 1
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSColorAdjustPeer.getSaturation, com.sun.prism.ps.Shader.setConstant, com.sun.scenario.effect.impl.prism.ps.PPSColorAdjustPeer.getBrightness, com.sun.scenario.effect.impl.prism.ps.PPSColorAdjustPeer.getContrast, com.sun.scenario.effect.impl.prism.ps.PPSColorAdjustPeer.getHue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.sun.scenario.effect.Effect getEffect() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSColorAdjustPeer.getEffect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
