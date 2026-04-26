package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/GLX.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class GLX {

    // ========== ПОЛЯ ==========
    public static final int GLXBadContext = 0;
    public static final int GLXBadContextState = 1;
    public static final int GLXBadDrawable = 2;
    public static final int GLXBadPixmap = 3;
    public static final int GLXBadContextTag = 4;
    public static final int GLXBadCurrentWindow = 5;
    public static final int GLXBadRenderRequest = 6;
    public static final int GLXBadLargeRequest = 7;
    public static final int GLXUnsupportedPrivateRequest = 8;
    public static final int GLXBadFBConfig = 9;
    public static final int GLXBadPbuffer = 10;
    public static final int GLXBadCurrentDrawable = 11;
    public static final int GLXBadWindow = 12;
    public static final int GLX_USE_GL = 1;
    public static final int GLX_BUFFER_SIZE = 2;
    public static final int GLX_LEVEL = 3;
    public static final int GLX_RGBA = 4;
    public static final int GLX_DOUBLEBUFFER = 5;
    public static final int GLX_STEREO = 6;
    public static final int GLX_AUX_BUFFERS = 7;
    public static final int GLX_RED_SIZE = 8;
    public static final int GLX_GREEN_SIZE = 9;
    public static final int GLX_BLUE_SIZE = 10;
    public static final int GLX_ALPHA_SIZE = 11;
    public static final int GLX_DEPTH_SIZE = 12;
    public static final int GLX_STENCIL_SIZE = 13;
    public static final int GLX_ACCUM_RED_SIZE = 14;
    public static final int GLX_ACCUM_GREEN_SIZE = 15;
    public static final int GLX_ACCUM_BLUE_SIZE = 16;
    public static final int GLX_ACCUM_ALPHA_SIZE = 17;
    public static final int GLX_BAD_SCREEN = 1;
    public static final int GLX_BAD_ATTRIBUTE = 2;
    public static final int GLX_NO_EXTENSION = 3;
    public static final int GLX_BAD_VISUAL = 4;
    public static final int GLX_BAD_CONTEXT = 5;
    public static final int GLX_BAD_VALUE = 6;
    public static final int GLX_BAD_ENUM = 7;

    // ========== МЕТОДЫ ==========

    protected GLX() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int nglXQueryExtension(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPPI
        // Доступ к полям: org.lwjgl.opengl.GLX$Functions.QueryExtension, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean glXQueryExtension(long arg0, java.nio.IntBuffer arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GLX.nglXQueryExtension
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int nglXQueryVersion(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPPI
        // Доступ к полям: org.lwjgl.opengl.GLX$Functions.QueryVersion, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean glXQueryVersion(long arg0, java.nio.IntBuffer arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GLX.nglXQueryVersion
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int nglXGetConfig(long arg0, long arg1, int arg2, long arg3) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.linux.XVisualInfo.validate, org.lwjgl.system.JNI.callPPPI
        // Доступ к полям: org.lwjgl.opengl.GLX$Functions.GetConfig, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int glXGetConfig(long arg0, org.lwjgl.system.linux.XVisualInfo arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.linux.XVisualInfo.address, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GLX.nglXGetConfig
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long nglXChooseVisual(long arg0, int arg1, long arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPP
        // Доступ к полям: org.lwjgl.opengl.GLX$Functions.ChooseVisual, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static org.lwjgl.system.linux.XVisualInfo glXChooseVisual(long arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.checkNTSafe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.GLX.nglXChooseVisual, org.lwjgl.system.linux.XVisualInfo.createSafe
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long nglXCreateContext(long arg0, long arg1, long arg2, int arg3) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.linux.XVisualInfo.validate, org.lwjgl.system.JNI.callPPPP
        // Доступ к полям: org.lwjgl.opengl.GLX$Functions.CreateContext, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long glXCreateContext(long arg0, org.lwjgl.system.linux.XVisualInfo arg1, long arg2, boolean arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.linux.XVisualInfo.address, org.lwjgl.opengl.GLX.nglXCreateContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static boolean glXMakeCurrent(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPPI
        // Доступ к полям: org.lwjgl.opengl.GLX$Functions.MakeCurrent, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void glXCopyContext(long arg0, long arg1, long arg2, long arg3) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPPPV
        // Доступ к полям: org.lwjgl.opengl.GLX$Functions.CopyContext, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean glXIsDirect(long arg0, long arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPI
        // Доступ к полям: org.lwjgl.opengl.GLX$Functions.IsDirect, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void glXDestroyContext(long arg0, long arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPV
        // Доступ к полям: org.lwjgl.opengl.GLX$Functions.DestroyContext, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long glXGetCurrentContext() {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.JNI.callP
        // Доступ к полям: org.lwjgl.opengl.GLX$Functions.GetCurrentContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long glXGetCurrentDrawable() {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.JNI.callP
        // Доступ к полям: org.lwjgl.opengl.GLX$Functions.GetCurrentDrawable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void glXWaitGL() {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.JNI.callV
        // Доступ к полям: org.lwjgl.opengl.GLX$Functions.WaitGL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glXWaitX() {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.JNI.callV
        // Доступ к полям: org.lwjgl.opengl.GLX$Functions.WaitX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glXSwapBuffers(long arg0, long arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPV
        // Доступ к полям: org.lwjgl.opengl.GLX$Functions.SwapBuffers, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glXUseXFont(long arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLX$Functions.UseXFont
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long nglXCreateGLXPixmap(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.linux.XVisualInfo.validate, org.lwjgl.system.JNI.callPPPP
        // Доступ к полям: org.lwjgl.opengl.GLX$Functions.CreateGLXPixmap, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long glXCreateGLXPixmap(long arg0, org.lwjgl.system.linux.XVisualInfo arg1, long arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.linux.XVisualInfo.address, org.lwjgl.opengl.GLX.nglXCreateGLXPixmap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void glXDestroyGLXPixmap(long arg0, long arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPV
        // Доступ к полям: org.lwjgl.opengl.GLX$Functions.DestroyGLXPixmap, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean glXQueryExtension(long arg0, int[] arg1, int[] arg2) {
        // Байткод инструкций: 26
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPPI
        // Доступ к полям: org.lwjgl.opengl.GLX$Functions.QueryExtension, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean glXQueryVersion(long arg0, int[] arg1, int[] arg2) {
        // Байткод инструкций: 26
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPPI
        // Доступ к полям: org.lwjgl.opengl.GLX$Functions.QueryVersion, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int glXGetConfig(long arg0, org.lwjgl.system.linux.XVisualInfo arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.linux.XVisualInfo.address, org.lwjgl.system.linux.XVisualInfo.validate, org.lwjgl.system.JNI.callPPPI
        // Доступ к полям: org.lwjgl.opengl.GLX$Functions.GetConfig, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static org.lwjgl.system.linux.XVisualInfo glXChooseVisual(long arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.checkNTSafe, org.lwjgl.system.JNI.callPPP, org.lwjgl.system.linux.XVisualInfo.createSafe
        // Доступ к полям: org.lwjgl.opengl.GLX$Functions.ChooseVisual, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
