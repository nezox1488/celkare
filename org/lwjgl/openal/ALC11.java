package org.lwjgl.openal;

// Декомпилировано с демаппингом из: org/lwjgl/openal/ALC11.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ALC11 extends org.lwjgl.openal.ALC10 {

    // ========== ПОЛЯ ==========
    public static final int ALC_MONO_SOURCES = 4112;
    public static final int ALC_STEREO_SOURCES = 4113;
    public static final int ALC_DEFAULT_ALL_DEVICES_SPECIFIER = 4114;
    public static final int ALC_ALL_DEVICES_SPECIFIER = 4115;
    public static final int ALC_CAPTURE_DEVICE_SPECIFIER = 784;
    public static final int ALC_CAPTURE_DEFAULT_DEVICE_SPECIFIER = 785;
    public static final int ALC_CAPTURE_SAMPLES = 786;

    // ========== МЕТОДЫ ==========

    protected ALC11() {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.openal.ALC10.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.openal.ALCCapabilities arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.openal.ALCCapabilities.alcCaptureOpenDevice, org.lwjgl.openal.ALCCapabilities.alcCaptureCloseDevice, org.lwjgl.openal.ALCCapabilities.alcCaptureStart, org.lwjgl.openal.ALCCapabilities.alcCaptureStop, org.lwjgl.openal.ALCCapabilities.alcCaptureSamples
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static long nalcCaptureOpenDevice(long arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.openal.ALC.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.openal.ALCCapabilities.alcCaptureOpenDevice, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long alcCaptureOpenDevice(java.nio.ByteBuffer arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1Safe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.openal.ALC11.nalcCaptureOpenDevice
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long alcCaptureOpenDevice(java.lang.CharSequence arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 40
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8Safe, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.openal.ALC11.nalcCaptureOpenDevice
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static boolean alcCaptureCloseDevice(long arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.openal.ALC.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePZ
        // Доступ к полям: org.lwjgl.openal.ALCCapabilities.alcCaptureCloseDevice, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void alcCaptureStart(long arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.openal.ALC.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCCapabilities.alcCaptureStart, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alcCaptureStop(long arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.openal.ALC.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCCapabilities.alcCaptureStop, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nalcCaptureSamples(long arg0, long arg1, int arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.openal.ALC.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPV
        // Доступ к полям: org.lwjgl.openal.ALCCapabilities.alcCaptureSamples, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alcCaptureSamples(long arg0, java.nio.ByteBuffer arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.ALC11.nalcCaptureSamples
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alcCaptureSamples(long arg0, java.nio.ShortBuffer arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.ALC11.nalcCaptureSamples
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alcCaptureSamples(long arg0, java.nio.IntBuffer arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.ALC11.nalcCaptureSamples
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alcCaptureSamples(long arg0, java.nio.FloatBuffer arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.ALC11.nalcCaptureSamples
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alcCaptureSamples(long arg0, short[] arg1, int arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.openal.ALC.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPV
        // Доступ к полям: org.lwjgl.openal.ALCCapabilities.alcCaptureSamples, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alcCaptureSamples(long arg0, int[] arg1, int arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.openal.ALC.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPV
        // Доступ к полям: org.lwjgl.openal.ALCCapabilities.alcCaptureSamples, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alcCaptureSamples(long arg0, float[] arg1, int arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.openal.ALC.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPV
        // Доступ к полям: org.lwjgl.openal.ALCCapabilities.alcCaptureSamples, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
