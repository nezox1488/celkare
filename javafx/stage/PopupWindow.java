package javafx.stage;

// Декомпилировано с демаппингом из: javafx/stage/PopupWindow.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class PopupWindow extends javafx.stage.Window {

    // ========== ПОЛЯ ==========
    private final java.util.List children;
    private final javafx.beans.InvalidationListener popupWindowUpdater;
    private javafx.beans.value.ChangeListener changeListener;
    private javafx.beans.value.WeakChangeListener weakOwnerNodeListener;
    private com.sun.javafx.scene.TreeShowingExpression treeShowingExpression;
    private javafx.beans.property.ReadOnlyObjectWrapper ownerWindow;
    private javafx.beans.property.ReadOnlyObjectWrapper ownerNode;
    private javafx.beans.property.BooleanProperty autoFix;
    private javafx.beans.property.BooleanProperty autoHide;
    private javafx.beans.property.ObjectProperty onAutoHide;
    private javafx.beans.property.BooleanProperty hideOnEscape;
    private javafx.beans.property.BooleanProperty consumeAutoHidingEvents;
    private javafx.stage.Window rootWindow;
    private final javafx.beans.property.ReadOnlyDoubleWrapper anchorX;
    private final javafx.beans.property.ReadOnlyDoubleWrapper anchorY;
    private final javafx.beans.property.ObjectProperty anchorLocation;
    private javafx.geometry.Bounds cachedExtendedBounds;
    private javafx.geometry.Bounds cachedAnchorBounds;
    private javafx.beans.value.ChangeListener ownerFocusedListener;
    private boolean autofixActive;
    private boolean autohideActive;

    // ========== МЕТОДЫ ==========

    public PopupWindow() {
        // Байткод инструкций: 139
        // Строковые константы: "ownerWindow", "ownerNode", "onAutoHide" и еще 5
        // Числовые константы: NaN, NaN
        // Вызовы методов: javafx.stage.Window.<init>, java.util.ArrayList.<init>, javafx.stage.PopupWindow$2.<init>, javafx.beans.value.WeakChangeListener.<init>, javafx.beans.property.ReadOnlyObjectWrapper.<init> и другие...
        // Доступ к полям: javafx.stage.PopupWindow.children, javafx.stage.PopupWindow.popupWindowUpdater, javafx.stage.PopupWindow.changeListener, javafx.stage.PopupWindow.weakOwnerNodeListener, javafx.stage.PopupWindow.ownerWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    javafx.collections.ObservableList getContent() {
        // Байткод инструкций: 25
        // Строковые константы: "The content of the Popup can't..."
        // Вызовы методов: javafx.stage.PopupWindow.getScene, javafx.scene.Scene.getRoot, javafx.scene.Group.getChildren, javafx.scene.layout.Pane.getChildren, java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.stage.Window getOwnerWindow() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.ReadOnlyObjectWrapper.get
        // Доступ к полям: javafx.stage.PopupWindow.ownerWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ReadOnlyObjectProperty ownerWindowProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.ReadOnlyObjectWrapper.getReadOnlyProperty
        // Доступ к полям: javafx.stage.PopupWindow.ownerWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.scene.Node getOwnerNode() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.ReadOnlyObjectWrapper.get
        // Доступ к полям: javafx.stage.PopupWindow.ownerNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ReadOnlyObjectProperty ownerNodeProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.ReadOnlyObjectWrapper.getReadOnlyProperty
        // Доступ к полям: javafx.stage.PopupWindow.ownerNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void setScene(javafx.scene.Scene arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setAutoFix(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.BooleanProperty.set
        // Доступ к полям: javafx.stage.PopupWindow.autoFix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isAutoFix() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.BooleanProperty.get
        // Доступ к полям: javafx.stage.PopupWindow.autoFix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.BooleanProperty autoFixProperty() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.stage.PopupWindow.autoFix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setAutoHide(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.BooleanProperty.set
        // Доступ к полям: javafx.stage.PopupWindow.autoHide
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isAutoHide() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.BooleanProperty.get
        // Доступ к полям: javafx.stage.PopupWindow.autoHide
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.BooleanProperty autoHideProperty() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.stage.PopupWindow.autoHide
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnAutoHide(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.stage.PopupWindow.onAutoHide
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnAutoHide() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.stage.PopupWindow.onAutoHide
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onAutoHideProperty() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.stage.PopupWindow.onAutoHide
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setHideOnEscape(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.BooleanProperty.set
        // Доступ к полям: javafx.stage.PopupWindow.hideOnEscape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isHideOnEscape() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.BooleanProperty.get
        // Доступ к полям: javafx.stage.PopupWindow.hideOnEscape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.BooleanProperty hideOnEscapeProperty() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.stage.PopupWindow.hideOnEscape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setConsumeAutoHidingEvents(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.BooleanProperty.set
        // Доступ к полям: javafx.stage.PopupWindow.consumeAutoHidingEvents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean getConsumeAutoHidingEvents() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.BooleanProperty.get
        // Доступ к полям: javafx.stage.PopupWindow.consumeAutoHidingEvents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.BooleanProperty consumeAutoHidingEventsProperty() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.stage.PopupWindow.consumeAutoHidingEvents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void show(javafx.stage.Window arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.stage.PopupWindow.validateOwnerWindow, javafx.stage.PopupWindow.showImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void show(javafx.scene.Node arg0, double arg1, double arg2) {
        // Байткод инструкций: 55
        // Строковые константы: "The owner node must not be nul...", "The owner node needs to be ass..."
        // Вызовы методов: java.lang.NullPointerException.<init>, javafx.scene.Node.getScene, javafx.scene.Scene.getWindow, java.lang.IllegalArgumentException.<init>, javafx.stage.PopupWindow.validateOwnerWindow и другие...
        // Доступ к полям: javafx.stage.PopupWindow.ownerNode, javafx.stage.PopupWindow.treeShowingExpression, javafx.stage.PopupWindow.weakOwnerNodeListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void show(javafx.stage.Window arg0, double arg1, double arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.stage.PopupWindow.validateOwnerWindow, javafx.stage.PopupWindow.updateWindow, javafx.stage.PopupWindow.showImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void showImpl(javafx.stage.Window arg0) {
        // Байткод инструкций: 63
        // Вызовы методов: javafx.beans.property.ReadOnlyObjectWrapper.set, java.util.List.add, javafx.stage.Window.showingProperty, javafx.beans.property.ReadOnlyBooleanProperty.addListener, javafx.stage.PopupWindow.getScene и другие...
        // Доступ к полям: javafx.stage.PopupWindow.ownerWindow, javafx.stage.PopupWindow.children, javafx.stage.PopupWindow.weakOwnerNodeListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void hide() {
        // Байткод инструкций: 51
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, javafx.stage.PopupWindow.isShowing, javafx.stage.PopupWindow.hide и другие...
        // Доступ к полям: javafx.stage.PopupWindow.children, javafx.stage.PopupWindow.weakOwnerNodeListener, javafx.stage.PopupWindow.treeShowingExpression
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doVisibleChanging(boolean arg0) {
        // Байткод инструкций: 46
        // Строковые константы: "PopupWindow.storeVisible for [..."
        // Вызовы методов: com.sun.javafx.perf.PerformanceTracker.logEvent, com.sun.javafx.tk.Toolkit.getToolkit, javafx.stage.PopupWindow.getPeer, java.lang.System.getSecurityManager, java.lang.SecurityManager.checkPermission
        // Доступ к полям: com.sun.javafx.FXPermissions.CREATE_TRANSPARENT_WINDOW_PERMISSION, javafx.stage.StageStyle.TRANSPARENT, javafx.stage.StageStyle.UNDECORATED, javafx.stage.PopupWindow.acc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doVisibleChanged(boolean arg0) {
        // Байткод инструкций: 57
        // Строковые константы: "PopupWindow.storeVisible for [..."
        // Вызовы методов: javafx.stage.PopupWindow.getOwnerWindow, javafx.stage.PopupWindow.getRootWindow, javafx.stage.PopupWindow.startMonitorOwnerEvents, javafx.stage.PopupWindow.bindOwnerFocusedProperty, javafx.stage.Window.isFocused и другие...
        // Доступ к полям: javafx.stage.PopupWindow.rootWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setAnchorX(double arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.stage.PopupWindow.getAnchorY, javafx.stage.PopupWindow.updateWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getAnchorX() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.ReadOnlyDoubleWrapper.get
        // Доступ к полям: javafx.stage.PopupWindow.anchorX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.ReadOnlyDoubleProperty anchorXProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.ReadOnlyDoubleWrapper.getReadOnlyProperty
        // Доступ к полям: javafx.stage.PopupWindow.anchorX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setAnchorY(double arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.stage.PopupWindow.getAnchorX, javafx.stage.PopupWindow.updateWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getAnchorY() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.ReadOnlyDoubleWrapper.get
        // Доступ к полям: javafx.stage.PopupWindow.anchorY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.ReadOnlyDoubleProperty anchorYProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.ReadOnlyDoubleWrapper.getReadOnlyProperty
        // Доступ к полям: javafx.stage.PopupWindow.anchorY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setAnchorLocation(javafx.stage.PopupWindow$AnchorLocation arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.stage.PopupWindow.anchorLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.stage.PopupWindow$AnchorLocation getAnchorLocation() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.stage.PopupWindow.anchorLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty anchorLocationProperty() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.stage.PopupWindow.anchorLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void setXInternal(double arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.stage.PopupWindow.windowToAnchorX, javafx.stage.PopupWindow.getAnchorY, javafx.stage.PopupWindow.updateWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setYInternal(double arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.stage.PopupWindow.getAnchorX, javafx.stage.PopupWindow.windowToAnchorY, javafx.stage.PopupWindow.updateWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void notifyLocationChanged(double arg0, double arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: javafx.stage.Window.notifyLocationChanged, javafx.stage.PopupWindow.windowToAnchorX, javafx.beans.property.ReadOnlyDoubleWrapper.set, javafx.stage.PopupWindow.windowToAnchorY
        // Доступ к полям: javafx.stage.PopupWindow.anchorX, javafx.stage.PopupWindow.anchorY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private javafx.geometry.Bounds getExtendedBounds() {
        // Байткод инструкций: 19
        // Вызовы методов: javafx.stage.PopupWindow.getScene, javafx.scene.Scene.getRoot, javafx.scene.Parent.getLayoutBounds, javafx.scene.Parent.getBoundsInLocal, javafx.stage.PopupWindow.union
        // Доступ к полям: javafx.stage.PopupWindow.cachedExtendedBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.geometry.Bounds getAnchorBounds() {
        // Байткод инструкций: 22
        // Вызовы методов: javafx.stage.PopupWindow.getAnchorLocation, javafx.stage.PopupWindow$AnchorLocation.isContentLocation, javafx.stage.PopupWindow.getScene, javafx.scene.Scene.getRoot, javafx.scene.Parent.getLayoutBounds
        // Доступ к полям: javafx.stage.PopupWindow.cachedAnchorBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void updateWindow(double arg0, double arg1) {
        // Байткод инструкций: 182
        // Числовые константы: 0.5, 0.5
        // Вызовы методов: javafx.stage.PopupWindow.getAnchorLocation, javafx.stage.PopupWindow.getScene, javafx.scene.Scene.getRoot, javafx.stage.PopupWindow.getExtendedBounds, javafx.stage.PopupWindow.getAnchorBounds и другие...
        // Доступ к полям: javafx.stage.PopupWindow.autofixActive, javafx.stage.PopupWindow.anchorX, javafx.stage.PopupWindow.anchorY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private javafx.geometry.Bounds union(javafx.geometry.Bounds arg0, javafx.geometry.Bounds arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: javafx.geometry.Bounds.getMinX, java.lang.Math.min, javafx.geometry.Bounds.getMinY, javafx.geometry.Bounds.getMaxX, java.lang.Math.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private double windowToAnchorX(double arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: javafx.stage.PopupWindow.getAnchorBounds, javafx.stage.PopupWindow.getExtendedBounds, javafx.geometry.Bounds.getMinX, javafx.stage.PopupWindow.getAnchorLocation, javafx.stage.PopupWindow$AnchorLocation.getXCoef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double windowToAnchorY(double arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: javafx.stage.PopupWindow.getAnchorBounds, javafx.stage.PopupWindow.getExtendedBounds, javafx.geometry.Bounds.getMinY, javafx.stage.PopupWindow.getAnchorLocation, javafx.stage.PopupWindow$AnchorLocation.getYCoef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private static javafx.stage.Window getRootWindow(javafx.stage.Window arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.stage.PopupWindow.getOwnerWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void doAutoHide() {
        // Байткод инструкций: 16
        // Вызовы методов: javafx.stage.PopupWindow.hide, javafx.stage.PopupWindow.getOnAutoHide, javafx.event.Event.<init>, javafx.event.EventHandler.handle
        // Доступ к полям: javafx.event.Event.ANY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.javafx.stage.WindowEventDispatcher createInternalEventDispatcher() {
        // Байткод инструкций: 16
        // Вызовы методов: javafx.stage.PopupWindow$PopupEventRedirector.<init>, com.sun.javafx.stage.WindowCloseRequestHandler.<init>, com.sun.javafx.event.EventHandlerManager.<init>, com.sun.javafx.stage.WindowEventDispatcher.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    javafx.stage.Window getWindowOwner() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.stage.PopupWindow.getOwnerWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void startMonitorOwnerEvents(javafx.stage.Window arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.stage.Window.getInternalEventDispatcher, com.sun.javafx.stage.WindowEventDispatcher.getEventRedirector, javafx.stage.PopupWindow.getEventDispatcher, com.sun.javafx.event.EventRedirector.addEventDispatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void stopMonitorOwnerEvents(javafx.stage.Window arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.stage.Window.getInternalEventDispatcher, com.sun.javafx.stage.WindowEventDispatcher.getEventRedirector, javafx.stage.PopupWindow.getEventDispatcher, com.sun.javafx.event.EventRedirector.removeEventDispatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void bindOwnerFocusedProperty(javafx.stage.Window arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.stage.Window.focusedProperty, javafx.beans.property.ReadOnlyBooleanProperty.addListener
        // Доступ к полям: javafx.stage.PopupWindow.ownerFocusedListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void unbindOwnerFocusedProperty(javafx.stage.Window arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.stage.Window.focusedProperty, javafx.beans.property.ReadOnlyBooleanProperty.removeListener
        // Доступ к полям: javafx.stage.PopupWindow.ownerFocusedListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void handleAutofixActivation(boolean arg0, boolean arg1) {
        // Байткод инструкций: 37
        // Вызовы методов: javafx.stage.Screen.getScreens, javafx.collections.ObservableList.addListener, javafx.stage.PopupWindow.getAnchorX, javafx.stage.PopupWindow.getAnchorY, javafx.stage.PopupWindow.updateWindow
        // Доступ к полям: javafx.stage.PopupWindow.autofixActive, javafx.stage.PopupWindow.popupWindowUpdater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void handleAutohideActivation(boolean arg0, boolean arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: javafx.stage.Window.increaseFocusGrabCounter, javafx.stage.Window.decreaseFocusGrabCounter
        // Доступ к полям: javafx.stage.PopupWindow.autohideActive, javafx.stage.PopupWindow.rootWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void validateOwnerWindow(javafx.stage.Window arg0) {
        // Байткод инструкций: 32
        // Строковые константы: "Owner window must not be null", "Specified owner window would c...", "Popup is already shown with di..."
        // Вызовы методов: java.lang.NullPointerException.<init>, javafx.stage.PopupWindow.wouldCreateCycle, java.lang.IllegalArgumentException.<init>, javafx.stage.PopupWindow.isShowing, javafx.stage.PopupWindow.getOwnerWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean wouldCreateCycle(javafx.stage.Window arg0, javafx.stage.Window arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: javafx.stage.Window.getWindowOwner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void lambda$bindOwnerFocusedProperty$1(javafx.beans.value.ObservableValue arg0, java.lang.Boolean arg1, java.lang.Boolean arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Boolean.booleanValue, com.sun.javafx.stage.WindowHelper.setFocused
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$new$0(javafx.beans.value.ObservableValue arg0, java.lang.Boolean arg1, java.lang.Boolean arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Boolean.booleanValue, javafx.stage.PopupWindow.hide
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
