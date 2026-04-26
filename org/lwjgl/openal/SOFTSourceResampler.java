package org.lwjgl.openal;

// Декомпилировано с демаппингом из: org/lwjgl/openal/SOFTSourceResampler.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class SOFTSourceResampler {

    // ========== ПОЛЯ ==========
    public static final int AL_NUM_RESAMPLERS_SOFT = 4624;
    public static final int AL_DEFAULT_RESAMPLER_SOFT = 4625;
    public static final int AL_SOURCE_RESAMPLER_SOFT = 4626;
    public static final int AL_RESAMPLER_NAME_SOFT = 4627;

    // ========== МЕТОДЫ ==========

    protected SOFTSourceResampler() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.openal.ALCapabilities arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetStringiSOFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static long nalGetStringiSOFT(int arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokeP
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetStringiSOFT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.lang.String alGetStringiSOFT(int arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.openal.SOFTSourceResampler.nalGetStringiSOFT, org.lwjgl.system.MemoryUtil.memUTF8Safe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
