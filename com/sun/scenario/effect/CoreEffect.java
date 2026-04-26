package com.sun.scenario.effect;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/CoreEffect.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

abstract class CoreEffect extends com.sun.scenario.effect.FilterEffect {

    // ========== ПОЛЯ ==========
    private java.lang.String peerKey;
    private int peerCount;

    // ========== МЕТОДЫ ==========

    CoreEffect() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.FilterEffect.<init>
        // Доступ к полям: com.sun.scenario.effect.CoreEffect.peerCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    CoreEffect(com.sun.scenario.effect.Effect arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.scenario.effect.FilterEffect.<init>
        // Доступ к полям: com.sun.scenario.effect.CoreEffect.peerCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    CoreEffect(com.sun.scenario.effect.Effect arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.scenario.effect.FilterEffect.<init>
        // Доступ к полям: com.sun.scenario.effect.CoreEffect.peerCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void updatePeerKey(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.CoreEffect.updatePeerKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void updatePeerKey(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.scenario.effect.CoreEffect.peerKey, com.sun.scenario.effect.CoreEffect.peerCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.scenario.effect.impl.EffectPeer getPeer(com.sun.scenario.effect.FilterContext arg0, int arg1, int arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.scenario.effect.impl.Renderer.getRenderer, com.sun.scenario.effect.impl.Renderer.getPeerInstance
        // Доступ к полям: com.sun.scenario.effect.CoreEffect.peerKey, com.sun.scenario.effect.CoreEffect.peerCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final com.sun.scenario.effect.impl.EffectPeer getPeer(com.sun.scenario.effect.FilterContext arg0, com.sun.scenario.effect.ImageData[] arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: com.sun.scenario.effect.ImageData.getUntransformedBounds, com.sun.scenario.effect.CoreEffect.getPeer
        // Доступ к полям: com.sun.javafx.geom.Rectangle.width, com.sun.javafx.geom.Rectangle.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.ImageData filterImageDatas(com.sun.scenario.effect.FilterContext arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.javafx.geom.Rectangle arg2, com.sun.scenario.effect.impl.state.RenderState arg3, com.sun.scenario.effect.ImageData[] arg4) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.scenario.effect.CoreEffect.getPeer, com.sun.scenario.effect.impl.EffectPeer.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.Effect$AccelType getAccelType(com.sun.scenario.effect.FilterContext arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.scenario.effect.CoreEffect.getPeer, com.sun.scenario.effect.impl.EffectPeer.getAccelType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
