package javafx.scene;

// Декомпилировано с демаппингом из: javafx/scene/Node.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class Node implements javafx.event.EventTarget, javafx.css.Styleable {

    // ========== ПОЛЯ ==========
    private com.sun.javafx.scene.NodeHelper nodeHelper;
    private java.util.Set dirtyBits;
    private com.sun.javafx.geom.BaseBounds _geomBounds;
    private com.sun.javafx.geom.BaseBounds _txBounds;
    private boolean pendingUpdateBounds;
    private static final java.lang.Object USER_DATA_KEY;
    private javafx.collections.ObservableMap properties;
    private javafx.beans.property.ReadOnlyObjectWrapper parent;
    private final javafx.beans.InvalidationListener parentDisabledChangedListener;
    private final javafx.beans.InvalidationListener parentTreeVisibleChangedListener;
    private javafx.scene.SubScene subScene;
    private javafx.scene.Node$ReadOnlyObjectWrapperManualFire scene;
    private javafx.beans.property.StringProperty field4;
    private javafx.collections.ObservableList styleClass;
    private javafx.beans.property.StringProperty style;
    private javafx.beans.property.BooleanProperty visible;
    private javafx.beans.property.DoubleProperty opacity;
    private javafx.beans.property.ObjectProperty blendMode;
    private boolean derivedDepthTest;
    private javafx.beans.property.BooleanProperty pickOnBounds;
    private javafx.beans.property.ReadOnlyBooleanWrapper disabled;
    private javafx.scene.Node clipParent;
    private com.sun.javafx.sg.prism.NGNode peer;
    private javafx.beans.property.BooleanProperty managed;
    private javafx.beans.property.DoubleProperty layoutX;
    private javafx.beans.property.DoubleProperty layoutY;
    public static final double BASELINE_OFFSET_SAME_AS_HEIGHT = -Infinity;
    private javafx.scene.Node$LazyBoundsProperty layoutBounds;
    private com.sun.javafx.geom.transform.BaseTransform localToParentTx;
    private boolean transformDirty;
    private com.sun.javafx.geom.BaseBounds txBounds;
    private com.sun.javafx.geom.BaseBounds geomBounds;
    private com.sun.javafx.geom.BaseBounds localBounds;
    boolean boundsChanged;
    private boolean geomBoundsInvalid;
    private boolean localBoundsInvalid;
    private boolean txBoundsInvalid;
    private static final double EPSILON_ABSOLUTE = 1.0E-5;
    private javafx.scene.Node$NodeTransformation nodeTransformation;
    private static final double DEFAULT_TRANSLATE_X = 0.0;
    private static final double DEFAULT_TRANSLATE_Y = 0.0;
    private static final double DEFAULT_TRANSLATE_Z = 0.0;
    private static final double DEFAULT_SCALE_X = 1.0;
    private static final double DEFAULT_SCALE_Y = 1.0;
    private static final double DEFAULT_SCALE_Z = 1.0;
    private static final double DEFAULT_ROTATE = 0.0;
    private static final javafx.geometry.Point3D DEFAULT_ROTATION_AXIS;
    private com.sun.javafx.scene.EventHandlerProperties eventHandlerProperties;
    private javafx.beans.property.ObjectProperty nodeOrientation;
    private javafx.scene.Node$EffectiveOrientationProperty effectiveNodeOrientationProperty;
    private static final byte EFFECTIVE_ORIENTATION_LTR = 0;
    private static final byte EFFECTIVE_ORIENTATION_RTL = 1;
    private static final byte EFFECTIVE_ORIENTATION_MASK = 1;
    private static final byte AUTOMATIC_ORIENTATION_LTR = 0;
    private static final byte AUTOMATIC_ORIENTATION_RTL = 2;
    private static final byte AUTOMATIC_ORIENTATION_MASK = 2;
    private byte resolvedNodeOrientation;
    private javafx.scene.Node$MiscProperties miscProperties;
    private static final double DEFAULT_VIEW_ORDER = 0.0;
    private static final boolean DEFAULT_CACHE = 0;
    private static final javafx.scene.CacheHint DEFAULT_CACHE_HINT;
    private static final javafx.scene.Node DEFAULT_CLIP;
    private static final javafx.scene.Cursor DEFAULT_CURSOR;
    private static final javafx.scene.DepthTest DEFAULT_DEPTH_TEST;
    private static final boolean DEFAULT_DISABLE = 0;
    private static final javafx.scene.effect.Effect DEFAULT_EFFECT;
    private static final javafx.scene.input.InputMethodRequests DEFAULT_INPUT_METHOD_REQUESTS;
    private static final boolean DEFAULT_MOUSE_TRANSPARENT = 0;
    private javafx.beans.property.ReadOnlyBooleanWrapper hover;
    private javafx.beans.property.ReadOnlyBooleanWrapper pressed;
    private javafx.scene.Node$FocusedProperty focused;
    private javafx.beans.property.BooleanProperty focusTraversable;
    private boolean treeVisible;
    private javafx.scene.Node$TreeVisiblePropertyReadOnly treeVisibleRO;
    private boolean canReceiveFocus;
    private javafx.beans.property.BooleanProperty showMnemonics;
    private javafx.scene.Node labeledBy;
    private javafx.beans.property.ObjectProperty eventDispatcher;
    private com.sun.javafx.scene.NodeEventDispatcher internalEventDispatcher;
    private javafx.event.EventDispatcher preprocessMouseEventDispatcher;
    com.sun.javafx.scene.CssFlags cssFlag;
    final javafx.collections.ObservableSet pseudoClassStates;
    private final javafx.collections.ObservableSet unmodifiablePseudoClassStates;
    javafx.scene.CssStyleHelper styleHelper;
    private static final javafx.css.PseudoClass HOVER_PSEUDOCLASS_STATE;
    private static final javafx.css.PseudoClass PRESSED_PSEUDOCLASS_STATE;
    private static final javafx.css.PseudoClass DISABLED_PSEUDOCLASS_STATE;
    private static final javafx.css.PseudoClass FOCUSED_PSEUDOCLASS_STATE;
    private static final javafx.css.PseudoClass SHOW_MNEMONICS_PSEUDOCLASS_STATE;
    private static final com.sun.javafx.scene.BoundsAccessor boundsAccessor;
    private javafx.beans.property.ObjectProperty accessibleRole;
    javafx.scene.Node$AccessibilityProperties accessibilityProperties;
    com.sun.glass.ui.Accessible accessible;

    // ========== МЕТОДЫ ==========

    private void doMarkDirty(com.sun.javafx.scene.DirtyBits arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.Node.isDirtyEmpty, javafx.scene.Node.addToSceneDirtyList, java.util.Set.add
        // Доступ к полям: javafx.scene.Node.dirtyBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void addToSceneDirtyList() {
        // Байткод инструкций: 17
        // Вызовы методов: javafx.scene.Node.getScene, javafx.scene.Scene.addToDirtyList, javafx.scene.Node.getSubScene, javafx.scene.SubScene.setDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean isDirty(com.sun.javafx.scene.DirtyBits arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Set.contains
        // Доступ к полям: javafx.scene.Node.dirtyBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    final void clearDirty(com.sun.javafx.scene.DirtyBits arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Set.remove
        // Доступ к полям: javafx.scene.Node.dirtyBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void clearDirty() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Set.clear
        // Доступ к полям: javafx.scene.Node.dirtyBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isDirtyEmpty() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Set.isEmpty
        // Доступ к полям: javafx.scene.Node.dirtyBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    final void syncPeer() {
        // Байткод инструкций: 21
        // Вызовы методов: javafx.scene.Node.isDirtyEmpty, javafx.scene.Node.isDirty, com.sun.javafx.scene.NodeHelper.updatePeer, javafx.scene.Node.clearDirty
        // Доступ к полям: javafx.scene.Node.treeVisible, com.sun.javafx.scene.DirtyBits.NODE_VISIBLE, com.sun.javafx.scene.DirtyBits.NODE_FORCE_SYNC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void updateBounds() {
        // Байткод инструкций: 87
        // Вызовы методов: javafx.scene.Node.getClip, javafx.scene.Node.updateBounds, javafx.scene.Node.isDirty, com.sun.javafx.scene.NodeHelper.markDirty, javafx.scene.Node.updateLocalToParentTransform и другие...
        // Доступ к полям: javafx.scene.Node.treeVisible, com.sun.javafx.scene.DirtyBits.NODE_VISIBLE, com.sun.javafx.scene.DirtyBits.NODE_TRANSFORM, com.sun.javafx.scene.DirtyBits.NODE_TRANSFORMED_BOUNDS, com.sun.javafx.scene.DirtyBits.NODE_BOUNDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doUpdatePeer() {
        // Байткод инструкций: 189
        // Вызовы методов: javafx.scene.Node.getPeer, javafx.scene.Node.isDirty, javafx.scene.Node.getId, java.lang.Object.getClass, java.lang.Class.getSimpleName и другие...
        // Доступ к полям: com.sun.prism.impl.PrismSettings.printRenderGraph, com.sun.javafx.scene.DirtyBits.DEBUG, com.sun.javafx.scene.DirtyBits.NODE_TRANSFORM, javafx.scene.Node.localToParentTx, com.sun.javafx.scene.DirtyBits.NODE_VIEW_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.collections.ObservableMap getProperties() {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.HashMap.<init>, javafx.collections.FXCollections.observableMap
        // Доступ к полям: javafx.scene.Node.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasProperties() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.collections.ObservableMap.isEmpty
        // Доступ к полям: javafx.scene.Node.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setUserData(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.scene.Node.getProperties, javafx.collections.ObservableMap.put
        // Доступ к полям: javafx.scene.Node.USER_DATA_KEY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getUserData() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.getProperties, javafx.collections.ObservableMap.get
        // Доступ к полям: javafx.scene.Node.USER_DATA_KEY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final void setParent(javafx.scene.Parent arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.parentPropertyImpl, javafx.beans.property.ReadOnlyObjectWrapper.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.Parent getParent() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ReadOnlyObjectWrapper.get
        // Доступ к полям: javafx.scene.Node.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ReadOnlyObjectProperty parentProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.parentPropertyImpl, javafx.beans.property.ReadOnlyObjectWrapper.getReadOnlyProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.beans.property.ReadOnlyObjectWrapper parentPropertyImpl() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Node$2.<init>
        // Доступ к полям: javafx.scene.Node.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void invalidatedScenes(javafx.scene.Scene arg0, javafx.scene.SubScene arg1) {
        // Байткод инструкций: 117
        // Вызовы методов: javafx.scene.Node.sceneProperty, javafx.beans.property.ReadOnlyObjectProperty.get, javafx.scene.Node.getClip, javafx.scene.Node.setScenes, javafx.scene.Node.updateCanReceiveFocus и другие...
        // Доступ к полям: javafx.scene.Node.subScene, javafx.scene.Node.peer, javafx.scene.Node.scene, javafx.scene.Node.accessible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void setScenes(javafx.scene.Scene arg0, javafx.scene.SubScene arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: javafx.scene.Node.sceneProperty, javafx.beans.property.ReadOnlyObjectProperty.get, javafx.scene.Node$ReadOnlyObjectWrapperManualFire.set, javafx.scene.Node.invalidatedScenes, javafx.scene.SubScene.getRoot
        // Доступ к полям: javafx.scene.Node.subScene, javafx.scene.Node.scene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final javafx.scene.SubScene getSubScene() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.Node.subScene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.scene.Scene getScene() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node$ReadOnlyObjectWrapperManualFire.get
        // Доступ к полям: javafx.scene.Node.scene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ReadOnlyObjectProperty sceneProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node$ReadOnlyObjectWrapperManualFire.getReadOnlyProperty
        // Доступ к полям: javafx.scene.Node.scene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void scenesChanged(javafx.scene.Scene arg0, javafx.scene.SubScene arg1, javafx.scene.Scene arg2, javafx.scene.SubScene arg3) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setId(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.idProperty, javafx.beans.property.StringProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.String getId() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.StringProperty.get
        // Доступ к полям: javafx.scene.Node.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.StringProperty idProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Node$3.<init>
        // Доступ к полям: javafx.scene.Node.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.collections.ObservableList getStyleClass() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.Node.styleClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setStyle(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.styleProperty, javafx.beans.property.StringProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.String getStyle() {
        // Байткод инструкций: 12
        // Строковые константы: ""
        // Вызовы методов: javafx.beans.property.StringProperty.get
        // Доступ к полям: javafx.scene.Node.style
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.StringProperty styleProperty() {
        // Байткод инструкций: 14
        // Строковые константы: ""
        // Вызовы методов: javafx.scene.Node$5.<init>
        // Доступ к полям: javafx.scene.Node.style
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setVisible(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.visibleProperty, javafx.beans.property.BooleanProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isVisible() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.BooleanProperty.get
        // Доступ к полям: javafx.scene.Node.visible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.BooleanProperty visibleProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.Node$6.<init>
        // Доступ к полям: javafx.scene.Node.visible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setCursor(javafx.scene.Cursor arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.cursorProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.Cursor getCursor() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.Node$MiscProperties.getCursor
        // Доступ к полям: javafx.scene.Node.miscProperties, javafx.scene.Node.DEFAULT_CURSOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty cursorProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getMiscProperties, javafx.scene.Node$MiscProperties.cursorProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOpacity(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.opacityProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getOpacity() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.Node.opacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty opacityProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.Node$7.<init>
        // Доступ к полям: javafx.scene.Node.opacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setBlendMode(javafx.scene.effect.BlendMode arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.blendModeProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.effect.BlendMode getBlendMode() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Node.blendMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty blendModeProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.Node$8.<init>
        // Доступ к полям: javafx.scene.Node.blendMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setClip(javafx.scene.Node arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.clipProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.Node getClip() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.Node$MiscProperties.getClip
        // Доступ к полям: javafx.scene.Node.miscProperties, javafx.scene.Node.DEFAULT_CLIP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty clipProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getMiscProperties, javafx.scene.Node$MiscProperties.clipProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setCache(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.cacheProperty, javafx.beans.property.BooleanProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isCache() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.Node$MiscProperties.isCache
        // Доступ к полям: javafx.scene.Node.miscProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.BooleanProperty cacheProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getMiscProperties, javafx.scene.Node$MiscProperties.cacheProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setCacheHint(javafx.scene.CacheHint arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.cacheHintProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.CacheHint getCacheHint() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.Node$MiscProperties.getCacheHint
        // Доступ к полям: javafx.scene.Node.miscProperties, javafx.scene.Node.DEFAULT_CACHE_HINT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty cacheHintProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getMiscProperties, javafx.scene.Node$MiscProperties.cacheHintProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setEffect(javafx.scene.effect.Effect arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.effectProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.effect.Effect getEffect() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.Node$MiscProperties.getEffect
        // Доступ к полям: javafx.scene.Node.miscProperties, javafx.scene.Node.DEFAULT_EFFECT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty effectProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getMiscProperties, javafx.scene.Node$MiscProperties.effectProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setDepthTest(javafx.scene.DepthTest arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.depthTestProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.DepthTest getDepthTest() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.Node$MiscProperties.getDepthTest
        // Доступ к полям: javafx.scene.Node.miscProperties, javafx.scene.Node.DEFAULT_DEPTH_TEST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty depthTestProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getMiscProperties, javafx.scene.Node$MiscProperties.depthTestProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void computeDerivedDepthTest() {
        // Байткод инструкций: 40
        // Вызовы методов: javafx.scene.Node.getDepthTest, javafx.scene.Node.getParent, javafx.scene.Parent.isDerivedDepthTest, javafx.scene.Node.isDerivedDepthTest, com.sun.javafx.scene.NodeHelper.markDirty
        // Доступ к полям: javafx.scene.DepthTest.INHERIT, javafx.scene.DepthTest.ENABLE, com.sun.javafx.scene.DirtyBits.NODE_DEPTH_TEST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setDerivedDepthTest(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.scene.Node.derivedDepthTest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isDerivedDepthTest() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.Node.derivedDepthTest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void setDisable(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.disableProperty, javafx.beans.property.BooleanProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isDisable() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.Node$MiscProperties.isDisable
        // Доступ к полям: javafx.scene.Node.miscProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.BooleanProperty disableProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getMiscProperties, javafx.scene.Node$MiscProperties.disableProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setPickOnBounds(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.pickOnBoundsProperty, javafx.beans.property.BooleanProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isPickOnBounds() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.BooleanProperty.get
        // Доступ к полям: javafx.scene.Node.pickOnBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.BooleanProperty pickOnBoundsProperty() {
        // Байткод инструкций: 14
        // Строковые константы: "pickOnBounds"
        // Вызовы методов: javafx.beans.property.SimpleBooleanProperty.<init>
        // Доступ к полям: javafx.scene.Node.pickOnBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void setDisabled(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.disabledPropertyImpl, javafx.beans.property.ReadOnlyBooleanWrapper.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isDisabled() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.ReadOnlyBooleanWrapper.get
        // Доступ к полям: javafx.scene.Node.disabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.ReadOnlyBooleanProperty disabledProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.disabledPropertyImpl, javafx.beans.property.ReadOnlyBooleanWrapper.getReadOnlyProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.beans.property.ReadOnlyBooleanWrapper disabledPropertyImpl() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Node$9.<init>
        // Доступ к полям: javafx.scene.Node.disabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void updateDisabled() {
        // Байткод инструкций: 40
        // Вызовы методов: javafx.scene.Node.isDisable, javafx.scene.Node.getParent, javafx.scene.Parent.isDisabled, javafx.scene.Node.getSubScene, javafx.scene.SubScene.isDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.scene.Node lookup(java.lang.String arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: javafx.css.Selector.createSelector, javafx.css.Selector.applies
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set lookupAll(java.lang.String arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: javafx.css.Selector.createSelector, java.util.Collections.emptySet, javafx.scene.Node.lookupAll, com.sun.javafx.collections.UnmodifiableListSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.List lookupAll(javafx.css.Selector arg0, java.util.List arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.css.Selector.applies, java.util.LinkedList.<init>, java.util.List.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void toBack() {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.scene.Node.getParent, javafx.scene.Parent.toBack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void toFront() {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.scene.Node.getParent, javafx.scene.Parent.toFront
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doCSSPass() {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.Node.processCSS
        // Доступ к полям: javafx.scene.Node.cssFlag, com.sun.javafx.scene.CssFlags.CLEAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void syncAll(javafx.scene.Node arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: javafx.scene.Node.syncPeer, javafx.scene.Parent.getChildren, javafx.collections.ObservableList.size, javafx.collections.ObservableList.get, javafx.scene.Node.syncAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doLayoutPass() {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.scene.Parent.layout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doCSSLayoutSyncForSnapshot() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Node.doCSSPass, javafx.scene.Node.doLayoutPass, javafx.scene.Node.updateBounds, javafx.scene.Scene.setAllowPGAccess, javafx.scene.Node.syncAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private javafx.scene.image.WritableImage doSnapshot(javafx.scene.SnapshotParameters arg0, javafx.scene.image.WritableImage arg1) {
        // Байткод инструкций: 91
        // Вызовы методов: javafx.scene.Node.getScene, javafx.scene.Scene.doCSSLayoutSyncForSnapshot, javafx.scene.Node.doCSSLayoutSyncForSnapshot, javafx.scene.SnapshotParameters.getTransform, com.sun.javafx.geom.transform.Affine3D.<init> и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM, com.sun.javafx.util.TempState.bounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.image.WritableImage snapshot(javafx.scene.SnapshotParameters arg0, javafx.scene.image.WritableImage arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.checkFxUserThread, javafx.scene.SnapshotParameters.<init>, javafx.scene.Node.getScene, javafx.scene.Scene.getEffectiveCamera
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void snapshot(javafx.util.Callback arg0, javafx.scene.SnapshotParameters arg1, javafx.scene.image.WritableImage arg2) {
        // Байткод инструкций: 55
        // Строковые константы: "The callback must not be null"
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.checkFxUserThread, java.lang.NullPointerException.<init>, javafx.scene.SnapshotParameters.<init>, javafx.scene.Node.getScene и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setOnDragEntered(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.onDragEnteredProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnDragEntered() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.scene.EventHandlerProperties.getOnDragEntered
        // Доступ к полям: javafx.scene.Node.eventHandlerProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onDragEnteredProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getEventHandlerProperties, com.sun.javafx.scene.EventHandlerProperties.onDragEnteredProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnDragExited(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.onDragExitedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnDragExited() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.scene.EventHandlerProperties.getOnDragExited
        // Доступ к полям: javafx.scene.Node.eventHandlerProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onDragExitedProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getEventHandlerProperties, com.sun.javafx.scene.EventHandlerProperties.onDragExitedProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnDragOver(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.onDragOverProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnDragOver() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.scene.EventHandlerProperties.getOnDragOver
        // Доступ к полям: javafx.scene.Node.eventHandlerProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onDragOverProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getEventHandlerProperties, com.sun.javafx.scene.EventHandlerProperties.onDragOverProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnDragDropped(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.onDragDroppedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnDragDropped() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.scene.EventHandlerProperties.getOnDragDropped
        // Доступ к полям: javafx.scene.Node.eventHandlerProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onDragDroppedProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getEventHandlerProperties, com.sun.javafx.scene.EventHandlerProperties.onDragDroppedProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnDragDone(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.onDragDoneProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnDragDone() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.scene.EventHandlerProperties.getOnDragDone
        // Доступ к полям: javafx.scene.Node.eventHandlerProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onDragDoneProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getEventHandlerProperties, com.sun.javafx.scene.EventHandlerProperties.onDragDoneProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.input.Dragboard startDragAndDrop(javafx.scene.input.TransferMode[] arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "Cannot start drag and drop on ..."
        // Вызовы методов: javafx.scene.Node.getScene, javafx.scene.Scene.startDragAndDrop, java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void startFullDrag() {
        // Байткод инструкций: 14
        // Строковые константы: "Cannot start full drag on node..."
        // Вызовы методов: javafx.scene.Node.getScene, javafx.scene.Scene.startFullDrag, java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final javafx.scene.Node getClipParent() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.Node.clipParent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean isConnected() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Node.getParent
        // Доступ к полям: javafx.scene.Node.clipParent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean wouldCreateCycle(javafx.scene.Node arg0, javafx.scene.Node arg1) {
        // Байткод инструкций: 46
        // Вызовы методов: javafx.scene.Node.getClip, javafx.scene.Node.getParent, javafx.scene.Node.getSubScene
        // Доступ к полям: javafx.scene.Node.clipParent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    com.sun.javafx.sg.prism.NGNode getPeer() {
        // Байткод инструкций: 25
        // Строковые константы: "*** unexpected PG access"
        // Вызовы методов: com.sun.javafx.util.Utils.assertionEnabled, javafx.scene.Node.getScene, javafx.scene.Scene.isPGAccessAllowed, java.io.PrintStream.println, java.lang.Thread.dumpStack
        // Доступ к полям: java.lang.System.err, javafx.scene.Node.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected Node() {
        // Байткод инструкций: 116
        // Числовые константы: -1.0, -1.0, -1.0, -1.0
        // Вызовы методов: java.lang.Object.<init>, java.util.EnumSet.allOf, com.sun.javafx.geom.RectBounds.<init>, javafx.scene.Node$ReadOnlyObjectWrapperManualFire.<init>, javafx.scene.Node$4.<init> и другие...
        // Доступ к полям: javafx.scene.Node.nodeHelper, javafx.scene.Node.dirtyBits, javafx.scene.Node._geomBounds, javafx.scene.Node._txBounds, javafx.scene.Node.pendingUpdateBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setManaged(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.managedProperty, javafx.beans.property.BooleanProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isManaged() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.BooleanProperty.get
        // Доступ к полям: javafx.scene.Node.managed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.BooleanProperty managedProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.Node$10.<init>
        // Доступ к полям: javafx.scene.Node.managed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void notifyManagedChanged() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setLayoutX(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.layoutXProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getLayoutX() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.Node.layoutX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty layoutXProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.Node$11.<init>
        // Доступ к полям: javafx.scene.Node.layoutX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setLayoutY(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.layoutYProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getLayoutY() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.Node.layoutY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty layoutYProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.Node$12.<init>
        // Доступ к полям: javafx.scene.Node.layoutY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void relocate(double arg0, double arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: javafx.scene.Node.getLayoutBounds, javafx.geometry.Bounds.getMinX, javafx.scene.Node.setLayoutX, javafx.geometry.Bounds.getMinY, javafx.scene.Node.setLayoutY
        // Доступ к полям: com.sun.javafx.logging.PlatformLogger$Level.FINER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isResizable() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public javafx.geometry.Orientation getContentBias() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double minWidth(double arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.prefWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double minHeight(double arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.prefHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double prefWidth(double arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.scene.Node.getLayoutBounds, javafx.geometry.Bounds.getWidth, java.lang.Double.isNaN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double prefHeight(double arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.scene.Node.getLayoutBounds, javafx.geometry.Bounds.getHeight, java.lang.Double.isNaN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double maxWidth(double arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.prefWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double maxHeight(double arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.prefHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public void resize(double arg0, double arg1) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void autosize() {
        // Байткод инструкций: 94
        // Числовые константы: -1.0, -1.0, -1.0, -1.0, -1.0 и еще 7
        // Вызовы методов: javafx.scene.Node.isResizable, javafx.scene.Node.getContentBias, javafx.scene.Node.prefWidth, javafx.scene.Node.minWidth, javafx.scene.Node.maxWidth и другие...
        // Доступ к полям: javafx.geometry.Orientation.HORIZONTAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    double boundedSize(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Math.max, java.lang.Math.min
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public void resizeRelocate(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.scene.Node.resize, javafx.scene.Node.relocate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double getBaselineOffset() {
        // Байткод инструкций: 10
        // Числовые константы: -Infinity
        // Вызовы методов: javafx.scene.Node.isResizable, javafx.scene.Node.getLayoutBounds, javafx.geometry.Bounds.getHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double computeAreaInScreen() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.Node.doComputeAreaInScreen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double doComputeAreaInScreen() {
        // Байткод инструкций: 307
        // Числовые константы: -1.0, -1.0, 2.0, 2.0
        // Вызовы методов: javafx.scene.Node.getScene, javafx.scene.Node.getBoundsInLocal, javafx.scene.Scene.getEffectiveCamera, javafx.scene.Node.getLocalToSceneTransform, com.sun.javafx.util.TempState.getInstance и другие...
        // Доступ к полям: com.sun.javafx.util.TempState.tempTx, com.sun.javafx.util.TempState.vec3d, com.sun.javafx.geom.Vec3d.z, com.sun.javafx.util.TempState.projViewTx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.geometry.Bounds getBoundsInParent() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.boundsInParentProperty, javafx.beans.property.ReadOnlyObjectProperty.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ReadOnlyObjectProperty boundsInParentProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getMiscProperties, javafx.scene.Node$MiscProperties.boundsInParentProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void invalidateBoundsInParent() {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.Node$MiscProperties.invalidateBoundsInParent
        // Доступ к полям: javafx.scene.Node.miscProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.geometry.Bounds getBoundsInLocal() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.boundsInLocalProperty, javafx.beans.property.ReadOnlyObjectProperty.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ReadOnlyObjectProperty boundsInLocalProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getMiscProperties, javafx.scene.Node$MiscProperties.boundsInLocalProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void invalidateBoundsInLocal() {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.Node$MiscProperties.invalidateBoundsInLocal
        // Доступ к полям: javafx.scene.Node.miscProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.geometry.Bounds getLayoutBounds() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.layoutBoundsProperty, javafx.beans.property.ReadOnlyObjectProperty.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ReadOnlyObjectProperty layoutBoundsProperty() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.Node.layoutBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.geometry.Bounds doComputeLayoutBounds() {
        // Байткод инструкций: 30
        // Вызовы методов: com.sun.javafx.util.TempState.getInstance, javafx.scene.Node.getGeomBounds, com.sun.javafx.geom.BaseBounds.getMinX, com.sun.javafx.geom.BaseBounds.getMinY, com.sun.javafx.geom.BaseBounds.getMinZ
        // Доступ к полям: com.sun.javafx.util.TempState.bounds, com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final void layoutBoundsChanged() {
        // Байткод инструкций: 25
        // Вызовы методов: javafx.scene.Node$LazyBoundsProperty.invalidate, javafx.scene.Node$NodeTransformation.hasScaleOrRotate, javafx.scene.Node.hasMirroring, com.sun.javafx.scene.NodeHelper.transformsChanged
        // Доступ к полям: javafx.scene.Node.layoutBounds, javafx.scene.Node$LazyBoundsProperty.valid, javafx.scene.Node.nodeTransformation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.javafx.geom.BaseBounds getTransformedBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 143
        // Вызовы методов: javafx.scene.Node.updateLocalToParentTransform, com.sun.javafx.geom.transform.BaseTransform.isTranslateOrIdentity, javafx.scene.Node.updateTxBounds, com.sun.javafx.geom.BaseBounds.deriveWithNewBounds, com.sun.javafx.geom.transform.BaseTransform.isIdentity и другие...
        // Доступ к полям: javafx.scene.Node.txBounds, javafx.scene.Node.localToParentTx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.javafx.geom.BaseBounds getLocalBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 99
        // Вызовы методов: javafx.scene.Node.getEffect, javafx.scene.Node.getClip, javafx.scene.Node.getGeomBounds, com.sun.javafx.geom.transform.BaseTransform.isTranslateOrIdentity, javafx.scene.Node.updateLocalBounds и другие...
        // Доступ к полям: javafx.scene.Node.localBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.javafx.geom.BaseBounds getGeomBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 87
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.isTranslateOrIdentity, javafx.scene.Node.updateGeomBounds, com.sun.javafx.geom.BaseBounds.deriveWithNewBounds, com.sun.javafx.geom.transform.BaseTransform.isIdentity, com.sun.javafx.geom.transform.BaseTransform.getMxt и другие...
        // Доступ к полям: javafx.scene.Node.geomBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void updateGeomBounds() {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.scene.NodeHelper.computeGeomBounds
        // Доступ к полям: javafx.scene.Node.geomBoundsInvalid, javafx.scene.Node.geomBounds, com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.javafx.geom.BaseBounds computeLocalBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 80
        // Вызовы методов: javafx.scene.Node.getEffect, com.sun.scenario.effect.EffectHelper.getBounds, com.sun.javafx.geom.BaseBounds.deriveWithNewBounds, javafx.scene.Node.getGeomBounds, javafx.scene.Node.getClip и другие...
        // Доступ к полям: javafx.scene.Node.boundsAccessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void updateLocalBounds() {
        // Байткод инструкций: 37
        // Вызовы методов: javafx.scene.Node.getClip, javafx.scene.Node.getEffect, com.sun.javafx.geom.RectBounds.<init>, javafx.scene.Node.computeLocalBounds
        // Доступ к полям: javafx.scene.Node.localBoundsInvalid, javafx.scene.Node.localBounds, com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void updateTxBounds() {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.scene.Node.updateLocalToParentTransform, javafx.scene.Node.getLocalBounds
        // Доступ к полям: javafx.scene.Node.txBoundsInvalid, javafx.scene.Node.txBounds, javafx.scene.Node.localToParentTx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doGeomChanged() {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.javafx.scene.NodeHelper.notifyLayoutBoundsChanged, javafx.scene.Node.transformedBoundsChanged, com.sun.javafx.geom.BaseBounds.makeEmpty, com.sun.javafx.scene.NodeHelper.markDirty, javafx.scene.Node.localBoundsChanged
        // Доступ к полям: javafx.scene.Node.geomBoundsInvalid, javafx.scene.Node.geomBounds, com.sun.javafx.scene.DirtyBits.NODE_BOUNDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void localBoundsChanged() {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.Node.invalidateBoundsInLocal, javafx.scene.Node.transformedBoundsChanged
        // Доступ к полям: javafx.scene.Node.localBoundsInvalid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void transformedBoundsChanged() {
        // Байткод инструкций: 23
        // Вызовы методов: com.sun.javafx.geom.BaseBounds.makeEmpty, javafx.scene.Node.invalidateBoundsInParent, com.sun.javafx.scene.NodeHelper.markDirty, javafx.scene.Node.isVisible, javafx.scene.Node.notifyParentOfBoundsChange
        // Доступ к полям: javafx.scene.Node.txBoundsInvalid, javafx.scene.Node.txBounds, com.sun.javafx.scene.DirtyBits.NODE_TRANSFORMED_BOUNDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doNotifyLayoutBoundsChanged() {
        // Байткод инструкций: 25
        // Вызовы методов: javafx.scene.Node.layoutBoundsChanged, javafx.scene.Node.getParent, javafx.scene.Node.isManaged, javafx.scene.Node.isResizable, javafx.scene.Parent.isPerformingLayout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void notifyParentOfBoundsChange() {
        // Байткод инструкций: 17
        // Вызовы методов: javafx.scene.Node.getParent, javafx.scene.Parent.childBoundsChanged, javafx.scene.Node.localBoundsChanged
        // Доступ к полям: javafx.scene.Node.clipParent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean contains(double arg0, double arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: javafx.scene.Node.containsBounds, javafx.scene.Node.isPickOnBounds, com.sun.javafx.scene.NodeHelper.computeContains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean containsBounds(double arg0, double arg1) {
        // Байткод инструкций: 63
        // Вызовы методов: com.sun.javafx.util.TempState.getInstance, javafx.scene.Node.getLocalBounds, com.sun.javafx.geom.BaseBounds.contains, javafx.scene.Node.getClip, javafx.scene.Node.parentToLocal и другие...
        // Доступ к полям: com.sun.javafx.util.TempState.bounds, com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM, com.sun.javafx.util.TempState.point, com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(javafx.geometry.Point2D arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.geometry.Point2D.getX, javafx.geometry.Point2D.getY, javafx.scene.Node.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean intersects(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.javafx.util.TempState.getInstance, javafx.scene.Node.getLocalBounds, com.sun.javafx.geom.BaseBounds.intersects
        // Доступ к полям: com.sun.javafx.util.TempState.bounds, com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean intersects(javafx.geometry.Bounds arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.geometry.Bounds.getMinX, javafx.geometry.Bounds.getMinY, javafx.geometry.Bounds.getWidth, javafx.geometry.Bounds.getHeight, javafx.scene.Node.intersects
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public javafx.geometry.Point2D screenToLocal(double arg0, double arg1) {
        // Байткод инструкций: 107
        // Вызовы методов: javafx.scene.Node.getScene, javafx.scene.Scene.getWindow, com.sun.javafx.util.TempState.getInstance, javafx.scene.Scene.getX, javafx.stage.Window.getX и другие...
        // Доступ к полям: com.sun.javafx.util.TempState.point, com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point2D screenToLocal(javafx.geometry.Point2D arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.geometry.Point2D.getX, javafx.geometry.Point2D.getY, javafx.scene.Node.screenToLocal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Bounds screenToLocal(javafx.geometry.Bounds arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: javafx.geometry.Bounds.getMinX, javafx.geometry.Bounds.getMinY, javafx.scene.Node.screenToLocal, javafx.geometry.Bounds.getMaxY, javafx.geometry.Bounds.getMaxX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point2D sceneToLocal(double arg0, double arg1, boolean arg2) {
        // Байткод инструкций: 66
        // Вызовы методов: javafx.scene.Node.sceneToLocal, com.sun.javafx.util.TempState.getInstance, com.sun.javafx.geom.Point2D.setLocation, javafx.scene.Node.getSubScene, javafx.geometry.Point2D.<init> и другие...
        // Доступ к полям: com.sun.javafx.util.TempState.point, com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point2D sceneToLocal(javafx.geometry.Point2D arg0, boolean arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.geometry.Point2D.getX, javafx.geometry.Point2D.getY, javafx.scene.Node.sceneToLocal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Bounds sceneToLocal(javafx.geometry.Bounds arg0, boolean arg1) {
        // Байткод инструкций: 59
        // Вызовы методов: javafx.scene.Node.sceneToLocal, javafx.geometry.Bounds.getMinZ, javafx.geometry.Bounds.getMaxZ, javafx.geometry.Bounds.getMinX, javafx.geometry.Bounds.getMinY и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point2D sceneToLocal(double arg0, double arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: com.sun.javafx.util.TempState.getInstance, com.sun.javafx.geom.Point2D.setLocation, javafx.scene.Node.sceneToLocal, javafx.geometry.Point2D.<init>
        // Доступ к полям: com.sun.javafx.util.TempState.point, com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point2D sceneToLocal(javafx.geometry.Point2D arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.geometry.Point2D.getX, javafx.geometry.Point2D.getY, javafx.scene.Node.sceneToLocal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point3D sceneToLocal(javafx.geometry.Point3D arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.geometry.Point3D.getX, javafx.geometry.Point3D.getY, javafx.geometry.Point3D.getZ, javafx.scene.Node.sceneToLocal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point3D sceneToLocal(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.Node.sceneToLocal0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.geometry.Point3D sceneToLocal0(double arg0, double arg1, double arg2) throws com.sun.javafx.geom.transform.NoninvertibleTransformException {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.javafx.util.TempState.getInstance, com.sun.javafx.geom.Vec3d.set, javafx.scene.Node.sceneToLocal, javafx.geometry.Point3D.<init>
        // Доступ к полям: com.sun.javafx.util.TempState.vec3d, com.sun.javafx.geom.Vec3d.x, com.sun.javafx.geom.Vec3d.y, com.sun.javafx.geom.Vec3d.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Bounds sceneToLocal(javafx.geometry.Bounds arg0) {
        // Байткод инструкций: 138
        // Вызовы методов: javafx.scene.Node.updateLocalToParentTransform, com.sun.javafx.geom.transform.BaseTransform.is2D, javafx.geometry.Bounds.getMinZ, javafx.geometry.Bounds.getMaxZ, javafx.geometry.Bounds.getMinX и другие...
        // Доступ к полям: javafx.scene.Node.localToParentTx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point2D localToScreen(double arg0, double arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.Node.localToScreen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point2D localToScreen(javafx.geometry.Point2D arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.geometry.Point2D.getX, javafx.geometry.Point2D.getY, javafx.scene.Node.localToScreen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point2D localToScreen(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 58
        // Вызовы методов: javafx.scene.Node.getScene, javafx.scene.Scene.getWindow, javafx.scene.Node.localToScene, javafx.scene.Node.getSubScene, com.sun.javafx.scene.SceneUtils.subSceneToScene и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point2D localToScreen(javafx.geometry.Point3D arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.geometry.Point3D.getX, javafx.geometry.Point3D.getY, javafx.geometry.Point3D.getZ, javafx.scene.Node.localToScreen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Bounds localToScreen(javafx.geometry.Bounds arg0) {
        // Байткод инструкций: 82
        // Вызовы методов: javafx.geometry.Bounds.getMinX, javafx.geometry.Bounds.getMinY, javafx.geometry.Bounds.getMinZ, javafx.scene.Node.localToScreen, javafx.geometry.Bounds.getMaxZ и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point2D localToScene(double arg0, double arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.javafx.util.TempState.getInstance, com.sun.javafx.geom.Point2D.setLocation, javafx.scene.Node.localToScene, javafx.geometry.Point2D.<init>
        // Доступ к полям: com.sun.javafx.util.TempState.point, com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point2D localToScene(javafx.geometry.Point2D arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.geometry.Point2D.getX, javafx.geometry.Point2D.getY, javafx.scene.Node.localToScene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point3D localToScene(javafx.geometry.Point3D arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.geometry.Point3D.getX, javafx.geometry.Point3D.getY, javafx.geometry.Point3D.getZ, javafx.scene.Node.localToScene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point3D localToScene(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.javafx.util.TempState.getInstance, com.sun.javafx.geom.Vec3d.set, javafx.scene.Node.localToScene, javafx.geometry.Point3D.<init>
        // Доступ к полям: com.sun.javafx.util.TempState.vec3d, com.sun.javafx.geom.Vec3d.x, com.sun.javafx.geom.Vec3d.y, com.sun.javafx.geom.Vec3d.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point3D localToScene(javafx.geometry.Point3D arg0, boolean arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.scene.Node.localToScene, javafx.scene.Node.getSubScene, com.sun.javafx.scene.SceneUtils.subSceneToScene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point3D localToScene(double arg0, double arg1, double arg2, boolean arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.geometry.Point3D.<init>, javafx.scene.Node.localToScene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point2D localToScene(javafx.geometry.Point2D arg0, boolean arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: javafx.scene.Node.localToScene, javafx.geometry.Point2D.getX, javafx.geometry.Point2D.getY, javafx.geometry.Point3D.getX, javafx.geometry.Point3D.getY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point2D localToScene(double arg0, double arg1, boolean arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.geometry.Point2D.<init>, javafx.scene.Node.localToScene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Bounds localToScene(javafx.geometry.Bounds arg0, boolean arg1) {
        // Байткод инструкций: 97
        // Вызовы методов: javafx.scene.Node.localToScene, javafx.geometry.Bounds.getMinX, javafx.geometry.Bounds.getMinY, javafx.geometry.Bounds.getMinZ, javafx.geometry.Bounds.getMaxZ и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Bounds localToScene(javafx.geometry.Bounds arg0) {
        // Байткод инструкций: 133
        // Вызовы методов: javafx.scene.Node.updateLocalToParentTransform, com.sun.javafx.geom.transform.BaseTransform.is2D, javafx.geometry.Bounds.getMinZ, javafx.geometry.Bounds.getMaxZ, javafx.geometry.Bounds.getMinX и другие...
        // Доступ к полям: javafx.scene.Node.localToParentTx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point2D parentToLocal(double arg0, double arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: com.sun.javafx.util.TempState.getInstance, com.sun.javafx.geom.Point2D.setLocation, javafx.scene.Node.parentToLocal, javafx.geometry.Point2D.<init>
        // Доступ к полям: com.sun.javafx.util.TempState.point, com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point2D parentToLocal(javafx.geometry.Point2D arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.geometry.Point2D.getX, javafx.geometry.Point2D.getY, javafx.scene.Node.parentToLocal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point3D parentToLocal(javafx.geometry.Point3D arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.geometry.Point3D.getX, javafx.geometry.Point3D.getY, javafx.geometry.Point3D.getZ, javafx.scene.Node.parentToLocal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point3D parentToLocal(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 29
        // Вызовы методов: com.sun.javafx.util.TempState.getInstance, com.sun.javafx.geom.Vec3d.set, javafx.scene.Node.parentToLocal, javafx.geometry.Point3D.<init>
        // Доступ к полям: com.sun.javafx.util.TempState.vec3d, com.sun.javafx.geom.Vec3d.x, com.sun.javafx.geom.Vec3d.y, com.sun.javafx.geom.Vec3d.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Bounds parentToLocal(javafx.geometry.Bounds arg0) {
        // Байткод инструкций: 133
        // Вызовы методов: javafx.scene.Node.updateLocalToParentTransform, com.sun.javafx.geom.transform.BaseTransform.is2D, javafx.geometry.Bounds.getMinZ, javafx.geometry.Bounds.getMaxZ, javafx.geometry.Bounds.getMinX и другие...
        // Доступ к полям: javafx.scene.Node.localToParentTx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point2D localToParent(double arg0, double arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.javafx.util.TempState.getInstance, com.sun.javafx.geom.Point2D.setLocation, javafx.scene.Node.localToParent, javafx.geometry.Point2D.<init>
        // Доступ к полям: com.sun.javafx.util.TempState.point, com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point2D localToParent(javafx.geometry.Point2D arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.geometry.Point2D.getX, javafx.geometry.Point2D.getY, javafx.scene.Node.localToParent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point3D localToParent(javafx.geometry.Point3D arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.geometry.Point3D.getX, javafx.geometry.Point3D.getY, javafx.geometry.Point3D.getZ, javafx.scene.Node.localToParent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point3D localToParent(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.javafx.util.TempState.getInstance, com.sun.javafx.geom.Vec3d.set, javafx.scene.Node.localToParent, javafx.geometry.Point3D.<init>
        // Доступ к полям: com.sun.javafx.util.TempState.vec3d, com.sun.javafx.geom.Vec3d.x, com.sun.javafx.geom.Vec3d.y, com.sun.javafx.geom.Vec3d.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Bounds localToParent(javafx.geometry.Bounds arg0) {
        // Байткод инструкций: 133
        // Вызовы методов: javafx.scene.Node.updateLocalToParentTransform, com.sun.javafx.geom.transform.BaseTransform.is2D, javafx.geometry.Bounds.getMinZ, javafx.geometry.Bounds.getMaxZ, javafx.geometry.Bounds.getMinX и другие...
        // Доступ к полям: javafx.scene.Node.localToParentTx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.javafx.geom.transform.BaseTransform getLocalToParentTransform(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.Node.updateLocalToParentTransform, com.sun.javafx.geom.transform.BaseTransform.setTransform
        // Доступ к полям: javafx.scene.Node.localToParentTx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final com.sun.javafx.geom.transform.BaseTransform getLeafTransform() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.util.TempState.getInstance, javafx.scene.Node.getLocalToParentTransform
        // Доступ к полям: com.sun.javafx.util.TempState.leafTx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void doTransformsChanged() {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.javafx.scene.NodeHelper.markDirty, javafx.scene.Node.transformedBoundsChanged, javafx.scene.Node.invalidateLocalToParentTransform, javafx.scene.Node.invalidateLocalToSceneTransform
        // Доступ к полям: javafx.scene.Node.transformDirty, com.sun.javafx.scene.DirtyBits.NODE_TRANSFORM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final double getPivotX() {
        // Байткод инструкций: 11
        // Числовые константы: 2.0
        // Вызовы методов: javafx.scene.Node.getLayoutBounds, javafx.geometry.Bounds.getMinX, javafx.geometry.Bounds.getWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    final double getPivotY() {
        // Байткод инструкций: 11
        // Числовые константы: 2.0
        // Вызовы методов: javafx.scene.Node.getLayoutBounds, javafx.geometry.Bounds.getMinY, javafx.geometry.Bounds.getHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    final double getPivotZ() {
        // Байткод инструкций: 11
        // Числовые константы: 2.0
        // Вызовы методов: javafx.scene.Node.getLayoutBounds, javafx.geometry.Bounds.getMinZ, javafx.geometry.Bounds.getDepth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    void updateLocalToParentTransform() {
        // Байткод инструкций: 232
        // Числовые константы: 2.0, -1.0, -1.0
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.setToIdentity, javafx.scene.Node.hasMirroring, javafx.scene.Node.getScene, javafx.scene.Scene.getRoot, javafx.scene.Scene.getWidth и другие...
        // Доступ к полям: javafx.scene.Node.transformDirty, javafx.scene.Node.localToParentTx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void parentToLocal(com.sun.javafx.geom.Point2D arg0) throws com.sun.javafx.geom.transform.NoninvertibleTransformException {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.scene.Node.updateLocalToParentTransform, com.sun.javafx.geom.transform.BaseTransform.inverseTransform
        // Доступ к полям: javafx.scene.Node.localToParentTx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void parentToLocal(com.sun.javafx.geom.Vec3d arg0) throws com.sun.javafx.geom.transform.NoninvertibleTransformException {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.scene.Node.updateLocalToParentTransform, com.sun.javafx.geom.transform.BaseTransform.inverseTransform
        // Доступ к полям: javafx.scene.Node.localToParentTx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void sceneToLocal(com.sun.javafx.geom.Point2D arg0) throws com.sun.javafx.geom.transform.NoninvertibleTransformException {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.Node.getParent, javafx.scene.Parent.sceneToLocal, javafx.scene.Node.parentToLocal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void sceneToLocal(com.sun.javafx.geom.Vec3d arg0) throws com.sun.javafx.geom.transform.NoninvertibleTransformException {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.Node.getParent, javafx.scene.Parent.sceneToLocal, javafx.scene.Node.parentToLocal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void localToScene(com.sun.javafx.geom.Point2D arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.Node.localToParent, javafx.scene.Node.getParent, javafx.scene.Parent.localToScene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void localToScene(com.sun.javafx.geom.Vec3d arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.Node.localToParent, javafx.scene.Node.getParent, javafx.scene.Parent.localToScene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void localToParent(com.sun.javafx.geom.Point2D arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.scene.Node.updateLocalToParentTransform, com.sun.javafx.geom.transform.BaseTransform.transform
        // Доступ к полям: javafx.scene.Node.localToParentTx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void localToParent(com.sun.javafx.geom.Vec3d arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.scene.Node.updateLocalToParentTransform, com.sun.javafx.geom.transform.BaseTransform.transform
        // Доступ к полям: javafx.scene.Node.localToParentTx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doPickNodeLocal(com.sun.javafx.geom.PickRay arg0, com.sun.javafx.scene.input.PickResultChooser arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.Node.intersects
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void pickNode(com.sun.javafx.geom.PickRay arg0, com.sun.javafx.scene.input.PickResultChooser arg1) {
        // Байткод инструкций: 71
        // Вызовы методов: javafx.scene.Node.isVisible, javafx.scene.Node.isDisable, javafx.scene.Node.isMouseTransparent, com.sun.javafx.geom.PickRay.getOriginNoClone, com.sun.javafx.geom.PickRay.getDirectionNoClone и другие...
        // Доступ к полям: com.sun.javafx.geom.Vec3d.x, com.sun.javafx.geom.Vec3d.y, com.sun.javafx.geom.Vec3d.z, javafx.scene.Node.localToParentTx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean intersects(com.sun.javafx.geom.PickRay arg0, com.sun.javafx.scene.input.PickResultChooser arg1) {
        // Байткод инструкций: 32
        // Вызовы методов: javafx.scene.Node.intersectsBounds, java.lang.Double.isNaN, javafx.scene.Node.isPickOnBounds, com.sun.javafx.scene.input.PickResultChooser.computePoint, com.sun.javafx.scene.input.PickResultChooser.offer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean doComputeIntersects(com.sun.javafx.geom.PickRay arg0, com.sun.javafx.scene.input.PickResultChooser arg1) {
        // Байткод инструкций: 78
        // Вызовы методов: com.sun.javafx.geom.PickRay.getOriginNoClone, com.sun.javafx.geom.PickRay.getDirectionNoClone, javafx.scene.Node.almostZero, com.sun.javafx.geom.PickRay.getNearClip, com.sun.javafx.geom.PickRay.getFarClip и другие...
        // Доступ к полям: com.sun.javafx.geom.Vec3d.z, com.sun.javafx.geom.Vec3d.x, com.sun.javafx.geom.Vec3d.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    final double intersectsBounds(com.sun.javafx.geom.PickRay arg0) {
        // Байткод инструкций: 574
        // Числовые константы: NaN, NaN, NaN, NaN, Infinity и еще 13
        // Вызовы методов: com.sun.javafx.geom.PickRay.getDirectionNoClone, com.sun.javafx.geom.PickRay.getOriginNoClone, com.sun.javafx.util.TempState.getInstance, javafx.scene.Node.getLocalBounds, com.sun.javafx.geom.BaseBounds.getMinX и другие...
        // Доступ к полям: com.sun.javafx.geom.Vec3d.x, com.sun.javafx.geom.Vec3d.y, com.sun.javafx.geom.Vec3d.z, com.sun.javafx.util.TempState.bounds, com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    static boolean almostZero(double arg0) {
        // Байткод инструкций: 14
        // Числовые константы: 1.0E-5, -1.0E-5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.DoubleProperty viewOrderProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getMiscProperties, javafx.scene.Node$MiscProperties.viewOrderProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setViewOrder(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.viewOrderProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getViewOrder() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.Node$MiscProperties.getViewOrder
        // Доступ к полям: javafx.scene.Node.miscProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.collections.ObservableList getTransforms() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.Node.transformsProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.collections.ObservableList transformsProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getNodeTransformation, javafx.scene.Node$NodeTransformation.getTransforms
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setTranslateX(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.translateXProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getTranslateX() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.Node$NodeTransformation.getTranslateX
        // Доступ к полям: javafx.scene.Node.nodeTransformation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty translateXProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getNodeTransformation, javafx.scene.Node$NodeTransformation.translateXProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setTranslateY(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.translateYProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getTranslateY() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.Node$NodeTransformation.getTranslateY
        // Доступ к полям: javafx.scene.Node.nodeTransformation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty translateYProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getNodeTransformation, javafx.scene.Node$NodeTransformation.translateYProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setTranslateZ(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.translateZProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getTranslateZ() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.Node$NodeTransformation.getTranslateZ
        // Доступ к полям: javafx.scene.Node.nodeTransformation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty translateZProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getNodeTransformation, javafx.scene.Node$NodeTransformation.translateZProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setScaleX(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.scaleXProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getScaleX() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.Node$NodeTransformation.getScaleX
        // Доступ к полям: javafx.scene.Node.nodeTransformation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty scaleXProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getNodeTransformation, javafx.scene.Node$NodeTransformation.scaleXProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setScaleY(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.scaleYProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getScaleY() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.Node$NodeTransformation.getScaleY
        // Доступ к полям: javafx.scene.Node.nodeTransformation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty scaleYProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getNodeTransformation, javafx.scene.Node$NodeTransformation.scaleYProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setScaleZ(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.scaleZProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getScaleZ() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.Node$NodeTransformation.getScaleZ
        // Доступ к полям: javafx.scene.Node.nodeTransformation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty scaleZProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getNodeTransformation, javafx.scene.Node$NodeTransformation.scaleZProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setRotate(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.rotateProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getRotate() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.Node$NodeTransformation.getRotate
        // Доступ к полям: javafx.scene.Node.nodeTransformation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty rotateProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getNodeTransformation, javafx.scene.Node$NodeTransformation.rotateProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setRotationAxis(javafx.geometry.Point3D arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.rotationAxisProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.geometry.Point3D getRotationAxis() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.Node$NodeTransformation.getRotationAxis
        // Доступ к полям: javafx.scene.Node.nodeTransformation, javafx.scene.Node.DEFAULT_ROTATION_AXIS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty rotationAxisProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getNodeTransformation, javafx.scene.Node$NodeTransformation.rotationAxisProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ReadOnlyObjectProperty localToParentTransformProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getNodeTransformation, javafx.scene.Node$NodeTransformation.localToParentTransformProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void invalidateLocalToParentTransform() {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.Node$NodeTransformation.invalidateLocalToParentTransform
        // Доступ к полям: javafx.scene.Node.nodeTransformation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.transform.Transform getLocalToParentTransform() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.localToParentTransformProperty, javafx.beans.property.ReadOnlyObjectProperty.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ReadOnlyObjectProperty localToSceneTransformProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getNodeTransformation, javafx.scene.Node$NodeTransformation.localToSceneTransformProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void invalidateLocalToSceneTransform() {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.Node$NodeTransformation.invalidateLocalToSceneTransform
        // Доступ к полям: javafx.scene.Node.nodeTransformation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.transform.Transform getLocalToSceneTransform() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.localToSceneTransformProperty, javafx.beans.property.ReadOnlyObjectProperty.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.scene.Node$NodeTransformation getNodeTransformation() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Node$NodeTransformation.<init>
        // Доступ к полям: javafx.scene.Node.nodeTransformation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean hasTransforms() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Node$NodeTransformation.hasTransforms
        // Доступ к полям: javafx.scene.Node.nodeTransformation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    javafx.scene.transform.Transform getCurrentLocalToSceneTransformState() {
        // Байткод инструкций: 16
        // Доступ к полям: javafx.scene.Node.nodeTransformation, javafx.scene.Node$NodeTransformation.localToSceneTransform, javafx.scene.Node$LazyTransformProperty.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.scene.EventHandlerProperties getEventHandlerProperties() {
        // Байткод инструкций: 16
        // Вызовы методов: javafx.scene.Node.getInternalEventDispatcher, com.sun.javafx.scene.NodeEventDispatcher.getEventHandlerManager, com.sun.javafx.scene.EventHandlerProperties.<init>
        // Доступ к полям: javafx.scene.Node.eventHandlerProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setNodeOrientation(javafx.geometry.NodeOrientation arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.nodeOrientationProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.geometry.NodeOrientation getNodeOrientation() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Node.nodeOrientation, javafx.geometry.NodeOrientation.INHERIT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty nodeOrientationProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.Node$14.<init>
        // Доступ к полям: javafx.scene.Node.nodeOrientation, javafx.geometry.NodeOrientation.INHERIT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.geometry.NodeOrientation getEffectiveNodeOrientation() {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.scene.Node.getEffectiveOrientation
        // Доступ к полям: javafx.scene.Node.resolvedNodeOrientation, javafx.geometry.NodeOrientation.LEFT_TO_RIGHT, javafx.geometry.NodeOrientation.RIGHT_TO_LEFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ReadOnlyObjectProperty effectiveNodeOrientationProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Node$EffectiveOrientationProperty.<init>
        // Доступ к полям: javafx.scene.Node.effectiveNodeOrientationProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean usesMirroring() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    final void parentResolvedOrientationInvalidated() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.Node.getNodeOrientation, javafx.scene.Node.nodeResolvedOrientationInvalidated, com.sun.javafx.scene.NodeHelper.transformsChanged
        // Доступ к полям: javafx.geometry.NodeOrientation.INHERIT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void nodeResolvedOrientationInvalidated() {
        // Байткод инструкций: 34
        // Вызовы методов: javafx.scene.Node.calcEffectiveNodeOrientation, javafx.scene.Node.calcAutomaticNodeOrientation, javafx.scene.Node.getEffectiveOrientation, javafx.scene.Node$EffectiveOrientationProperty.invalidate, com.sun.javafx.scene.NodeHelper.transformsChanged
        // Доступ к полям: javafx.scene.Node.resolvedNodeOrientation, javafx.scene.Node.effectiveNodeOrientationProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void nodeResolvedOrientationChanged() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private javafx.scene.Node getMirroringOrientationParent() {
        // Байткод инструкций: 27
        // Вызовы методов: javafx.scene.Node.getParent, javafx.scene.Node.usesMirroring, javafx.scene.Node.getSubScene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.scene.Node getOrientationParent() {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.scene.Node.getParent, javafx.scene.Node.getSubScene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private byte calcEffectiveNodeOrientation() {
        // Байткод инструкций: 44
        // Вызовы методов: javafx.scene.Node.getNodeOrientation, javafx.scene.Node.getOrientationParent, javafx.scene.Node.getEffectiveOrientation, javafx.scene.Node.getScene, javafx.scene.Scene.getEffectiveNodeOrientation
        // Доступ к полям: javafx.geometry.NodeOrientation.INHERIT, javafx.geometry.NodeOrientation.LEFT_TO_RIGHT, javafx.scene.Node.resolvedNodeOrientation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private byte calcAutomaticNodeOrientation() {
        // Байткод инструкций: 50
        // Вызовы методов: javafx.scene.Node.usesMirroring, javafx.scene.Node.getNodeOrientation, javafx.scene.Node.getMirroringOrientationParent, javafx.scene.Node.getAutomaticOrientation, javafx.scene.Node.getScene
        // Доступ к полям: javafx.geometry.NodeOrientation.INHERIT, javafx.geometry.NodeOrientation.LEFT_TO_RIGHT, javafx.scene.Node.resolvedNodeOrientation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final boolean hasMirroring() {
        // Байткод инструкций: 26
        // Вызовы методов: javafx.scene.Node.getOrientationParent, javafx.scene.Node.getAutomaticOrientation
        // Доступ к полям: javafx.scene.Node.resolvedNodeOrientation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static byte getEffectiveOrientation(byte arg0) {
        // Байткод инструкций: 5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static byte getAutomaticOrientation(byte arg0) {
        // Байткод инструкций: 5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private javafx.scene.Node$MiscProperties getMiscProperties() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Node$MiscProperties.<init>
        // Доступ к полям: javafx.scene.Node.miscProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setMouseTransparent(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.mouseTransparentProperty, javafx.beans.property.BooleanProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isMouseTransparent() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.Node$MiscProperties.isMouseTransparent
        // Доступ к полям: javafx.scene.Node.miscProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.BooleanProperty mouseTransparentProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getMiscProperties, javafx.scene.Node$MiscProperties.mouseTransparentProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void setHover(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.hoverPropertyImpl, javafx.beans.property.ReadOnlyBooleanWrapper.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isHover() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.ReadOnlyBooleanWrapper.get
        // Доступ к полям: javafx.scene.Node.hover
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.ReadOnlyBooleanProperty hoverProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.hoverPropertyImpl, javafx.beans.property.ReadOnlyBooleanWrapper.getReadOnlyProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.beans.property.ReadOnlyBooleanWrapper hoverPropertyImpl() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Node$15.<init>
        // Доступ к полям: javafx.scene.Node.hover
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void setPressed(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.pressedPropertyImpl, javafx.beans.property.ReadOnlyBooleanWrapper.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isPressed() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.ReadOnlyBooleanWrapper.get
        // Доступ к полям: javafx.scene.Node.pressed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.ReadOnlyBooleanProperty pressedProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.pressedPropertyImpl, javafx.beans.property.ReadOnlyBooleanWrapper.getReadOnlyProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.beans.property.ReadOnlyBooleanWrapper pressedPropertyImpl() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Node$16.<init>
        // Доступ к полям: javafx.scene.Node.pressed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnContextMenuRequested(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.onContextMenuRequestedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnContextMenuRequested() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.scene.EventHandlerProperties.onContextMenuRequested
        // Доступ к полям: javafx.scene.Node.eventHandlerProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onContextMenuRequestedProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getEventHandlerProperties, com.sun.javafx.scene.EventHandlerProperties.onContextMenuRequestedProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnMouseClicked(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.onMouseClickedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnMouseClicked() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.scene.EventHandlerProperties.getOnMouseClicked
        // Доступ к полям: javafx.scene.Node.eventHandlerProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onMouseClickedProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getEventHandlerProperties, com.sun.javafx.scene.EventHandlerProperties.onMouseClickedProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnMouseDragged(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.onMouseDraggedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnMouseDragged() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.scene.EventHandlerProperties.getOnMouseDragged
        // Доступ к полям: javafx.scene.Node.eventHandlerProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onMouseDraggedProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getEventHandlerProperties, com.sun.javafx.scene.EventHandlerProperties.onMouseDraggedProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnMouseEntered(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.onMouseEnteredProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnMouseEntered() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.scene.EventHandlerProperties.getOnMouseEntered
        // Доступ к полям: javafx.scene.Node.eventHandlerProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onMouseEnteredProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getEventHandlerProperties, com.sun.javafx.scene.EventHandlerProperties.onMouseEnteredProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnMouseExited(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.onMouseExitedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnMouseExited() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.scene.EventHandlerProperties.getOnMouseExited
        // Доступ к полям: javafx.scene.Node.eventHandlerProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onMouseExitedProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getEventHandlerProperties, com.sun.javafx.scene.EventHandlerProperties.onMouseExitedProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnMouseMoved(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.onMouseMovedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnMouseMoved() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.scene.EventHandlerProperties.getOnMouseMoved
        // Доступ к полям: javafx.scene.Node.eventHandlerProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onMouseMovedProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getEventHandlerProperties, com.sun.javafx.scene.EventHandlerProperties.onMouseMovedProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnMousePressed(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.onMousePressedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnMousePressed() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.scene.EventHandlerProperties.getOnMousePressed
        // Доступ к полям: javafx.scene.Node.eventHandlerProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onMousePressedProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getEventHandlerProperties, com.sun.javafx.scene.EventHandlerProperties.onMousePressedProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnMouseReleased(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.onMouseReleasedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnMouseReleased() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.scene.EventHandlerProperties.getOnMouseReleased
        // Доступ к полям: javafx.scene.Node.eventHandlerProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onMouseReleasedProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getEventHandlerProperties, com.sun.javafx.scene.EventHandlerProperties.onMouseReleasedProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnDragDetected(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.onDragDetectedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnDragDetected() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.scene.EventHandlerProperties.getOnDragDetected
        // Доступ к полям: javafx.scene.Node.eventHandlerProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onDragDetectedProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getEventHandlerProperties, com.sun.javafx.scene.EventHandlerProperties.onDragDetectedProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnMouseDragOver(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.onMouseDragOverProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnMouseDragOver() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.scene.EventHandlerProperties.getOnMouseDragOver
        // Доступ к полям: javafx.scene.Node.eventHandlerProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onMouseDragOverProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getEventHandlerProperties, com.sun.javafx.scene.EventHandlerProperties.onMouseDragOverProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnMouseDragReleased(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.onMouseDragReleasedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnMouseDragReleased() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.scene.EventHandlerProperties.getOnMouseDragReleased
        // Доступ к полям: javafx.scene.Node.eventHandlerProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onMouseDragReleasedProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getEventHandlerProperties, com.sun.javafx.scene.EventHandlerProperties.onMouseDragReleasedProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnMouseDragEntered(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.onMouseDragEnteredProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnMouseDragEntered() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.scene.EventHandlerProperties.getOnMouseDragEntered
        // Доступ к полям: javafx.scene.Node.eventHandlerProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onMouseDragEnteredProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getEventHandlerProperties, com.sun.javafx.scene.EventHandlerProperties.onMouseDragEnteredProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnMouseDragExited(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.onMouseDragExitedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnMouseDragExited() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.scene.EventHandlerProperties.getOnMouseDragExited
        // Доступ к полям: javafx.scene.Node.eventHandlerProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onMouseDragExitedProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getEventHandlerProperties, com.sun.javafx.scene.EventHandlerProperties.onMouseDragExitedProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnScrollStarted(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.onScrollStartedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnScrollStarted() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.scene.EventHandlerProperties.getOnScrollStarted
        // Доступ к полям: javafx.scene.Node.eventHandlerProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onScrollStartedProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getEventHandlerProperties, com.sun.javafx.scene.EventHandlerProperties.onScrollStartedProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnScroll(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.onScrollProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnScroll() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.scene.EventHandlerProperties.getOnScroll
        // Доступ к полям: javafx.scene.Node.eventHandlerProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onScrollProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getEventHandlerProperties, com.sun.javafx.scene.EventHandlerProperties.onScrollProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnScrollFinished(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.onScrollFinishedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnScrollFinished() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.scene.EventHandlerProperties.getOnScrollFinished
        // Доступ к полям: javafx.scene.Node.eventHandlerProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onScrollFinishedProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getEventHandlerProperties, com.sun.javafx.scene.EventHandlerProperties.onScrollFinishedProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnRotationStarted(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.onRotationStartedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnRotationStarted() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.scene.EventHandlerProperties.getOnRotationStarted
        // Доступ к полям: javafx.scene.Node.eventHandlerProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onRotationStartedProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getEventHandlerProperties, com.sun.javafx.scene.EventHandlerProperties.onRotationStartedProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnRotate(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.onRotateProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnRotate() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.scene.EventHandlerProperties.getOnRotate
        // Доступ к полям: javafx.scene.Node.eventHandlerProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onRotateProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getEventHandlerProperties, com.sun.javafx.scene.EventHandlerProperties.onRotateProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnRotationFinished(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.onRotationFinishedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnRotationFinished() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.scene.EventHandlerProperties.getOnRotationFinished
        // Доступ к полям: javafx.scene.Node.eventHandlerProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onRotationFinishedProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getEventHandlerProperties, com.sun.javafx.scene.EventHandlerProperties.onRotationFinishedProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnZoomStarted(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.onZoomStartedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnZoomStarted() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.scene.EventHandlerProperties.getOnZoomStarted
        // Доступ к полям: javafx.scene.Node.eventHandlerProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onZoomStartedProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getEventHandlerProperties, com.sun.javafx.scene.EventHandlerProperties.onZoomStartedProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnZoom(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.onZoomProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnZoom() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.scene.EventHandlerProperties.getOnZoom
        // Доступ к полям: javafx.scene.Node.eventHandlerProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onZoomProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getEventHandlerProperties, com.sun.javafx.scene.EventHandlerProperties.onZoomProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnZoomFinished(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.onZoomFinishedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnZoomFinished() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.scene.EventHandlerProperties.getOnZoomFinished
        // Доступ к полям: javafx.scene.Node.eventHandlerProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onZoomFinishedProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getEventHandlerProperties, com.sun.javafx.scene.EventHandlerProperties.onZoomFinishedProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnSwipeUp(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.onSwipeUpProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnSwipeUp() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.scene.EventHandlerProperties.getOnSwipeUp
        // Доступ к полям: javafx.scene.Node.eventHandlerProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onSwipeUpProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getEventHandlerProperties, com.sun.javafx.scene.EventHandlerProperties.onSwipeUpProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnSwipeDown(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.onSwipeDownProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnSwipeDown() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.scene.EventHandlerProperties.getOnSwipeDown
        // Доступ к полям: javafx.scene.Node.eventHandlerProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onSwipeDownProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getEventHandlerProperties, com.sun.javafx.scene.EventHandlerProperties.onSwipeDownProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnSwipeLeft(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.onSwipeLeftProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnSwipeLeft() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.scene.EventHandlerProperties.getOnSwipeLeft
        // Доступ к полям: javafx.scene.Node.eventHandlerProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onSwipeLeftProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getEventHandlerProperties, com.sun.javafx.scene.EventHandlerProperties.onSwipeLeftProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnSwipeRight(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.onSwipeRightProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnSwipeRight() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.scene.EventHandlerProperties.getOnSwipeRight
        // Доступ к полям: javafx.scene.Node.eventHandlerProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onSwipeRightProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getEventHandlerProperties, com.sun.javafx.scene.EventHandlerProperties.onSwipeRightProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnTouchPressed(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.onTouchPressedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnTouchPressed() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.scene.EventHandlerProperties.getOnTouchPressed
        // Доступ к полям: javafx.scene.Node.eventHandlerProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onTouchPressedProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getEventHandlerProperties, com.sun.javafx.scene.EventHandlerProperties.onTouchPressedProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnTouchMoved(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.onTouchMovedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnTouchMoved() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.scene.EventHandlerProperties.getOnTouchMoved
        // Доступ к полям: javafx.scene.Node.eventHandlerProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onTouchMovedProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getEventHandlerProperties, com.sun.javafx.scene.EventHandlerProperties.onTouchMovedProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnTouchReleased(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.onTouchReleasedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnTouchReleased() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.scene.EventHandlerProperties.getOnTouchReleased
        // Доступ к полям: javafx.scene.Node.eventHandlerProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onTouchReleasedProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getEventHandlerProperties, com.sun.javafx.scene.EventHandlerProperties.onTouchReleasedProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnTouchStationary(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.onTouchStationaryProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnTouchStationary() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.scene.EventHandlerProperties.getOnTouchStationary
        // Доступ к полям: javafx.scene.Node.eventHandlerProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onTouchStationaryProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getEventHandlerProperties, com.sun.javafx.scene.EventHandlerProperties.onTouchStationaryProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnKeyPressed(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.onKeyPressedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnKeyPressed() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.scene.EventHandlerProperties.getOnKeyPressed
        // Доступ к полям: javafx.scene.Node.eventHandlerProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onKeyPressedProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getEventHandlerProperties, com.sun.javafx.scene.EventHandlerProperties.onKeyPressedProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnKeyReleased(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.onKeyReleasedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnKeyReleased() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.scene.EventHandlerProperties.getOnKeyReleased
        // Доступ к полям: javafx.scene.Node.eventHandlerProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onKeyReleasedProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getEventHandlerProperties, com.sun.javafx.scene.EventHandlerProperties.onKeyReleasedProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnKeyTyped(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.onKeyTypedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnKeyTyped() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.scene.EventHandlerProperties.getOnKeyTyped
        // Доступ к полям: javafx.scene.Node.eventHandlerProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onKeyTypedProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getEventHandlerProperties, com.sun.javafx.scene.EventHandlerProperties.onKeyTypedProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnInputMethodTextChanged(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.onInputMethodTextChangedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnInputMethodTextChanged() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.scene.EventHandlerProperties.getOnInputMethodTextChanged
        // Доступ к полям: javafx.scene.Node.eventHandlerProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onInputMethodTextChangedProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getEventHandlerProperties, com.sun.javafx.scene.EventHandlerProperties.onInputMethodTextChangedProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setInputMethodRequests(javafx.scene.input.InputMethodRequests arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.inputMethodRequestsProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.input.InputMethodRequests getInputMethodRequests() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.Node$MiscProperties.getInputMethodRequests
        // Доступ к полям: javafx.scene.Node.miscProperties, javafx.scene.Node.DEFAULT_INPUT_METHOD_REQUESTS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty inputMethodRequestsProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getMiscProperties, javafx.scene.Node$MiscProperties.inputMethodRequestsProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void setFocused(boolean arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.Node.focusedPropertyImpl, javafx.scene.Node$FocusedProperty.store, javafx.scene.Node$FocusedProperty.notifyListeners
        // Доступ к полям: javafx.scene.Node$FocusedProperty.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isFocused() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.Node$FocusedProperty.get
        // Доступ к полям: javafx.scene.Node.focused
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.ReadOnlyBooleanProperty focusedProperty() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.Node.focusedPropertyImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.scene.Node$FocusedProperty focusedPropertyImpl() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Node$FocusedProperty.<init>
        // Доступ к полям: javafx.scene.Node.focused
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setFocusTraversable(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.focusTraversableProperty, javafx.beans.property.BooleanProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isFocusTraversable() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.BooleanProperty.get
        // Доступ к полям: javafx.scene.Node.focusTraversable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.BooleanProperty focusTraversableProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.Node$17.<init>
        // Доступ к полям: javafx.scene.Node.focusTraversable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void focusSetDirty(javafx.scene.Scene arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.Scene.getFocusOwner, javafx.scene.Node.isFocusTraversable, javafx.scene.Scene.setFocusDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void requestFocus() {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.scene.Node.getScene, javafx.scene.Scene.requestFocus
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean traverse(com.sun.javafx.scene.traversal.Direction arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.Node.getScene, javafx.scene.Scene.traverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 103
        // Строковые константы: "", "[id=", "]" и еще 3
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getName, java.lang.String.lastIndexOf, java.lang.String.substring, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: javafx.scene.Node.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void preprocessMouseEvent(javafx.scene.input.MouseEvent arg0) {
        // Байткод инструкций: 70
        // Вызовы методов: javafx.scene.input.MouseEvent.getEventType, javafx.scene.input.MouseEvent.isPrimaryButtonDown, javafx.scene.Node.setPressed, javafx.scene.Node.getParent, javafx.scene.input.MouseEvent.getTarget и другие...
        // Доступ к полям: javafx.scene.input.MouseEvent.MOUSE_PRESSED, javafx.scene.input.MouseEvent.MOUSE_RELEASED, javafx.scene.input.MouseEvent.MOUSE_ENTERED, javafx.scene.input.MouseEvent.MOUSE_ENTERED_TARGET, javafx.scene.input.MouseEvent.MOUSE_EXITED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void markDirtyLayoutBranch() {
        // Байткод инструкций: 32
        // Вызовы методов: javafx.scene.Node.getParent, javafx.scene.Parent.setLayoutFlag, javafx.scene.Parent.isSceneRoot, com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.requestNextPulse
        // Доступ к полям: javafx.scene.Parent.layoutFlag, com.sun.javafx.scene.LayoutFlags.CLEAN, com.sun.javafx.scene.LayoutFlags.DIRTY_BRANCH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isWindowShowing() {
        // Байткод инструкций: 22
        // Вызовы методов: javafx.scene.Node.getScene, javafx.scene.Scene.getWindow, javafx.stage.Window.isShowing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    final boolean isTreeShowing() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.Node.isTreeVisible, javafx.scene.Node.isWindowShowing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void updateTreeVisible(boolean arg0) {
        // Байткод инструкций: 60
        // Вызовы методов: javafx.scene.Node.isVisible, javafx.scene.Node.getParent, javafx.scene.Node.getSubScene, javafx.scene.Node.isTreeVisible, javafx.scene.Node.isDirty и другие...
        // Доступ к полям: javafx.scene.Node.clipParent, com.sun.javafx.scene.DirtyBits.NODE_VISIBLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void setTreeVisible(boolean arg0) {
        // Байткод инструкций: 57
        // Вызовы методов: javafx.scene.Node.updateCanReceiveFocus, javafx.scene.Node.getScene, javafx.scene.Node.focusSetDirty, javafx.scene.Node.getClip, javafx.scene.Node.updateTreeVisible и другие...
        // Доступ к полям: javafx.scene.Node.treeVisible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean isTreeVisible() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.treeVisibleProperty, javafx.beans.binding.BooleanExpression.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    final javafx.beans.binding.BooleanExpression treeVisibleProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Node$TreeVisiblePropertyReadOnly.<init>
        // Доступ к полям: javafx.scene.Node.treeVisibleRO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void setCanReceiveFocus(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.scene.Node.canReceiveFocus
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean isCanReceiveFocus() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.Node.canReceiveFocus
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void updateCanReceiveFocus() {
        // Байткод инструкций: 17
        // Вызовы методов: javafx.scene.Node.getScene, javafx.scene.Node.isDisabled, javafx.scene.Node.isTreeVisible, javafx.scene.Node.setCanReceiveFocus
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.lang.String indent() {
        // Байткод инструкций: 18
        // Строковые константы: ""
        // Вызовы методов: javafx.scene.Node.getParent, javafx.scene.Parent.getParent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final void setShowMnemonics(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.showMnemonicsProperty, javafx.beans.property.BooleanProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean isShowMnemonics() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.BooleanProperty.get
        // Доступ к полям: javafx.scene.Node.showMnemonics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    final javafx.beans.property.BooleanProperty showMnemonicsProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.Node$18.<init>
        // Доступ к полям: javafx.scene.Node.showMnemonics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setEventDispatcher(javafx.event.EventDispatcher arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.eventDispatcherProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventDispatcher getEventDispatcher() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.eventDispatcherProperty, javafx.beans.property.ObjectProperty.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty eventDispatcherProperty() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.initializeInternalEventDispatcher
        // Доступ к полям: javafx.scene.Node.eventDispatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void addEventHandler(javafx.event.EventType arg0, javafx.event.EventHandler arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.scene.Node.getInternalEventDispatcher, com.sun.javafx.scene.NodeEventDispatcher.getEventHandlerManager, com.sun.javafx.event.EventHandlerManager.addEventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void removeEventHandler(javafx.event.EventType arg0, javafx.event.EventHandler arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.scene.Node.getInternalEventDispatcher, com.sun.javafx.scene.NodeEventDispatcher.getEventHandlerManager, com.sun.javafx.event.EventHandlerManager.removeEventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void addEventFilter(javafx.event.EventType arg0, javafx.event.EventHandler arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.scene.Node.getInternalEventDispatcher, com.sun.javafx.scene.NodeEventDispatcher.getEventHandlerManager, com.sun.javafx.event.EventHandlerManager.addEventFilter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void removeEventFilter(javafx.event.EventType arg0, javafx.event.EventHandler arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.scene.Node.getInternalEventDispatcher, com.sun.javafx.scene.NodeEventDispatcher.getEventHandlerManager, com.sun.javafx.event.EventHandlerManager.removeEventFilter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void setEventHandler(javafx.event.EventType arg0, javafx.event.EventHandler arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.scene.Node.getInternalEventDispatcher, com.sun.javafx.scene.NodeEventDispatcher.getEventHandlerManager, com.sun.javafx.event.EventHandlerManager.setEventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.javafx.scene.NodeEventDispatcher getInternalEventDispatcher() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.initializeInternalEventDispatcher
        // Доступ к полям: javafx.scene.Node.internalEventDispatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void initializeInternalEventDispatcher() {
        // Байткод инструкций: 18
        // Строковые константы: "eventDispatcher"
        // Вызовы методов: javafx.scene.Node.createInternalEventDispatcher, javafx.beans.property.SimpleObjectProperty.<init>
        // Доступ к полям: javafx.scene.Node.internalEventDispatcher, javafx.scene.Node.eventDispatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.javafx.scene.NodeEventDispatcher createInternalEventDispatcher() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.scene.NodeEventDispatcher.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.event.EventDispatchChain buildEventDispatchChain(javafx.event.EventDispatchChain arg0) {
        // Байткод инструкций: 56
        // Вызовы методов: javafx.event.EventDispatchChain.prepend, javafx.beans.property.ObjectProperty.get, javafx.scene.Node.getParent, javafx.scene.Node.getSubScene, javafx.scene.Node.getScene и другие...
        // Доступ к полям: javafx.scene.Node.preprocessMouseEventDispatcher, javafx.scene.Node.eventDispatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void fireEvent(javafx.event.Event arg0) {
        // Байткод инструкций: 47
        // Вызовы методов: com.sun.javafx.util.Logging.getInputLogger, com.sun.javafx.logging.PlatformLogger.isLoggable, javafx.event.Event.getEventType, javafx.event.Event.toString, com.sun.javafx.logging.PlatformLogger.finer
        // Доступ к полям: com.sun.javafx.logging.PlatformLogger$Level.FINE, javafx.scene.input.MouseEvent.MOUSE_ENTERED, javafx.scene.input.MouseEvent.MOUSE_EXITED, javafx.scene.input.MouseEvent.MOUSE_MOVED, javafx.scene.input.MouseEvent.MOUSE_DRAGGED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getTypeSelector() {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getPackage, java.lang.Package.getName, java.lang.String.length, java.lang.Class.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.css.Styleable getStyleableParent() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.Node.getParent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Boolean getInitialFocusTraversable() {
        // Байткод инструкций: 2
        // Доступ к полям: java.lang.Boolean.FALSE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected javafx.scene.Cursor getInitialCursor() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List getClassCssMetaData() {
        // Байткод инструкций: 2
        // Доступ к полям: javafx.scene.Node$StyleableProperties.STYLEABLES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getCssMetaData() {
        // Байткод инструкций: 2
        // Вызовы методов: javafx.scene.Node.getClassCssMetaData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.List getMatchingStyles(javafx.css.CssMetaData arg0, javafx.css.Styleable arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.CssStyleHelper.getMatchingStyles
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final javafx.collections.ObservableMap getStyleMap() {
        // Байткод инструкций: 25
        // Строковые константы: "STYLEMAP"
        // Вызовы методов: javafx.scene.Node.getProperties, javafx.collections.ObservableMap.get, javafx.scene.CssStyleHelper.getMatchingStyles, javafx.collections.FXCollections.observableMap, javafx.collections.FXCollections.emptyObservableMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final void setStyleMap(javafx.collections.ObservableMap arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "STYLEMAP", "STYLEMAP"
        // Вызовы методов: javafx.scene.Node.getProperties, javafx.collections.ObservableMap.put, javafx.collections.ObservableMap.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.util.Map findStyles(java.util.Map arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.CssStyleHelper.getMatchingStyles, java.util.Collections.emptyMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final com.sun.javafx.scene.CssFlags getCSSFlags() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.Node.cssFlag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void requestCssStateTransition() {
        // Байткод инструкций: 21
        // Вызовы методов: javafx.scene.Node.getScene, javafx.scene.Node.notifyParentsOfInvalidatedCSS
        // Доступ к полям: javafx.scene.Node.cssFlag, com.sun.javafx.scene.CssFlags.CLEAN, com.sun.javafx.scene.CssFlags.DIRTY_BRANCH, com.sun.javafx.scene.CssFlags.UPDATE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void pseudoClassStateChanged(javafx.css.PseudoClass arg0, boolean arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: javafx.collections.ObservableSet.add, javafx.collections.ObservableSet.remove, javafx.scene.CssStyleHelper.pseudoClassStateChanged, javafx.scene.Node.requestCssStateTransition
        // Доступ к полям: javafx.scene.Node.pseudoClassStates, javafx.scene.Node.styleHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.collections.ObservableSet getPseudoClassStates() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.Node.unmodifiablePseudoClassStates
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final void notifyParentsOfInvalidatedCSS() {
        // Байткод инструкций: 52
        // Вызовы методов: javafx.scene.Node.getSubScene, javafx.scene.SubScene.getRoot, javafx.scene.Node.getScene, javafx.scene.Scene.getRoot, javafx.scene.Parent.isDirty и другие...
        // Доступ к полям: com.sun.javafx.scene.DirtyBits.NODE_CSS, com.sun.javafx.scene.CssFlags.UPDATE, javafx.scene.SubScene.cssFlag, javafx.scene.Parent.cssFlag, com.sun.javafx.scene.CssFlags.CLEAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void recalculateRelativeSizeProperties(javafx.scene.text.Font arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.scene.CssStyleHelper.recalculateRelativeSizeProperties
        // Доступ к полям: javafx.scene.Node.styleHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void reapplyCSS() {
        // Байткод инструкций: 48
        // Вызовы методов: javafx.scene.Node.getScene, javafx.scene.Node.notifyParentsOfInvalidatedCSS, javafx.scene.Node.reapplyCss, javafx.scene.Node.getParent, javafx.scene.Parent.isPerformingLayout
        // Доступ к полям: javafx.scene.Node.cssFlag, com.sun.javafx.scene.CssFlags.REAPPLY, com.sun.javafx.scene.CssFlags.DIRTY_BRANCH, com.sun.javafx.scene.CssFlags.UPDATE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void reapplyCss() {
        // Байткод инструкций: 88
        // Вызовы методов: javafx.scene.CssStyleHelper.createStyleHelper, javafx.scene.Node.getParent, javafx.scene.Parent.getChildren, java.util.List.size, java.util.List.get и другие...
        // Доступ к полям: javafx.scene.Node.styleHelper, com.sun.javafx.scene.CssFlags.REAPPLY, javafx.scene.Node.cssFlag, javafx.scene.Parent.cssFlag, com.sun.javafx.scene.CssFlags.CLEAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void processCSS() {
        // Байткод инструкций: 41
        // Вызовы методов: com.sun.javafx.scene.CssFlags.ordinal, javafx.scene.Parent.getChildren, java.util.List.size, java.util.List.get, javafx.scene.Node.processCSS
        // Доступ к полям: javafx.scene.Node$20.$SwitchMap$com$sun$javafx$scene$CssFlags, javafx.scene.Node.cssFlag, com.sun.javafx.scene.CssFlags.CLEAN, javafx.scene.Parent.cssFlag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void applyCss() {
        // Байткод инструкций: 60
        // Вызовы методов: javafx.scene.Node.getScene, javafx.scene.Scene.getRoot, javafx.scene.Parent.isDirty, javafx.scene.Node.getParent, javafx.scene.Parent.clearDirty и другие...
        // Доступ к полям: javafx.scene.Node.cssFlag, com.sun.javafx.scene.CssFlags.REAPPLY, com.sun.javafx.scene.CssFlags.UPDATE, com.sun.javafx.scene.DirtyBits.NODE_CSS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doProcessCSS() {
        // Байткод инструкций: 28
        // Вызовы методов: javafx.scene.Node.reapplyCss, javafx.scene.Node.getScene, javafx.scene.CssStyleHelper.transitionToState
        // Доступ к полям: javafx.scene.Node.cssFlag, com.sun.javafx.scene.CssFlags.CLEAN, com.sun.javafx.scene.CssFlags.REAPPLY, javafx.scene.Node.styleHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setAccessibleRole(javafx.scene.AccessibleRole arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.scene.Node.accessibleRoleProperty, javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.scene.AccessibleRole.NODE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.AccessibleRole getAccessibleRole() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.Node.accessibleRoleProperty, javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Node.accessibleRole, javafx.scene.AccessibleRole.NODE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty accessibleRoleProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "accessibleRole"
        // Вызовы методов: javafx.beans.property.SimpleObjectProperty.<init>
        // Доступ к полям: javafx.scene.Node.accessibleRole, javafx.scene.AccessibleRole.NODE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setAccessibleRoleDescription(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.accessibleRoleDescriptionProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.String getAccessibleRoleDescription() {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.scene.Node.accessibleRoleDescriptionProperty, javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Node.accessibilityProperties, javafx.scene.Node$AccessibilityProperties.accessibleRoleDescription
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty accessibleRoleDescriptionProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getAccessibilityProperties, javafx.scene.Node$AccessibilityProperties.getAccessibleRoleDescription
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setAccessibleText(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.accessibleTextProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.String getAccessibleText() {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.scene.Node.accessibleTextProperty, javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Node.accessibilityProperties, javafx.scene.Node$AccessibilityProperties.accessibleText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty accessibleTextProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getAccessibilityProperties, javafx.scene.Node$AccessibilityProperties.getAccessibleText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setAccessibleHelp(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.accessibleHelpProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.String getAccessibleHelp() {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.scene.Node.accessibleHelpProperty, javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Node.accessibilityProperties, javafx.scene.Node$AccessibilityProperties.accessibleHelp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty accessibleHelpProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.getAccessibilityProperties, javafx.scene.Node$AccessibilityProperties.getAccessibleHelp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.scene.Node$AccessibilityProperties getAccessibilityProperties() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Node$AccessibilityProperties.<init>
        // Доступ к полям: javafx.scene.Node.accessibilityProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object queryAccessibleAttribute(javafx.scene.AccessibleAttribute arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 57
        // Вызовы методов: javafx.scene.AccessibleAttribute.ordinal, javafx.scene.Node.getAccessibleRole, javafx.scene.Node.getAccessibleRoleDescription, javafx.scene.Node.getAccessibleText, javafx.scene.Node.getAccessibleHelp и другие...
        // Доступ к полям: javafx.scene.Node$20.$SwitchMap$javafx$scene$AccessibleAttribute, javafx.scene.Node.labeledBy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void executeAccessibleAction(javafx.scene.AccessibleAction arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 51
        // Вызовы методов: javafx.scene.AccessibleAction.ordinal, javafx.scene.Node.isFocusTraversable, javafx.scene.Node.requestFocus, javafx.scene.Node.getBoundsInLocal, javafx.geometry.Bounds.getMaxX и другие...
        // Доступ к полям: javafx.scene.Node$20.$SwitchMap$javafx$scene$AccessibleAction, javafx.scene.input.ContextMenuEvent.CONTEXT_MENU_REQUESTED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void notifyAccessibleAttributeChanged(javafx.scene.AccessibleAttribute arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: javafx.scene.Node.getScene, javafx.scene.Scene.removeAccessible, com.sun.glass.ui.Accessible.sendNotification
        // Доступ к полям: javafx.scene.Node.accessible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.glass.ui.Accessible getAccessible() {
        // Байткод инструкций: 32
        // Вызовы методов: javafx.scene.Node.getScene, javafx.scene.Scene.removeAccessible, com.sun.glass.ui.Application.GetApplication, com.sun.glass.ui.Application.createAccessible, javafx.scene.Node$19.<init>
        // Доступ к полям: javafx.scene.Node.accessible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void releaseAccessible() {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.glass.ui.Accessible.dispose
        // Доступ к полям: javafx.scene.Node.accessible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.sun.javafx.geom.BaseBounds lambda$static$4(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1, javafx.scene.Node arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node.getGeomBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.event.Event lambda$buildEventDispatchChain$3(javafx.event.Event arg0, javafx.event.EventDispatchChain arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.event.EventDispatchChain.dispatchEvent, javafx.scene.Node.preprocessMouseEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$snapshot$2(javafx.scene.SnapshotParameters arg0, javafx.scene.image.WritableImage arg1, javafx.util.Callback arg2) {
        // Байткод инструкций: 30
        // Строковые константы: "Exception in snapshot callback"
        // Вызовы методов: javafx.scene.Node.doSnapshot, javafx.scene.SnapshotResult.<init>, javafx.util.Callback.call, java.io.PrintStream.println, java.lang.Throwable.printStackTrace
        // Доступ к полям: java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$new$1(javafx.beans.Observable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Node.updateTreeVisible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$new$0(javafx.beans.Observable arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.Node.updateDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
