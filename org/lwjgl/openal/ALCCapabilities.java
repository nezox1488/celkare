package org.lwjgl.openal;

// Декомпилировано с демаппингом из: org/lwjgl/openal/ALCCapabilities.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class ALCCapabilities {

    // ========== ПОЛЯ ==========
    public final long alcOpenDevice;
    public final long alcCloseDevice;
    public final long alcCreateContext;
    public final long alcMakeContextCurrent;
    public final long alcProcessContext;
    public final long alcSuspendContext;
    public final long alcDestroyContext;
    public final long alcGetCurrentContext;
    public final long alcGetContextsDevice;
    public final long alcIsExtensionPresent;
    public final long alcGetProcAddress;
    public final long alcGetEnumValue;
    public final long alcGetError;
    public final long alcGetString;
    public final long alcGetIntegerv;
    public final long alcCaptureOpenDevice;
    public final long alcCaptureCloseDevice;
    public final long alcCaptureStart;
    public final long alcCaptureStop;
    public final long alcCaptureSamples;
    public final long alcSetThreadContext;
    public final long alcGetThreadContext;
    public final long alcGetInteger64vSOFT;
    public final long alcGetStringiSOFT;
    public final long alcResetDeviceSOFT;
    public final long alcLoopbackOpenDeviceSOFT;
    public final long alcIsRenderFormatSupportedSOFT;
    public final long alcRenderSamplesSOFT;
    public final long alcDevicePauseSOFT;
    public final long alcDeviceResumeSOFT;
    public final boolean OpenALC10;
    public final boolean OpenALC11;
    public final boolean ALC_ENUMERATE_ALL_EXT;
    public final boolean ALC_ENUMERATION_EXT;
    public final boolean ALC_EXT_CAPTURE;
    public final boolean ALC_EXT_DEDICATED;
    public final boolean ALC_EXT_DEFAULT_FILTER_ORDER;
    public final boolean ALC_EXT_disconnect;
    public final boolean ALC_EXT_EFX;
    public final boolean ALC_EXT_thread_local_context;
    public final boolean ALC_LOKI_audio_channel;
    public final boolean ALC_SOFT_device_clock;
    public final boolean ALC_SOFT_HRTF;
    public final boolean ALC_SOFT_loopback;
    public final boolean ALC_SOFT_output_limiter;
    public final boolean ALC_SOFT_pause_device;

    // ========== МЕТОДЫ ==========

    ALCCapabilities(org.lwjgl.system.FunctionProviderLocal arg0, long arg1, java.util.Set arg2) {
        // Байткод инструкций: 331
        // Строковые константы: "alcOpenDevice", "alcCloseDevice", "alcCreateContext" и еще 51
        // Вызовы методов: java.lang.Object.<init>, org.lwjgl.system.FunctionProviderLocal.getFunctionAddress, java.util.Set.contains, org.lwjgl.openal.ALC10.isAvailable, org.lwjgl.openal.ALCCapabilities.checkExtension и другие...
        // Доступ к полям: org.lwjgl.openal.ALCCapabilities.alcOpenDevice, org.lwjgl.openal.ALCCapabilities.alcCloseDevice, org.lwjgl.openal.ALCCapabilities.alcCreateContext, org.lwjgl.openal.ALCCapabilities.alcMakeContextCurrent, org.lwjgl.openal.ALCCapabilities.alcProcessContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean checkExtension(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "[ALC] ", " was reported as available but..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.lwjgl.system.APIUtil.apiLog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
