package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/GLX13.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class GLX13 extends org.lwjgl.opengl.GLX12 {

    // ========== ПОЛЯ ==========
    public static final int GLX_WINDOW_BIT = 1;
    public static final int GLX_PIXMAP_BIT = 2;
    public static final int GLX_PBUFFER_BIT = 4;
    public static final int GLX_RGBA_BIT = 1;
    public static final int GLX_COLOR_INDEX_BIT = 2;
    public static final int GLX_PBUFFER_CLOBBER_MASK = 134217728;
    public static final int GLX_FRONT_LEFT_BUFFER_BIT = 1;
    public static final int GLX_FRONT_RIGHT_BUFFER_BIT = 2;
    public static final int GLX_BACK_LEFT_BUFFER_BIT = 4;
    public static final int GLX_BACK_RIGHT_BUFFER_BIT = 8;
    public static final int GLX_AUX_BUFFERS_BIT = 16;
    public static final int GLX_DEPTH_BUFFER_BIT = 32;
    public static final int GLX_STENCIL_BUFFER_BIT = 64;
    public static final int GLX_ACCUM_BUFFER_BIT = 128;
    public static final int GLX_CONFIG_CAVEAT = 32;
    public static final int GLX_X_VISUAL_TYPE = 34;
    public static final int GLX_TRANSPARENT_TYPE = 35;
    public static final int GLX_TRANSPARENT_INDEX_VALUE = 36;
    public static final int GLX_TRANSPARENT_RED_VALUE = 37;
    public static final int GLX_TRANSPARENT_GREEN_VALUE = 38;
    public static final int GLX_TRANSPARENT_BLUE_VALUE = 39;
    public static final int GLX_TRANSPARENT_ALPHA_VALUE = 40;
    public static final int GLX_DONT_CARE = -1;
    public static final int GLX_NONE = 32768;
    public static final int GLX_SLOW_CONFIG = 32769;
    public static final int GLX_TRUE_COLOR = 32770;
    public static final int GLX_DIRECT_COLOR = 32771;
    public static final int GLX_PSEUDO_COLOR = 32772;
    public static final int GLX_STATIC_COLOR = 32773;
    public static final int GLX_GRAY_SCALE = 32774;
    public static final int GLX_STATIC_GRAY = 32775;
    public static final int GLX_TRANSPARENT_RGB = 32776;
    public static final int GLX_TRANSPARENT_INDEX = 32777;
    public static final int GLX_VISUAL_ID = 32779;
    public static final int GLX_SCREEN = 32780;
    public static final int GLX_NON_CONFORMANT_CONFIG = 32781;
    public static final int GLX_DRAWABLE_TYPE = 32784;
    public static final int GLX_RENDER_TYPE = 32785;
    public static final int GLX_X_RENDERABLE = 32786;
    public static final int GLX_FBCONFIG_ID = 32787;
    public static final int GLX_RGBA_TYPE = 32788;
    public static final int GLX_COLOR_INDEX_TYPE = 32789;
    public static final int GLX_MAX_PBUFFER_WIDTH = 32790;
    public static final int GLX_MAX_PBUFFER_HEIGHT = 32791;
    public static final int GLX_MAX_PBUFFER_PIXELS = 32792;
    public static final int GLX_PRESERVED_CONTENTS = 32795;
    public static final int GLX_LARGEST_PBUFFER = 32796;
    public static final int GLX_WIDTH = 32797;
    public static final int GLX_HEIGHT = 32798;
    public static final int GLX_EVENT_MASK = 32799;
    public static final int GLX_DAMAGED = 32800;
    public static final int GLX_SAVED = 32801;
    public static final int GLX_WINDOW = 32802;
    public static final int GLX_PBUFFER = 32803;
    public static final int GLX_PBUFFER_HEIGHT = 32832;
    public static final int GLX_PBUFFER_WIDTH = 32833;

    // ========== МЕТОДЫ ==========

    protected GLX13() {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GLX12.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLXCapabilities arg0) {
        // Байткод инструкций: 84
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions и другие...
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXGetFBConfigs, org.lwjgl.opengl.GLXCapabilities.glXChooseFBConfig, org.lwjgl.opengl.GLXCapabilities.glXGetFBConfigAttrib, org.lwjgl.opengl.GLXCapabilities.glXGetVisualFromFBConfig, org.lwjgl.opengl.GLXCapabilities.glXCreateWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static long nglXGetFBConfigs(long arg0, int arg1, long arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesGLXClient, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPP
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXGetFBConfigs, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static org.lwjgl.PointerBuffer glXGetFBConfigs(long arg0, int arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GLX13.nglXGetFBConfigs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long nglXChooseFBConfig(long arg0, int arg1, long arg2, long arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesGLXClient, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPPP
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXChooseFBConfig, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static org.lwjgl.PointerBuffer glXChooseFBConfig(long arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 43
        // Вызовы методов: org.lwjgl.system.Checks.checkNTSafe, org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddressSafe
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int nglXGetFBConfigAttrib(long arg0, long arg1, int arg2, long arg3) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesGLXClient, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPPI
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXGetFBConfigAttrib, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int glXGetFBConfigAttrib(long arg0, long arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GLX13.nglXGetFBConfigAttrib
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long nglXGetVisualFromFBConfig(long arg0, long arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesGLXClient, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPP
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXGetVisualFromFBConfig, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static org.lwjgl.system.linux.XVisualInfo glXGetVisualFromFBConfig(long arg0, long arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.opengl.GLX13.nglXGetVisualFromFBConfig, org.lwjgl.system.linux.XVisualInfo.createSafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long nglXCreateWindow(long arg0, long arg1, long arg2, long arg3) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesGLXClient, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPPPP
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXCreateWindow, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long glXCreateWindow(long arg0, long arg1, long arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.checkNTSafe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.GLX13.nglXCreateWindow
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long nglXCreatePixmap(long arg0, long arg1, long arg2, long arg3) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesGLXClient, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPPPP
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXCreatePixmap, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long glXCreatePixmap(long arg0, long arg1, long arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.checkNTSafe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.GLX13.nglXCreatePixmap
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void glXDestroyPixmap(long arg0, long arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesGLXClient, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPV
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXDestroyPixmap, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long nglXCreatePbuffer(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesGLXClient, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPPP
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXCreatePbuffer, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long glXCreatePbuffer(long arg0, long arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.checkNTSafe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.GLX13.nglXCreatePbuffer
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void glXDestroyPbuffer(long arg0, long arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesGLXClient, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPV
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXDestroyPbuffer, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglXQueryDrawable(long arg0, long arg1, int arg2, long arg3) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesGLXClient, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPPV
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXQueryDrawable, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glXQueryDrawable(long arg0, long arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GLX13.nglXQueryDrawable
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glXQueryDrawable(long arg0, long arg1, int arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GLX13.nglXQueryDrawable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long glXCreateNewContext(long arg0, long arg1, int arg2, long arg3, boolean arg4) {
        // Байткод инструкций: 29
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesGLXClient, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPPP
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXCreateNewContext, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static boolean glXMakeContextCurrent(long arg0, long arg1, long arg2, long arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesGLXClient, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPPPI
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXMakeContextCurrent, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static long glXGetCurrentReadDrawable() {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesGLXClient, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callP
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXGetCurrentReadDrawable, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static int nglXQueryContext(long arg0, long arg1, int arg2, long arg3) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesGLXClient, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPPI
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXQueryContext, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int glXQueryContext(long arg0, long arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GLX13.nglXQueryContext
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void glXSelectEvent(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesGLXClient, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPPV
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXSelectEvent, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglXGetSelectedEvent(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesGLXClient, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPPV
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXGetSelectedEvent, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glXGetSelectedEvent(long arg0, long arg1, org.lwjgl.PointerBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GLX13.nglXGetSelectedEvent
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.lwjgl.PointerBuffer glXChooseFBConfig(long arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 52
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesGLXClient, org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.checkNTSafe, org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer и другие...
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXChooseFBConfig, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int glXGetFBConfigAttrib(long arg0, long arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesGLXClient, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPPI
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXGetFBConfigAttrib, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long glXCreateWindow(long arg0, long arg1, long arg2, int[] arg3) {
        // Байткод инструкций: 24
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesGLXClient, org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.checkNTSafe, org.lwjgl.system.JNI.callPPPPP
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXCreateWindow, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long glXCreatePixmap(long arg0, long arg1, long arg2, int[] arg3) {
        // Байткод инструкций: 24
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesGLXClient, org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.checkNTSafe, org.lwjgl.system.JNI.callPPPPP
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXCreatePixmap, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long glXCreatePbuffer(long arg0, long arg1, int[] arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesGLXClient, org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.checkNTSafe, org.lwjgl.system.JNI.callPPPP
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXCreatePbuffer, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void glXQueryDrawable(long arg0, long arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesGLXClient, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPPV
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXQueryDrawable, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glXQueryContext(long arg0, long arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesGLXClient, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPPI
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXQueryContext, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
