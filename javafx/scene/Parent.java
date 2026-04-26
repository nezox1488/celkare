package javafx.scene;

// Декомпилировано с демаппингом из: javafx/scene/Parent.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class Parent extends javafx.scene.Node {

    // ========== ПОЛЯ ==========
    static final int DIRTY_CHILDREN_THRESHOLD = 10;
    private static final boolean warnOnAutoMove;
    private static final int REMOVED_CHILDREN_THRESHOLD = 20;
    private boolean removedChildrenOptimizationDisabled;
    private final java.util.Set childSet;
    private int startIdx;
    private int pgChildrenSize;
    private final java.util.List viewOrderChildren;
    private boolean childrenTriggerPermutation;
    private java.util.List removed;
    private boolean geomChanged;
    private boolean childSetModified;
    private final javafx.collections.ObservableList children;
    private final javafx.collections.ObservableList unmodifiableChildren;
    private java.util.List unmodifiableManagedChildren;
    private com.sun.javafx.scene.traversal.ParentTraversalEngine traversalEngine;
    private javafx.beans.property.ReadOnlyBooleanWrapper needsLayout;
    com.sun.javafx.scene.LayoutFlags layoutFlag;
    private boolean performingLayout;
    private boolean sizeCacheClear;
    private double prefWidthCache;
    private double prefHeightCache;
    private double minWidthCache;
    private double minHeightCache;
    private boolean forceParentLayout;
    private javafx.scene.Node currentLayoutChild;
    private boolean sceneRoot;
    boolean layoutRoot;
    private final javafx.collections.ObservableList stylesheets;
    private com.sun.javafx.geom.BaseBounds tmp;
    private com.sun.javafx.geom.BaseBounds cachedBounds;
    private boolean cachedBoundsInvalid;
    private int dirtyChildrenCount;
    private java.util.ArrayList dirtyChildren;
    private javafx.scene.Node top;
    private javafx.scene.Node left;
    private javafx.scene.Node bottom;
    private javafx.scene.Node right;
    private javafx.scene.Node near;
    private javafx.scene.Node far;
    private final int LEFT_INVALID = 1;
    private final int TOP_INVALID = 2;
    private final int NEAR_INVALID = 4;
    private final int RIGHT_INVALID = 8;
    private final int BOTTOM_INVALID = 16;
    private final int FAR_INVALID = 32;
    private javafx.scene.Node currentlyProcessedChild;

    // ========== МЕТОДЫ ==========

    private void doUpdatePeer() {
        // Байткод инструкций: 121
        // Вызовы методов: javafx.scene.Parent.getPeer, com.sun.javafx.util.Utils.assertionEnabled, com.sun.javafx.sg.prism.NGGroup.getChildren, java.util.List.size, java.io.PrintStream.println и другие...
        // Доступ к полям: javafx.scene.Parent.pgChildrenSize, java.lang.System.err, com.sun.javafx.scene.DirtyBits.PARENT_CHILDREN, javafx.scene.Parent.startIdx, javafx.scene.Parent.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void validatePG() {
        // Байткод инструкций: 81
        // Строковые константы: "validation of PGGroup children..."
        // Вызовы методов: javafx.scene.Parent.getPeer, com.sun.javafx.sg.prism.NGGroup.getChildren, java.util.List.size, javafx.collections.ObservableList.size, java.io.PrintStream.println и другие...
        // Доступ к полям: javafx.scene.Parent.children, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void printSeq(java.lang.String arg0, java.util.List arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.io.PrintStream.println
        // Доступ к полям: java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void markViewOrderChildrenDirty() {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.List.clear, com.sun.javafx.scene.NodeHelper.markDirty
        // Доступ к полям: javafx.scene.Parent.viewOrderChildren, com.sun.javafx.scene.DirtyBits.PARENT_CHILDREN_VIEW_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void computeViewOrderChildren() {
        // Байткод инструкций: 45
        // Вызовы методов: javafx.collections.ObservableList.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, javafx.scene.Node.getViewOrder, java.util.List.clear
        // Доступ к полям: javafx.scene.Parent.children, javafx.scene.Parent.viewOrderChildren
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.util.List getOrderedChildren() {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.scene.Parent.isDirty, javafx.scene.Parent.computeViewOrderChildren, java.util.List.isEmpty
        // Доступ к полям: com.sun.javafx.scene.DirtyBits.PARENT_CHILDREN_VIEW_ORDER, javafx.scene.Parent.viewOrderChildren, javafx.scene.Parent.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected javafx.collections.ObservableList getChildren() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.Parent.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.collections.ObservableList getChildrenUnmodifiable() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.Parent.unmodifiableChildren
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.List getManagedChildren() {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.ArrayList.<init>, javafx.collections.ObservableList.size, javafx.collections.ObservableList.get, javafx.scene.Node.isManaged, java.util.List.add
        // Доступ к полям: javafx.scene.Parent.unmodifiableManagedChildren, javafx.scene.Parent.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final void managedChildChanged() {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.Parent.requestLayout
        // Доступ к полям: javafx.scene.Parent.unmodifiableManagedChildren
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void toFront(javafx.scene.Node arg0) {
        // Байткод инструкций: 51
        // Строковые константы: "specified node is not in the l..."
        // Вызовы методов: com.sun.javafx.util.Utils.assertionEnabled, java.util.Set.contains, java.lang.AssertionError.<init>, javafx.collections.ObservableList.size, javafx.collections.ObservableList.get и другие...
        // Доступ к полям: javafx.scene.Parent.childSet, javafx.scene.Parent.children, javafx.scene.Parent.childrenTriggerPermutation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void toBack(javafx.scene.Node arg0) {
        // Байткод инструкций: 47
        // Строковые константы: "specified node is not in the l..."
        // Вызовы методов: com.sun.javafx.util.Utils.assertionEnabled, java.util.Set.contains, java.lang.AssertionError.<init>, javafx.collections.ObservableList.get, javafx.collections.ObservableList.remove
        // Доступ к полям: javafx.scene.Parent.childSet, javafx.scene.Parent.children, javafx.scene.Parent.childrenTriggerPermutation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void scenesChanged(javafx.scene.Scene arg0, javafx.scene.SubScene arg1, javafx.scene.Scene arg2, javafx.scene.SubScene arg3) {
        // Байткод инструкций: 92
        // Вызовы методов: com.sun.javafx.css.StyleManager.getInstance, com.sun.javafx.css.StyleManager.forget, java.util.List.clear, javafx.collections.ObservableList.size, javafx.collections.ObservableList.get и другие...
        // Доступ к полям: javafx.scene.Parent.removed, javafx.scene.Parent.children, javafx.scene.Parent.layoutFlag, com.sun.javafx.scene.LayoutFlags.CLEAN, javafx.scene.Parent.sceneRoot
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setDerivedDepthTest(boolean arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: javafx.scene.Node.setDerivedDepthTest, javafx.collections.ObservableList.size, javafx.collections.ObservableList.get, javafx.scene.Node.computeDerivedDepthTest
        // Доступ к полям: javafx.scene.Parent.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean pickChildrenNode(com.sun.javafx.geom.PickRay arg0, com.sun.javafx.scene.input.PickResultChooser arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: javafx.scene.Parent.getOrderedChildren, java.util.List.size, java.util.List.get, javafx.scene.Node.pickNode, com.sun.javafx.scene.input.PickResultChooser.isClosed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void doPickNodeLocal(com.sun.javafx.geom.PickRay arg0, com.sun.javafx.scene.input.PickResultChooser arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: javafx.scene.Parent.intersectsBounds, java.lang.Double.isNaN, javafx.scene.Parent.pickChildrenNode, javafx.scene.Parent.isPickOnBounds, com.sun.javafx.scene.input.PickResultChooser.computePoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isConnected() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Node.isConnected
        // Доступ к полям: javafx.scene.Parent.sceneRoot
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public javafx.scene.Node lookup(java.lang.String arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: javafx.scene.Node.lookup, javafx.collections.ObservableList.size, javafx.collections.ObservableList.get
        // Доступ к полям: javafx.scene.Parent.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.List lookupAll(javafx.css.Selector arg0, java.util.List arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: javafx.scene.Node.lookupAll, javafx.collections.ObservableList.size, javafx.collections.ObservableList.get
        // Доступ к полям: javafx.scene.Parent.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final void setTraversalEngine(com.sun.javafx.scene.traversal.ParentTraversalEngine arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.scene.Parent.traversalEngine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final com.sun.javafx.scene.traversal.ParentTraversalEngine getTraversalEngine() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.Parent.traversalEngine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void setNeedsLayout(boolean arg0) {
        // Байткод инструкций: 56
        // Вызовы методов: javafx.scene.Parent.markDirtyLayout, javafx.collections.ObservableList.size, javafx.collections.ObservableList.get, javafx.scene.Parent.setLayoutFlag и другие...
        // Доступ к полям: javafx.scene.Parent.layoutFlag, com.sun.javafx.scene.LayoutFlags.NEEDS_LAYOUT, javafx.scene.Parent.children, com.sun.javafx.scene.LayoutFlags.CLEAN, com.sun.javafx.scene.LayoutFlags.DIRTY_BRANCH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isNeedsLayout() {
        // Байткод инструкций: 10
        // Доступ к полям: javafx.scene.Parent.layoutFlag, com.sun.javafx.scene.LayoutFlags.NEEDS_LAYOUT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.ReadOnlyBooleanProperty needsLayoutProperty() {
        // Байткод инструкций: 23
        // Строковые константы: "needsLayout"
        // Вызовы методов: javafx.beans.property.ReadOnlyBooleanWrapper.<init>
        // Доступ к полям: javafx.scene.Parent.needsLayout, javafx.scene.Parent.layoutFlag, com.sun.javafx.scene.LayoutFlags.NEEDS_LAYOUT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean isPerformingLayout() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.Parent.performingLayout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void setLayoutFlag(com.sun.javafx.scene.LayoutFlags arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: javafx.beans.property.ReadOnlyBooleanWrapper.set
        // Доступ к полям: javafx.scene.Parent.needsLayout, com.sun.javafx.scene.LayoutFlags.NEEDS_LAYOUT, javafx.scene.Parent.layoutFlag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void markDirtyLayout(boolean arg0, boolean arg1) {
        // Байткод инструкций: 32
        // Вызовы методов: javafx.scene.Parent.setLayoutFlag, com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.requestNextPulse, javafx.scene.Parent.getSubScene, javafx.scene.SubScene.setDirtyLayout
        // Доступ к полям: com.sun.javafx.scene.LayoutFlags.NEEDS_LAYOUT, javafx.scene.Parent.layoutRoot, javafx.scene.Parent.sceneRoot
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void requestLayout() {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.Parent.clearSizeCache, javafx.scene.Parent.markDirtyLayout
        // Доступ к полям: javafx.scene.Parent.forceParentLayout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void requestLayout(boolean arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.Parent.requestLayout
        // Доступ к полям: javafx.scene.Parent.forceParentLayout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void requestParentLayout() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Parent.requestParentLayout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void requestParentLayout(boolean arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.scene.Parent.getParent, javafx.scene.Parent.requestLayout
        // Доступ к полям: javafx.scene.Parent.layoutRoot, javafx.scene.Parent.performingLayout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void clearSizeCache() {
        // Байткод инструкций: 21
        // Числовые константы: -1.0, -1.0, -1.0, -1.0
        // Доступ к полям: javafx.scene.Parent.sizeCacheClear, javafx.scene.Parent.prefWidthCache, javafx.scene.Parent.prefHeightCache, javafx.scene.Parent.minWidthCache, javafx.scene.Parent.minHeightCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double prefWidth(double arg0) {
        // Байткод инструкций: 54
        // Числовые константы: -1.0, -1.0, -1.0
        // Вызовы методов: javafx.scene.Parent.computePrefWidth, java.lang.Double.isNaN и другие...
        // Доступ к полям: javafx.scene.Parent.prefWidthCache, javafx.scene.Parent.sizeCacheClear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double prefHeight(double arg0) {
        // Байткод инструкций: 54
        // Числовые константы: -1.0, -1.0, -1.0
        // Вызовы методов: javafx.scene.Parent.computePrefHeight, java.lang.Double.isNaN и другие...
        // Доступ к полям: javafx.scene.Parent.prefHeightCache, javafx.scene.Parent.sizeCacheClear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double minWidth(double arg0) {
        // Байткод инструкций: 54
        // Числовые константы: -1.0, -1.0, -1.0
        // Вызовы методов: javafx.scene.Parent.computeMinWidth, java.lang.Double.isNaN и другие...
        // Доступ к полям: javafx.scene.Parent.minWidthCache, javafx.scene.Parent.sizeCacheClear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double minHeight(double arg0) {
        // Байткод инструкций: 54
        // Числовые константы: -1.0, -1.0, -1.0
        // Вызовы методов: javafx.scene.Parent.computeMinHeight, java.lang.Double.isNaN и другие...
        // Доступ к полям: javafx.scene.Parent.minHeightCache, javafx.scene.Parent.sizeCacheClear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected double computePrefWidth(double arg0) {
        // Байткод инструкций: 58
        // Числовые константы: -1.0, -1.0, -1.0
        // Вызовы методов: javafx.collections.ObservableList.size, javafx.collections.ObservableList.get, javafx.scene.Node.isManaged, javafx.scene.Node.getLayoutBounds, javafx.geometry.Bounds.getMinX и другие...
        // Доступ к полям: javafx.scene.Parent.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected double computePrefHeight(double arg0) {
        // Байткод инструкций: 58
        // Числовые константы: -1.0, -1.0, -1.0
        // Вызовы методов: javafx.collections.ObservableList.size, javafx.collections.ObservableList.get, javafx.scene.Node.isManaged, javafx.scene.Node.getLayoutBounds, javafx.geometry.Bounds.getMinY и другие...
        // Доступ к полям: javafx.scene.Parent.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected double computeMinWidth(double arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Parent.prefWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected double computeMinHeight(double arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Parent.prefHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getBaselineOffset() {
        // Байткод инструкций: 44
        // Числовые константы: -Infinity
        // Вызовы методов: javafx.collections.ObservableList.size, javafx.collections.ObservableList.get, javafx.scene.Node.isManaged, javafx.scene.Node.getBaselineOffset, javafx.scene.Node.getLayoutBounds
        // Доступ к полям: javafx.scene.Parent.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    boolean isCurrentLayoutChild(javafx.scene.Node arg0) {
        // Байткод инструкций: 10
        // Доступ к полям: javafx.scene.Parent.currentLayoutChild
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void layout() {
        // Байткод инструкций: 70
        // Вызовы методов: javafx.scene.Parent.setLayoutFlag, com.sun.javafx.scene.LayoutFlags.ordinal, javafx.scene.Parent.layoutChildren, javafx.collections.ObservableList.size, javafx.collections.ObservableList.get и другие...
        // Доступ к полям: javafx.scene.Parent.layoutFlag, com.sun.javafx.scene.LayoutFlags.CLEAN, javafx.scene.Parent$5.$SwitchMap$com$sun$javafx$scene$LayoutFlags, javafx.scene.Parent.performingLayout, javafx.scene.Parent.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void layoutChildren() {
        // Байткод инструкций: 35
        // Вызовы методов: javafx.collections.ObservableList.size, javafx.collections.ObservableList.get, javafx.scene.Node.isResizable, javafx.scene.Node.isManaged, javafx.scene.Node.autosize
        // Доступ к полям: javafx.scene.Parent.children, javafx.scene.Parent.currentLayoutChild
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void notifyManagedChanged() {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.Parent.isManaged
        // Доступ к полям: javafx.scene.Parent.sceneRoot, javafx.scene.Parent.layoutRoot
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean isSceneRoot() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.Parent.sceneRoot
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.collections.ObservableList getStylesheets() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.Parent.stylesheets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.List doGetAllParentStylesheets() {
        // Байткод инструкций: 51
        // Вызовы методов: javafx.scene.Parent.getParent, com.sun.javafx.scene.ParentHelper.getAllParentStylesheets, javafx.collections.ObservableList.isEmpty, javafx.collections.ObservableList.size, java.util.ArrayList.<init> и другие...
        // Доступ к полям: javafx.scene.Parent.stylesheets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void doProcessCSS() {
        // Байткод инструкций: 68
        // Вызовы методов: javafx.scene.Node.processCSS, com.sun.javafx.scene.ParentHelper.superProcessCSS, javafx.collections.ObservableList.isEmpty, javafx.collections.ObservableList.size, javafx.collections.ObservableList.toArray и другие...
        // Доступ к полям: javafx.scene.Parent.cssFlag, com.sun.javafx.scene.CssFlags.CLEAN, com.sun.javafx.scene.CssFlags.DIRTY_BRANCH, javafx.scene.Parent.children, com.sun.javafx.scene.CssFlags.UPDATE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected Parent() {
        // Байткод инструкций: 119
        // Числовые константы: -1.0, -1.0, -1.0, -1.0
        // Вызовы методов: javafx.scene.Node.<init>, java.util.HashSet.<init>, java.util.ArrayList.<init>, javafx.scene.Parent$2.<init>, javafx.scene.Parent$3.<init> и другие...
        // Доступ к полям: javafx.scene.Parent.removedChildrenOptimizationDisabled, javafx.scene.Parent.childSet, javafx.scene.Parent.startIdx, javafx.scene.Parent.pgChildrenSize, javafx.scene.Parent.viewOrderChildren
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.javafx.sg.prism.NGNode doCreatePeer() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.sg.prism.NGGroup.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void nodeResolvedOrientationChanged() {
        // Байткод инструкций: 20
        // Вызовы методов: javafx.collections.ObservableList.size, javafx.collections.ObservableList.get, javafx.scene.Node.parentResolvedOrientationInvalidated
        // Доступ к полям: javafx.scene.Parent.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.javafx.geom.BaseBounds doComputeGeomBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 234
        // Числовые константы: 1.7976931348623157E308, 1.7976931348623157E308, 1.7976931348623157E308, 4.9E-324, 4.9E-324 и еще 1
        // Вызовы методов: javafx.collections.ObservableList.isEmpty, com.sun.javafx.geom.BaseBounds.makeEmpty, com.sun.javafx.geom.transform.BaseTransform.isTranslateOrIdentity, javafx.scene.Parent.recomputeBounds, java.util.ArrayList.clear и другие...
        // Доступ к полям: javafx.scene.Parent.children, javafx.scene.Parent.cachedBoundsInvalid, javafx.scene.Parent.dirtyChildren, javafx.scene.Parent.dirtyChildrenCount, javafx.scene.Parent.cachedBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void setChildDirty(javafx.scene.Node arg0, boolean arg1) {
        // Байткод инструкций: 45
        // Вызовы методов: java.util.ArrayList.add, java.util.ArrayList.remove
        // Доступ к полям: javafx.scene.Node.boundsChanged, javafx.scene.Parent.dirtyChildren, javafx.scene.Parent.dirtyChildrenCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void childIncluded(javafx.scene.Node arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.Parent.setChildDirty
        // Доступ к полям: javafx.scene.Parent.cachedBoundsInvalid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void childExcluded(javafx.scene.Node arg0) {
        // Байткод инструкций: 71
        // Вызовы методов: javafx.scene.Parent.setChildDirty и другие...
        // Доступ к полям: javafx.scene.Parent.left, javafx.scene.Parent.cachedBoundsInvalid, javafx.scene.Parent.top, javafx.scene.Parent.near, javafx.scene.Parent.right
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void recomputeBounds() {
        // Байткод инструкций: 87
        // Вызовы методов: javafx.collections.ObservableList.isEmpty, com.sun.javafx.geom.BaseBounds.makeEmpty, javafx.collections.ObservableList.size, javafx.collections.ObservableList.get, javafx.scene.Node.isVisible и другие...
        // Доступ к полям: javafx.scene.Parent.children, javafx.scene.Parent.cachedBounds, javafx.scene.Node.boundsChanged, com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM, javafx.scene.Parent.far
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean updateCachedBounds(java.util.List arg0, int arg1) {
        // Байткод инструкций: 275
        // Вызовы методов: com.sun.javafx.geom.BaseBounds.isEmpty, javafx.scene.Parent.createCachedBounds, com.sun.javafx.geom.BaseBounds.getMinX, com.sun.javafx.geom.BaseBounds.getMinY, com.sun.javafx.geom.BaseBounds.getMinZ и другие...
        // Доступ к полям: javafx.scene.Parent.cachedBounds, javafx.scene.Parent.left, javafx.scene.Node.boundsChanged, javafx.scene.Parent.top, javafx.scene.Parent.near
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void createCachedBounds(java.util.List arg0) {
        // Байткод инструкций: 231
        // Вызовы методов: java.util.List.size, java.util.List.get, javafx.scene.Node.isVisible, javafx.scene.Node.getTransformedBounds, com.sun.javafx.geom.BaseBounds.isEmpty и другие...
        // Доступ к полям: javafx.scene.Node.boundsChanged, javafx.scene.Parent.tmp, com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM, javafx.scene.Parent.far, javafx.scene.Parent.bottom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void updateBounds() {
        // Байткод инструкций: 22
        // Вызовы методов: javafx.collections.ObservableList.size, javafx.collections.ObservableList.get, javafx.scene.Node.updateBounds
        // Доступ к полям: javafx.scene.Parent.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.javafx.geom.BaseBounds getChildTransformedBounds(javafx.scene.Node arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.javafx.geom.BaseBounds arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Node.getTransformedBounds
        // Доступ к полям: javafx.scene.Parent.currentlyProcessedChild
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void childBoundsChanged(javafx.scene.Node arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: javafx.scene.Parent.setChildDirty, com.sun.javafx.scene.NodeHelper.geomChanged
        // Доступ к полям: javafx.scene.Parent.currentlyProcessedChild, javafx.scene.Parent.cachedBoundsInvalid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void childVisibilityChanged(javafx.scene.Node arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.Node.isVisible, javafx.scene.Parent.childIncluded, javafx.scene.Parent.childExcluded, com.sun.javafx.scene.NodeHelper.geomChanged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean doComputeContains(double arg0, double arg1) {
        // Байткод инструкций: 54
        // Вызовы методов: com.sun.javafx.util.TempState.getInstance, javafx.collections.ObservableList.size, javafx.collections.ObservableList.get, javafx.scene.Node.parentToLocal, javafx.scene.Node.contains и другие...
        // Доступ к полям: com.sun.javafx.util.TempState.point, javafx.scene.Parent.children, com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object queryAccessibleAttribute(javafx.scene.AccessibleAttribute arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.AccessibleAttribute.ordinal, javafx.scene.Parent.getChildrenUnmodifiable, javafx.scene.Node.queryAccessibleAttribute
        // Доступ к полям: javafx.scene.Parent$5.$SwitchMap$javafx$scene$AccessibleAttribute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void releaseAccessible() {
        // Байткод инструкций: 24
        // Вызовы методов: javafx.collections.ObservableList.size, javafx.collections.ObservableList.get, javafx.scene.Node.releaseAccessible
        // Доступ к полям: javafx.scene.Parent.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.util.List test_getRemoved() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.Parent.removed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.List test_getViewOrderChildren() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.Parent.viewOrderChildren
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int lambda$computeViewOrderChildren$0(javafx.scene.Node arg0, javafx.scene.Node arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: javafx.scene.Node.getViewOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
