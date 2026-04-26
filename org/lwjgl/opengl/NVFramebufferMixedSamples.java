package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/NVFramebufferMixedSamples.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class NVFramebufferMixedSamples {

    // ========== ПОЛЯ ==========
    public static final int GL_RASTER_MULTISAMPLE_EXT = 37671;
    public static final int GL_COVERAGE_MODULATION_TABLE_NV = 37681;
    public static final int GL_RASTER_SAMPLES_EXT = 37672;
    public static final int GL_MAX_RASTER_SAMPLES_EXT = 37673;
    public static final int GL_RASTER_FIXED_SAMPLE_LOCATIONS_EXT = 37674;
    public static final int GL_MULTISAMPLE_RASTERIZATION_ALLOWED_EXT = 37675;
    public static final int GL_EFFECTIVE_RASTER_SAMPLES_EXT = 37676;
    public static final int GL_COLOR_SAMPLES_NV = 36384;
    public static final int GL_DEPTH_SAMPLES_NV = 37677;
    public static final int GL_STENCIL_SAMPLES_NV = 37678;
    public static final int GL_MIXED_DEPTH_SAMPLES_SUPPORTED_NV = 37679;
    public static final int GL_MIXED_STENCIL_SAMPLES_SUPPORTED_NV = 37680;
    public static final int GL_COVERAGE_MODULATION_NV = 37682;
    public static final int GL_COVERAGE_MODULATION_TABLE_SIZE_NV = 37683;

    // ========== МЕТОДЫ ==========

    protected NVFramebufferMixedSamples() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glRasterSamplesEXT, org.lwjgl.opengl.GLCapabilities.glCoverageModulationTableNV, org.lwjgl.opengl.GLCapabilities.glGetCoverageModulationTableNV, org.lwjgl.opengl.GLCapabilities.glCoverageModulationNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void glRasterSamplesEXT(int arg0, boolean arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.EXTRasterMultisample.glRasterSamplesEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglCoverageModulationTableNV(int arg0, long arg1);

    public static void glCoverageModulationTableNV(java.nio.FloatBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVFramebufferMixedSamples.nglCoverageModulationTableNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetCoverageModulationTableNV(int arg0, long arg1);

    public static void glGetCoverageModulationTableNV(java.nio.FloatBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVFramebufferMixedSamples.nglGetCoverageModulationTableNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glCoverageModulationNV(int arg0);

    public static void glCoverageModulationTableNV(float[] arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glCoverageModulationTableNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetCoverageModulationTableNV(float[] arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetCoverageModulationTableNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
