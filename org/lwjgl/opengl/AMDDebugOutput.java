package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/AMDDebugOutput.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class AMDDebugOutput {

    // ========== ПОЛЯ ==========
    public static final int GL_MAX_DEBUG_MESSAGE_LENGTH_AMD = 37187;
    public static final int GL_MAX_DEBUG_LOGGED_MESSAGES_AMD = 37188;
    public static final int GL_DEBUG_LOGGED_MESSAGES_AMD = 37189;
    public static final int GL_DEBUG_SEVERITY_HIGH_AMD = 37190;
    public static final int GL_DEBUG_SEVERITY_MEDIUM_AMD = 37191;
    public static final int GL_DEBUG_SEVERITY_LOW_AMD = 37192;
    public static final int GL_DEBUG_CATEGORY_API_ERROR_AMD = 37193;
    public static final int GL_DEBUG_CATEGORY_WINDOW_SYSTEM_AMD = 37194;
    public static final int GL_DEBUG_CATEGORY_DEPRECATION_AMD = 37195;
    public static final int GL_DEBUG_CATEGORY_UNDEFINED_BEHAVIOR_AMD = 37196;
    public static final int GL_DEBUG_CATEGORY_PERFORMANCE_AMD = 37197;
    public static final int GL_DEBUG_CATEGORY_SHADER_COMPILER_AMD = 37198;
    public static final int GL_DEBUG_CATEGORY_APPLICATION_AMD = 37199;
    public static final int GL_DEBUG_CATEGORY_OTHER_AMD = 37200;

    // ========== МЕТОДЫ ==========

    protected AMDDebugOutput() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glDebugMessageEnableAMD, org.lwjgl.opengl.GLCapabilities.glDebugMessageInsertAMD, org.lwjgl.opengl.GLCapabilities.glDebugMessageCallbackAMD, org.lwjgl.opengl.GLCapabilities.glGetDebugMessageLogAMD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void nglDebugMessageEnableAMD(int arg0, int arg1, int arg2, long arg3, boolean arg4);

    public static void glDebugMessageEnableAMD(int arg0, int arg1, java.nio.IntBuffer arg2, boolean arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.remainingSafe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.AMDDebugOutput.nglDebugMessageEnableAMD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glDebugMessageEnableAMD(int arg0, int arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.ints, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.AMDDebugOutput.nglDebugMessageEnableAMD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglDebugMessageInsertAMD(int arg0, int arg1, int arg2, int arg3, long arg4);

    public static void glDebugMessageInsertAMD(int arg0, int arg1, int arg2, java.nio.ByteBuffer arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.AMDDebugOutput.nglDebugMessageInsertAMD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glDebugMessageInsertAMD(int arg0, int arg1, int arg2, java.lang.CharSequence arg3) {
        // Байткод инструкций: 35
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.opengl.AMDDebugOutput.nglDebugMessageInsertAMD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglDebugMessageCallbackAMD(long arg0, long arg1);

    public static void glDebugMessageCallbackAMD(org.lwjgl.opengl.GLDebugMessageAMDCallbackI arg0, long arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.AMDDebugOutput.nglDebugMessageCallbackAMD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native int nglGetDebugMessageLogAMD(int arg0, int arg1, long arg2, long arg3, long arg4, long arg5, long arg6);

    public static int glGetDebugMessageLogAMD(int arg0, java.nio.IntBuffer arg1, java.nio.IntBuffer arg2, java.nio.IntBuffer arg3, java.nio.IntBuffer arg4, java.nio.ByteBuffer arg5) {
        // Байткод инструкций: 30
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, org.lwjgl.system.Checks.remainingSafe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.AMDDebugOutput.nglGetDebugMessageLogAMD
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void glDebugMessageEnableAMD(int arg0, int arg1, int[] arg2, boolean arg3) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.lengthSafe, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glDebugMessageEnableAMD, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetDebugMessageLogAMD(int arg0, int[] arg1, int[] arg2, int[] arg3, int[] arg4, java.nio.ByteBuffer arg5) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.checkSafe, org.lwjgl.system.Checks.remainingSafe, org.lwjgl.system.MemoryUtil.memAddressSafe
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetDebugMessageLogAMD, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
