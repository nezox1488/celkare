package com.sun.javafx.scene;

// Декомпилировано с демаппингом из: com/sun/javafx/scene/NodeHelper$NodeAccessor.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface NodeHelper$NodeAccessor {

    // ========== МЕТОДЫ ==========

    public abstract com.sun.javafx.scene.NodeHelper getHelper(javafx.scene.Node arg0);

    public abstract void setHelper(javafx.scene.Node arg0, com.sun.javafx.scene.NodeHelper arg1);

    public abstract void doMarkDirty(javafx.scene.Node arg0, com.sun.javafx.scene.DirtyBits arg1);

    public abstract void doUpdatePeer(javafx.scene.Node arg0);

    public abstract com.sun.javafx.geom.transform.BaseTransform getLeafTransform(javafx.scene.Node arg0);

    public abstract javafx.geometry.Bounds doComputeLayoutBounds(javafx.scene.Node arg0);

    public abstract void doTransformsChanged(javafx.scene.Node arg0);

    public abstract void doPickNodeLocal(javafx.scene.Node arg0, com.sun.javafx.geom.PickRay arg1, com.sun.javafx.scene.input.PickResultChooser arg2);

    public abstract boolean doComputeIntersects(javafx.scene.Node arg0, com.sun.javafx.geom.PickRay arg1, com.sun.javafx.scene.input.PickResultChooser arg2);

    public abstract void doGeomChanged(javafx.scene.Node arg0);

    public abstract void doNotifyLayoutBoundsChanged(javafx.scene.Node arg0);

    public abstract void doProcessCSS(javafx.scene.Node arg0);

    public abstract boolean isDirty(javafx.scene.Node arg0, com.sun.javafx.scene.DirtyBits arg1);

    public abstract boolean isDirtyEmpty(javafx.scene.Node arg0);

    public abstract void syncPeer(javafx.scene.Node arg0);

    public abstract com.sun.javafx.sg.prism.NGNode getPeer(javafx.scene.Node arg0);

    public abstract void layoutBoundsChanged(javafx.scene.Node arg0);

    public abstract void setShowMnemonics(javafx.scene.Node arg0, boolean arg1);

    public abstract boolean isShowMnemonics(javafx.scene.Node arg0);

    public abstract javafx.beans.property.BooleanProperty showMnemonicsProperty(javafx.scene.Node arg0);

    public abstract boolean traverse(javafx.scene.Node arg0, com.sun.javafx.scene.traversal.Direction arg1);

    public abstract double getPivotX(javafx.scene.Node arg0);

    public abstract double getPivotY(javafx.scene.Node arg0);

    public abstract double getPivotZ(javafx.scene.Node arg0);

    public abstract void pickNode(javafx.scene.Node arg0, com.sun.javafx.geom.PickRay arg1, com.sun.javafx.scene.input.PickResultChooser arg2);

    public abstract boolean intersects(javafx.scene.Node arg0, com.sun.javafx.geom.PickRay arg1, com.sun.javafx.scene.input.PickResultChooser arg2);

    public abstract double intersectsBounds(javafx.scene.Node arg0, com.sun.javafx.geom.PickRay arg1);

    public abstract void layoutNodeForPrinting(javafx.scene.Node arg0);

    public abstract boolean isDerivedDepthTest(javafx.scene.Node arg0);

    public abstract javafx.scene.SubScene getSubScene(javafx.scene.Node arg0);

    public abstract void setLabeledBy(javafx.scene.Node arg0, javafx.scene.Node arg1);

    public abstract com.sun.glass.ui.Accessible getAccessible(javafx.scene.Node arg0);

    public abstract void reapplyCSS(javafx.scene.Node arg0);

    public abstract void recalculateRelativeSizeProperties(javafx.scene.Node arg0, javafx.scene.text.Font arg1);

    public abstract boolean isTreeVisible(javafx.scene.Node arg0);

    public abstract javafx.beans.binding.BooleanExpression treeVisibleProperty(javafx.scene.Node arg0);

    public abstract boolean isTreeShowing(javafx.scene.Node arg0);

    public abstract java.util.List getMatchingStyles(javafx.css.CssMetaData arg0, javafx.css.Styleable arg1);

    public abstract java.util.Map findStyles(javafx.scene.Node arg0, java.util.Map arg1);

}
