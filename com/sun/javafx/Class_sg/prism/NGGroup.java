package com.sun.javafx.sg.prism;

// Декомпилировано с демаппингом из: com/sun/javafx/sg/prism/NGGroup.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class NGGroup extends com.sun.javafx.sg.prism.NGNode {

    // ========== ПОЛЯ ==========
    private com.sun.scenario.effect.Blend$Mode blendMode;
    private java.util.List children;
    private java.util.List unmod;
    private java.util.List removed;
    private final java.util.List viewOrderChildren;
    private static final int REGION_INTERSECTS_MASK = 357913941;

    // ========== МЕТОДЫ ==========

    public NGGroup() {
        // Байткод инструкций: 23
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.<init>, java.util.ArrayList.<init>, java.util.Collections.unmodifiableList
        // Доступ к полям: com.sun.scenario.effect.Blend$Mode.SRC_OVER, com.sun.javafx.sg.prism.NGGroup.blendMode, com.sun.javafx.sg.prism.NGGroup.children, com.sun.javafx.sg.prism.NGGroup.unmod, com.sun.javafx.sg.prism.NGGroup.viewOrderChildren
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List getChildren() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGGroup.unmod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void add(int arg0, com.sun.javafx.sg.prism.NGNode arg1) {
        // Байткод инструкций: 46
        // Строковые константы: "invalid index"
        // Вызовы методов: java.util.List.size, java.lang.IndexOutOfBoundsException.<init>, com.sun.javafx.sg.prism.NGNode.setParent, java.util.List.add, com.sun.javafx.sg.prism.NGNode.markDirty
        // Доступ к полям: com.sun.javafx.sg.prism.NGGroup.children, com.sun.javafx.sg.prism.NGGroup.childDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clearFrom(int arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.List.size, java.util.List.subList, java.util.List.clear, com.sun.javafx.sg.prism.NGGroup.geometryChanged, com.sun.javafx.sg.prism.NGGroup.markTreeDirtyNoIncrement
        // Доступ к полям: com.sun.javafx.sg.prism.NGGroup.children, com.sun.javafx.sg.prism.NGGroup.childDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List getRemovedChildren() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGGroup.removed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addToRemoved(com.sun.javafx.sg.prism.NGNode arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: java.util.ArrayList.<init>, java.util.List.add, java.util.List.clear
        // Доступ к полям: com.sun.javafx.sg.prism.NGGroup.removed, com.sun.javafx.sg.prism.NGGroup.dirtyChildrenAccumulated
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void clearDirty() {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.clearDirty, java.util.List.clear
        // Доступ к полям: com.sun.javafx.sg.prism.NGGroup.removed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove(com.sun.javafx.sg.prism.NGNode arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.List.remove, com.sun.javafx.sg.prism.NGGroup.geometryChanged, com.sun.javafx.sg.prism.NGGroup.markTreeDirtyNoIncrement
        // Доступ к полям: com.sun.javafx.sg.prism.NGGroup.children, com.sun.javafx.sg.prism.NGGroup.childDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove(int arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.List.remove, com.sun.javafx.sg.prism.NGGroup.geometryChanged, com.sun.javafx.sg.prism.NGGroup.markTreeDirtyNoIncrement
        // Доступ к полям: com.sun.javafx.sg.prism.NGGroup.children, com.sun.javafx.sg.prism.NGGroup.childDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.List.clear, com.sun.javafx.sg.prism.NGGroup.geometryChanged, com.sun.javafx.sg.prism.NGGroup.markTreeDirtyNoIncrement
        // Доступ к полям: com.sun.javafx.sg.prism.NGGroup.children, com.sun.javafx.sg.prism.NGGroup.childDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.util.List getOrderedChildren() {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.List.isEmpty
        // Доступ к полям: com.sun.javafx.sg.prism.NGGroup.viewOrderChildren, com.sun.javafx.sg.prism.NGGroup.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setViewOrderChildren(java.util.List arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.util.List.clear, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.sun.javafx.scene.NodeHelper.getPeer
        // Доступ к полям: com.sun.javafx.sg.prism.NGGroup.viewOrderChildren
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setBlendMode(java.lang.Object arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "Mode must be non-null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.sun.javafx.sg.prism.NGGroup.visualsChanged
        // Доступ к полям: com.sun.javafx.sg.prism.NGGroup.blendMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void renderForcedContent(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.javafx.sg.prism.NGGroup.getOrderedChildren, java.util.List.size, java.util.List.get, com.sun.javafx.sg.prism.NGNode.renderForcedContent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void renderContent(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 212
        // Вызовы методов: com.sun.javafx.sg.prism.NGGroup.getOrderedChildren, com.sun.prism.Graphics.getRenderRoot, com.sun.javafx.sg.prism.NodePath.hasNext, com.sun.javafx.sg.prism.NodePath.next, com.sun.javafx.sg.prism.NodePath.getCurrentNode и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGGroup.blendMode, com.sun.scenario.effect.Blend$Mode.SRC_OVER, com.sun.javafx.geom.Rectangle.x, com.sun.javafx.geom.Rectangle.y, com.sun.javafx.geom.Rectangle.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean hasOverlappingContents() {
        // Байткод инструкций: 37
        // Вызовы методов: com.sun.javafx.sg.prism.NGGroup.getOrderedChildren, java.util.List.size, java.util.List.get, com.sun.javafx.sg.prism.NGNode.hasOverlappingContents
        // Доступ к полям: com.sun.javafx.sg.prism.NGGroup.blendMode, com.sun.scenario.effect.Blend$Mode.SRC_OVER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.List.isEmpty
        // Доступ к полям: com.sun.javafx.sg.prism.NGGroup.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean hasVisuals() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean needsBlending() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.sg.prism.NGGroup.getNodeBlendMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected com.sun.javafx.sg.prism.NGNode$RenderRootResult computeRenderRoot(com.sun.javafx.sg.prism.NodePath arg0, com.sun.javafx.geom.RectBounds arg1, int arg2, com.sun.javafx.geom.transform.BaseTransform arg3, com.sun.javafx.geom.transform.GeneralTransform3D arg4) {
        // Байткод инструкций: 197
        // Вызовы методов: com.sun.javafx.sg.prism.NGGroup.isVisible, com.sun.javafx.sg.prism.NGGroup.getOpacity, com.sun.javafx.sg.prism.NGGroup.getEffect, com.sun.scenario.effect.Effect.reducesOpaquePixels, com.sun.javafx.sg.prism.NGGroup.needsBlending и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGGroup.cullingBits, com.sun.javafx.sg.prism.NGNode$RenderRootResult.NO_RENDER_ROOT, com.sun.javafx.sg.prism.NGGroup.TEMP_TRANSFORM, com.sun.javafx.sg.prism.NGNode$RenderRootResult.HAS_RENDER_ROOT, com.sun.javafx.sg.prism.NGNode$RenderRootResult.HAS_RENDER_ROOT_AND_IS_CLEAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void markCullRegions(com.sun.javafx.geom.DirtyRegionContainer arg0, int arg1, com.sun.javafx.geom.transform.BaseTransform arg2, com.sun.javafx.geom.transform.GeneralTransform3D arg3) {
        // Байткод инструкций: 101
        // Числовые константы: 357913941
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.markCullRegions, com.sun.javafx.geom.transform.BaseTransform.getMxx, com.sun.javafx.geom.transform.BaseTransform.getMxy, com.sun.javafx.geom.transform.BaseTransform.getMxz, com.sun.javafx.geom.transform.BaseTransform.getMxt и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGGroup.cullingBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawDirtyOpts(com.sun.javafx.geom.transform.BaseTransform arg0, com.sun.javafx.geom.transform.GeneralTransform3D arg1, com.sun.javafx.geom.Rectangle arg2, int[] arg3, int arg4) {
        // Байткод инструкций: 41
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.drawDirtyOpts, com.sun.javafx.geom.transform.BaseTransform.copy, com.sun.javafx.sg.prism.NGGroup.getTransform, com.sun.javafx.geom.transform.BaseTransform.deriveWithConcatenation, com.sun.javafx.sg.prism.NGGroup.getOrderedChildren
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
