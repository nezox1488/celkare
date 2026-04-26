package com.sun.javafx.tk.quantum;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/quantum/WindowStage.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class WindowStage extends com.sun.javafx.tk.quantum.GlassStage {

    // ========== ПОЛЯ ==========
    protected com.sun.glass.ui.Window platformWindow;
    protected javafx.stage.Stage fxStage;
    private javafx.stage.StageStyle style;
    private com.sun.javafx.tk.quantum.GlassStage owner;
    private javafx.stage.Modality modality;
    private final boolean securityDialog;
    private com.sun.javafx.tk.quantum.OverlayWarning warning;
    private boolean rtl;
    private boolean transparent;
    private boolean isPrimaryStage;
    private boolean isAppletStage;
    private boolean isPopupStage;
    private boolean isInFullScreen;
    private boolean isAlwaysOnTop;
    private boolean inAllowedEventHandler;
    private static java.util.List activeWindows;
    private static java.util.Map platformWindows;
    private static com.sun.javafx.tk.quantum.GlassAppletWindow appletWindow;
    private static final java.util.Locale LOCALE;
    private static final java.util.ResourceBundle RESOURCES;
    private boolean fullScreenFromUserEvent;
    private javafx.scene.input.KeyCombination savedFullScreenExitKey;
    private boolean isClosePostponed;
    private com.sun.glass.ui.Window deadWindow;

    // ========== МЕТОДЫ ==========

    static void setAppletWindow(com.sun.javafx.tk.quantum.GlassAppletWindow arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.appletWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.sun.javafx.tk.quantum.GlassAppletWindow getAppletWindow() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.appletWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public WindowStage(javafx.stage.Window arg0, boolean arg1, javafx.stage.StageStyle arg2, javafx.stage.Modality arg3, com.sun.javafx.tk.TKStage arg4) {
        // Байткод инструкций: 94
        // Вызовы методов: com.sun.javafx.tk.quantum.GlassStage.<init> и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.owner, javafx.stage.Modality.NONE, com.sun.javafx.tk.quantum.WindowStage.modality, com.sun.javafx.tk.quantum.WindowStage.warning, com.sun.javafx.tk.quantum.WindowStage.rtl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void setIsPrimary() {
        // Байткод инструкций: 10
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.isPrimaryStage, com.sun.javafx.tk.quantum.WindowStage.appletWindow, com.sun.javafx.tk.quantum.WindowStage.isAppletStage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void setIsPopup() {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.isPopupStage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean isSecurityDialog() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.securityDialog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final com.sun.javafx.tk.quantum.WindowStage init(com.sun.javafx.tk.quantum.GlassSystemMenu arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.javafx.tk.quantum.WindowStage.initPlatformWindow, com.sun.javafx.tk.quantum.GlassWindowEventHandler.<init>, com.sun.glass.ui.Window.setEventHandler, com.sun.javafx.tk.quantum.GlassSystemMenu.isSupported, com.sun.javafx.tk.quantum.GlassSystemMenu.createMenuBar
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.platformWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void initPlatformWindow() {
        // Байткод инструкций: 216
        // Вызовы методов: com.sun.glass.ui.Application.GetApplication, com.sun.javafx.tk.quantum.GlassAppletWindow.getGlassWindow, com.sun.glass.ui.Window.getNativeWindow, com.sun.glass.ui.Application.createWindow, javafx.stage.StageStyle.ordinal и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.platformWindow, com.sun.javafx.tk.quantum.WindowStage.isPrimaryStage, com.sun.javafx.tk.quantum.WindowStage.appletWindow, com.sun.javafx.tk.quantum.WindowStage.owner, com.sun.javafx.tk.quantum.WindowStage.rtl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void computeAndSetBackground(java.util.List arg0) {
        // Байткод инструкций: 74
        // Числовые константы: 2.0, 2.0, 2.0
        // Вызовы методов: java.util.List.size, java.util.List.get, javafx.scene.paint.Stop.getColor, javafx.scene.paint.Color.getRed, javafx.scene.paint.Color.getGreen и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.platformWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final com.sun.glass.ui.Window getPlatformWindow() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.platformWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.sun.javafx.tk.quantum.WindowStage findWindowStage(com.sun.glass.ui.Window arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.platformWindows
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.sun.javafx.tk.quantum.GlassStage getOwner() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.owner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.sun.javafx.tk.quantum.ViewScene getViewScene() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.tk.quantum.WindowStage.getScene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    javafx.stage.StageStyle getStyle() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.style
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.tk.TKScene createTKScene(boolean arg0, boolean arg1, java.security.AccessControlContext arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.tk.quantum.ViewScene.<init>, com.sun.javafx.tk.quantum.ViewScene.setSecurityContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setScene(com.sun.javafx.tk.TKScene arg0) {
        // Байткод инструкций: 50
        // Вызовы методов: com.sun.javafx.tk.quantum.WindowStage.getScene, com.sun.javafx.tk.quantum.WindowStage.exitFullScreen, com.sun.javafx.tk.quantum.GlassStage.setScene, com.sun.javafx.tk.quantum.WindowStage.getViewScene, com.sun.javafx.tk.quantum.GlassScene.getPlatformView
        // Доступ к полям: com.sun.javafx.tk.quantum.ViewPainter.presentable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setBounds(float arg0, float arg1, boolean arg2, boolean arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10, float arg11) {
        // Байткод инструкций: 85
        // Вызовы методов: com.sun.glass.ui.Window.setRenderScaleX, com.sun.glass.ui.Window.setRenderScaleY, com.sun.javafx.tk.quantum.WindowStage.getViewScene, com.sun.javafx.tk.quantum.ViewScene.updateSceneState, com.sun.javafx.tk.quantum.ViewScene.entireSceneNeedsRepaint и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.platformWindow, com.sun.javafx.tk.quantum.WindowStage.isAppletStage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getPlatformScaleX() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Window.getPlatformScaleX
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.platformWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getPlatformScaleY() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Window.getPlatformScaleY
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.platformWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getOutputScaleX() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Window.getOutputScaleX
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.platformWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getOutputScaleY() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Window.getOutputScaleY
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.platformWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setMinimumSize(int arg0, int arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.javafx.tk.quantum.WindowStage.getPlatformScaleX, java.lang.Math.ceil, com.sun.javafx.tk.quantum.WindowStage.getPlatformScaleY, com.sun.glass.ui.Window.setMinimumSize
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.platformWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setMaximumSize(int arg0, int arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.javafx.tk.quantum.WindowStage.getPlatformScaleX, java.lang.Math.ceil, com.sun.javafx.tk.quantum.WindowStage.getPlatformScaleY, com.sun.glass.ui.Window.setMaximumSize
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.platformWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.sun.prism.Image findBestImage(java.util.List arg0, int arg1, int arg2) {
        // Байткод инструкций: 209
        // Числовые константы: 3.0, 2.0, 0.5, 0.75, 0.75 и еще 4
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.sun.prism.Image.getPixelFormat, com.sun.prism.Image.getWidth и другие...
        // Доступ к полям: com.sun.prism.PixelFormat.BYTE_RGB, com.sun.prism.PixelFormat.BYTE_BGRA_PRE, com.sun.prism.PixelFormat.BYTE_GRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setIcons(java.util.List arg0) {
        // Байткод инструкций: 115
        // Вызовы методов: com.sun.javafx.PlatformUtil.isMac, com.sun.javafx.PlatformUtil.isWindows, com.sun.javafx.PlatformUtil.isLinux, java.util.List.size, com.sun.glass.ui.Window.setIcon и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.platformWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTitle(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.Window.setTitle
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.platformWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setVisible(boolean arg0) {
        // Байткод инструкций: 92
        // Вызовы методов: com.sun.javafx.tk.quantum.WindowStage.removeActiveWindow, com.sun.javafx.tk.quantum.WindowStage.setEnabled, com.sun.javafx.tk.quantum.WindowStage.windowsSetEnabled, com.sun.javafx.tk.quantum.WindowStage.requestToFront, com.sun.javafx.tk.quantum.QuantumToolkit.runWithRenderLock и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.modality, javafx.stage.Modality.WINDOW_MODAL, com.sun.javafx.tk.quantum.WindowStage.owner, javafx.stage.Modality.APPLICATION_MODAL, com.sun.javafx.tk.quantum.WindowStage.isPopupStage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isVisible() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Window.isVisible
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.platformWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setOpacity(float arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.glass.ui.Window.setAlpha, com.sun.javafx.tk.quantum.WindowStage.getScene, com.sun.javafx.tk.quantum.GlassScene.entireSceneNeedsRepaint
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.platformWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean needsUpdateWindow() {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.glass.ui.Application.GetApplication, com.sun.glass.ui.Application.shouldUpdateWindow
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.transparent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setIconified(boolean arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.glass.ui.Window.isMinimized, com.sun.glass.ui.Window.minimize
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.platformWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setMaximized(boolean arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.glass.ui.Window.isMaximized, com.sun.glass.ui.Window.maximize
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.platformWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setAlwaysOnTop(boolean arg0) {
        // Байткод инструкций: 43
        // Вызовы методов: com.sun.javafx.tk.quantum.WindowStage.hasPermission, com.sun.glass.ui.Window.setLevel, com.sun.javafx.tk.TKStageListener.changedAlwaysOnTop
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.securityDialog, com.sun.javafx.tk.quantum.WindowStage.isAlwaysOnTop, com.sun.javafx.FXPermissions.SET_WINDOW_ALWAYS_ON_TOP_PERMISSION, com.sun.javafx.tk.quantum.WindowStage.platformWindow, com.sun.javafx.tk.quantum.WindowStage.stageListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setResizable(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.glass.ui.Window.setResizable
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.platformWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isTrustedFullScreen() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.tk.quantum.WindowStage.hasPermission
        // Доступ к полям: com.sun.javafx.FXPermissions.UNRESTRICTED_FULL_SCREEN_PERMISSION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void exitFullScreen() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.tk.quantum.WindowStage.setFullScreen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isApplet() {
        // Байткод инструкций: 12
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.isPrimaryStage, com.sun.javafx.tk.quantum.WindowStage.appletWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean hasPermission(java.security.Permission arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.System.getSecurityManager, com.sun.javafx.tk.quantum.WindowStage.getAccessControlContext, java.lang.SecurityManager.checkPermission
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.scene.input.KeyCombination getSavedFullScreenExitKey() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.savedFullScreenExitKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void applyFullScreen() {
        // Байткод инструкций: 187
        // Строковые константы: "", "OverlayWarningESC", "OverlayWarningKey"
        // Вызовы методов: com.sun.glass.ui.Window.getView, com.sun.javafx.tk.quantum.WindowStage.isVisible, com.sun.glass.ui.View.isInFullscreen, com.sun.javafx.tk.quantum.WindowStage.isTrustedFullScreen, com.sun.javafx.tk.quantum.WindowStage.exitFullScreen и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.platformWindow, com.sun.javafx.tk.quantum.WindowStage.isInFullScreen, com.sun.javafx.tk.quantum.WindowStage.fullScreenFromUserEvent, com.sun.javafx.tk.quantum.WindowStage.warning, com.sun.javafx.tk.quantum.WindowStage.fxStage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setWarning(com.sun.javafx.tk.quantum.OverlayWarning arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.tk.quantum.WindowStage.getViewScene, com.sun.javafx.tk.quantum.ViewScene.synchroniseOverlayWarning
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.warning
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.javafx.tk.quantum.OverlayWarning getWarning() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.warning
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setFullScreen(boolean arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: com.sun.javafx.tk.quantum.WindowStage.isInAllowedEventHandler, java.util.concurrent.atomic.AtomicReference.get, com.sun.javafx.tk.quantum.GlassStage.setFullScreen, com.sun.javafx.tk.quantum.WindowStage.applyFullScreen, java.util.concurrent.atomic.AtomicReference.set
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.isInFullScreen, com.sun.javafx.tk.quantum.WindowStage.fullScreenFromUserEvent, com.sun.javafx.tk.quantum.WindowStage.activeFSWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void fullscreenChanged(boolean arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.util.concurrent.atomic.AtomicReference.compareAndSet, java.util.concurrent.atomic.AtomicReference.set, com.sun.javafx.tk.quantum.WindowStage.getAccessControlContext, java.security.AccessController.doPrivileged
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.activeFSWindow, com.sun.javafx.tk.quantum.WindowStage.isInFullScreen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void toBack() {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.glass.ui.Window.toBack, com.sun.javafx.tk.quantum.GlassAppletWindow.assertStageOrder
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.platformWindow, com.sun.javafx.tk.quantum.WindowStage.isAppletStage, com.sun.javafx.tk.quantum.WindowStage.appletWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void toFront() {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.glass.ui.Window.requestFocus, com.sun.glass.ui.Window.toFront, com.sun.javafx.tk.quantum.GlassAppletWindow.assertStageOrder
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.platformWindow, com.sun.javafx.tk.quantum.WindowStage.isAppletStage, com.sun.javafx.tk.quantum.WindowStage.appletWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void postponeClose() {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.isClosePostponed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void closePostponed() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.glass.ui.Window.close
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.deadWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.tk.quantum.GlassStage.close, com.sun.javafx.tk.quantum.QuantumToolkit.runWithRenderLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setPlatformWindowClosed() {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Map.remove
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.platformWindow, com.sun.javafx.tk.quantum.WindowStage.platformWindows
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void addActiveWindow(com.sun.javafx.tk.quantum.WindowStage arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.List.remove, java.util.List.add
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.activeWindows
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void removeActiveWindow(com.sun.javafx.tk.quantum.WindowStage arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.List.remove
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.activeWindows
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void handleFocusDisabled() {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.List.isEmpty, java.util.List.size, java.util.List.get, com.sun.javafx.tk.quantum.WindowStage.setIconified, com.sun.javafx.tk.quantum.WindowStage.requestToFront
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.activeWindows
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean grabFocus() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Window.grabFocus
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.platformWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void ungrabFocus() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Window.ungrabFocus
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.platformWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void requestFocus() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.Window.requestFocus
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.platformWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void requestFocus(com.sun.javafx.tk.FocusCause arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: com.sun.javafx.tk.FocusCause.ordinal, com.sun.glass.ui.Window.requestFocus
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage$1.$SwitchMap$com$sun$javafx$tk$FocusCause, com.sun.javafx.tk.quantum.WindowStage.platformWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void setPlatformEnabled(boolean arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: com.sun.javafx.tk.quantum.GlassStage.setPlatformEnabled, com.sun.glass.ui.Window.setEnabled, com.sun.glass.ui.Window.isEnabled, com.sun.javafx.tk.quantum.WindowStage.requestToFront, com.sun.javafx.tk.quantum.WindowStage.removeActiveWindow
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.platformWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setEnabled(boolean arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: com.sun.javafx.tk.quantum.WindowStage.setEnabled, com.sun.glass.ui.Window.isClosed, com.sun.javafx.tk.quantum.WindowStage.setPlatformEnabled, com.sun.javafx.tk.quantum.GlassAppletWindow.assertStageOrder
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.owner, com.sun.javafx.tk.quantum.WindowStage.platformWindow, com.sun.javafx.tk.quantum.WindowStage.isAppletStage, com.sun.javafx.tk.quantum.WindowStage.appletWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getRawHandle() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Window.getRawHandle
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.platformWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected void requestToFront() {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.glass.ui.Window.toFront, com.sun.glass.ui.Window.requestFocus
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.platformWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setInAllowedEventHandler(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.inAllowedEventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isInAllowedEventHandler() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.inAllowedEventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void requestInput(java.lang.String arg0, int arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, double arg10, double arg11, double arg12, double arg13, double arg14, double arg15) {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.glass.ui.Window.requestInput
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.platformWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void releaseInput() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Window.releaseInput
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.platformWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setRTL(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.rtl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Object lambda$close$4() {
        // Байткод инструкций: 35
        // Вызовы методов: java.util.Map.remove, com.sun.glass.ui.Window.close, com.sun.javafx.tk.quantum.WindowStage.getViewScene, com.sun.javafx.tk.quantum.GlassScene.updateSceneState
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.platformWindow, com.sun.javafx.tk.quantum.WindowStage.platformWindows, com.sun.javafx.tk.quantum.WindowStage.isClosePostponed, com.sun.javafx.tk.quantum.WindowStage.deadWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Void lambda$fullscreenChanged$3(boolean arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.tk.TKStageListener.changedFullscreen
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.stageListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object lambda$setVisible$2(boolean arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.glass.ui.Window.setVisible, com.sun.javafx.tk.quantum.GlassStage.setVisible
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.platformWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object lambda$setScene$1(com.sun.javafx.tk.quantum.GlassScene arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.glass.ui.Window.setView, com.sun.javafx.tk.quantum.GlassScene.updateSceneState
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.platformWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object lambda$setScene$0(com.sun.glass.ui.View arg0, com.sun.javafx.tk.quantum.GlassScene arg1, com.sun.javafx.tk.quantum.GlassScene arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.glass.ui.Window.setView, com.sun.javafx.tk.quantum.GlassScene.updateSceneState
        // Доступ к полям: com.sun.javafx.tk.quantum.WindowStage.platformWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
