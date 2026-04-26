package com.sun.scenario.effect.impl.prism.ps;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/impl/prism/ps/PPSDisplacementMapPeer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class PPSDisplacementMapPeer extends com.sun.scenario.effect.impl.prism.ps.PPSTwoSamplerPeer {

    // ========== МЕТОДЫ ==========

    public PPSDisplacementMapPeer(com.sun.scenario.effect.FilterContext arg0, com.sun.scenario.effect.impl.Renderer arg1, java.lang.String arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSTwoSamplerPeer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final com.sun.scenario.effect.DisplacementMap getEffect() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSTwoSamplerPeer.getEffect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private float[] getSampletx() {
        // Байткод инструкций: 27
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSDisplacementMapPeer.getEffect, com.sun.scenario.effect.DisplacementMap.getOffsetX, com.sun.scenario.effect.DisplacementMap.getOffsetY, com.sun.scenario.effect.DisplacementMap.getScaleX, com.sun.scenario.effect.DisplacementMap.getScaleY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private float[] getImagetx() {
        // Байткод инструкций: 69
        // Числовые константы: 0.5
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSDisplacementMapPeer.getEffect, com.sun.scenario.effect.DisplacementMap.getWrap, com.sun.scenario.effect.impl.prism.ps.PPSDisplacementMapPeer.getInputNativeBounds, com.sun.scenario.effect.impl.prism.ps.PPSDisplacementMapPeer.getInputBounds и другие...
        // Доступ к полям: com.sun.javafx.geom.Rectangle.width, com.sun.javafx.geom.Rectangle.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private float getWrap() {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSDisplacementMapPeer.getEffect, com.sun.scenario.effect.DisplacementMap.getWrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    protected java.lang.Object getSamplerData(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSDisplacementMapPeer.getEffect, com.sun.scenario.effect.DisplacementMap.getMapData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getTextureCoordinates(int arg0, float[] arg1, float arg2, float arg3, float arg4, float arg5, com.sun.javafx.geom.Rectangle arg6, com.sun.javafx.geom.transform.BaseTransform arg7) {
        // Байткод инструкций: 18
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected boolean isSamplerLinear(int arg0) {
        // Байткод инструкций: 11
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected com.sun.prism.ps.Shader createShader() {
        // Байткод инструкций: 47
        // Строковые константы: "origImg", "mapImg", "imagetx" и еще 2
        // Вызовы методов: java.util.HashMap.<init>, java.lang.Integer.valueOf, java.util.HashMap.put, com.sun.scenario.effect.impl.prism.ps.PPSDisplacementMapPeer.getRenderer, com.sun.scenario.effect.impl.prism.ps.PPSDisplacementMapPeer.getShaderName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void updateShader(com.sun.prism.ps.Shader arg0) {
        // Байткод инструкций: 42
        // Строковые константы: "imagetx", "wrap", "sampletx"
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSDisplacementMapPeer.getImagetx, com.sun.prism.ps.Shader.setConstant, com.sun.scenario.effect.impl.prism.ps.PPSDisplacementMapPeer.getWrap, com.sun.scenario.effect.impl.prism.ps.PPSDisplacementMapPeer.getSampletx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.sun.scenario.effect.Effect getEffect() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSDisplacementMapPeer.getEffect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
