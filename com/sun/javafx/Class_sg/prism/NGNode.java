package com.sun.javafx.sg.prism;

// Декомпилировано с демаппингом из: com/sun/javafx/sg/prism/NGNode.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class NGNode {

    // ========== ПОЛЯ ==========
    private static final com.sun.prism.GraphicsPipeline pipeline;
    private static final java.lang.Boolean effectsSupported;
    private java.lang.String name;
    private static final com.sun.javafx.geom.BoxBounds TEMP_BOUNDS;
    private static final com.sun.javafx.geom.RectBounds TEMP_RECT_BOUNDS;
    protected static final com.sun.javafx.geom.transform.Affine3D TEMP_TRANSFORM;
    static final int DIRTY_REGION_INTERSECTS_NODE_BOUNDS = 1;
    static final int DIRTY_REGION_CONTAINS_NODE_BOUNDS = 2;
    static final int DIRTY_REGION_CONTAINS_OR_INTERSECTS_NODE_BOUNDS = 3;
    private com.sun.javafx.geom.transform.BaseTransform transform;
    protected com.sun.javafx.geom.BaseBounds transformedBounds;
    protected com.sun.javafx.geom.BaseBounds contentBounds;
    com.sun.javafx.geom.BaseBounds dirtyBounds;
    private boolean visible;
    protected com.sun.javafx.sg.prism.NGNode$DirtyFlag dirty;
    private com.sun.javafx.sg.prism.NGNode parent;
    private boolean isClip;
    private com.sun.javafx.sg.prism.NGNode clipNode;
    private float opacity;
    private double viewOrder;
    private com.sun.scenario.effect.Blend$Mode nodeBlendMode;
    private boolean depthTest;
    private com.sun.javafx.sg.prism.CacheFilter cacheFilter;
    private com.sun.javafx.sg.prism.EffectFilter effectFilter;
    protected boolean childDirty;
    protected int dirtyChildrenAccumulated;
    protected static final int DIRTY_CHILDREN_ACCUMULATED_THRESHOLD = 12;
    protected int cullingBits;
    private com.sun.javafx.sg.prism.DirtyHint hint;
    private com.sun.javafx.geom.RectBounds opaqueRegion;
    private boolean opaqueRegionInvalid;
    private int painted;
    private static com.sun.javafx.geom.Point2D[] TEMP_POINTS2D_4;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    protected NGNode() {
        // Байткод инструкций: 54
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.geom.RectBounds.<init> и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM, com.sun.javafx.sg.prism.NGNode.transform, com.sun.javafx.sg.prism.NGNode.transformedBounds, com.sun.javafx.sg.prism.NGNode.contentBounds, com.sun.javafx.sg.prism.NGNode.dirtyBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setVisible(boolean arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.markDirty
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.visible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setContentBounds(com.sun.javafx.geom.BaseBounds arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.geom.BaseBounds.deriveWithNewBounds
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.contentBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTransformedBounds(com.sun.javafx.geom.BaseBounds arg0, boolean arg1) {
        // Байткод инструкций: 49
        // Вызовы методов: java.lang.Object.equals, com.sun.javafx.geom.BaseBounds.isEmpty, com.sun.javafx.geom.BaseBounds.deriveWithNewBounds, com.sun.javafx.geom.BaseBounds.deriveWithUnion, com.sun.javafx.sg.prism.NGNode.hasVisuals
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.transformedBounds, com.sun.javafx.sg.prism.NGNode.dirtyBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTransformMatrix(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 137
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.equals, com.sun.javafx.sg.prism.DirtyHint.<init>, com.sun.javafx.geom.transform.BaseTransform.getMxx, com.sun.javafx.geom.transform.BaseTransform.getMxy, com.sun.javafx.geom.transform.BaseTransform.getMyy и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.transform, com.sun.javafx.sg.prism.NGNode.parent, com.sun.javafx.sg.prism.NGNode.cacheFilter, com.sun.prism.impl.PrismSettings.scrollCacheOpt, com.sun.javafx.sg.prism.NGNode.hint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setClipNode(com.sun.javafx.sg.prism.NGNode arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.setParent, com.sun.javafx.sg.prism.NGNode.visualsChanged, com.sun.javafx.sg.prism.NGNode.invalidateOpaqueRegion
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.clipNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setOpacity(float arg0) {
        // Байткод инструкций: 58
        // Строковые константы: "Internal Error: The opacity mu..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.sun.javafx.sg.prism.NGNode.markDirty, com.sun.javafx.sg.prism.NGNode.invalidateOpaqueRegion и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.opacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setViewOrder(double arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.visualsChanged
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.viewOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setNodeBlendMode(com.sun.scenario.effect.Blend$Mode arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.markDirty, com.sun.javafx.sg.prism.NGNode.invalidateOpaqueRegion
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.nodeBlendMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setDepthTest(boolean arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.visualsChanged
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.depthTest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCachedAsBitmap(boolean arg0, javafx.scene.CacheHint arg1) {
        // Байткод инструкций: 50
        // Строковые константы: "Internal Error: cacheHint must..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.sun.javafx.sg.prism.CacheFilter.<init>, com.sun.javafx.sg.prism.NGNode.markDirty, com.sun.javafx.sg.prism.CacheFilter.matchesHint, com.sun.javafx.sg.prism.CacheFilter.setHint
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.cacheFilter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setEffect(com.sun.scenario.effect.Effect arg0) {
        // Байткод инструкций: 63
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.getEffect, com.sun.javafx.sg.prism.EffectFilter.<init>, com.sun.javafx.sg.prism.NGNode.visualsChanged, com.sun.javafx.sg.prism.EffectFilter.getEffect, com.sun.javafx.sg.prism.EffectFilter.dispose и другие...
        // Доступ к полям: com.sun.prism.impl.PrismSettings.disableEffects, com.sun.javafx.sg.prism.NGNode.effectFilter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void effectChanged() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.visualsChanged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isContentBounds2D() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.geom.BaseBounds.is2D
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.contentBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.javafx.sg.prism.NGNode getParent() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setParent(com.sun.javafx.sg.prism.NGNode arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.setParent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setParent(com.sun.javafx.sg.prism.NGNode arg0, boolean arg1) {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.parent, com.sun.javafx.sg.prism.NGNode.isClip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setName(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final com.sun.scenario.effect.Effect getEffect() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.sg.prism.EffectFilter.getEffect
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.effectFilter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isVisible() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.visible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final com.sun.javafx.geom.transform.BaseTransform getTransform() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final float getOpacity() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.opacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public final com.sun.scenario.effect.Blend$Mode getNodeBlendMode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.nodeBlendMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean isDepthTest() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.depthTest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final com.sun.javafx.sg.prism.CacheFilter getCacheFilter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.cacheFilter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.sun.javafx.sg.prism.EffectFilter getEffectFilter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.effectFilter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.sun.javafx.sg.prism.NGNode getClipNode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.clipNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.BaseBounds getContentBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 59
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.isTranslateOrIdentity, com.sun.javafx.geom.BaseBounds.deriveWithNewBounds, com.sun.javafx.geom.transform.BaseTransform.isIdentity, com.sun.javafx.geom.transform.BaseTransform.getMxt, com.sun.javafx.geom.transform.BaseTransform.getMyt и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.contentBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.geom.BaseBounds computeBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.geom.BaseBounds.deriveWithNewBounds, com.sun.javafx.geom.transform.BaseTransform.transform
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.contentBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.sun.javafx.geom.BaseBounds getClippedBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 43
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.getEffectBounds, com.sun.javafx.geom.BaseBounds.getMinX, com.sun.javafx.geom.BaseBounds.getMinY, com.sun.javafx.geom.BaseBounds.getMinZ, com.sun.javafx.geom.BaseBounds.getMaxX
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.clipNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.sun.javafx.geom.BaseBounds getEffectBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.sg.prism.EffectFilter.getBounds, com.sun.javafx.sg.prism.NGNode.getContentBounds
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.effectFilter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.sun.javafx.geom.BaseBounds getCompleteBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 87
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.isIdentity, com.sun.javafx.geom.BaseBounds.deriveWithNewBounds, com.sun.javafx.sg.prism.NGNode.getClippedBounds, com.sun.javafx.geom.transform.BaseTransform.getMxx, com.sun.javafx.geom.transform.BaseTransform.getMxy и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.transformedBounds, com.sun.javafx.sg.prism.NGNode.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void visualsChanged() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.invalidateCache, com.sun.javafx.sg.prism.NGNode.markDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void geometryChanged() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.invalidateCache, com.sun.javafx.sg.prism.NGNode.invalidateOpaqueRegion, com.sun.javafx.sg.prism.NGNode.hasVisuals, com.sun.javafx.sg.prism.NGNode.markDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void markDirty() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.markTreeDirty
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.dirty, com.sun.javafx.sg.prism.NGNode$DirtyFlag.DIRTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void markDirtyByTranslation() {
        // Байткод инструкций: 44
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.invalidateCacheByTranslation, com.sun.javafx.sg.prism.NGNode.markTreeDirty, com.sun.javafx.sg.prism.NGNode.markDirty
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.dirty, com.sun.javafx.sg.prism.NGNode$DirtyFlag.CLEAN, com.sun.javafx.sg.prism.NGNode.parent, com.sun.javafx.sg.prism.NGNode.childDirty, com.sun.javafx.sg.prism.NGNode$DirtyFlag.DIRTY_BY_TRANSLATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void markTreeDirtyNoIncrement() {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.markTreeDirty
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.parent, com.sun.javafx.sg.prism.NGNode.childDirty, com.sun.javafx.sg.prism.NGNode.dirty, com.sun.javafx.sg.prism.NGNode$DirtyFlag.DIRTY_BY_TRANSLATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void markTreeDirty() {
        // Байткод инструкций: 93
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.invalidateCache и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.parent, com.sun.javafx.sg.prism.NGNode.isClip, com.sun.javafx.sg.prism.NGNode.dirty, com.sun.javafx.sg.prism.NGNode$DirtyFlag.DIRTY_BY_TRANSLATION, com.sun.javafx.sg.prism.NGNode$DirtyFlag.DIRTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isClean() {
        // Байткод инструкций: 13
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.dirty, com.sun.javafx.sg.prism.NGNode$DirtyFlag.CLEAN, com.sun.javafx.sg.prism.NGNode.childDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void clearDirty() {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.javafx.geom.BaseBounds.makeEmpty
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode$DirtyFlag.CLEAN, com.sun.javafx.sg.prism.NGNode.dirty, com.sun.javafx.sg.prism.NGNode.childDirty, com.sun.javafx.sg.prism.NGNode.dirtyBounds, com.sun.javafx.sg.prism.NGNode.dirtyChildrenAccumulated
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clearPainted() {
        // Байткод инструкций: 26
        // Вызовы методов: com.sun.javafx.sg.prism.NGGroup.getChildren, java.util.List.size, java.util.List.get, com.sun.javafx.sg.prism.NGNode.clearPainted
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.painted
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clearDirtyTree() {
        // Байткод инструкций: 43
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.clearDirty, com.sun.javafx.sg.prism.NGNode.getClipNode, com.sun.javafx.sg.prism.NGNode.clearDirtyTree, com.sun.javafx.sg.prism.NGGroup.getChildren, java.util.List.size
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.dirty, com.sun.javafx.sg.prism.NGNode$DirtyFlag.CLEAN, com.sun.javafx.sg.prism.NGNode.childDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void invalidateCache() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.sg.prism.CacheFilter.invalidate
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.cacheFilter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void invalidateCacheByTranslation(com.sun.javafx.sg.prism.DirtyHint arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.sg.prism.CacheFilter.invalidateByTranslation
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.cacheFilter, com.sun.javafx.sg.prism.DirtyHint.translateXDelta, com.sun.javafx.sg.prism.DirtyHint.translateYDelta
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int accumulateDirtyRegions(com.sun.javafx.geom.RectBounds arg0, com.sun.javafx.geom.RectBounds arg1, com.sun.javafx.geom.DirtyRegionPool arg2, com.sun.javafx.geom.DirtyRegionContainer arg3, com.sun.javafx.geom.transform.BaseTransform arg4, com.sun.javafx.geom.transform.GeneralTransform3D arg5) {
        // Байткод инструкций: 60
        // Вызовы методов: java.lang.NullPointerException.<init>, com.sun.javafx.sg.prism.NGNode.accumulateNodeDirtyRegion, java.lang.AssertionError.<init>, com.sun.javafx.sg.prism.NGNode.accumulateGroupDirtyRegion и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.dirty, com.sun.javafx.sg.prism.NGNode$DirtyFlag.CLEAN, com.sun.javafx.sg.prism.NGNode.childDirty, com.sun.javafx.sg.prism.NGNode.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int accumulateNodeDirtyRegion(com.sun.javafx.geom.RectBounds arg0, com.sun.javafx.geom.RectBounds arg1, com.sun.javafx.geom.DirtyRegionContainer arg2, com.sun.javafx.geom.transform.BaseTransform arg3, com.sun.javafx.geom.transform.GeneralTransform3D arg4) {
        // Байткод инструкций: 40
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.computeDirtyRegion, com.sun.javafx.geom.BaseBounds.flattenInto, com.sun.javafx.geom.RectBounds.isEmpty, com.sun.javafx.geom.RectBounds.disjoint, com.sun.javafx.geom.RectBounds.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int accumulateGroupDirtyRegion(com.sun.javafx.geom.RectBounds arg0, com.sun.javafx.geom.RectBounds arg1, com.sun.javafx.geom.DirtyRegionPool arg2, com.sun.javafx.geom.DirtyRegionContainer arg3, com.sun.javafx.geom.transform.BaseTransform arg4, com.sun.javafx.geom.transform.GeneralTransform3D arg5) {
        // Байткод инструкций: 321
        // Вызовы методов: java.lang.AssertionError.<init>, com.sun.javafx.sg.prism.NGNode.accumulateNodeDirtyRegion, com.sun.javafx.geom.transform.BaseTransform.getMxx, com.sun.javafx.geom.transform.BaseTransform.getMxy, com.sun.javafx.geom.transform.BaseTransform.getMxz и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.$assertionsDisabled, com.sun.javafx.sg.prism.NGNode.childDirty, com.sun.javafx.sg.prism.NGNode.dirty, com.sun.javafx.sg.prism.NGNode$DirtyFlag.CLEAN, com.sun.javafx.sg.prism.NGNode.dirtyChildrenAccumulated
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private com.sun.javafx.geom.BaseBounds computeDirtyRegion(com.sun.javafx.geom.RectBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.javafx.geom.transform.GeneralTransform3D arg2) {
        // Байткод инструкций: 50
        // Вызовы методов: com.sun.javafx.sg.prism.CacheFilter.computeDirtyBounds, com.sun.javafx.geom.BaseBounds.isEmpty, com.sun.javafx.geom.BaseBounds.deriveWithNewBounds, com.sun.javafx.sg.prism.NGNode.computePadding, com.sun.javafx.geom.transform.BaseTransform.transform
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.cacheFilter, com.sun.javafx.sg.prism.NGNode.dirtyBounds, com.sun.javafx.sg.prism.NGNode.transformedBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.sun.javafx.geom.BaseBounds computePadding(com.sun.javafx.geom.BaseBounds arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean hasVisuals() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void doPreCulling(com.sun.javafx.geom.DirtyRegionContainer arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.javafx.geom.transform.GeneralTransform3D arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.NullPointerException.<init>, com.sun.javafx.sg.prism.NGNode.markCullRegions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void markCullRegions(com.sun.javafx.geom.DirtyRegionContainer arg0, int arg1, com.sun.javafx.geom.transform.BaseTransform arg2, com.sun.javafx.geom.transform.GeneralTransform3D arg3) {
        // Байткод инструкций: 107
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.isIdentity, com.sun.javafx.geom.BoxBounds.deriveWithNewBounds, com.sun.javafx.geom.transform.BaseTransform.transform, com.sun.javafx.geom.transform.GeneralTransform3D.isIdentity, com.sun.javafx.geom.transform.GeneralTransform3D.transform и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.TEMP_BOUNDS, com.sun.javafx.sg.prism.NGNode.transformedBounds, com.sun.javafx.sg.prism.NGNode.TEMP_RECT_BOUNDS, com.sun.javafx.sg.prism.NGNode.cullingBits, com.sun.javafx.sg.prism.NGNode.dirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void printDirtyOpts(java.lang.StringBuilder arg0, java.util.List arg1) {
        // Байткод инструкций: 48
        // Строковые константы: "\n*=Render Root\n", "d=Dirty\n", "dt=Dirty By Translation\n" и еще 8
        // Вызовы методов: java.lang.StringBuilder.append, com.sun.javafx.sg.prism.NGNode.printDirtyOpts
        // Доступ к полям: com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final void printDirtyOpts(java.lang.StringBuilder arg0, com.sun.javafx.sg.prism.NGNode arg1, com.sun.javafx.geom.transform.BaseTransform arg2, java.lang.String arg3, java.util.List arg4) {
        // Байткод инструкций: 253
        // Строковые константы: "d", "dt", "ef" и еще 3
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.isVisible, com.sun.javafx.sg.prism.NGNode.getOpacity, com.sun.javafx.geom.transform.BaseTransform.copy, com.sun.javafx.sg.prism.NGNode.getTransform, com.sun.javafx.geom.transform.BaseTransform.deriveWithConcatenation и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.dirty, com.sun.javafx.sg.prism.NGNode$DirtyFlag.CLEAN, com.sun.javafx.sg.prism.NGNode$DirtyFlag.DIRTY, com.sun.javafx.sg.prism.NGNode.cullingBits, com.sun.javafx.sg.prism.NGNode.effectFilter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawDirtyOpts(com.sun.javafx.geom.transform.BaseTransform arg0, com.sun.javafx.geom.transform.GeneralTransform3D arg1, com.sun.javafx.geom.Rectangle arg2, int[] arg3, int arg4) {
        // Байткод инструкций: 164
        // Числовые константы: 0.5, 0.5, 134250240, -2147450880, -2139128064 и еще 3
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.copy, com.sun.javafx.sg.prism.NGNode.getTransform, com.sun.javafx.geom.transform.BaseTransform.deriveWithConcatenation, com.sun.javafx.geom.transform.BaseTransform.transform, com.sun.javafx.geom.transform.GeneralTransform3D.transform и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.painted, com.sun.javafx.sg.prism.NGNode.contentBounds, com.sun.javafx.sg.prism.NGNode.TEMP_BOUNDS, com.sun.javafx.sg.prism.NGNode.$assertionsDisabled, com.sun.javafx.geom.Rectangle.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void getRenderRoot(com.sun.javafx.sg.prism.NodePath arg0, com.sun.javafx.geom.RectBounds arg1, int arg2, com.sun.javafx.geom.transform.BaseTransform arg3, com.sun.javafx.geom.transform.GeneralTransform3D arg4) {
        // Байткод инструкций: 50
        // Строковые константы: "cullingIndex cannot be < -1 or..."
        // Вызовы методов: java.lang.NullPointerException.<init>, java.lang.IllegalArgumentException.<init>, com.sun.javafx.sg.prism.NGNode.computeRenderRoot, com.sun.javafx.sg.prism.NodePath.add, com.sun.javafx.sg.prism.NodePath.clear
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode$RenderRootResult.NO_RENDER_ROOT, com.sun.javafx.sg.prism.NGNode$RenderRootResult.HAS_RENDER_ROOT_AND_IS_CLEAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.javafx.sg.prism.NGNode$RenderRootResult computeRenderRoot(com.sun.javafx.sg.prism.NodePath arg0, com.sun.javafx.geom.RectBounds arg1, int arg2, com.sun.javafx.geom.transform.BaseTransform arg3, com.sun.javafx.geom.transform.GeneralTransform3D arg4) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.computeNodeRenderRoot
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int ccw(double arg0, double arg1, com.sun.javafx.geom.Point2D arg2, com.sun.javafx.geom.Point2D arg3) {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.Math.signum
        // Доступ к полям: com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static boolean pointInConvexQuad(double arg0, double arg1, com.sun.javafx.geom.Point2D[] arg2) {
        // Байткод инструкций: 85
        // Числовые константы: -2147483648
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.ccw и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    final com.sun.javafx.sg.prism.NGNode$RenderRootResult computeNodeRenderRoot(com.sun.javafx.sg.prism.NodePath arg0, com.sun.javafx.geom.RectBounds arg1, int arg2, com.sun.javafx.geom.transform.BaseTransform arg3, com.sun.javafx.geom.transform.GeneralTransform3D arg4) {
        // Байткод инструкций: 61
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.isVisible, com.sun.javafx.sg.prism.NGNode.getOpaqueRegion, com.sun.javafx.sg.prism.NGNode.getTransform, com.sun.javafx.geom.transform.Affine3D.deriveWithNewTransform, com.sun.javafx.geom.transform.Affine3D.deriveWithConcatenation и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.cullingBits, com.sun.javafx.sg.prism.NGNode$RenderRootResult.NO_RENDER_ROOT, com.sun.javafx.sg.prism.NGNode.TEMP_TRANSFORM, com.sun.javafx.sg.prism.NGNode$RenderRootResult.HAS_RENDER_ROOT_AND_IS_CLEAN, com.sun.javafx.sg.prism.NGNode$RenderRootResult.HAS_RENDER_ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean checkBoundsInQuad(com.sun.javafx.geom.RectBounds arg0, com.sun.javafx.geom.RectBounds arg1, com.sun.javafx.geom.transform.BaseTransform arg2, com.sun.javafx.geom.transform.GeneralTransform3D arg3) {
        // Байткод инструкций: 138
        // Вызовы методов: com.sun.javafx.geom.transform.GeneralTransform3D.isIdentity, com.sun.javafx.geom.transform.BaseTransform.getType, com.sun.javafx.geom.transform.BaseTransform.isIdentity, com.sun.javafx.geom.BoxBounds.deriveWithNewBounds, com.sun.javafx.geom.transform.BaseTransform.transform и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.TEMP_BOUNDS, com.sun.javafx.sg.prism.NGNode.TEMP_RECT_BOUNDS, com.sun.javafx.sg.prism.NGNode.TEMP_POINTS2D_4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final void invalidateOpaqueRegion() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.invalidateOpaqueRegion
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.opaqueRegionInvalid, com.sun.javafx.sg.prism.NGNode.isClip, com.sun.javafx.sg.prism.NGNode.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean isOpaqueRegionInvalid() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.opaqueRegionInvalid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final com.sun.javafx.geom.RectBounds getOpaqueRegion() {
        // Байткод инструкций: 94
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.getEffect, com.sun.javafx.sg.prism.NGNode.supportsOpaqueRegions, com.sun.javafx.sg.prism.NGNode.hasOpaqueRegion, com.sun.javafx.geom.RectBounds.<init>, com.sun.javafx.sg.prism.NGNode.computeOpaqueRegion и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.opaqueRegionInvalid, com.sun.javafx.sg.prism.NGNode.opaqueRegion, com.sun.javafx.sg.prism.NGNode.$assertionsDisabled, com.sun.javafx.sg.prism.NGNode.TEMP_BOUNDS, com.sun.javafx.sg.prism.NGNode.TEMP_RECT_BOUNDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean supportsOpaqueRegions() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean hasOpaqueRegion() {
        // Байткод инструкций: 40
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.getClipNode, com.sun.javafx.sg.prism.NGNode.getEffect, com.sun.scenario.effect.Effect.reducesOpaquePixels, com.sun.javafx.sg.prism.NGNode.getOpacity, com.sun.javafx.sg.prism.NGNode.supportsOpaqueRegions
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.nodeBlendMode, com.sun.scenario.effect.Blend$Mode.SRC_OVER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected com.sun.javafx.geom.RectBounds computeOpaqueRegion(com.sun.javafx.geom.RectBounds arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean isRectClip(com.sun.javafx.geom.transform.BaseTransform arg0, boolean arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void render(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "Nodes visited during render"
        // Вызовы методов: com.sun.javafx.logging.PulseLogger.incrementCounter, com.sun.javafx.sg.prism.NGNode.clearDirty, com.sun.javafx.sg.prism.NGNode.doRender
        // Доступ к полям: com.sun.javafx.logging.PulseLogger.PULSE_LOGGING_ENABLED, com.sun.javafx.sg.prism.NGNode.visible, com.sun.javafx.sg.prism.NGNode.opacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void renderForcedContent(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isShape3D() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void doRender(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 237
        // Строковые константы: "Nodes rendered"
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.isShape3D, com.sun.prism.Graphics.setState3D, com.sun.prism.Graphics.hasPreCullingBits, com.sun.prism.Graphics.getClipRectIndex, com.sun.prism.Graphics.setHasPreCullingBits и другие...
        // Доступ к полям: com.sun.prism.impl.PrismSettings.dirtyOptsEnabled, com.sun.javafx.sg.prism.NGNode.cullingBits, com.sun.javafx.sg.prism.NGNode.effectsSupported, com.sun.prism.impl.PrismSettings.showOverdraw, com.sun.javafx.logging.PulseLogger.PULSE_LOGGING_ENABLED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean needsBlending() {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.getNodeBlendMode
        // Доступ к полям: com.sun.scenario.effect.Blend$Mode.SRC_OVER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void renderNodeBlendMode(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 184
        // Вызовы методов: com.sun.prism.Graphics.getTransformNoClone, com.sun.javafx.geom.RectBounds.<init>, com.sun.javafx.sg.prism.NGNode.getClippedBounds, com.sun.javafx.geom.BaseBounds.isEmpty, com.sun.javafx.sg.prism.NGNode.clearDirtyTree и другие...
        // Доступ к полям: com.sun.javafx.geom.Rectangle.width, com.sun.javafx.geom.Rectangle.height, com.sun.javafx.geom.Rectangle.x, com.sun.javafx.geom.Rectangle.y, com.sun.prism.CompositeMode.SRC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void renderRectClip(com.sun.prism.Graphics arg0, com.sun.javafx.sg.prism.NGRectangle arg1) {
        // Байткод инструкций: 63
        // Вызовы методов: com.sun.javafx.sg.prism.NGRectangle.getShape, com.sun.javafx.geom.Shape.getBounds, com.sun.javafx.sg.prism.NGRectangle.getTransform, com.sun.javafx.geom.transform.BaseTransform.isIdentity, com.sun.javafx.geom.transform.BaseTransform.transform и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void renderClip(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 219
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.getClipNode, com.sun.javafx.sg.prism.NGNode.getOpacity, com.sun.javafx.sg.prism.NGNode.clearDirtyTree, com.sun.prism.Graphics.getTransformNoClone, com.sun.javafx.geom.RectBounds.<init> и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NodeEffectInput$RenderType.FULL_CONTENT, com.sun.javafx.sg.prism.NodeEffectInput$RenderType.CLIPPED_CONTENT, com.sun.scenario.effect.Blend$Mode.SRC_IN, com.sun.javafx.geom.Rectangle.width, com.sun.javafx.geom.Rectangle.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void renderForClip(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.getEffectFilter, com.sun.javafx.sg.prism.NGNode.renderEffect, com.sun.javafx.sg.prism.NGNode.renderContent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void renderOpacity(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 151
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.getEffectFilter, com.sun.javafx.sg.prism.NGNode.getCacheFilter, com.sun.javafx.sg.prism.NGNode.getClipNode, com.sun.javafx.sg.prism.NGNode.hasOverlappingContents, com.sun.prism.Graphics.getExtraAlpha и другие...
        // Доступ к полям: com.sun.javafx.geom.Rectangle.width, com.sun.javafx.geom.Rectangle.height, com.sun.javafx.geom.Rectangle.x, com.sun.javafx.geom.Rectangle.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void renderCached(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.isContentBounds2D, com.sun.prism.Graphics.getTransformNoClone, com.sun.javafx.geom.transform.BaseTransform.is2D, com.sun.javafx.sg.prism.NGNode.getCacheFilter, com.sun.javafx.sg.prism.CacheFilter.render
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void renderEffect(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.getEffectFilter, com.sun.javafx.sg.prism.EffectFilter.render
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void renderContent(com.sun.prism.Graphics arg0);

    protected abstract boolean hasOverlappingContents();

    boolean isReadbackSupported(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.prism.ReadbackGraphics.canReadBack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static com.sun.scenario.effect.FilterContext getFilterContext(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.prism.Graphics.getAssociatedScreen, com.sun.prism.Graphics.getResourceFactory, com.sun.scenario.effect.impl.prism.PrFilterContext.getPrinterContext, com.sun.scenario.effect.impl.prism.PrFilterContext.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void release() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.toString
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void applyTransform(com.sun.javafx.geom.transform.BaseTransform arg0, com.sun.javafx.geom.DirtyRegionContainer arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: com.sun.javafx.geom.DirtyRegionContainer.size, com.sun.javafx.geom.DirtyRegionContainer.getDirtyRegion, com.sun.javafx.geom.transform.BaseTransform.transform, com.sun.javafx.geom.DirtyRegionContainer.setDirtyRegion, com.sun.javafx.geom.DirtyRegionContainer.checkAndClearRegion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void applyClip(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.DirtyRegionContainer arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.javafx.geom.DirtyRegionContainer.size, com.sun.javafx.geom.DirtyRegionContainer.getDirtyRegion, com.sun.javafx.geom.RectBounds.intersectWith, com.sun.javafx.geom.DirtyRegionContainer.checkAndClearRegion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void applyEffect(com.sun.javafx.sg.prism.EffectFilter arg0, com.sun.javafx.geom.DirtyRegionContainer arg1, com.sun.javafx.geom.DirtyRegionPool arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.javafx.sg.prism.EffectFilter.getEffect, com.sun.javafx.sg.prism.NGNode$EffectDirtyBoundsHelper.getInstance, com.sun.javafx.sg.prism.NGNode$EffectDirtyBoundsHelper.setInputBounds, com.sun.javafx.sg.prism.NGNode$EffectDirtyBoundsHelper.setDirtyRegions, com.sun.scenario.effect.Effect.getDirtyRegions
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode.contentBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
