package javafx.scene;

// Декомпилировано с демаппингом из: javafx/scene/Scene.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class Scene implements javafx.event.EventTarget {

    // ========== ПОЛЯ ==========
    private double widthSetByUser;
    private double heightSetByUser;
    private boolean sizeInitialized;
    private final boolean depthBuffer;
    private final javafx.scene.SceneAntialiasing antiAliasing;
    private java.util.EnumSet dirtyBits;
    final java.security.AccessControlContext acc;
    private javafx.scene.Camera defaultCamera;
    private javafx.scene.Node transientFocusContainer;
    private static final int MIN_DIRTY_CAPACITY = 30;
    private static boolean inSynchronizer;
    private static boolean inMousePick;
    private static boolean allowPGAccess;
    private static int pgAccessCount;
    private static final boolean PLATFORM_DRAG_GESTURE_INITIATION = 0;
    private javafx.scene.Node[] dirtyNodes;
    private int dirtyNodesSize;
    private com.sun.javafx.tk.TKScene peer;
    javafx.scene.Scene$ScenePulseListener scenePulseListener;
    private java.util.List preLayoutPulseListeners;
    private java.util.List postLayoutPulseListeners;
    private javafx.beans.property.ReadOnlyObjectWrapper window;
    javafx.scene.Scene$DnDGesture dndGesture;
    javafx.scene.Scene$DragGestureListener dragGestureListener;
    private javafx.beans.property.ReadOnlyDoubleWrapper x;
    private javafx.beans.property.ReadOnlyDoubleWrapper y;
    private javafx.beans.property.ReadOnlyDoubleWrapper width;
    private javafx.beans.property.ReadOnlyDoubleWrapper height;
    private javafx.scene.Scene$TargetWrapper tmpTargetWrapper;
    private javafx.beans.property.ObjectProperty camera;
    private javafx.beans.property.ObjectProperty fill;
    private javafx.beans.property.ObjectProperty root;
    javafx.scene.Parent oldRoot;
    private static com.sun.javafx.tk.TKPulseListener snapshotPulseListener;
    private static java.util.List snapshotRunnableListA;
    private static java.util.List snapshotRunnableListB;
    private static java.util.List snapshotRunnableList;
    private javafx.beans.property.ObjectProperty cursor;
    private final javafx.collections.ObservableList stylesheets;
    private javafx.beans.property.ObjectProperty userAgentStylesheet;
    private com.sun.javafx.perf.PerformanceTracker tracker;
    private static final java.lang.Object trackerMonitor;
    private javafx.scene.Scene$MouseHandler mouseHandler;
    private javafx.scene.Scene$ClickGenerator clickGenerator;
    private javafx.geometry.Point2D cursorScreenPos;
    private javafx.geometry.Point2D cursorScenePos;
    private final javafx.scene.Scene$TouchGesture scrollGesture;
    private final javafx.scene.Scene$TouchGesture zoomGesture;
    private final javafx.scene.Scene$TouchGesture rotateGesture;
    private final javafx.scene.Scene$TouchGesture swipeGesture;
    private javafx.scene.Scene$TouchMap touchMap;
    private javafx.scene.input.TouchEvent nextTouchEvent;
    private javafx.scene.input.TouchPoint[] touchPoints;
    private int touchEventSetId;
    private int touchPointIndex;
    private java.util.Map touchTargets;
    private javafx.scene.Scene$KeyHandler keyHandler;
    private boolean focusDirty;
    private com.sun.javafx.scene.traversal.TopMostTraversalEngine traversalEngine;
    private javafx.scene.Node oldFocusOwner;
    private javafx.beans.property.ReadOnlyObjectWrapper focusOwner;
    java.lang.Runnable testPulseListener;
    private java.util.List lights;
    private javafx.beans.property.ObjectProperty eventDispatcher;
    private com.sun.javafx.scene.SceneEventDispatcher internalEventDispatcher;
    private javafx.beans.property.ObjectProperty onContextMenuRequested;
    private javafx.beans.property.ObjectProperty onMouseClicked;
    private javafx.beans.property.ObjectProperty onMouseDragged;
    private javafx.beans.property.ObjectProperty onMouseEntered;
    private javafx.beans.property.ObjectProperty onMouseExited;
    private javafx.beans.property.ObjectProperty onMouseMoved;
    private javafx.beans.property.ObjectProperty onMousePressed;
    private javafx.beans.property.ObjectProperty onMouseReleased;
    private javafx.beans.property.ObjectProperty onDragDetected;
    private javafx.beans.property.ObjectProperty onMouseDragOver;
    private javafx.beans.property.ObjectProperty onMouseDragReleased;
    private javafx.beans.property.ObjectProperty onMouseDragEntered;
    private javafx.beans.property.ObjectProperty onMouseDragExited;
    private javafx.beans.property.ObjectProperty onScrollStarted;
    private javafx.beans.property.ObjectProperty onScroll;
    private javafx.beans.property.ObjectProperty onScrollFinished;
    private javafx.beans.property.ObjectProperty onRotationStarted;
    private javafx.beans.property.ObjectProperty onRotate;
    private javafx.beans.property.ObjectProperty onRotationFinished;
    private javafx.beans.property.ObjectProperty onZoomStarted;
    private javafx.beans.property.ObjectProperty onZoom;
    private javafx.beans.property.ObjectProperty onZoomFinished;
    private javafx.beans.property.ObjectProperty onSwipeUp;
    private javafx.beans.property.ObjectProperty onSwipeDown;
    private javafx.beans.property.ObjectProperty onSwipeLeft;
    private javafx.beans.property.ObjectProperty onSwipeRight;
    private javafx.beans.property.ObjectProperty onTouchPressed;
    private javafx.beans.property.ObjectProperty onTouchMoved;
    private javafx.beans.property.ObjectProperty onTouchReleased;
    private javafx.beans.property.ObjectProperty onTouchStationary;
    private javafx.beans.property.ObjectProperty onDragEntered;
    private javafx.beans.property.ObjectProperty onDragExited;
    private javafx.beans.property.ObjectProperty onDragOver;
    private javafx.beans.property.ObjectProperty onDragDropped;
    private javafx.beans.property.ObjectProperty onDragDone;
    private javafx.beans.property.ObjectProperty onKeyPressed;
    private javafx.beans.property.ObjectProperty onKeyReleased;
    private javafx.beans.property.ObjectProperty onKeyTyped;
    private javafx.beans.property.ObjectProperty onInputMethodTextChanged;
    private static final java.lang.Object USER_DATA_KEY;
    private javafx.collections.ObservableMap properties;
    private static final javafx.geometry.NodeOrientation defaultNodeOrientation;
    private javafx.beans.property.ObjectProperty nodeOrientation;
    private javafx.scene.Scene$EffectiveOrientationProperty effectiveNodeOrientationProperty;
    private javafx.geometry.NodeOrientation effectiveNodeOrientation;
    private java.util.Map accMap;
    private com.sun.glass.ui.Accessible accessible;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public Scene(javafx.scene.Parent arg0) {
        // Байткод инструкций: 9
        // Числовые константы: -1.0, -1.0
        // Вызовы методов: javafx.scene.Scene.<init>
        // Доступ к полям: javafx.scene.paint.Color.WHITE, javafx.scene.SceneAntialiasing.DISABLED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Scene(javafx.scene.Parent arg0, double arg1, double arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.scene.Scene.<init>
        // Доступ к полям: javafx.scene.paint.Color.WHITE, javafx.scene.SceneAntialiasing.DISABLED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Scene(javafx.scene.Parent arg0, javafx.scene.paint.Paint arg1) {
        // Байткод инструкций: 9
        // Числовые константы: -1.0, -1.0
        // Вызовы методов: javafx.scene.Scene.<init>
        // Доступ к полям: javafx.scene.SceneAntialiasing.DISABLED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Scene(javafx.scene.Parent arg0, double arg1, double arg2, javafx.scene.paint.Paint arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.scene.Scene.<init>
        // Доступ к полям: javafx.scene.SceneAntialiasing.DISABLED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Scene(javafx.scene.Parent arg0, double arg1, double arg2, boolean arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.scene.Scene.<init>
        // Доступ к полям: javafx.scene.paint.Color.WHITE, javafx.scene.SceneAntialiasing.DISABLED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Scene(javafx.scene.Parent arg0, double arg1, double arg2, boolean arg3, javafx.scene.SceneAntialiasing arg4) {
        // Байткод инструкций: 25
        // Строковые константы: "System can't support antiAlias..."
        // Вызовы методов: javafx.scene.Scene.<init>, com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.isMSAASupported, java.lang.Class.getName, com.sun.javafx.logging.PlatformLogger.getLogger
        // Доступ к полям: javafx.scene.paint.Color.WHITE, javafx.scene.SceneAntialiasing.DISABLED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private Scene(javafx.scene.Parent arg0, double arg1, double arg2, javafx.scene.paint.Paint arg3, boolean arg4, javafx.scene.SceneAntialiasing arg5) {
        // Байткод инструкций: 157
        // Строковые константы: "focusOwner", "Root cannot be null", "System can't support Condition..."
        // Числовые константы: -1.0, -1.0
        // Вызовы методов: java.lang.Object.<init>, java.util.EnumSet.noneOf, java.security.AccessController.getContext, javafx.scene.Scene$ScenePulseListener.<init>, javafx.scene.Scene$TargetWrapper.<init> и другие...
        // Доступ к полям: javafx.scene.Scene.widthSetByUser, javafx.scene.Scene.heightSetByUser, javafx.scene.Scene.sizeInitialized, javafx.scene.Scene.dirtyBits, javafx.scene.Scene.acc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isPGAccessAllowed() {
        // Байткод инструкций: 13
        // Доступ к полям: javafx.scene.Scene.inSynchronizer, javafx.scene.Scene.inMousePick, javafx.scene.Scene.allowPGAccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static void setAllowPGAccess(boolean arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "*** pgAccessCount underflow"
        // Вызовы методов: com.sun.javafx.util.Utils.assertionEnabled, java.lang.AssertionError.<init>
        // Доступ к полям: javafx.scene.Scene.pgAccessCount, javafx.scene.Scene.allowPGAccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void addToDirtyList(javafx.scene.Node arg0) {
        // Байткод инструкций: 56
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.requestNextPulse, java.lang.System.arraycopy и другие...
        // Доступ к полям: javafx.scene.Scene.dirtyNodes, javafx.scene.Scene.dirtyNodesSize, javafx.scene.Scene.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doCSSPass() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.Scene.getRoot, javafx.scene.Parent.clearDirty, javafx.scene.Parent.processCSS
        // Доступ к полям: javafx.scene.Parent.cssFlag, com.sun.javafx.scene.CssFlags.CLEAN, com.sun.javafx.scene.DirtyBits.NODE_CSS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void doLayoutPass() {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.scene.Scene.getRoot, javafx.scene.Parent.layout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.javafx.tk.TKScene getPeer() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.Scene.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void addPreLayoutPulseListener(java.lang.Runnable arg0) {
        // Байткод инструкций: 25
        // Строковые константы: "Scene pulse listener should no..."
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.checkFxUserThread, java.lang.NullPointerException.<init>, java.util.concurrent.CopyOnWriteArrayList.<init>, java.util.List.add
        // Доступ к полям: javafx.scene.Scene.preLayoutPulseListeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void removePreLayoutPulseListener(java.lang.Runnable arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.checkFxUserThread, java.util.List.remove
        // Доступ к полям: javafx.scene.Scene.preLayoutPulseListeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void addPostLayoutPulseListener(java.lang.Runnable arg0) {
        // Байткод инструкций: 25
        // Строковые константы: "Scene pulse listener should no..."
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.checkFxUserThread, java.lang.NullPointerException.<init>, java.util.concurrent.CopyOnWriteArrayList.<init>, java.util.List.add
        // Доступ к полям: javafx.scene.Scene.postLayoutPulseListeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void removePostLayoutPulseListener(java.lang.Runnable arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.checkFxUserThread, java.util.List.remove
        // Доступ к полям: javafx.scene.Scene.postLayoutPulseListeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.SceneAntialiasing getAntiAliasing() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.Scene.antiAliasing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean getAntiAliasingInternal() {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.isMSAASupported, javafx.application.Platform.isSupported
        // Доступ к полям: javafx.scene.Scene.antiAliasing, javafx.application.ConditionalFeature.SCENE3D, javafx.scene.SceneAntialiasing.DISABLED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void setWindow(javafx.stage.Window arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.windowPropertyImpl, javafx.beans.property.ReadOnlyObjectWrapper.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.stage.Window getWindow() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ReadOnlyObjectWrapper.get
        // Доступ к полям: javafx.scene.Scene.window
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ReadOnlyObjectProperty windowProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Scene.windowPropertyImpl, javafx.beans.property.ReadOnlyObjectWrapper.getReadOnlyProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.beans.property.ReadOnlyObjectWrapper windowPropertyImpl() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$3.<init>
        // Доступ к полям: javafx.scene.Scene.window
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void initPeer() {
        // Байткод инструкций: 131
        // Строковые константы: "Scene.initPeer started", "Scene.initPeer TKScene created", "Scene.initPeer TKScene set" и еще 2
        // Вызовы методов: java.lang.AssertionError.<init>, javafx.scene.Scene.getWindow, com.sun.javafx.stage.WindowHelper.getPeer, javafx.application.Platform.isSupported, com.sun.javafx.application.PlatformImpl.addNoTransparencyStylesheetToScene и другие...
        // Доступ к полям: javafx.scene.Scene.$assertionsDisabled, javafx.scene.Scene.peer, javafx.application.ConditionalFeature.TRANSPARENT_WINDOW, javafx.scene.Scene.acc, javafx.scene.Scene.scenePulseListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void disposePeer() {
        // Байткод инструкций: 42
        // Строковые константы: "Scene.disposePeer started", "Scene.disposePeer finished"
        // Вызовы методов: com.sun.javafx.perf.PerformanceTracker.logEvent, com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.removeSceneTkPulseListener, javafx.scene.Scene.disposeAccessibles, javafx.scene.Scene.getRoot
        // Доступ к полям: javafx.scene.Scene.peer, javafx.scene.Scene.scenePulseListener, javafx.scene.Scene.accessible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final void setX(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.xPropertyImpl, javafx.beans.property.ReadOnlyDoubleWrapper.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getX() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.ReadOnlyDoubleWrapper.get
        // Доступ к полям: javafx.scene.Scene.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.ReadOnlyDoubleProperty xProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Scene.xPropertyImpl, javafx.beans.property.ReadOnlyDoubleWrapper.getReadOnlyProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.beans.property.ReadOnlyDoubleWrapper xPropertyImpl() {
        // Байткод инструкций: 14
        // Строковые константы: "x"
        // Вызовы методов: javafx.beans.property.ReadOnlyDoubleWrapper.<init>
        // Доступ к полям: javafx.scene.Scene.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final void setY(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.yPropertyImpl, javafx.beans.property.ReadOnlyDoubleWrapper.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getY() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.ReadOnlyDoubleWrapper.get
        // Доступ к полям: javafx.scene.Scene.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.ReadOnlyDoubleProperty yProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Scene.yPropertyImpl, javafx.beans.property.ReadOnlyDoubleWrapper.getReadOnlyProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.beans.property.ReadOnlyDoubleWrapper yPropertyImpl() {
        // Байткод инструкций: 14
        // Строковые константы: "y"
        // Вызовы методов: javafx.beans.property.ReadOnlyDoubleWrapper.<init>
        // Доступ к полям: javafx.scene.Scene.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final void setWidth(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.widthPropertyImpl, javafx.beans.property.ReadOnlyDoubleWrapper.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getWidth() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.ReadOnlyDoubleWrapper.get
        // Доступ к полям: javafx.scene.Scene.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.ReadOnlyDoubleProperty widthProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Scene.widthPropertyImpl, javafx.beans.property.ReadOnlyDoubleWrapper.getReadOnlyProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.beans.property.ReadOnlyDoubleWrapper widthPropertyImpl() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$4.<init>
        // Доступ к полям: javafx.scene.Scene.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final void setHeight(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.heightPropertyImpl, javafx.beans.property.ReadOnlyDoubleWrapper.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getHeight() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.ReadOnlyDoubleWrapper.get
        // Доступ к полям: javafx.scene.Scene.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.ReadOnlyDoubleProperty heightProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Scene.heightPropertyImpl, javafx.beans.property.ReadOnlyDoubleWrapper.getReadOnlyProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.beans.property.ReadOnlyDoubleWrapper heightPropertyImpl() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$5.<init>
        // Доступ к полям: javafx.scene.Scene.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void resizeRootOnSceneSizeChange(double arg0, double arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.Scene.getRoot, javafx.scene.Parent.resize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setCamera(javafx.scene.Camera arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.cameraProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.Camera getCamera() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Scene.camera
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty cameraProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$6.<init>
        // Доступ к полям: javafx.scene.Scene.camera
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    javafx.scene.Camera getEffectiveCamera() {
        // Байткод инструкций: 41
        // Вызовы методов: javafx.scene.Scene.getCamera, javafx.application.Platform.isSupported, javafx.scene.ParallelCamera.<init>, javafx.scene.Camera.setOwnerScene, javafx.scene.Scene.getWidth
        // Доступ к полям: javafx.application.ConditionalFeature.SCENE3D, javafx.scene.Scene.defaultCamera
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void markCameraDirty() {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.Scene.markDirty, javafx.scene.Scene.setNeedsRepaint
        // Доступ к полям: javafx.scene.Scene$DirtyBits.CAMERA_DIRTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void markCursorDirty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Scene.markDirty
        // Доступ к полям: javafx.scene.Scene$DirtyBits.CURSOR_DIRTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setFill(javafx.scene.paint.Paint arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.fillProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.paint.Paint getFill() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Scene.fill, javafx.scene.paint.Color.WHITE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty fillProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.Scene$7.<init>
        // Доступ к полям: javafx.scene.Scene.fill, javafx.scene.paint.Color.WHITE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setRoot(javafx.scene.Parent arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.rootProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.Parent getRoot() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Scene.root
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty rootProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$8.<init>
        // Доступ к полям: javafx.scene.Scene.root
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void setNeedsRepaint() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.tk.TKScene.entireSceneNeedsRepaint
        // Доступ к полям: javafx.scene.Scene.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void doCSSLayoutSyncForSnapshot(javafx.scene.Node arg0) {
        // Байткод инструкций: 50
        // Вызовы методов: javafx.scene.Scene.preferredSize, javafx.scene.Scene.doCSSPass, javafx.scene.Scene.doLayoutPass, javafx.scene.Scene.getRoot, javafx.scene.Parent.updateBounds
        // Доступ к полям: javafx.scene.Scene.sizeInitialized, javafx.scene.Scene.peer, javafx.scene.Scene.scenePulseListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static javafx.scene.image.WritableImage doSnapshot(javafx.scene.Scene arg0, double arg1, double arg2, double arg3, double arg4, javafx.scene.Node arg5, com.sun.javafx.geom.transform.BaseTransform arg6, boolean arg7, javafx.scene.paint.Paint arg8, javafx.scene.Camera arg9, javafx.scene.image.WritableImage arg10) {
        // Байткод инструкций: 207
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit$ImageRenderingContext.<init>, java.lang.Math.floor, java.lang.Math.ceil, java.lang.Math.max и другие...
        // Доступ к полям: com.sun.javafx.tk.Toolkit$ImageRenderingContext.x, com.sun.javafx.tk.Toolkit$ImageRenderingContext.y, com.sun.javafx.tk.Toolkit$ImageRenderingContext.width, com.sun.javafx.tk.Toolkit$ImageRenderingContext.height, com.sun.javafx.tk.Toolkit$ImageRenderingContext.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.scene.image.WritableImage doSnapshot(javafx.scene.image.WritableImage arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: javafx.scene.Scene.getRoot, javafx.scene.Scene.doCSSLayoutSyncForSnapshot, javafx.scene.Scene.getWidth, javafx.scene.Scene.getHeight, javafx.scene.Scene.isDepthBufferInternal
        // Доступ к полям: com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void addSnapshotRunnable(java.lang.Runnable arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.checkFxUserThread, java.util.ArrayList.<init>, com.sun.javafx.tk.Toolkit.addPostSceneTkPulseListener, java.security.AccessController.getContext
        // Доступ к полям: javafx.scene.Scene.snapshotPulseListener, javafx.scene.Scene.snapshotRunnableListA, javafx.scene.Scene.snapshotRunnableListB, javafx.scene.Scene.snapshotRunnableList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.scene.image.WritableImage snapshot(javafx.scene.image.WritableImage arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.checkFxUserThread, javafx.scene.Scene.doSnapshot
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void snapshot(javafx.util.Callback arg0, javafx.scene.image.WritableImage arg1) {
        // Байткод инструкций: 22
        // Строковые константы: "The callback must not be null"
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.checkFxUserThread, java.lang.NullPointerException.<init>, javafx.scene.Scene.addSnapshotRunnable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setCursor(javafx.scene.Cursor arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.cursorProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.Cursor getCursor() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Scene.cursor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty cursorProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$9.<init>
        // Доступ к полям: javafx.scene.Scene.cursor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.Node lookup(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.getRoot, javafx.scene.Parent.lookup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.collections.ObservableList getStylesheets() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.Scene.stylesheets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty userAgentStylesheetProperty() {
        // Байткод инструкций: 16
        // Строковые константы: "userAgentStylesheet"
        // Вызовы методов: javafx.scene.Scene$11.<init>
        // Доступ к полям: javafx.scene.Scene.userAgentStylesheet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String getUserAgentStylesheet() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Scene.userAgentStylesheet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setUserAgentStylesheet(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.userAgentStylesheetProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isDepthBuffer() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.Scene.depthBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean isDepthBufferInternal() {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.application.Platform.isSupported
        // Доступ к полям: javafx.application.ConditionalFeature.SCENE3D, javafx.scene.Scene.depthBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void init(double arg0, double arg1) {
        // Байткод инструкций: 44
        // Вызовы методов: javafx.scene.Scene.setWidth, javafx.scene.Scene.setHeight
        // Доступ к полям: javafx.scene.Scene.widthSetByUser, javafx.scene.Scene.heightSetByUser, javafx.scene.Scene.sizeInitialized
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void init() {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.javafx.perf.PerformanceTracker.isLoggingEnabled, com.sun.javafx.perf.PerformanceTracker.logEvent, javafx.scene.Scene$MouseHandler.<init>, javafx.scene.Scene$ClickGenerator.<init>
        // Доступ к полям: javafx.scene.Scene.mouseHandler, javafx.scene.Scene.clickGenerator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void preferredSize() {
        // Байткод инструкций: 94
        // Строковые константы: "Scene preferred bounds computa..."
        // Вызовы методов: javafx.scene.Scene.getRoot, javafx.scene.Scene.doCSSPass, javafx.scene.Scene.resizeRootToPreferredSize, javafx.scene.Scene.doLayoutPass, javafx.scene.Parent.isResizable и другие...
        // Доступ к полям: javafx.scene.Scene.widthSetByUser, javafx.scene.Scene.heightSetByUser, javafx.scene.Scene.sizeInitialized
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void resizeRootToPreferredSize(javafx.scene.Parent arg0) {
        // Байткод инструкций: 54
        // Числовые константы: -1.0, -1.0, -1.0, -1.0
        // Вызовы методов: javafx.scene.Parent.getContentBias, javafx.scene.Scene.getPreferredWidth, javafx.scene.Scene.getPreferredHeight, javafx.scene.Parent.resize и другие...
        // Доступ к полям: javafx.scene.Scene.widthSetByUser, javafx.scene.Scene.heightSetByUser, javafx.geometry.Orientation.HORIZONTAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static double getPreferredWidth(javafx.scene.Parent arg0, double arg1, double arg2) {
        // Байткод инструкций: 29
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.Parent.prefWidth, javafx.scene.Parent.minWidth, javafx.scene.Parent.maxWidth, javafx.scene.Parent.boundedSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private static double getPreferredHeight(javafx.scene.Parent arg0, double arg1, double arg2) {
        // Байткод инструкций: 29
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.Parent.prefHeight, javafx.scene.Parent.minHeight, javafx.scene.Parent.maxHeight, javafx.scene.Parent.boundedSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    void processMouseEvent(javafx.scene.input.MouseEvent arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.Scene$MouseHandler.process
        // Доступ к полям: javafx.scene.Scene.mouseHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void processMenuEvent(double arg0, double arg1, double arg2, double arg3, boolean arg4) {
        // Байткод инструкций: 101
        // Числовые константы: 4.0, 2.0, 4.0, 2.0
        // Вызовы методов: javafx.scene.Scene.getFocusOwner, javafx.scene.Node.getBoundsInLocal, javafx.scene.Node.localToScene, javafx.geometry.Bounds.getMinX, javafx.geometry.Bounds.getWidth и другие...
        // Доступ к полям: javafx.scene.Scene.inMousePick, javafx.scene.input.ContextMenuEvent.CONTEXT_MENU_REQUESTED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void processGestureEvent(javafx.scene.input.GestureEvent arg0, javafx.scene.Scene$TouchGesture arg1) {
        // Байткод инструкций: 126
        // Вызовы методов: javafx.scene.input.GestureEvent.getEventType, javafx.scene.input.GestureEvent.isInertia, java.lang.ref.WeakReference.get, javafx.scene.input.GestureEvent.getPickResult, javafx.scene.input.PickResult.getIntersectedNode и другие...
        // Доступ к полям: javafx.scene.input.ZoomEvent.ZOOM_STARTED, javafx.scene.input.RotateEvent.ROTATION_STARTED, javafx.scene.input.ScrollEvent.SCROLL_STARTED, javafx.scene.Scene$TouchGesture.target, javafx.scene.Scene$TouchGesture.finished
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void processTouchEvent(javafx.scene.input.TouchEvent arg0, javafx.scene.input.TouchPoint[] arg1) {
        // Байткод инструкций: 148
        // Вызовы методов: java.util.Arrays.asList, javafx.scene.input.TouchPoint.getTarget, javafx.scene.input.TouchPoint.getState, javafx.scene.input.TouchPoint$State.ordinal, com.sun.javafx.scene.input.TouchPointHelper.reset и другие...
        // Доступ к полям: javafx.scene.Scene.inMousePick, javafx.scene.Scene.touchEventSetId, javafx.scene.Scene$54.$SwitchMap$javafx$scene$input$TouchPoint$State, javafx.scene.input.TouchEvent.TOUCH_MOVED, javafx.scene.input.TouchEvent.TOUCH_PRESSED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    javafx.scene.Node test_pick(double arg0, double arg1) {
        // Байткод инструкций: 24
        // Числовые константы: -Infinity, Infinity
        // Вызовы методов: com.sun.javafx.geom.PickRay.<init>, javafx.scene.Scene$MouseHandler.pickNode, javafx.scene.input.PickResult.getIntersectedNode
        // Доступ к полям: javafx.scene.Scene.inMousePick, javafx.scene.Scene.mouseHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.scene.input.PickResult pick(double arg0, double arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.scene.Scene.pick, javafx.scene.Scene$TargetWrapper.getResult
        // Доступ к полям: javafx.scene.Scene.tmpTargetWrapper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean isInScene(double arg0, double arg1) {
        // Байткод инструкций: 41
        // Вызовы методов: javafx.scene.Scene.getWidth, javafx.scene.Scene.getHeight, javafx.scene.Scene.getWindow, javafx.stage.Stage.getStyle, javafx.scene.Scene.getFill
        // Доступ к полям: javafx.stage.StageStyle.TRANSPARENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void pick(javafx.scene.Scene$TargetWrapper arg0, double arg1, double arg2) {
        // Байткод инструкций: 75
        // Вызовы методов: javafx.scene.Scene.getEffectiveCamera, javafx.scene.Camera.computePickRay, com.sun.javafx.geom.PickRay.getDirectionNoClone, com.sun.javafx.geom.Vec3d.length, com.sun.javafx.geom.Vec3d.normalize и другие...
        // Доступ к полям: javafx.scene.Scene.mouseHandler, com.sun.javafx.geom.Vec3d.x, com.sun.javafx.geom.Vec3d.y, com.sun.javafx.geom.Vec3d.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private javafx.scene.Scene$KeyHandler getKeyHandler() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$KeyHandler.<init>
        // Доступ к полям: javafx.scene.Scene.keyHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final void setFocusDirty(boolean arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.requestNextPulse
        // Доступ к полям: javafx.scene.Scene.focusDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean isFocusDirty() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.Scene.focusDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean traverse(javafx.scene.Node arg0, com.sun.javafx.scene.traversal.Direction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: javafx.scene.Node.getSubScene, javafx.scene.SubScene.traverse, com.sun.javafx.scene.traversal.TopMostTraversalEngine.trav
        // Доступ к полям: javafx.scene.Scene.traversalEngine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void focusInitial() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.scene.traversal.TopMostTraversalEngine.traverseToFirst
        // Доступ к полям: javafx.scene.Scene.traversalEngine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void focusIneligible(javafx.scene.Node arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.Scene.traverse
        // Доступ к полям: com.sun.javafx.scene.traversal.Direction.NEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void processKeyEvent(javafx.scene.input.KeyEvent arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: javafx.scene.Scene$DnDGesture.processKey, javafx.scene.Scene.getKeyHandler, javafx.scene.Scene$KeyHandler.process
        // Доступ к полям: javafx.scene.Scene.dndGesture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void requestFocus(javafx.scene.Node arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.getKeyHandler, javafx.scene.Scene$KeyHandler.requestFocus
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.Node getFocusOwner() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.ReadOnlyObjectWrapper.get
        // Доступ к полям: javafx.scene.Scene.focusOwner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ReadOnlyObjectProperty focusOwnerProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.ReadOnlyObjectWrapper.getReadOnlyProperty
        // Доступ к полям: javafx.scene.Scene.focusOwner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void focusCleanup() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Scene$ScenePulseListener.focusCleanup
        // Доступ к полям: javafx.scene.Scene.scenePulseListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void processInputMethodEvent(javafx.scene.input.InputMethodEvent arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.scene.Scene.getFocusOwner, javafx.scene.Node.fireEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void enableInputMethodEvents(boolean arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.tk.TKScene.enableInputMethodEvents
        // Доступ к полям: javafx.scene.Scene.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isQuiescent() {
        // Байткод инструкций: 23
        // Вызовы методов: javafx.scene.Scene.getRoot, javafx.scene.Scene.isFocusDirty
        // Доступ к полям: javafx.scene.Parent.cssFlag, com.sun.javafx.scene.CssFlags.CLEAN, javafx.scene.Parent.layoutFlag, com.sun.javafx.scene.LayoutFlags.CLEAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void markDirty(javafx.scene.Scene$DirtyBits arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.scene.Scene.setDirty, com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.requestNextPulse
        // Доступ к полям: javafx.scene.Scene.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setDirty(javafx.scene.Scene$DirtyBits arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.EnumSet.add
        // Доступ к полям: javafx.scene.Scene.dirtyBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isDirty(javafx.scene.Scene$DirtyBits arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.EnumSet.contains
        // Доступ к полям: javafx.scene.Scene.dirtyBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isDirtyEmpty() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.EnumSet.isEmpty
        // Доступ к полям: javafx.scene.Scene.dirtyBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void clearDirty() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.EnumSet.clear
        // Доступ к полям: javafx.scene.Scene.dirtyBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void addLight(javafx.scene.LightBase arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.List.contains, java.util.List.add, javafx.scene.Scene.markDirty
        // Доступ к полям: javafx.scene.Scene.lights, javafx.scene.Scene$DirtyBits.LIGHTS_DIRTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void removeLight(javafx.scene.LightBase arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.List.remove, javafx.scene.Scene.markDirty
        // Доступ к полям: javafx.scene.Scene.lights, javafx.scene.Scene$DirtyBits.LIGHTS_DIRTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void syncLights() {
        // Байткод инструкций: 88
        // Вызовы методов: javafx.scene.Scene.isDirty, com.sun.javafx.tk.TKScene.getLights, java.util.List.isEmpty, com.sun.javafx.tk.TKScene.setLights, java.util.List.size и другие...
        // Доступ к полям: javafx.scene.Scene$DirtyBits.LIGHTS_DIRTY, javafx.scene.Scene.inSynchronizer, javafx.scene.Scene.peer, javafx.scene.Scene.lights
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void generateMouseExited(javafx.scene.Node arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene$MouseHandler.handleNodeRemoval
        // Доступ к полям: javafx.scene.Scene.mouseHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setEventDispatcher(javafx.event.EventDispatcher arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.eventDispatcherProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventDispatcher getEventDispatcher() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.eventDispatcherProperty, javafx.beans.property.ObjectProperty.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty eventDispatcherProperty() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.initializeInternalEventDispatcher
        // Доступ к полям: javafx.scene.Scene.eventDispatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void addEventHandler(javafx.event.EventType arg0, javafx.event.EventHandler arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.scene.Scene.getInternalEventDispatcher, com.sun.javafx.scene.SceneEventDispatcher.getEventHandlerManager, com.sun.javafx.event.EventHandlerManager.addEventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void removeEventHandler(javafx.event.EventType arg0, javafx.event.EventHandler arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.scene.Scene.getInternalEventDispatcher, com.sun.javafx.scene.SceneEventDispatcher.getEventHandlerManager, com.sun.javafx.event.EventHandlerManager.removeEventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void addEventFilter(javafx.event.EventType arg0, javafx.event.EventHandler arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.scene.Scene.getInternalEventDispatcher, com.sun.javafx.scene.SceneEventDispatcher.getEventHandlerManager, com.sun.javafx.event.EventHandlerManager.addEventFilter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void removeEventFilter(javafx.event.EventType arg0, javafx.event.EventHandler arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.scene.Scene.getInternalEventDispatcher, com.sun.javafx.scene.SceneEventDispatcher.getEventHandlerManager, com.sun.javafx.event.EventHandlerManager.removeEventFilter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void setEventHandler(javafx.event.EventType arg0, javafx.event.EventHandler arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.scene.Scene.getInternalEventDispatcher, com.sun.javafx.scene.SceneEventDispatcher.getEventHandlerManager, com.sun.javafx.event.EventHandlerManager.setEventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.javafx.scene.SceneEventDispatcher getInternalEventDispatcher() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.initializeInternalEventDispatcher
        // Доступ к полям: javafx.scene.Scene.internalEventDispatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final void initializeInternalEventDispatcher() {
        // Байткод инструкций: 18
        // Строковые константы: "eventDispatcher"
        // Вызовы методов: javafx.scene.Scene.createInternalEventDispatcher, javafx.beans.property.SimpleObjectProperty.<init>
        // Доступ к полям: javafx.scene.Scene.internalEventDispatcher, javafx.scene.Scene.eventDispatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.javafx.scene.SceneEventDispatcher createInternalEventDispatcher() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.scene.SceneEventDispatcher.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addMnemonic(javafx.scene.input.Mnemonic arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.Scene.getInternalEventDispatcher, com.sun.javafx.scene.SceneEventDispatcher.getKeyboardShortcutsHandler, com.sun.javafx.scene.KeyboardShortcutsHandler.addMnemonic
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeMnemonic(javafx.scene.input.Mnemonic arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.Scene.getInternalEventDispatcher, com.sun.javafx.scene.SceneEventDispatcher.getKeyboardShortcutsHandler, com.sun.javafx.scene.KeyboardShortcutsHandler.removeMnemonic
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void clearNodeMnemonics(javafx.scene.Node arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.Scene.getInternalEventDispatcher, com.sun.javafx.scene.SceneEventDispatcher.getKeyboardShortcutsHandler, com.sun.javafx.scene.KeyboardShortcutsHandler.clearNodeMnemonics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.collections.ObservableMap getMnemonics() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.getInternalEventDispatcher, com.sun.javafx.scene.SceneEventDispatcher.getKeyboardShortcutsHandler, com.sun.javafx.scene.KeyboardShortcutsHandler.getMnemonics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.collections.ObservableMap getAccelerators() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.getInternalEventDispatcher, com.sun.javafx.scene.SceneEventDispatcher.getKeyboardShortcutsHandler, com.sun.javafx.scene.KeyboardShortcutsHandler.getAccelerators
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.event.EventDispatchChain buildEventDispatchChain(javafx.event.EventDispatchChain arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: javafx.beans.property.ObjectProperty.get, javafx.event.EventDispatchChain.prepend, javafx.scene.Scene.getWindow, javafx.stage.Window.buildEventDispatchChain
        // Доступ к полям: javafx.scene.Scene.eventDispatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnContextMenuRequested(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.onContextMenuRequestedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnContextMenuRequested() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Scene.onContextMenuRequested
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onContextMenuRequestedProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$13.<init>
        // Доступ к полям: javafx.scene.Scene.onContextMenuRequested
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnMouseClicked(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.onMouseClickedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnMouseClicked() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Scene.onMouseClicked
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onMouseClickedProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$14.<init>
        // Доступ к полям: javafx.scene.Scene.onMouseClicked
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnMouseDragged(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.onMouseDraggedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnMouseDragged() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Scene.onMouseDragged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onMouseDraggedProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$15.<init>
        // Доступ к полям: javafx.scene.Scene.onMouseDragged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnMouseEntered(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.onMouseEnteredProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnMouseEntered() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Scene.onMouseEntered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onMouseEnteredProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$16.<init>
        // Доступ к полям: javafx.scene.Scene.onMouseEntered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnMouseExited(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.onMouseExitedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnMouseExited() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Scene.onMouseExited
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onMouseExitedProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$17.<init>
        // Доступ к полям: javafx.scene.Scene.onMouseExited
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnMouseMoved(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.onMouseMovedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnMouseMoved() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Scene.onMouseMoved
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onMouseMovedProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$18.<init>
        // Доступ к полям: javafx.scene.Scene.onMouseMoved
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnMousePressed(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.onMousePressedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnMousePressed() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Scene.onMousePressed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onMousePressedProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$19.<init>
        // Доступ к полям: javafx.scene.Scene.onMousePressed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnMouseReleased(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.onMouseReleasedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnMouseReleased() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Scene.onMouseReleased
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onMouseReleasedProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$20.<init>
        // Доступ к полям: javafx.scene.Scene.onMouseReleased
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnDragDetected(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.onDragDetectedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnDragDetected() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Scene.onDragDetected
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onDragDetectedProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$21.<init>
        // Доступ к полям: javafx.scene.Scene.onDragDetected
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnMouseDragOver(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.onMouseDragOverProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnMouseDragOver() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Scene.onMouseDragOver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onMouseDragOverProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$22.<init>
        // Доступ к полям: javafx.scene.Scene.onMouseDragOver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnMouseDragReleased(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.onMouseDragReleasedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnMouseDragReleased() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Scene.onMouseDragReleased
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onMouseDragReleasedProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$23.<init>
        // Доступ к полям: javafx.scene.Scene.onMouseDragReleased
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnMouseDragEntered(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.onMouseDragEnteredProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnMouseDragEntered() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Scene.onMouseDragEntered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onMouseDragEnteredProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$24.<init>
        // Доступ к полям: javafx.scene.Scene.onMouseDragEntered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnMouseDragExited(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.onMouseDragExitedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnMouseDragExited() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Scene.onMouseDragExited
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onMouseDragExitedProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$25.<init>
        // Доступ к полям: javafx.scene.Scene.onMouseDragExited
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnScrollStarted(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.onScrollStartedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnScrollStarted() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Scene.onScrollStarted
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onScrollStartedProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$26.<init>
        // Доступ к полям: javafx.scene.Scene.onScrollStarted
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnScroll(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.onScrollProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnScroll() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Scene.onScroll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onScrollProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$27.<init>
        // Доступ к полям: javafx.scene.Scene.onScroll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnScrollFinished(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.onScrollFinishedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnScrollFinished() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Scene.onScrollFinished
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onScrollFinishedProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$28.<init>
        // Доступ к полям: javafx.scene.Scene.onScrollFinished
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnRotationStarted(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.onRotationStartedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnRotationStarted() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Scene.onRotationStarted
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onRotationStartedProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$29.<init>
        // Доступ к полям: javafx.scene.Scene.onRotationStarted
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnRotate(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.onRotateProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnRotate() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Scene.onRotate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onRotateProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$30.<init>
        // Доступ к полям: javafx.scene.Scene.onRotate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnRotationFinished(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.onRotationFinishedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnRotationFinished() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Scene.onRotationFinished
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onRotationFinishedProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$31.<init>
        // Доступ к полям: javafx.scene.Scene.onRotationFinished
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnZoomStarted(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.onZoomStartedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnZoomStarted() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Scene.onZoomStarted
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onZoomStartedProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$32.<init>
        // Доступ к полям: javafx.scene.Scene.onZoomStarted
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnZoom(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.onZoomProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnZoom() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Scene.onZoom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onZoomProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$33.<init>
        // Доступ к полям: javafx.scene.Scene.onZoom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnZoomFinished(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.onZoomFinishedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnZoomFinished() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Scene.onZoomFinished
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onZoomFinishedProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$34.<init>
        // Доступ к полям: javafx.scene.Scene.onZoomFinished
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnSwipeUp(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.onSwipeUpProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnSwipeUp() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Scene.onSwipeUp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onSwipeUpProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$35.<init>
        // Доступ к полям: javafx.scene.Scene.onSwipeUp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnSwipeDown(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.onSwipeDownProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnSwipeDown() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Scene.onSwipeDown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onSwipeDownProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$36.<init>
        // Доступ к полям: javafx.scene.Scene.onSwipeDown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnSwipeLeft(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.onSwipeLeftProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnSwipeLeft() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Scene.onSwipeLeft
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onSwipeLeftProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$37.<init>
        // Доступ к полям: javafx.scene.Scene.onSwipeLeft
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnSwipeRight(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.onSwipeRightProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnSwipeRight() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Scene.onSwipeRight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onSwipeRightProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$38.<init>
        // Доступ к полям: javafx.scene.Scene.onSwipeRight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnTouchPressed(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.onTouchPressedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnTouchPressed() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Scene.onTouchPressed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onTouchPressedProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$39.<init>
        // Доступ к полям: javafx.scene.Scene.onTouchPressed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnTouchMoved(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.onTouchMovedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnTouchMoved() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Scene.onTouchMoved
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onTouchMovedProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$40.<init>
        // Доступ к полям: javafx.scene.Scene.onTouchMoved
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnTouchReleased(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.onTouchReleasedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnTouchReleased() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Scene.onTouchReleased
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onTouchReleasedProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$41.<init>
        // Доступ к полям: javafx.scene.Scene.onTouchReleased
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnTouchStationary(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.onTouchStationaryProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnTouchStationary() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Scene.onTouchStationary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onTouchStationaryProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$42.<init>
        // Доступ к полям: javafx.scene.Scene.onTouchStationary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnDragEntered(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.onDragEnteredProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnDragEntered() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Scene.onDragEntered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onDragEnteredProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$43.<init>
        // Доступ к полям: javafx.scene.Scene.onDragEntered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnDragExited(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.onDragExitedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnDragExited() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Scene.onDragExited
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onDragExitedProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$44.<init>
        // Доступ к полям: javafx.scene.Scene.onDragExited
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnDragOver(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.onDragOverProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnDragOver() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Scene.onDragOver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onDragOverProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$45.<init>
        // Доступ к полям: javafx.scene.Scene.onDragOver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnDragDropped(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.onDragDroppedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnDragDropped() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Scene.onDragDropped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onDragDroppedProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$46.<init>
        // Доступ к полям: javafx.scene.Scene.onDragDropped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnDragDone(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.onDragDoneProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnDragDone() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Scene.onDragDone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onDragDoneProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$47.<init>
        // Доступ к полям: javafx.scene.Scene.onDragDone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.input.Dragboard startDragAndDrop(javafx.scene.input.TransferMode[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.startDragAndDrop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void startFullDrag() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Scene.startFullDrag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    javafx.scene.input.Dragboard startDragAndDrop(javafx.event.EventTarget arg0, javafx.scene.input.TransferMode[] arg1) {
        // Байткод инструкций: 44
        // Строковые константы: "Cannot start drag and drop out..."
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.checkFxUserThread, java.lang.IllegalStateException.<init>, java.util.EnumSet.noneOf, com.sun.javafx.scene.input.InputEventUtils.safeTransferModes
        // Доступ к полям: javafx.scene.Scene.dndGesture, javafx.scene.Scene$DnDGesture.dragDetected, javafx.scene.Scene$DragDetectedState.PROCESSING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void startFullDrag(javafx.event.EventTarget arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "Cannot start full drag outside...", "Cannot start full drag when mo..."
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.checkFxUserThread, java.lang.IllegalStateException.<init>, javafx.scene.Scene$DnDGesture.startFullPDR
        // Доступ к полям: javafx.scene.Scene.dndGesture, javafx.scene.Scene$DnDGesture.dragDetected, javafx.scene.Scene$DragDetectedState.PROCESSING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setOnKeyPressed(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.onKeyPressedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnKeyPressed() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Scene.onKeyPressed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onKeyPressedProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$48.<init>
        // Доступ к полям: javafx.scene.Scene.onKeyPressed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnKeyReleased(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.onKeyReleasedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnKeyReleased() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Scene.onKeyReleased
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onKeyReleasedProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$49.<init>
        // Доступ к полям: javafx.scene.Scene.onKeyReleased
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnKeyTyped(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.onKeyTypedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnKeyTyped() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Scene.onKeyTyped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onKeyTypedProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$50.<init>
        // Доступ к полям: javafx.scene.Scene.onKeyTyped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOnInputMethodTextChanged(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.onInputMethodTextChangedProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnInputMethodTextChanged() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Scene.onInputMethodTextChanged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onInputMethodTextChangedProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$51.<init>
        // Доступ к полям: javafx.scene.Scene.onInputMethodTextChanged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.collections.ObservableMap getProperties() {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.HashMap.<init>, javafx.collections.FXCollections.observableMap
        // Доступ к полям: javafx.scene.Scene.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasProperties() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.collections.ObservableMap.isEmpty
        // Доступ к полям: javafx.scene.Scene.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setUserData(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.scene.Scene.getProperties, javafx.collections.ObservableMap.put
        // Доступ к полям: javafx.scene.Scene.USER_DATA_KEY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getUserData() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.getProperties, javafx.collections.ObservableMap.get
        // Доступ к полям: javafx.scene.Scene.USER_DATA_KEY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setNodeOrientation(javafx.geometry.NodeOrientation arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.nodeOrientationProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.geometry.NodeOrientation getNodeOrientation() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Scene.nodeOrientation, javafx.scene.Scene.defaultNodeOrientation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty nodeOrientationProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.Scene$52.<init>
        // Доступ к полям: javafx.scene.Scene.nodeOrientation, javafx.scene.Scene.defaultNodeOrientation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.geometry.NodeOrientation getEffectiveNodeOrientation() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.Scene.calcEffectiveNodeOrientation
        // Доступ к полям: javafx.scene.Scene.effectiveNodeOrientation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ReadOnlyObjectProperty effectiveNodeOrientationProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Scene$EffectiveOrientationProperty.<init>
        // Доступ к полям: javafx.scene.Scene.effectiveNodeOrientationProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void parentEffectiveOrientationInvalidated() {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.Scene.getNodeOrientation, javafx.scene.Scene.sceneEffectiveOrientationInvalidated
        // Доступ к полям: javafx.geometry.NodeOrientation.INHERIT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void sceneEffectiveOrientationInvalidated() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.Scene$EffectiveOrientationProperty.invalidate, javafx.scene.Scene.getRoot, javafx.scene.Parent.parentResolvedOrientationInvalidated
        // Доступ к полям: javafx.scene.Scene.effectiveNodeOrientation, javafx.scene.Scene.effectiveNodeOrientationProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private javafx.geometry.NodeOrientation calcEffectiveNodeOrientation() {
        // Байткод инструкций: 46
        // Вызовы методов: javafx.scene.Scene.getNodeOrientation, javafx.scene.Scene.getWindow, javafx.stage.Stage.getOwner, javafx.stage.PopupWindow.getOwnerWindow, javafx.stage.Window.getScene
        // Доступ к полям: javafx.geometry.NodeOrientation.INHERIT, javafx.geometry.NodeOrientation.LEFT_TO_RIGHT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.glass.ui.Accessible removeAccessible(javafx.scene.Node arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.Map.remove
        // Доступ к полям: javafx.scene.Scene.accMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void addAccessible(javafx.scene.Node arg0, com.sun.glass.ui.Accessible arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.HashMap.<init>, java.util.Map.put
        // Доступ к полям: javafx.scene.Scene.accMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void disposeAccessibles() {
        // Байткод инструкций: 66
        // Строковые константы: "[A11y] 'node.accessible == acc...", "[A11y] 'node.getScene() == thi..."
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getKey и другие...
        // Доступ к полям: javafx.scene.Scene.accMap, javafx.scene.Node.accessible, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.glass.ui.Accessible getAccessible() {
        // Байткод инструкций: 27
        // Вызовы методов: com.sun.glass.ui.Application.GetApplication, com.sun.glass.ui.Application.createAccessible, javafx.scene.Scene$53.<init>, com.sun.glass.ui.Accessible.setEventHandler, com.sun.javafx.application.PlatformImpl.accessibilityActiveProperty
        // Доступ к полям: javafx.scene.Scene.peer, javafx.scene.Scene.accessible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Boolean lambda$static$4() {
        // Байткод инструкций: 4
        // Строковые константы: "javafx.scene.nodeOrientation.R..."
        // Вызовы методов: java.lang.Boolean.getBoolean, java.lang.Boolean.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$snapshot$3(javafx.scene.image.WritableImage arg0, javafx.util.Callback arg1) {
        // Байткод инструкций: 29
        // Строковые константы: "Exception in snapshot callback"
        // Вызовы методов: javafx.scene.Scene.doSnapshot, javafx.scene.SnapshotResult.<init>, javafx.util.Callback.call, java.io.PrintStream.println, java.lang.Throwable.printStackTrace
        // Доступ к полям: java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$addSnapshotRunnable$2(java.lang.Runnable arg0, java.security.AccessControlContext arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.Void lambda$addSnapshotRunnable$1(java.lang.Runnable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Runnable.run
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$addSnapshotRunnable$0() {
        // Байткод инструкций: 46
        // Строковые константы: "Exception in snapshot runnable"
        // Вызовы методов: java.util.List.size, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.Runnable.run
        // Доступ к полям: javafx.scene.Scene.snapshotRunnableList, javafx.scene.Scene.snapshotRunnableListA, javafx.scene.Scene.snapshotRunnableListB, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
