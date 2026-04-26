package org.lwjgl.openal;

// Декомпилировано с демаппингом из: org/lwjgl/openal/SOFTLoopback.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class SOFTLoopback {

    // ========== ПОЛЯ ==========
    public static final int ALC_BYTE_SOFT = 5120;
    public static final int ALC_UNSIGNED_BYTE_SOFT = 5121;
    public static final int ALC_SHORT_SOFT = 5122;
    public static final int ALC_UNSIGNED_SHORT_SOFT = 5123;
    public static final int ALC_INT_SOFT = 5124;
    public static final int ALC_UNSIGNED_INT_SOFT = 5125;
    public static final int ALC_FLOAT_SOFT = 5126;
    public static final int ALC_MONO_SOFT = 5376;
    public static final int ALC_STEREO_SOFT = 5377;
    public static final int ALC_QUAD_SOFT = 5379;
    public static final int ALC_5POINT1_SOFT = 5380;
    public static final int ALC_6POINT1_SOFT = 5381;
    public static final int ALC_7POINT1_SOFT = 5382;
    public static final int ALC_FORMAT_CHANNELS_SOFT = 6544;
    public static final int ALC_FORMAT_TYPE_SOFT = 6545;

    // ========== МЕТОДЫ ==========

    protected SOFTLoopback() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.openal.ALCCapabilities arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.openal.ALCCapabilities.alcLoopbackOpenDeviceSOFT, org.lwjgl.openal.ALCCapabilities.alcIsRenderFormatSupportedSOFT, org.lwjgl.openal.ALCCapabilities.alcRenderSamplesSOFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static long nalcLoopbackOpenDeviceSOFT(long arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.openal.ALC.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.openal.ALCCapabilities.alcLoopbackOpenDeviceSOFT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long alcLoopbackOpenDeviceSOFT(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1Safe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.openal.SOFTLoopback.nalcLoopbackOpenDeviceSOFT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long alcLoopbackOpenDeviceSOFT(java.lang.CharSequence arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8Safe, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.openal.SOFTLoopback.nalcLoopbackOpenDeviceSOFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static boolean alcIsRenderFormatSupportedSOFT(long arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.openal.ALC.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePZ
        // Доступ к полям: org.lwjgl.openal.ALCCapabilities.alcIsRenderFormatSupportedSOFT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void nalcRenderSamplesSOFT(long arg0, long arg1, int arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.openal.ALC.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPV
        // Доступ к полям: org.lwjgl.openal.ALCCapabilities.alcRenderSamplesSOFT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alcRenderSamplesSOFT(long arg0, java.nio.ByteBuffer arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.SOFTLoopback.nalcRenderSamplesSOFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alcRenderSamplesSOFT(long arg0, java.nio.ShortBuffer arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.SOFTLoopback.nalcRenderSamplesSOFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alcRenderSamplesSOFT(long arg0, java.nio.IntBuffer arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.SOFTLoopback.nalcRenderSamplesSOFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alcRenderSamplesSOFT(long arg0, java.nio.FloatBuffer arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.SOFTLoopback.nalcRenderSamplesSOFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alcRenderSamplesSOFT(long arg0, short[] arg1, int arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.openal.ALC.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPV
        // Доступ к полям: org.lwjgl.openal.ALCCapabilities.alcRenderSamplesSOFT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alcRenderSamplesSOFT(long arg0, int[] arg1, int arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.openal.ALC.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPV
        // Доступ к полям: org.lwjgl.openal.ALCCapabilities.alcRenderSamplesSOFT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alcRenderSamplesSOFT(long arg0, float[] arg1, int arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.openal.ALC.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPV
        // Доступ к полям: org.lwjgl.openal.ALCCapabilities.alcRenderSamplesSOFT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
