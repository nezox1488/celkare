package com.sun.scenario.effect;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/EffectHelper$EffectAccessor.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface EffectHelper$EffectAccessor {

    // ========== МЕТОДЫ ==========

    public abstract com.sun.scenario.effect.Effect getPeer(javafx.scene.effect.Effect arg0);

    public abstract void sync(javafx.scene.effect.Effect arg0);

    public abstract javafx.beans.property.IntegerProperty effectDirtyProperty(javafx.scene.effect.Effect arg0);

    public abstract boolean isEffectDirty(javafx.scene.effect.Effect arg0);

    public abstract com.sun.javafx.geom.BaseBounds getBounds(javafx.scene.effect.Effect arg0, com.sun.javafx.geom.BaseBounds arg1, com.sun.javafx.geom.transform.BaseTransform arg2, javafx.scene.Node arg3, com.sun.javafx.scene.BoundsAccessor arg4);

    public abstract javafx.scene.effect.Effect copy(javafx.scene.effect.Effect arg0);

    public abstract com.sun.scenario.effect.Blend$Mode getToolkitBlendMode(javafx.scene.effect.BlendMode arg0);

}
