package com.sun.javafx.sg.prism;

// Декомпилировано с демаппингом из: com/sun/javafx/sg/prism/NodeEffectInput.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class NodeEffectInput extends com.sun.scenario.effect.Effect {

    // ========== ПОЛЯ ==========
    private com.sun.javafx.sg.prism.NGNode node;
    private com.sun.javafx.sg.prism.NodeEffectInput$RenderType renderType;
    private com.sun.javafx.geom.BaseBounds tempBounds;
    private com.sun.scenario.effect.ImageData cachedIdentityImageData;
    private com.sun.scenario.effect.ImageData cachedTransformedImageData;
    private com.sun.javafx.geom.transform.BaseTransform cachedTransform;

    // ========== МЕТОДЫ ==========

    public NodeEffectInput(com.sun.javafx.sg.prism.NGNode arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.sg.prism.NodeEffectInput.<init>
        // Доступ к полям: com.sun.javafx.sg.prism.NodeEffectInput$RenderType.EFFECT_CONTENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NodeEffectInput(com.sun.javafx.sg.prism.NGNode arg0, com.sun.javafx.sg.prism.NodeEffectInput$RenderType arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.scenario.effect.Effect.<init>, com.sun.javafx.geom.RectBounds.<init>
        // Доступ к полям: com.sun.javafx.sg.prism.NodeEffectInput.tempBounds, com.sun.javafx.sg.prism.NodeEffectInput.node, com.sun.javafx.sg.prism.NodeEffectInput.renderType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.sg.prism.NGNode getNode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NodeEffectInput.node
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setNode(com.sun.javafx.sg.prism.NGNode arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.sg.prism.NodeEffectInput.flush
        // Доступ к полям: com.sun.javafx.sg.prism.NodeEffectInput.node
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean contains(com.sun.scenario.effect.ImageData arg0, com.sun.javafx.geom.Rectangle arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.scenario.effect.ImageData.getUntransformedBounds, com.sun.javafx.geom.Rectangle.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.javafx.geom.BaseBounds getBounds(com.sun.javafx.geom.transform.BaseTransform arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.getContentBounds, com.sun.javafx.geom.BaseBounds.copy
        // Доступ к полям: com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM, com.sun.javafx.sg.prism.NodeEffectInput.node, com.sun.javafx.sg.prism.NodeEffectInput.tempBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.ImageData filter(com.sun.scenario.effect.FilterContext arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.javafx.geom.Rectangle arg2, java.lang.Object arg3, com.sun.scenario.effect.Effect arg4) {
        // Байткод инструкций: 113
        // Вызовы методов: com.sun.scenario.effect.impl.prism.PrRenderInfo.getGraphics, com.sun.javafx.sg.prism.NodeEffectInput.render, com.sun.javafx.sg.prism.NodeEffectInput.getImageBoundsForNode, com.sun.javafx.geom.transform.BaseTransform.isIdentity, com.sun.javafx.sg.prism.NodeEffectInput.contains и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NodeEffectInput.node, com.sun.javafx.sg.prism.NodeEffectInput.renderType, com.sun.javafx.sg.prism.NodeEffectInput.cachedIdentityImageData, com.sun.javafx.sg.prism.NodeEffectInput.cachedTransformedImageData, com.sun.javafx.sg.prism.NodeEffectInput.cachedTransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.Effect$AccelType getAccelType(com.sun.scenario.effect.FilterContext arg0) {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.scenario.effect.Effect$AccelType.INTRINSIC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void flushIdentityImage() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.scenario.effect.ImageData.unref
        // Доступ к полям: com.sun.javafx.sg.prism.NodeEffectInput.cachedIdentityImageData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flushTransformedImage() {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.scenario.effect.ImageData.unref
        // Доступ к полям: com.sun.javafx.sg.prism.NodeEffectInput.cachedTransformedImageData, com.sun.javafx.sg.prism.NodeEffectInput.cachedTransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.sg.prism.NodeEffectInput.flushIdentityImage, com.sun.javafx.sg.prism.NodeEffectInput.flushTransformedImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void render(com.sun.prism.Graphics arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.isIdentity, com.sun.prism.Graphics.getTransformNoClone, com.sun.javafx.geom.transform.BaseTransform.copy, com.sun.prism.Graphics.transform, com.sun.javafx.sg.prism.NGNode.renderContent
        // Доступ к полям: com.sun.javafx.sg.prism.NodeEffectInput.node
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.sun.scenario.effect.ImageData getImageDataForNode(com.sun.scenario.effect.FilterContext arg0, com.sun.javafx.sg.prism.NGNode arg1, boolean arg2, com.sun.javafx.geom.transform.BaseTransform arg3, com.sun.javafx.geom.Rectangle arg4) {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.javafx.sg.prism.NodeEffectInput.getImageBoundsForNode, com.sun.javafx.sg.prism.NodeEffectInput.getImageDataForBoundedNode
        // Доступ к полям: com.sun.javafx.sg.prism.NodeEffectInput$RenderType.EFFECT_CONTENT, com.sun.javafx.sg.prism.NodeEffectInput$RenderType.FULL_CONTENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.sun.javafx.geom.Rectangle getImageBoundsForNode(com.sun.javafx.sg.prism.NGNode arg0, com.sun.javafx.sg.prism.NodeEffectInput$RenderType arg1, com.sun.javafx.geom.transform.BaseTransform arg2, com.sun.javafx.geom.Rectangle arg3) {
        // Байткод инструкций: 43
        // Вызовы методов: com.sun.javafx.geom.RectBounds.<init>, com.sun.javafx.sg.prism.NodeEffectInput$RenderType.ordinal, com.sun.javafx.sg.prism.NGNode.getContentBounds, com.sun.javafx.sg.prism.NGNode.getCompleteBounds, com.sun.javafx.sg.prism.NGNode.getClippedBounds
        // Доступ к полям: com.sun.javafx.sg.prism.NodeEffectInput$1.$SwitchMap$com$sun$javafx$sg$prism$NodeEffectInput$RenderType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.sun.scenario.effect.ImageData getImageDataForBoundedNode(com.sun.scenario.effect.FilterContext arg0, com.sun.javafx.sg.prism.NGNode arg1, com.sun.javafx.sg.prism.NodeEffectInput$RenderType arg2, com.sun.javafx.geom.transform.BaseTransform arg3, com.sun.javafx.geom.Rectangle arg4) {
        // Байткод инструкций: 56
        // Вызовы методов: com.sun.scenario.effect.Effect.getCompatibleImage, com.sun.scenario.effect.impl.prism.PrDrawable.createGraphics, com.sun.prism.Graphics.translate, com.sun.prism.Graphics.transform, com.sun.javafx.sg.prism.NodeEffectInput$RenderType.ordinal и другие...
        // Доступ к полям: com.sun.javafx.geom.Rectangle.width, com.sun.javafx.geom.Rectangle.height, com.sun.javafx.geom.Rectangle.x, com.sun.javafx.geom.Rectangle.y, com.sun.javafx.sg.prism.NodeEffectInput$1.$SwitchMap$com$sun$javafx$sg$prism$NodeEffectInput$RenderType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean reducesOpaquePixels() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.javafx.geom.DirtyRegionContainer getDirtyRegions(com.sun.scenario.effect.Effect arg0, com.sun.javafx.geom.DirtyRegionPool arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
