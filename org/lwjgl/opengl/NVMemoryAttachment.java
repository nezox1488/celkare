package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/NVMemoryAttachment.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class NVMemoryAttachment {

    // ========== ПОЛЯ ==========
    public static final int GL_ATTACHED_MEMORY_OBJECT_NV = 38308;
    public static final int GL_ATTACHED_MEMORY_OFFSET_NV = 38309;
    public static final int GL_MEMORY_ATTACHABLE_ALIGNMENT_NV = 38310;
    public static final int GL_MEMORY_ATTACHABLE_SIZE_NV = 38311;
    public static final int GL_MEMORY_ATTACHABLE_NV = 38312;
    public static final int GL_DETACHED_MEMORY_INCARNATION_NV = 38313;
    public static final int GL_DETACHED_TEXTURES_NV = 38314;
    public static final int GL_DETACHED_BUFFERS_NV = 38315;
    public static final int GL_MAX_DETACHED_TEXTURES_NV = 38316;
    public static final int GL_MAX_DETACHED_BUFFERS_NV = 38317;

    // ========== МЕТОДЫ ==========

    protected NVMemoryAttachment() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0, java.util.Set arg1) {
        // Байткод инструкций: 50
        // Числовые константы: -1, -1
        // Вызовы методов: org.lwjgl.opengl.GLCapabilities.hasDSA, org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetMemoryObjectDetachedResourcesuivNV, org.lwjgl.opengl.GLCapabilities.glResetMemoryObjectParameterNV, org.lwjgl.opengl.GLCapabilities.glTexAttachMemoryNV, org.lwjgl.opengl.GLCapabilities.glBufferAttachMemoryNV, org.lwjgl.opengl.GLCapabilities.glTextureAttachMemoryNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void nglGetMemoryObjectDetachedResourcesuivNV(int arg0, int arg1, int arg2, int arg3, long arg4);

    public static void glGetMemoryObjectDetachedResourcesuivNV(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVMemoryAttachment.nglGetMemoryObjectDetachedResourcesuivNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glResetMemoryObjectParameterNV(int arg0, int arg1);

    public static native void glTexAttachMemoryNV(int arg0, int arg1, long arg2);

    public static native void glBufferAttachMemoryNV(int arg0, int arg1, long arg2);

    public static native void glTextureAttachMemoryNV(int arg0, int arg1, long arg2);

    public static native void glNamedBufferAttachMemoryNV(int arg0, int arg1, long arg2);

    public static void glGetMemoryObjectDetachedResourcesuivNV(int arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetMemoryObjectDetachedResourcesuivNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
