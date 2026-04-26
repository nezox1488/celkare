package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/GLXSGIXFBConfig.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class GLXSGIXFBConfig {

    // ========== ПОЛЯ ==========
    public static final int GLX_DRAWABLE_TYPE_SGIX = 32784;
    public static final int GLX_RENDER_TYPE_SGIX = 32785;
    public static final int GLX_X_RENDERABLE_SGIX = 32786;
    public static final int GLX_FBCONFIG_ID_SGIX = 32787;
    public static final int GLX_SCREEN_EXT = 32780;
    public static final int GLX_WINDOW_BIT_SGIX = 1;
    public static final int GLX_PIXMAP_BIT_SGIX = 2;
    public static final int GLX_RGBA_BIT_SGIX = 1;
    public static final int GLX_COLOR_INDEX_BIT_SGIX = 2;
    public static final int GLX_RGBA_TYPE_SGIX = 32788;
    public static final int GLX_COLOR_INDEX_TYPE_SGIX = 32789;

    // ========== МЕТОДЫ ==========

    protected GLXSGIXFBConfig() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLXCapabilities arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXGetFBConfigAttribSGIX, org.lwjgl.opengl.GLXCapabilities.glXChooseFBConfigSGIX, org.lwjgl.opengl.GLXCapabilities.glXCreateGLXPixmapWithConfigSGIX, org.lwjgl.opengl.GLXCapabilities.glXCreateContextWithConfigSGIX, org.lwjgl.opengl.GLXCapabilities.glXGetVisualFromFBConfigSGIX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int nglXGetFBConfigAttribSGIX(long arg0, long arg1, int arg2, long arg3) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesGLXClient, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPPI
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXGetFBConfigAttribSGIX, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int glXGetFBConfigAttribSGIX(long arg0, long arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GLXSGIXFBConfig.nglXGetFBConfigAttribSGIX
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long nglXChooseFBConfigSGIX(long arg0, int arg1, long arg2, long arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesGLXClient, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPPP
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXChooseFBConfigSGIX, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static org.lwjgl.PointerBuffer glXChooseFBConfigSGIX(long arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 43
        // Вызовы методов: org.lwjgl.system.Checks.checkNTSafe, org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddressSafe
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long glXCreateGLXPixmapWithConfigSGIX(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesGLXClient, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPPP
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXCreateGLXPixmapWithConfigSGIX, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long glXCreateContextWithConfigSGIX(long arg0, long arg1, int arg2, long arg3, boolean arg4) {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesGLXClient, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPPP
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXCreateContextWithConfigSGIX, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long nglXGetVisualFromFBConfigSGIX(long arg0, long arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesGLXClient, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPP
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXGetVisualFromFBConfigSGIX, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static org.lwjgl.system.linux.XVisualInfo glXGetVisualFromFBConfigSGIX(long arg0, long arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.opengl.GLXSGIXFBConfig.nglXGetVisualFromFBConfigSGIX, org.lwjgl.system.linux.XVisualInfo.createSafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long nglXGetFBConfigFromVisualSGIX(long arg0, long arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesGLXClient, org.lwjgl.system.Checks.check, org.lwjgl.system.linux.XVisualInfo.validate, org.lwjgl.system.JNI.callPPP
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXGetFBConfigFromVisualSGIX, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long glXGetFBConfigFromVisualSGIX(long arg0, org.lwjgl.system.linux.XVisualInfo arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.linux.XVisualInfo.address, org.lwjgl.opengl.GLXSGIXFBConfig.nglXGetFBConfigFromVisualSGIX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static int glXGetFBConfigAttribSGIX(long arg0, long arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesGLXClient, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPPI
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXGetFBConfigAttribSGIX, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static org.lwjgl.PointerBuffer glXChooseFBConfigSGIX(long arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 52
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesGLXClient, org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.checkNTSafe, org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer и другие...
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXChooseFBConfigSGIX, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
