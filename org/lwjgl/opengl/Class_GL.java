package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/GL.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class GL {

    // ========== ПОЛЯ ==========
    private static final org.lwjgl.system.APIUtil$APIVersion MAX_VERSION;
    private static org.lwjgl.system.FunctionProvider functionProvider;
    private static final java.lang.ThreadLocal capabilitiesTLS;
    private static org.lwjgl.opengl.GL$ICD icd;
    private static org.lwjgl.opengl.WGLCapabilities capabilitiesWGL;
    private static org.lwjgl.opengl.GLXCapabilities capabilitiesGLXClient;
    private static org.lwjgl.opengl.GLXCapabilities capabilitiesGLX;

    // ========== МЕТОДЫ ==========

    private GL() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void initialize() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void create() {
        // Байткод инструкций: 59
        // Строковые константы: "libGL.so.1", "libGL.so", "com.apple.opengl" и еще 1
        // Вызовы методов: org.lwjgl.system.Platform.get, org.lwjgl.system.Platform.ordinal, org.lwjgl.system.Library.loadNative, org.lwjgl.system.Configuration.get, org.lwjgl.system.macosx.MacOSXLibrary.getWithIdentifier и другие...
        // Доступ к полям: org.lwjgl.opengl.GL$4.$SwitchMap$org$lwjgl$system$Platform, org.lwjgl.system.Configuration.OPENGL_LIBRARY_NAME
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void create(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.Library.loadNative, org.lwjgl.opengl.GL.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void create(org.lwjgl.system.SharedLibrary arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: org.lwjgl.system.Platform.get, org.lwjgl.system.Platform.ordinal, org.lwjgl.opengl.GL$1.<init>, org.lwjgl.opengl.GL$2.<init>, org.lwjgl.opengl.GL$3.<init>
        // Доступ к полям: org.lwjgl.opengl.GL$4.$SwitchMap$org$lwjgl$system$Platform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void create(org.lwjgl.system.FunctionProvider arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "OpenGL library has already bee..."
        // Вызовы методов: java.lang.IllegalStateException.<init>, org.lwjgl.system.ThreadLocalUtil.setFunctionMissingAddresses
        // Доступ к полям: org.lwjgl.opengl.GL.functionProvider
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void destroy() {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.system.ThreadLocalUtil.setFunctionMissingAddresses, org.lwjgl.system.NativeResource.free
        // Доступ к полям: org.lwjgl.opengl.GL.functionProvider, org.lwjgl.opengl.GL.capabilitiesWGL, org.lwjgl.opengl.GL.capabilitiesGLX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.lwjgl.system.FunctionProvider getFunctionProvider() {
        // Байткод инструкций: 2
        // Доступ к полям: org.lwjgl.opengl.GL.functionProvider
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setCapabilities(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.ThreadLocal.set, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.ThreadLocalUtil.setEnv, org.lwjgl.opengl.GL$ICD.set
        // Доступ к полям: org.lwjgl.opengl.GL.capabilitiesTLS, org.lwjgl.opengl.GLCapabilities.addresses, org.lwjgl.opengl.GL.icd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.lwjgl.opengl.GLCapabilities getCapabilities() {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.ThreadLocal.get, org.lwjgl.opengl.GL.checkCapabilities
        // Доступ к полям: org.lwjgl.opengl.GL.capabilitiesTLS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.lwjgl.opengl.GLCapabilities checkCapabilities(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "No GLCapabilities instance set..."
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.opengl.WGLCapabilities getCapabilitiesWGL() {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.opengl.GL.createCapabilitiesWGLDummy
        // Доступ к полям: org.lwjgl.opengl.GL.capabilitiesWGL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.lwjgl.opengl.GLXCapabilities getCapabilitiesGLXClient() {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.opengl.GL.initCapabilitiesGLX
        // Доступ к полям: org.lwjgl.opengl.GL.capabilitiesGLXClient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.opengl.GLXCapabilities getCapabilitiesGLX() {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.opengl.GL.initCapabilitiesGLX
        // Доступ к полям: org.lwjgl.opengl.GL.capabilitiesGLX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.lwjgl.opengl.GLXCapabilities initCapabilitiesGLX(boolean arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: org.lwjgl.system.linux.X11.nXOpenDisplay, org.lwjgl.system.linux.X11.XDefaultScreen, org.lwjgl.opengl.GL.createCapabilitiesGLX, org.lwjgl.system.linux.X11.XCloseDisplay
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.opengl.GLCapabilities createCapabilities() {
        // Байткод инструкций: 3
        // Вызовы методов: org.lwjgl.opengl.GL.createCapabilities
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.opengl.GLCapabilities createCapabilities(boolean arg0) {
        // Байткод инструкций: 434
        // Строковые константы: "OpenGL library has not been lo...", "glGetError", "glGetString" и еще 8
        // Числовые константы: 33307, 33308, 33309, 33310, 37158
        // Вызовы методов: java.lang.IllegalStateException.<init>, org.lwjgl.system.FunctionProvider.getFunctionAddress, org.lwjgl.system.JNI.callI, java.lang.Integer.valueOf, java.lang.String.format и другие...
        // Доступ к полям: org.lwjgl.opengl.GL.functionProvider, org.lwjgl.system.APIUtil$APIVersion.major, org.lwjgl.system.APIUtil$APIVersion.minor, org.lwjgl.opengl.GL.MAX_VERSION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.lwjgl.opengl.WGLCapabilities createCapabilitiesWGLDummy() {
        // Байткод инструкций: 212
        // Строковые константы: "WGL", "Failed to register WGL window ...", "Failed to choose an OpenGL-com..." и еще 2
        // Числовые константы: 65535, 114229248, 65535, 65535
        // Вызовы методов: org.lwjgl.opengl.WGL.wglGetCurrentDC, org.lwjgl.opengl.GL.createCapabilitiesWGL, org.lwjgl.system.MemoryStack.stackPush, org.lwjgl.system.windows.WNDCLASSEX.callocStack, org.lwjgl.system.windows.WNDCLASSEX.cbSize и другие...
        // Доступ к полям: org.lwjgl.system.windows.WNDCLASSEX.SIZEOF, org.lwjgl.system.windows.WindowsLibrary.HINSTANCE, org.lwjgl.system.windows.WNDCLASSEX.LPFNWNDPROC, org.lwjgl.system.windows.User32$Functions.DefWindowProc, org.lwjgl.system.windows.PIXELFORMATDESCRIPTOR.SIZEOF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.opengl.WGLCapabilities createCapabilitiesWGL() {
        // Байткод инструкций: 15
        // Строковые константы: "Failed to retrieve the device ..."
        // Вызовы методов: org.lwjgl.opengl.WGL.wglGetCurrentDC, java.lang.IllegalStateException.<init>, org.lwjgl.opengl.GL.createCapabilitiesWGL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.lwjgl.opengl.WGLCapabilities createCapabilitiesWGL(long arg0) {
        // Байткод инструкций: 69
        // Строковые константы: "OpenGL library has not been lo...", "wglGetExtensionsStringARB", "wglGetExtensionsStringEXT"
        // Вызовы методов: java.lang.IllegalStateException.<init>, org.lwjgl.system.FunctionProvider.getFunctionAddress, org.lwjgl.system.JNI.callPP, org.lwjgl.system.MemoryUtil.memASCII, org.lwjgl.system.JNI.callP и другие...
        // Доступ к полям: org.lwjgl.opengl.GL.functionProvider
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.opengl.GLXCapabilities createCapabilitiesGLX(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.linux.X11.XDefaultScreen, org.lwjgl.opengl.GL.createCapabilitiesGLX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.opengl.GLXCapabilities createCapabilitiesGLX(long arg0, int arg1) {
        // Байткод инструкций: 222
        // Строковые константы: "OpenGL library has not been lo...", "Failed to query GLX version", "Invalid GLX major version: " и еще 3
        // Вызовы методов: java.lang.IllegalStateException.<init>, org.lwjgl.system.MemoryStack.stackPush, org.lwjgl.system.MemoryStack.ints, org.lwjgl.opengl.GLX11.glXQueryVersion, java.nio.IntBuffer.get и другие...
        // Доступ к полям: org.lwjgl.opengl.GL.functionProvider
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.lwjgl.opengl.GLCapabilities getICD() {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL$ICD.get, org.lwjgl.opengl.GL.checkCapabilities
        // Доступ к полям: org.lwjgl.opengl.GL.icd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void $closeResource(java.lang.Throwable arg0, java.lang.AutoCloseable arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.AutoCloseable.close, java.lang.Throwable.addSuppressed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static org.lwjgl.opengl.GL$ICD access$102(org.lwjgl.opengl.GL$ICD arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.lwjgl.opengl.GL.icd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
