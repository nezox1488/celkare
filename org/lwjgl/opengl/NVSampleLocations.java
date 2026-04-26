package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/NVSampleLocations.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class NVSampleLocations {

    // ========== ПОЛЯ ==========
    public static final int GL_SAMPLE_LOCATION_SUBPIXEL_BITS_NV = 37693;
    public static final int GL_SAMPLE_LOCATION_PIXEL_GRID_WIDTH_NV = 37694;
    public static final int GL_SAMPLE_LOCATION_PIXEL_GRID_HEIGHT_NV = 37695;
    public static final int GL_PROGRAMMABLE_SAMPLE_LOCATION_TABLE_SIZE_NV = 37696;
    public static final int GL_SAMPLE_LOCATION_NV = 36432;
    public static final int GL_PROGRAMMABLE_SAMPLE_LOCATION_NV = 37697;
    public static final int GL_FRAMEBUFFER_PROGRAMMABLE_SAMPLE_LOCATIONS_NV = 37698;
    public static final int GL_FRAMEBUFFER_SAMPLE_LOCATION_PIXEL_GRID_NV = 37699;

    // ========== МЕТОДЫ ==========

    protected NVSampleLocations() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glFramebufferSampleLocationsfvNV, org.lwjgl.opengl.GLCapabilities.glNamedFramebufferSampleLocationsfvNV, org.lwjgl.opengl.GLCapabilities.glResolveDepthValuesNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void nglFramebufferSampleLocationsfvNV(int arg0, int arg1, int arg2, long arg3);

    public static void glFramebufferSampleLocationsfvNV(int arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVSampleLocations.nglFramebufferSampleLocationsfvNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglNamedFramebufferSampleLocationsfvNV(int arg0, int arg1, int arg2, long arg3);

    public static void glNamedFramebufferSampleLocationsfvNV(int arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVSampleLocations.nglNamedFramebufferSampleLocationsfvNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glResolveDepthValuesNV();

    public static void glFramebufferSampleLocationsfvNV(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glFramebufferSampleLocationsfvNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedFramebufferSampleLocationsfvNV(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glNamedFramebufferSampleLocationsfvNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
