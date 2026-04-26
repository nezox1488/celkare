package org.lwjgl.openal;

// Декомпилировано с демаппингом из: org/lwjgl/openal/ALC10.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ALC10 {

    // ========== ПОЛЯ ==========
    public static final int ALC_INVALID = -1;
    public static final int ALC_FALSE = 0;
    public static final int ALC_TRUE = 1;
    public static final int ALC_FREQUENCY = 4103;
    public static final int ALC_REFRESH = 4104;
    public static final int ALC_SYNC = 4105;
    public static final int ALC_NO_ERROR = 0;
    public static final int ALC_INVALID_DEVICE = 40961;
    public static final int ALC_INVALID_CONTEXT = 40962;
    public static final int ALC_INVALID_ENUM = 40963;
    public static final int ALC_INVALID_VALUE = 40964;
    public static final int ALC_OUT_OF_MEMORY = 40965;
    public static final int ALC_DEFAULT_DEVICE_SPECIFIER = 4100;
    public static final int ALC_DEVICE_SPECIFIER = 4101;
    public static final int ALC_EXTENSIONS = 4102;
    public static final int ALC_MAJOR_VERSION = 4096;
    public static final int ALC_MINOR_VERSION = 4097;
    public static final int ALC_ATTRIBUTES_SIZE = 4098;
    public static final int ALC_ALL_ATTRIBUTES = 4099;

    // ========== МЕТОДЫ ==========

    protected ALC10() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.openal.ALCCapabilities arg0) {
        // Байткод инструкций: 79
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions и другие...
        // Доступ к полям: org.lwjgl.openal.ALCCapabilities.alcOpenDevice, org.lwjgl.openal.ALCCapabilities.alcCloseDevice, org.lwjgl.openal.ALCCapabilities.alcCreateContext, org.lwjgl.openal.ALCCapabilities.alcMakeContextCurrent, org.lwjgl.openal.ALCCapabilities.alcProcessContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static long nalcOpenDevice(long arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.openal.ALC.getICD, org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.openal.ALCCapabilities.alcOpenDevice
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long alcOpenDevice(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1Safe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.openal.ALC10.nalcOpenDevice
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long alcOpenDevice(java.lang.CharSequence arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8Safe, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.openal.ALC10.nalcOpenDevice
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static boolean alcCloseDevice(long arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.openal.ALC.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePZ
        // Доступ к полям: org.lwjgl.openal.ALCCapabilities.alcCloseDevice, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static long nalcCreateContext(long arg0, long arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.openal.ALC.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPP
        // Доступ к полям: org.lwjgl.openal.ALCCapabilities.alcCreateContext, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long alcCreateContext(long arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.Checks.checkNTSafe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.openal.ALC10.nalcCreateContext
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static boolean alcMakeContextCurrent(long arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.openal.ALC.getICD, org.lwjgl.system.JNI.invokePZ
        // Доступ к полям: org.lwjgl.openal.ALCCapabilities.alcMakeContextCurrent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void alcProcessContext(long arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.openal.ALC.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCCapabilities.alcProcessContext, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alcSuspendContext(long arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.openal.ALC.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCCapabilities.alcSuspendContext, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alcDestroyContext(long arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.openal.ALC.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCCapabilities.alcDestroyContext, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long alcGetCurrentContext() {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.openal.ALC.getICD, org.lwjgl.system.JNI.invokeP
        // Доступ к полям: org.lwjgl.openal.ALCCapabilities.alcGetCurrentContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long alcGetContextsDevice(long arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.openal.ALC.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.openal.ALCCapabilities.alcGetContextsDevice, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static boolean nalcIsExtensionPresent(long arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.openal.ALC.getICD, org.lwjgl.system.JNI.invokePPZ
        // Доступ к полям: org.lwjgl.openal.ALCCapabilities.alcIsExtensionPresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean alcIsExtensionPresent(long arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.ALC10.nalcIsExtensionPresent
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean alcIsExtensionPresent(long arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nASCII, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.openal.ALC10.nalcIsExtensionPresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static long nalcGetProcAddress(long arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.openal.ALC.getICD, org.lwjgl.system.JNI.invokePPP
        // Доступ к полям: org.lwjgl.openal.ALCCapabilities.alcGetProcAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long alcGetProcAddress(long arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.ALC10.nalcGetProcAddress
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long alcGetProcAddress(long arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nASCII, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.openal.ALC10.nalcGetProcAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static int nalcGetEnumValue(long arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.openal.ALC.getICD, org.lwjgl.system.JNI.invokePPI
        // Доступ к полям: org.lwjgl.openal.ALCCapabilities.alcGetEnumValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int alcGetEnumValue(long arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.ALC10.nalcGetEnumValue
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int alcGetEnumValue(long arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nASCII, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.openal.ALC10.nalcGetEnumValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int alcGetError(long arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.openal.ALC.getICD, org.lwjgl.system.JNI.invokePI
        // Доступ к полям: org.lwjgl.openal.ALCCapabilities.alcGetError
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long nalcGetString(long arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.openal.ALC.getICD, org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.openal.ALCCapabilities.alcGetString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.lang.String alcGetString(long arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.openal.ALC10.nalcGetString, org.lwjgl.system.MemoryUtil.memUTF8Safe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void nalcGetIntegerv(long arg0, int arg1, int arg2, long arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.openal.ALC.getICD, org.lwjgl.system.JNI.invokePPV
        // Доступ к полям: org.lwjgl.openal.ALCCapabilities.alcGetIntegerv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alcGetIntegerv(long arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.ALC10.nalcGetIntegerv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int alcGetInteger(long arg0, int arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.ALC10.nalcGetIntegerv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long alcCreateContext(long arg0, int[] arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.openal.ALC.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.checkNTSafe, org.lwjgl.system.JNI.invokePPP
        // Доступ к полям: org.lwjgl.openal.ALCCapabilities.alcCreateContext, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void alcGetIntegerv(long arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.openal.ALC.getICD, org.lwjgl.system.JNI.invokePPV
        // Доступ к полям: org.lwjgl.openal.ALCCapabilities.alcGetIntegerv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
