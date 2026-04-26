package org.lwjgl.openal;

// Декомпилировано с демаппингом из: org/lwjgl/openal/SOFTHRTF.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class SOFTHRTF {

    // ========== ПОЛЯ ==========
    public static final int ALC_HRTF_SOFT = 6546;
    public static final int ALC_HRTF_ID_SOFT = 6550;
    public static final int ALC_DONT_CARE_SOFT = 2;
    public static final int ALC_HRTF_STATUS_SOFT = 6547;
    public static final int ALC_NUM_HRTF_SPECIFIERS_SOFT = 6548;
    public static final int ALC_HRTF_SPECIFIER_SOFT = 6549;
    public static final int ALC_HRTF_DISABLED_SOFT = 0;
    public static final int ALC_HRTF_ENABLED_SOFT = 1;
    public static final int ALC_HRTF_DENIED_SOFT = 2;
    public static final int ALC_HRTF_REQUIRED_SOFT = 3;
    public static final int ALC_HRTF_HEADPHONES_DETECTED_SOFT = 4;
    public static final int ALC_HRTF_UNSUPPORTED_FORMAT_SOFT = 5;

    // ========== МЕТОДЫ ==========

    protected SOFTHRTF() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.openal.ALCCapabilities arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.openal.ALCCapabilities.alcGetStringiSOFT, org.lwjgl.openal.ALCCapabilities.alcResetDeviceSOFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static long nalcGetStringiSOFT(long arg0, int arg1, int arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.openal.ALC.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.openal.ALCCapabilities.alcGetStringiSOFT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.lang.String alcGetStringiSOFT(long arg0, int arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.openal.SOFTHRTF.nalcGetStringiSOFT, org.lwjgl.system.MemoryUtil.memUTF8Safe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean nalcResetDeviceSOFT(long arg0, long arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.openal.ALC.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPZ
        // Доступ к полям: org.lwjgl.openal.ALCCapabilities.alcResetDeviceSOFT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean alcResetDeviceSOFT(long arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.Checks.checkNTSafe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.openal.SOFTHRTF.nalcResetDeviceSOFT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean alcResetDeviceSOFT(long arg0, int[] arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.openal.ALC.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.checkNTSafe, org.lwjgl.system.JNI.invokePPZ
        // Доступ к полям: org.lwjgl.openal.ALCCapabilities.alcResetDeviceSOFT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
