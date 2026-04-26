package com.sun.glass.ui.win;

// Декомпилировано с демаппингом из: com/sun/glass/ui/win/WinApplication.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class WinApplication extends com.sun.glass.ui.Application implements com.sun.glass.ui.InvokeLaterDispatcher$InvokeLaterSubmitter {

    // ========== ПОЛЯ ==========
    static float overrideUIScale;
    private static final java.lang.String BASE_NAME = "com/sun/glass/ui/win/themes";
    private final com.sun.glass.ui.InvokeLaterDispatcher invokeLaterDispatcher;
    private static boolean verbose;
    private static final int Process_DPI_Unaware = 0;
    private static final int Process_System_DPI_Aware = 1;
    private static final int Process_Per_Monitor_DPI_Aware = 2;

    // ========== МЕТОДЫ ==========

    private static boolean getBoolean(java.lang.String arg0, boolean arg1, java.lang.String arg2) {
        // Байткод инструкций: 36
        // Строковые константы: "", "not "
        // Вызовы методов: java.lang.System.getProperty, java.lang.System.getenv, java.lang.Boolean.parseBoolean, java.lang.Boolean.valueOf, java.lang.Boolean.booleanValue
        // Доступ к полям: com.sun.prism.impl.PrismSettings.verbose, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static float getFloat(java.lang.String arg0, float arg1, java.lang.String arg2) {
        // Байткод инструкций: 72
        // Строковые константы: "%", "DPI", "dpi"
        // Числовые константы: 100.0, 96.0
        // Вызовы методов: java.lang.System.getProperty, java.lang.System.getenv, java.lang.String.trim, java.lang.String.endsWith, java.lang.String.length и другие...
        // Доступ к полям: com.sun.prism.impl.PrismSettings.verbose, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private static native void initIDs(float arg0);

    WinApplication() {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.glass.ui.Application.<init>, java.security.AccessController.doPrivileged, java.lang.Boolean.booleanValue, com.sun.glass.ui.InvokeLaterDispatcher.<init>, com.sun.glass.ui.InvokeLaterDispatcher.start
        // Доступ к полям: com.sun.glass.ui.win.WinApplication.invokeLaterDispatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private native long _init(int arg0);

    private native void _setClassLoader(java.lang.ClassLoader arg0);

    private native void _runLoop(java.lang.Runnable arg0);

    private native void _terminateLoop();

    private static int getDesiredAwarenesslevel() {
        // Байткод инструкций: 42
        // Строковые константы: "aware", "permonitor", "unaware"
        // Вызовы методов: java.security.AccessController.doPrivileged, java.lang.String.toLowerCase, java.lang.String.equals, java.io.PrintStream.println
        // Доступ к полям: com.sun.prism.impl.PrismSettings.allowHiDPIScaling, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void runLoop(java.lang.Runnable arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: java.security.AccessController.doPrivileged, java.lang.Boolean.booleanValue, com.sun.glass.ui.win.WinApplication.getDesiredAwarenesslevel, java.lang.Class.getClassLoader, com.sun.glass.ui.win.WinApplication._setClassLoader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void finishTerminating() {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.glass.ui.win.WinApplication.getEventThread, com.sun.glass.ui.win.WinApplication._terminateLoop, com.sun.glass.ui.win.WinApplication.setEventThread, com.sun.glass.ui.Application.finishTerminating
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean shouldUpdateWindow() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private native java.lang.Object _enterNestedEventLoopImpl();

    private native void _leaveNestedEventLoopImpl(java.lang.Object arg0);

    protected java.lang.Object _enterNestedEventLoop() {
        // Байткод инструкций: 31
        // Вызовы методов: com.sun.glass.ui.InvokeLaterDispatcher.notifyEnteringNestedEventLoop, com.sun.glass.ui.win.WinApplication._enterNestedEventLoopImpl, com.sun.glass.ui.InvokeLaterDispatcher.notifyLeftNestedEventLoop
        // Доступ к полям: com.sun.glass.ui.win.WinApplication.invokeLaterDispatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _leaveNestedEventLoop(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.glass.ui.InvokeLaterDispatcher.notifyLeavingNestedEventLoop, com.sun.glass.ui.win.WinApplication._leaveNestedEventLoopImpl
        // Доступ к полям: com.sun.glass.ui.win.WinApplication.invokeLaterDispatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.glass.ui.Window createWindow(com.sun.glass.ui.Window arg0, com.sun.glass.ui.Screen arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.glass.ui.win.WinWindow.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.glass.ui.Window createWindow(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.win.WinChildWindow.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.glass.ui.View createView() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.win.WinView.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.glass.ui.Cursor createCursor(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.win.WinCursor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.glass.ui.Cursor createCursor(int arg0, int arg1, com.sun.glass.ui.Pixels arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.glass.ui.win.WinCursor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void staticCursor_setVisible(boolean arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.glass.ui.win.WinCursor.setVisible_impl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.sun.glass.ui.Size staticCursor_getBestSize(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.win.WinCursor.getBestSize_impl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.glass.ui.Pixels createPixels(int arg0, int arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.glass.ui.win.WinPixels.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.glass.ui.Pixels createPixels(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.glass.ui.win.WinPixels.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.glass.ui.Pixels createPixels(int arg0, int arg1, java.nio.IntBuffer arg2, float arg3, float arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.glass.ui.win.WinPixels.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected int staticPixels_getNativeFormat() {
        // Байткод инструкций: 2
        // Вызовы методов: com.sun.glass.ui.win.WinPixels.getNativeFormat_impl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.sun.glass.ui.GlassRobot createRobot() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.win.WinRobot.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected double staticScreen_getVideoRefreshPeriod() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected native com.sun.glass.ui.Screen[] staticScreen_getScreens();

    public com.sun.glass.ui.Timer createTimer(java.lang.Runnable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.win.WinTimer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected int staticTimer_getMinPeriod() {
        // Байткод инструкций: 2
        // Вызовы методов: com.sun.glass.ui.win.WinTimer.getMinPeriod_impl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int staticTimer_getMaxPeriod() {
        // Байткод инструкций: 2
        // Вызовы методов: com.sun.glass.ui.win.WinTimer.getMaxPeriod_impl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.sun.glass.ui.Accessible createAccessible() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.sun.glass.ui.CommonDialogs$FileChooserResult staticCommonDialogs_showFileChooser(com.sun.glass.ui.Window arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, int arg4, boolean arg5, com.sun.glass.ui.CommonDialogs$ExtensionFilter[] arg6, int arg7) {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.glass.ui.InvokeLaterDispatcher.notifyEnteringNestedEventLoop, com.sun.glass.ui.win.WinCommonDialogs.showFileChooser_impl
        // Доступ к полям: com.sun.glass.ui.win.WinApplication.invokeLaterDispatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.io.File staticCommonDialogs_showFolderChooser(com.sun.glass.ui.Window arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.glass.ui.InvokeLaterDispatcher.notifyEnteringNestedEventLoop, com.sun.glass.ui.win.WinCommonDialogs.showFolderChooser_impl
        // Доступ к полям: com.sun.glass.ui.win.WinApplication.invokeLaterDispatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected long staticView_getMultiClickTime() {
        // Байткод инструкций: 2
        // Вызовы методов: com.sun.glass.ui.win.WinView.getMultiClickTime_impl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected int staticView_getMultiClickMaxX() {
        // Байткод инструкций: 2
        // Вызовы методов: com.sun.glass.ui.win.WinView.getMultiClickMaxX_impl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int staticView_getMultiClickMaxY() {
        // Байткод инструкций: 2
        // Вызовы методов: com.sun.glass.ui.win.WinView.getMultiClickMaxY_impl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected native void _invokeAndWait(java.lang.Runnable arg0);

    private native void _submitForLaterInvocation(java.lang.Runnable arg0);

    public void submitForLaterInvocation(java.lang.Runnable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.win.WinApplication._submitForLaterInvocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void _invokeLater(java.lang.Runnable arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.glass.ui.InvokeLaterDispatcher.invokeLater, com.sun.glass.ui.win.WinApplication.submitForLaterInvocation
        // Доступ к полям: com.sun.glass.ui.win.WinApplication.invokeLaterDispatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getHighContrastScheme(java.lang.String arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "com/sun/glass/ui/win/themes"
        // Вызовы методов: java.util.ResourceBundle.getBundle, java.util.Objects.requireNonNull, com.sun.javafx.application.PlatformImpl$HighContrastScheme.fromThemeName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private native java.lang.String _getHighContrastTheme();

    public java.lang.String getHighContrastTheme() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.glass.ui.win.WinApplication.checkEventThread, com.sun.glass.ui.win.WinApplication._getHighContrastTheme, com.sun.glass.ui.win.WinApplication.getHighContrastScheme
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean _supportsInputMethods() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean _supportsTransparentWindows() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected native boolean _supportsUnifiedWindows();

    public java.lang.String getDataDirectory() {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.glass.ui.win.WinApplication.checkEventThread, java.security.AccessController.doPrivileged, java.lang.String.length, com.sun.glass.ui.Application.getDataDirectory
        // Доступ к полям: java.io.File.separator, com.sun.glass.ui.win.WinApplication.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected native int _getKeyCodeForChar(char arg0);

    protected native int _isKeyLocked(int arg0);

    private static java.lang.String lambda$getDataDirectory$5() {
        // Байткод инструкций: 3
        // Строковые константы: "APPDATA"
        // Вызовы методов: java.lang.System.getenv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Thread lambda$runLoop$4(int arg0, java.lang.Runnable arg1) {
        // Байткод инструкций: 9
        // Строковые константы: "WindowsNativeRunloopThread"
        // Вызовы методов: java.lang.Thread.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$runLoop$3(int arg0, java.lang.Runnable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.glass.ui.win.WinApplication._init, com.sun.glass.ui.win.WinApplication._runLoop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.Boolean lambda$runLoop$2() {
        // Байткод инструкций: 4
        // Строковые константы: "javafx.embed.isEventThread"
        // Вызовы методов: java.lang.Boolean.getBoolean, java.lang.Boolean.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String lambda$getDesiredAwarenesslevel$1() {
        // Байткод инструкций: 3
        // Строковые константы: "javafx.glass.winDPIawareness"
        // Вызовы методов: java.lang.System.getProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Boolean lambda$new$0() {
        // Байткод инструкций: 4
        // Строковые константы: "javafx.embed.isEventThread"
        // Вызовы методов: java.lang.Boolean.getBoolean, java.lang.Boolean.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$000() {
        // Байткод инструкций: 2
        // Вызовы методов: com.sun.glass.ui.win.WinApplication.loadNativeLibrary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
