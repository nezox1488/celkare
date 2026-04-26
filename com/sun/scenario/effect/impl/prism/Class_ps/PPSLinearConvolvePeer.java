package com.sun.scenario.effect.impl.prism.ps;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/impl/prism/ps/PPSLinearConvolvePeer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class PPSLinearConvolvePeer extends com.sun.scenario.effect.impl.prism.ps.PPSOneSamplerPeer {

    // ========== МЕТОДЫ ==========

    public PPSLinearConvolvePeer(com.sun.scenario.effect.FilterContext arg0, com.sun.scenario.effect.impl.Renderer arg1, java.lang.String arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSOneSamplerPeer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final com.sun.scenario.effect.Effect getEffect() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSOneSamplerPeer.getEffect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Rectangle getResultBounds(com.sun.javafx.geom.transform.BaseTransform arg0, com.sun.javafx.geom.Rectangle arg1, com.sun.scenario.effect.ImageData[] arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.scenario.effect.ImageData.getTransformedBounds, com.sun.scenario.effect.impl.prism.ps.PPSLinearConvolvePeer.getRenderState, com.sun.scenario.effect.impl.state.LinearConvolveRenderState.getPassResultBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int getCount() {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSLinearConvolvePeer.getRenderState, com.sun.scenario.effect.impl.state.LinearConvolveRenderState.getPassKernelSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private float[] getOffset() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSLinearConvolvePeer.getRenderState, com.sun.scenario.effect.impl.state.LinearConvolveRenderState.getPassVector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.nio.FloatBuffer getWeights() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSLinearConvolvePeer.getRenderState, com.sun.scenario.effect.impl.state.LinearConvolveRenderState.getPassWeights
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int getWeightsArrayLength() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSLinearConvolvePeer.getRenderState, com.sun.scenario.effect.impl.state.LinearConvolveRenderState.getPassWeightsArrayLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected boolean isSamplerLinear(int arg0) {
        // Байткод инструкций: 5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected com.sun.prism.ps.Shader createShader() {
        // Байткод инструкций: 41
        // Строковые константы: "img", "offset", "count" и еще 1
        // Вызовы методов: java.util.HashMap.<init>, java.lang.Integer.valueOf, java.util.HashMap.put, com.sun.scenario.effect.impl.prism.ps.PPSLinearConvolvePeer.getRenderer, com.sun.scenario.effect.impl.prism.ps.PPSLinearConvolvePeer.getShaderName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void updateShader(com.sun.prism.ps.Shader arg0) {
        // Байткод инструкций: 32
        // Строковые константы: "offset", "count", "weights"
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSLinearConvolvePeer.getOffset, com.sun.prism.ps.Shader.setConstant, com.sun.scenario.effect.impl.prism.ps.PPSLinearConvolvePeer.getCount, com.sun.scenario.effect.impl.prism.ps.PPSLinearConvolvePeer.getWeights, com.sun.scenario.effect.impl.prism.ps.PPSLinearConvolvePeer.getWeightsArrayLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
