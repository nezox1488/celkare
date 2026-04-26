package com.sun.scenario.effect.impl.prism.ps;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/impl/prism/ps/PPSPerspectiveTransformPeer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class PPSPerspectiveTransformPeer extends com.sun.scenario.effect.impl.prism.ps.PPSOneSamplerPeer {

    // ========== МЕТОДЫ ==========

    public PPSPerspectiveTransformPeer(com.sun.scenario.effect.FilterContext arg0, com.sun.scenario.effect.impl.Renderer arg1, java.lang.String arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSOneSamplerPeer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final com.sun.scenario.effect.PerspectiveTransform getEffect() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSOneSamplerPeer.getEffect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private float[][] getITX() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSPerspectiveTransformPeer.getEffect, com.sun.scenario.effect.impl.state.AccessHelper.getState, com.sun.scenario.effect.impl.state.PerspectiveTransformState.getITX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private float[] getTx0() {
        // Байткод инструкций: 48
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSPerspectiveTransformPeer.getInputBounds, com.sun.scenario.effect.impl.prism.ps.PPSPerspectiveTransformPeer.getInputNativeBounds, com.sun.scenario.effect.impl.prism.ps.PPSPerspectiveTransformPeer.getITX
        // Доступ к полям: com.sun.javafx.geom.Rectangle.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private float[] getTx1() {
        // Байткод инструкций: 48
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSPerspectiveTransformPeer.getInputBounds, com.sun.scenario.effect.impl.prism.ps.PPSPerspectiveTransformPeer.getInputNativeBounds, com.sun.scenario.effect.impl.prism.ps.PPSPerspectiveTransformPeer.getITX
        // Доступ к полям: com.sun.javafx.geom.Rectangle.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private float[] getTx2() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSPerspectiveTransformPeer.getITX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getTextureCoordinates(int arg0, float[] arg1, float arg2, float arg3, float arg4, float arg5, com.sun.javafx.geom.Rectangle arg6, com.sun.javafx.geom.transform.BaseTransform arg7) {
        // Байткод инструкций: 32
        // Доступ к полям: com.sun.javafx.geom.Rectangle.x, com.sun.javafx.geom.Rectangle.y, com.sun.javafx.geom.Rectangle.width, com.sun.javafx.geom.Rectangle.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected boolean isSamplerLinear(int arg0) {
        // Байткод инструкций: 8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected com.sun.prism.ps.Shader createShader() {
        // Байткод инструкций: 41
        // Строковые константы: "baseImg", "tx1", "tx0" и еще 1
        // Вызовы методов: java.util.HashMap.<init>, java.lang.Integer.valueOf, java.util.HashMap.put, com.sun.scenario.effect.impl.prism.ps.PPSPerspectiveTransformPeer.getRenderer, com.sun.scenario.effect.impl.prism.ps.PPSPerspectiveTransformPeer.getShaderName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void updateShader(com.sun.prism.ps.Shader arg0) {
        // Байткод инструкций: 46
        // Строковые константы: "tx1", "tx0", "tx2"
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSPerspectiveTransformPeer.getTx1, com.sun.prism.ps.Shader.setConstant, com.sun.scenario.effect.impl.prism.ps.PPSPerspectiveTransformPeer.getTx0, com.sun.scenario.effect.impl.prism.ps.PPSPerspectiveTransformPeer.getTx2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.sun.scenario.effect.Effect getEffect() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSPerspectiveTransformPeer.getEffect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
