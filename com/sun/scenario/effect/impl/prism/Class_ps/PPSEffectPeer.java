package com.sun.scenario.effect.impl.prism.ps;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/impl/prism/ps/PPSEffectPeer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class PPSEffectPeer extends com.sun.scenario.effect.impl.EffectPeer {

    // ========== МЕТОДЫ ==========

    protected PPSEffectPeer(com.sun.scenario.effect.FilterContext arg0, com.sun.scenario.effect.impl.Renderer arg1, java.lang.String arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.impl.EffectPeer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final com.sun.scenario.effect.ImageData filter(com.sun.scenario.effect.Effect arg0, com.sun.scenario.effect.impl.state.RenderState arg1, com.sun.javafx.geom.transform.BaseTransform arg2, com.sun.javafx.geom.Rectangle arg3, com.sun.scenario.effect.ImageData[] arg4) {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSEffectPeer.setEffect, com.sun.scenario.effect.impl.prism.ps.PPSEffectPeer.setRenderState, com.sun.scenario.effect.impl.prism.ps.PPSEffectPeer.getResultBounds, com.sun.scenario.effect.impl.prism.ps.PPSEffectPeer.setDestBounds, com.sun.scenario.effect.impl.prism.ps.PPSEffectPeer.filterImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract com.sun.scenario.effect.ImageData filterImpl(com.sun.scenario.effect.ImageData[] arg0);

    protected abstract boolean isSamplerLinear(int arg0);

    protected abstract com.sun.prism.ps.Shader createShader();

    protected abstract void updateShader(com.sun.prism.ps.Shader arg0);

    public abstract void dispose();

    protected final com.sun.scenario.effect.impl.prism.ps.PPSRenderer getRenderer() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.impl.EffectPeer.getRenderer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final java.lang.String getShaderName() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSEffectPeer.getUniqueName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.sun.scenario.effect.impl.Renderer getRenderer() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSEffectPeer.getRenderer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
