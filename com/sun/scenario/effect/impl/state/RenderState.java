package com.sun.scenario.effect.impl.state;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/impl/state/RenderState.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface RenderState {

    // ========== ПОЛЯ ==========
    public static final com.sun.scenario.effect.impl.state.RenderState UserSpaceRenderState;
    public static final com.sun.scenario.effect.impl.state.RenderState UnclippedUserSpaceRenderState;
    public static final com.sun.scenario.effect.impl.state.RenderState RenderSpaceRenderState;

    // ========== МЕТОДЫ ==========

    public abstract com.sun.scenario.effect.impl.state.RenderState$EffectCoordinateSpace getEffectTransformSpace();

    public abstract com.sun.javafx.geom.transform.BaseTransform getInputTransform(com.sun.javafx.geom.transform.BaseTransform arg0);

    public abstract com.sun.javafx.geom.transform.BaseTransform getResultTransform(com.sun.javafx.geom.transform.BaseTransform arg0);

    public abstract com.sun.javafx.geom.Rectangle getInputClip(int arg0, com.sun.javafx.geom.Rectangle arg1);

}
