package javafx.stage;

// Декомпилировано с демаппингом из: javafx/stage/Window.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class Window implements javafx.event.EventTarget {

    // ========== ПОЛЯ ==========
    private static javafx.collections.ObservableList windows;
    private static javafx.collections.ObservableList unmodifiableWindows;
    private com.sun.javafx.stage.WindowHelper windowHelper;
    final java.security.AccessControlContext acc;
    private com.sun.javafx.stage.WindowPeerListener peerListener;
    private com.sun.javafx.tk.TKStage peer;
    private javafx.stage.Window$TKBoundsConfigurator peerBoundsConfigurator;
    private boolean sizeToScene;
    private static final float CENTER_ON_SCREEN_X_FRACTION = 0.5;
    private static final float CENTER_ON_SCREEN_Y_FRACTION = 0.33333334;
    private javafx.beans.property.ReadOnlyDoubleWrapper outputScaleX;
    private javafx.beans.property.ReadOnlyDoubleWrapper outputScaleY;
    private javafx.beans.property.BooleanProperty forceIntegerRenderScale;
    private javafx.beans.property.DoubleProperty renderScaleX;
    private javafx.beans.property.DoubleProperty renderScaleY;
    private boolean xExplicit;
    private javafx.beans.property.ReadOnlyDoubleWrapper x;
    private boolean yExplicit;
    private javafx.beans.property.ReadOnlyDoubleWrapper y;
    private boolean widthExplicit;
    private javafx.beans.property.ReadOnlyDoubleWrapper width;
    private boolean heightExplicit;
    private javafx.beans.property.ReadOnlyDoubleWrapper height;
    private javafx.beans.property.ReadOnlyBooleanWrapper focused;
    private static final java.lang.Object USER_DATA_KEY;
    private javafx.collections.ObservableMap properties;
    private javafx.stage.Window$SceneModel scene;
    private javafx.beans.property.DoubleProperty opacity;
    private javafx.beans.property.ObjectProperty onCloseRequest;
    private javafx.beans.property.ObjectProperty onShowing;
    private javafx.beans.property.ObjectProperty onShown;
    private javafx.beans.property.ObjectProperty onHiding;
    private javafx.beans.property.ObjectProperty onHidden;
    private javafx.beans.property.ReadOnlyBooleanWrapper showing;
    boolean hasBeenVisible;
    private javafx.beans.property.ObjectProperty eventDispatcher;
    private com.sun.javafx.stage.WindowEventDispatcher internalEventDispatcher;
    private int focusGrabCounter;
    private final javafx.beans.property.ReadOnlyObjectWrapper screen;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public static javafx.collections.ObservableList getWindows() {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.System.getSecurityManager, java.lang.SecurityManager.checkPermission
        // Доступ к полям: com.sun.javafx.FXPermissions.ACCESS_WINDOW_LIST_PERMISSION, javafx.stage.Window.unmodifiableWindows
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected Window() {
        // Байткод инструкций: 136
        // Строковые константы: "outputScaleX", "outputScaleY", "forceIntegerRenderScale" и еще 6
        // Числовые константы: NaN, NaN, NaN, NaN
        // Вызовы методов: java.lang.Object.<init>, java.security.AccessController.getContext, javafx.stage.Window$TKBoundsConfigurator.<init>, javafx.beans.property.ReadOnlyDoubleWrapper.<init>, javafx.stage.Window$2.<init> и другие...
        // Доступ к полям: javafx.stage.Window.windowHelper, javafx.stage.Window.acc, javafx.stage.Window.peerBoundsConfigurator, javafx.stage.Window.sizeToScene, javafx.stage.Window.outputScaleX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.javafx.stage.WindowPeerListener getPeerListener() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.stage.Window.peerListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void setPeerListener(com.sun.javafx.stage.WindowPeerListener arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.stage.Window.peerListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.javafx.tk.TKStage getPeer() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.stage.Window.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void setPeer(com.sun.javafx.tk.TKStage arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.stage.Window.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sizeToScene() {
        // Байткод инструкций: 19
        // Вызовы методов: javafx.stage.Window.getScene, com.sun.javafx.scene.SceneHelper.preferredSize, javafx.stage.Window.adjustSize
        // Доступ к полям: javafx.stage.Window.peer, javafx.stage.Window.sizeToScene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void adjustSize(boolean arg0) {
        // Байткод инструкций: 111
        // Числовые константы: -1.0, -1.0, -1.0, -1.0, -1.0 и еще 1
        // Вызовы методов: javafx.stage.Window.getScene, javafx.scene.Scene.getWidth, javafx.stage.Window.getWidth, javafx.scene.Scene.getHeight, javafx.stage.Window.getHeight и другие...
        // Доступ к полям: javafx.stage.Window.peer, javafx.stage.Window.widthExplicit, javafx.stage.Window.heightExplicit, javafx.stage.Window.peerBoundsConfigurator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void centerOnScreen() {
        // Байткод инструкций: 54
        // Числовые константы: 0.5, 0.3333333432674408, 0.5, 0.33333334
        // Вызовы методов: javafx.stage.Window.getWindowScreen, javafx.stage.Screen.getVisualBounds, javafx.geometry.Rectangle2D.getMinX, javafx.geometry.Rectangle2D.getWidth, javafx.stage.Window.getWidth и другие...
        // Доступ к полям: javafx.stage.Window.xExplicit, javafx.stage.Window.yExplicit, javafx.stage.Window.peer, javafx.stage.Window.x, javafx.stage.Window.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void updateOutputScales(double arg0, double arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.stage.Window.updateRenderScales, javafx.beans.property.ReadOnlyDoubleWrapper.set
        // Доступ к полям: javafx.stage.Window.outputScaleX, javafx.stage.Window.outputScaleY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void updateRenderScales(double arg0, double arg1) {
        // Байткод инструкций: 37
        // Вызовы методов: javafx.beans.property.BooleanProperty.get, javafx.beans.property.DoubleProperty.isBound, java.lang.Math.ceil, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.stage.Window.forceIntegerRenderScale, javafx.stage.Window.renderScaleX, javafx.stage.Window.renderScaleY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getOutputScaleX() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.ReadOnlyDoubleWrapper.get
        // Доступ к полям: javafx.stage.Window.outputScaleX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.ReadOnlyDoubleProperty outputScaleXProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.ReadOnlyDoubleWrapper.getReadOnlyProperty
        // Доступ к полям: javafx.stage.Window.outputScaleX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final double getOutputScaleY() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.ReadOnlyDoubleWrapper.get
        // Доступ к полям: javafx.stage.Window.outputScaleY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.ReadOnlyDoubleProperty outputScaleYProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.ReadOnlyDoubleWrapper.getReadOnlyProperty
        // Доступ к полям: javafx.stage.Window.outputScaleY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setForceIntegerRenderScale(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.BooleanProperty.set
        // Доступ к полям: javafx.stage.Window.forceIntegerRenderScale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isForceIntegerRenderScale() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.BooleanProperty.get
        // Доступ к полям: javafx.stage.Window.forceIntegerRenderScale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.BooleanProperty forceIntegerRenderScaleProperty() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.stage.Window.forceIntegerRenderScale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setRenderScaleX(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.stage.Window.renderScaleX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getRenderScaleX() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.stage.Window.renderScaleX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty renderScaleXProperty() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.stage.Window.renderScaleX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setRenderScaleY(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.stage.Window.renderScaleY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getRenderScaleY() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.stage.Window.renderScaleY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty renderScaleYProperty() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.stage.Window.renderScaleY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setX(double arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.stage.Window.setXInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getX() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.ReadOnlyDoubleWrapper.get
        // Доступ к полям: javafx.stage.Window.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.ReadOnlyDoubleProperty xProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.ReadOnlyDoubleWrapper.getReadOnlyProperty
        // Доступ к полям: javafx.stage.Window.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void setXInternal(double arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.beans.property.ReadOnlyDoubleWrapper.set, javafx.stage.Window$TKBoundsConfigurator.setX
        // Доступ к полям: javafx.stage.Window.x, javafx.stage.Window.peerBoundsConfigurator, javafx.stage.Window.xExplicit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setY(double arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.stage.Window.setYInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getY() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.ReadOnlyDoubleWrapper.get
        // Доступ к полям: javafx.stage.Window.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.ReadOnlyDoubleProperty yProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.ReadOnlyDoubleWrapper.getReadOnlyProperty
        // Доступ к полям: javafx.stage.Window.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void setYInternal(double arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.beans.property.ReadOnlyDoubleWrapper.set, javafx.stage.Window$TKBoundsConfigurator.setY
        // Доступ к полям: javafx.stage.Window.y, javafx.stage.Window.peerBoundsConfigurator, javafx.stage.Window.yExplicit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void notifyLocationChanged(double arg0, double arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.beans.property.ReadOnlyDoubleWrapper.set
        // Доступ к полям: javafx.stage.Window.x, javafx.stage.Window.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setWidth(double arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ReadOnlyDoubleWrapper.set, javafx.stage.Window$TKBoundsConfigurator.setWindowWidth
        // Доступ к полям: javafx.stage.Window.width, javafx.stage.Window.peerBoundsConfigurator, javafx.stage.Window.widthExplicit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getWidth() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.ReadOnlyDoubleWrapper.get
        // Доступ к полям: javafx.stage.Window.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.ReadOnlyDoubleProperty widthProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.ReadOnlyDoubleWrapper.getReadOnlyProperty
        // Доступ к полям: javafx.stage.Window.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setHeight(double arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ReadOnlyDoubleWrapper.set, javafx.stage.Window$TKBoundsConfigurator.setWindowHeight
        // Доступ к полям: javafx.stage.Window.height, javafx.stage.Window.peerBoundsConfigurator, javafx.stage.Window.heightExplicit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getHeight() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.ReadOnlyDoubleWrapper.get
        // Доступ к полям: javafx.stage.Window.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.ReadOnlyDoubleProperty heightProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.ReadOnlyDoubleWrapper.getReadOnlyProperty
        // Доступ к полям: javafx.stage.Window.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void notifySizeChanged(double arg0, double arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.beans.property.ReadOnlyDoubleWrapper.set
        // Доступ к полям: javafx.stage.Window.width, javafx.stage.Window.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void setFocused(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.ReadOnlyBooleanWrapper.set
        // Доступ к полям: javafx.stage.Window.focused
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void requestFocus() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.tk.TKStage.requestFocus
        // Доступ к полям: javafx.stage.Window.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isFocused() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.ReadOnlyBooleanWrapper.get
        // Доступ к полям: javafx.stage.Window.focused
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.ReadOnlyBooleanProperty focusedProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.ReadOnlyBooleanWrapper.getReadOnlyProperty
        // Доступ к полям: javafx.stage.Window.focused
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.collections.ObservableMap getProperties() {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.HashMap.<init>, javafx.collections.FXCollections.observableMap
        // Доступ к полям: javafx.stage.Window.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasProperties() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.collections.ObservableMap.isEmpty
        // Доступ к полям: javafx.stage.Window.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setUserData(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.stage.Window.getProperties, javafx.collections.ObservableMap.put
        // Доступ к полям: javafx.stage.Window.USER_DATA_KEY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getUserData() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.stage.Window.getProperties, javafx.collections.ObservableMap.get
        // Доступ к полям: javafx.stage.Window.USER_DATA_KEY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void setScene(javafx.scene.Scene arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.stage.Window$SceneModel.set
        // Доступ к полям: javafx.stage.Window.scene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.Scene getScene() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.stage.Window$SceneModel.get
        // Доступ к полям: javafx.stage.Window.scene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ReadOnlyObjectProperty sceneProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.stage.Window$SceneModel.getReadOnlyProperty
        // Доступ к полям: javafx.stage.Window.scene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOpacity(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.stage.Window.opacityProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getOpacity() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.stage.Window.opacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty opacityProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.stage.Window$6.<init>
        // Доступ к полям: javafx.stage.Window.opacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnCloseRequest(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.stage.Window.onCloseRequestProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnCloseRequest() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.stage.Window.onCloseRequest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onCloseRequestProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.stage.Window$7.<init>
        // Доступ к полям: javafx.stage.Window.onCloseRequest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnShowing(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.stage.Window.onShowingProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnShowing() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.stage.Window.onShowing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onShowingProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.stage.Window$8.<init>
        // Доступ к полям: javafx.stage.Window.onShowing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnShown(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.stage.Window.onShownProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnShown() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.stage.Window.onShown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onShownProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.stage.Window$9.<init>
        // Доступ к полям: javafx.stage.Window.onShown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnHiding(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.stage.Window.onHidingProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnHiding() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.stage.Window.onHiding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onHidingProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.stage.Window$10.<init>
        // Доступ к полям: javafx.stage.Window.onHiding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnHidden(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.stage.Window.onHiddenProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnHidden() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.stage.Window.onHidden
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onHiddenProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.stage.Window$11.<init>
        // Доступ к полям: javafx.stage.Window.onHidden
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void setShowing(boolean arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.checkFxUserThread, javafx.beans.property.ReadOnlyBooleanWrapper.set
        // Доступ к полям: javafx.stage.Window.showing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isShowing() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.ReadOnlyBooleanWrapper.get
        // Доступ к полям: javafx.stage.Window.showing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.ReadOnlyBooleanProperty showingProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.ReadOnlyBooleanWrapper.getReadOnlyProperty
        // Доступ к полям: javafx.stage.Window.showing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void show() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.stage.Window.setShowing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void hide() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.stage.Window.setShowing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doVisibleChanging(boolean arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.stage.Window.getScene, javafx.scene.Scene.getRoot, com.sun.javafx.scene.NodeHelper.reapplyCSS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doVisibleChanged(boolean arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: javafx.stage.Window.$assertionsDisabled, javafx.stage.Window.peer, javafx.stage.Window.peerListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setEventDispatcher(javafx.event.EventDispatcher arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.stage.Window.eventDispatcherProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventDispatcher getEventDispatcher() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.stage.Window.eventDispatcherProperty, javafx.beans.property.ObjectProperty.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty eventDispatcherProperty() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.stage.Window.initializeInternalEventDispatcher
        // Доступ к полям: javafx.stage.Window.eventDispatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void addEventHandler(javafx.event.EventType arg0, javafx.event.EventHandler arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.stage.Window.getInternalEventDispatcher, com.sun.javafx.stage.WindowEventDispatcher.getEventHandlerManager, com.sun.javafx.event.EventHandlerManager.addEventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void removeEventHandler(javafx.event.EventType arg0, javafx.event.EventHandler arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.stage.Window.getInternalEventDispatcher, com.sun.javafx.stage.WindowEventDispatcher.getEventHandlerManager, com.sun.javafx.event.EventHandlerManager.removeEventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void addEventFilter(javafx.event.EventType arg0, javafx.event.EventHandler arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.stage.Window.getInternalEventDispatcher, com.sun.javafx.stage.WindowEventDispatcher.getEventHandlerManager, com.sun.javafx.event.EventHandlerManager.addEventFilter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void removeEventFilter(javafx.event.EventType arg0, javafx.event.EventHandler arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.stage.Window.getInternalEventDispatcher, com.sun.javafx.stage.WindowEventDispatcher.getEventHandlerManager, com.sun.javafx.event.EventHandlerManager.removeEventFilter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void setEventHandler(javafx.event.EventType arg0, javafx.event.EventHandler arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.stage.Window.getInternalEventDispatcher, com.sun.javafx.stage.WindowEventDispatcher.getEventHandlerManager, com.sun.javafx.event.EventHandlerManager.setEventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.javafx.stage.WindowEventDispatcher getInternalEventDispatcher() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.stage.Window.initializeInternalEventDispatcher
        // Доступ к полям: javafx.stage.Window.internalEventDispatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void initializeInternalEventDispatcher() {
        // Байткод инструкций: 18
        // Строковые константы: "eventDispatcher"
        // Вызовы методов: javafx.stage.Window.createInternalEventDispatcher, javafx.beans.property.SimpleObjectProperty.<init>
        // Доступ к полям: javafx.stage.Window.internalEventDispatcher, javafx.stage.Window.eventDispatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.javafx.stage.WindowEventDispatcher createInternalEventDispatcher() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.stage.WindowEventDispatcher.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void fireEvent(javafx.event.Event arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.event.Event.fireEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.event.EventDispatchChain buildEventDispatchChain(javafx.event.EventDispatchChain arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: javafx.beans.property.ObjectProperty.get, javafx.event.EventDispatchChain.prepend
        // Доступ к полям: javafx.stage.Window.eventDispatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void increaseFocusGrabCounter() {
        // Байткод инструкций: 21
        // Вызовы методов: javafx.stage.Window.isFocused, com.sun.javafx.tk.TKStage.grabFocus
        // Доступ к полям: javafx.stage.Window.focusGrabCounter, javafx.stage.Window.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void decreaseFocusGrabCounter() {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.javafx.tk.TKStage.ungrabFocus
        // Доступ к полям: javafx.stage.Window.focusGrabCounter, javafx.stage.Window.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void focusChanged(boolean arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.javafx.tk.TKStage.grabFocus
        // Доступ к полям: javafx.stage.Window.focusGrabCounter, javafx.stage.Window.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void applyBounds() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.stage.Window$TKBoundsConfigurator.apply
        // Доступ к полям: javafx.stage.Window.peerBoundsConfigurator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    javafx.stage.Window getWindowOwner() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.stage.Screen getWindowScreen() {
        // Байткод инструкций: 40
        // Вызовы методов: javafx.stage.Window.getX, java.lang.Double.isNaN, javafx.stage.Window.getY, javafx.stage.Window.getWidth, javafx.stage.Window.getHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.beans.property.ReadOnlyObjectProperty screenProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.ReadOnlyObjectWrapper.getReadOnlyProperty
        // Доступ к полям: javafx.stage.Window.screen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void notifyScreenChanged(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.stage.Screen.getScreenForNative, javafx.beans.property.ReadOnlyObjectWrapper.set
        // Доступ к полям: javafx.stage.Window.screen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
