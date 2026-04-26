package org.lwjgl.openal;

// Декомпилировано с демаппингом из: org/lwjgl/openal/AL10.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class AL10 {

    // ========== ПОЛЯ ==========
    public static final int AL_INVALID = -1;
    public static final int AL_NONE = 0;
    public static final int AL_FALSE = 0;
    public static final int AL_TRUE = 1;
    public static final int AL_NO_ERROR = 0;
    public static final int AL_INVALID_NAME = 40961;
    public static final int AL_INVALID_ENUM = 40962;
    public static final int AL_INVALID_VALUE = 40963;
    public static final int AL_INVALID_OPERATION = 40964;
    public static final int AL_OUT_OF_MEMORY = 40965;
    public static final int AL_DOPPLER_FACTOR = 49152;
    public static final int AL_DISTANCE_MODEL = 53248;
    public static final int AL_VENDOR = 45057;
    public static final int AL_VERSION = 45058;
    public static final int AL_RENDERER = 45059;
    public static final int AL_EXTENSIONS = 45060;
    public static final int AL_INVERSE_DISTANCE = 53249;
    public static final int AL_INVERSE_DISTANCE_CLAMPED = 53250;
    public static final int AL_SOURCE_ABSOLUTE = 513;
    public static final int AL_SOURCE_RELATIVE = 514;
    public static final int AL_POSITION = 4100;
    public static final int AL_VELOCITY = 4102;
    public static final int AL_GAIN = 4106;
    public static final int AL_CONE_INNER_ANGLE = 4097;
    public static final int AL_CONE_OUTER_ANGLE = 4098;
    public static final int AL_PITCH = 4099;
    public static final int AL_DIRECTION = 4101;
    public static final int AL_LOOPING = 4103;
    public static final int AL_BUFFER = 4105;
    public static final int AL_SOURCE_STATE = 4112;
    public static final int AL_CONE_OUTER_GAIN = 4130;
    public static final int AL_SOURCE_TYPE = 4135;
    public static final int AL_INITIAL = 4113;
    public static final int AL_PLAYING = 4114;
    public static final int AL_PAUSED = 4115;
    public static final int AL_STOPPED = 4116;
    public static final int AL_ORIENTATION = 4111;
    public static final int AL_BUFFERS_QUEUED = 4117;
    public static final int AL_BUFFERS_PROCESSED = 4118;
    public static final int AL_MIN_GAIN = 4109;
    public static final int AL_MAX_GAIN = 4110;
    public static final int AL_REFERENCE_DISTANCE = 4128;
    public static final int AL_ROLLOFF_FACTOR = 4129;
    public static final int AL_MAX_DISTANCE = 4131;
    public static final int AL_FREQUENCY = 8193;
    public static final int AL_BITS = 8194;
    public static final int AL_CHANNELS = 8195;
    public static final int AL_SIZE = 8196;
    public static final int AL_FORMAT_MONO8 = 4352;
    public static final int AL_FORMAT_MONO16 = 4353;
    public static final int AL_FORMAT_STEREO8 = 4354;
    public static final int AL_FORMAT_STEREO16 = 4355;
    public static final int AL_UNUSED = 8208;
    public static final int AL_PENDING = 8209;
    public static final int AL_PROCESSED = 8210;

    // ========== МЕТОДЫ ==========

    protected AL10() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.openal.ALCapabilities arg0) {
        // Байткод инструкций: 279
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions и другие...
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetError, org.lwjgl.openal.ALCapabilities.alEnable, org.lwjgl.openal.ALCapabilities.alDisable, org.lwjgl.openal.ALCapabilities.alIsEnabled, org.lwjgl.openal.ALCapabilities.alGetBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int alGetError() {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokeI
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetError
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void alEnable(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokeV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alEnable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alDisable(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokeV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alDisable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean alIsEnabled(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokeZ
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alIsEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean alGetBoolean(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokeZ
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int alGetInteger(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokeI
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetInteger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static float alGetFloat(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokeF
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static double alGetDouble(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokeD
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static void nalGetBooleanv(int arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetBooleanv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetBooleanv(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.AL10.nalGetBooleanv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nalGetIntegerv(int arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetIntegerv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetIntegerv(int arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.AL10.nalGetIntegerv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nalGetFloatv(int arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetFloatv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetFloatv(int arg0, java.nio.FloatBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.AL10.nalGetFloatv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nalGetDoublev(int arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetDoublev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetDoublev(int arg0, java.nio.DoubleBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.AL10.nalGetDoublev
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long nalGetString(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokeP
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.lang.String alGetString(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.openal.AL10.nalGetString, org.lwjgl.system.MemoryUtil.memUTF8Safe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void alDistanceModel(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokeV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alDistanceModel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alDopplerFactor(float arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokeV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alDopplerFactor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alDopplerVelocity(float arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokeV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alDopplerVelocity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alListenerf(int arg0, float arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokeV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alListenerf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alListeneri(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokeV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alListeneri
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alListener3f(int arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokeV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alListener3f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nalListenerfv(int arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alListenerfv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alListenerfv(int arg0, java.nio.FloatBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.AL10.nalListenerfv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nalGetListenerf(int arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetListenerf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetListenerf(int arg0, java.nio.FloatBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.AL10.nalGetListenerf
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static float alGetListenerf(int arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocFloat, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.AL10.nalGetListenerf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static void nalGetListeneri(int arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetListeneri
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetListeneri(int arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.AL10.nalGetListeneri
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int alGetListeneri(int arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.AL10.nalGetListeneri
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void nalGetListener3f(int arg0, long arg1, long arg2, long arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokePPPV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetListener3f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetListener3f(int arg0, java.nio.FloatBuffer arg1, java.nio.FloatBuffer arg2, java.nio.FloatBuffer arg3) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.AL10.nalGetListener3f
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nalGetListenerfv(int arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetListenerfv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetListenerfv(int arg0, java.nio.FloatBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.AL10.nalGetListenerfv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nalGenSources(int arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGenSources
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGenSources(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.AL10.nalGenSources
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int alGenSources() {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.AL10.nalGenSources
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void nalDeleteSources(int arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alDeleteSources
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alDeleteSources(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.AL10.nalDeleteSources
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alDeleteSources(int arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.ints, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.AL10.nalDeleteSources
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean alIsSource(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokeZ
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alIsSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void alSourcef(int arg0, int arg1, float arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokeV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alSourcef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alSource3f(int arg0, int arg1, float arg2, float arg3, float arg4) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokeV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alSource3f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nalSourcefv(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alSourcefv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alSourcefv(int arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.AL10.nalSourcefv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alSourcei(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokeV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alSourcei
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nalGetSourcef(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetSourcef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetSourcef(int arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.AL10.nalGetSourcef
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static float alGetSourcef(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocFloat, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.AL10.nalGetSourcef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static void nalGetSource3f(int arg0, int arg1, long arg2, long arg3, long arg4) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokePPPV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetSource3f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetSource3f(int arg0, int arg1, java.nio.FloatBuffer arg2, java.nio.FloatBuffer arg3, java.nio.FloatBuffer arg4) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.AL10.nalGetSource3f
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nalGetSourcefv(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetSourcefv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetSourcefv(int arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.AL10.nalGetSourcefv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nalGetSourcei(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetSourcei
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetSourcei(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.AL10.nalGetSourcei
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int alGetSourcei(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.AL10.nalGetSourcei
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void nalGetSourceiv(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetSourceiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetSourceiv(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.AL10.nalGetSourceiv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nalSourceQueueBuffers(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alSourceQueueBuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alSourceQueueBuffers(int arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.AL10.nalSourceQueueBuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alSourceQueueBuffers(int arg0, int arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.ints, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.AL10.nalSourceQueueBuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nalSourceUnqueueBuffers(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alSourceUnqueueBuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alSourceUnqueueBuffers(int arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.AL10.nalSourceUnqueueBuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int alSourceUnqueueBuffers(int arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.AL10.nalSourceUnqueueBuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void alSourcePlay(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokeV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alSourcePlay
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alSourcePause(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokeV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alSourcePause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alSourceStop(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokeV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alSourceStop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alSourceRewind(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokeV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alSourceRewind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nalSourcePlayv(int arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alSourcePlayv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alSourcePlayv(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.AL10.nalSourcePlayv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nalSourcePausev(int arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alSourcePausev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alSourcePausev(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.AL10.nalSourcePausev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nalSourceStopv(int arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alSourceStopv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alSourceStopv(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.AL10.nalSourceStopv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nalSourceRewindv(int arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alSourceRewindv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alSourceRewindv(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.AL10.nalSourceRewindv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nalGenBuffers(int arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGenBuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGenBuffers(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.AL10.nalGenBuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int alGenBuffers() {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.AL10.nalGenBuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void nalDeleteBuffers(int arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alDeleteBuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alDeleteBuffers(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.AL10.nalDeleteBuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alDeleteBuffers(int arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.ints, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.AL10.nalDeleteBuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean alIsBuffer(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokeZ
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alIsBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void nalGetBufferf(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetBufferf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetBufferf(int arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.AL10.nalGetBufferf
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static float alGetBufferf(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocFloat, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.AL10.nalGetBufferf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static void nalGetBufferi(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetBufferi
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetBufferi(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.AL10.nalGetBufferi
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int alGetBufferi(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.AL10.nalGetBufferi
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void nalBufferData(int arg0, int arg1, long arg2, int arg3, int arg4) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alBufferData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alBufferData(int arg0, int arg1, java.nio.ByteBuffer arg2, int arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.remaining, org.lwjgl.openal.AL10.nalBufferData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alBufferData(int arg0, int arg1, java.nio.ShortBuffer arg2, int arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, java.nio.ShortBuffer.remaining, org.lwjgl.openal.AL10.nalBufferData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alBufferData(int arg0, int arg1, java.nio.IntBuffer arg2, int arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, java.nio.IntBuffer.remaining, org.lwjgl.openal.AL10.nalBufferData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alBufferData(int arg0, int arg1, java.nio.FloatBuffer arg2, int arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, java.nio.FloatBuffer.remaining, org.lwjgl.openal.AL10.nalBufferData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int nalGetEnumValue(long arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokePI
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetEnumValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int alGetEnumValue(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.AL10.nalGetEnumValue
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int alGetEnumValue(java.lang.CharSequence arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nASCII, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.openal.AL10.nalGetEnumValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long nalGetProcAddress(long arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetProcAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long alGetProcAddress(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.AL10.nalGetProcAddress
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long alGetProcAddress(java.lang.CharSequence arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nASCII, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.openal.AL10.nalGetProcAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static boolean nalIsExtensionPresent(long arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokePZ
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alIsExtensionPresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean alIsExtensionPresent(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.AL10.nalIsExtensionPresent
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean alIsExtensionPresent(java.lang.CharSequence arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nASCII, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.openal.AL10.nalIsExtensionPresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void alGetIntegerv(int arg0, int[] arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetIntegerv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetFloatv(int arg0, float[] arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetFloatv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetDoublev(int arg0, double[] arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetDoublev, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alListenerfv(int arg0, float[] arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alListenerfv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetListenerf(int arg0, float[] arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetListenerf, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetListeneri(int arg0, int[] arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetListeneri, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetListener3f(int arg0, float[] arg1, float[] arg2, float[] arg3) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPPV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetListener3f, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetListenerfv(int arg0, float[] arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetListenerfv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGenSources(int[] arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGenSources
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alDeleteSources(int[] arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alDeleteSources
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alSourcefv(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alSourcefv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetSourcef(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetSourcef, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetSource3f(int arg0, int arg1, float[] arg2, float[] arg3, float[] arg4) {
        // Байткод инструкций: 23
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPPV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetSource3f, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetSourcefv(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetSourcefv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetSourcei(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetSourcei, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetSourceiv(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetSourceiv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alSourceQueueBuffers(int arg0, int[] arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alSourceQueueBuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alSourceUnqueueBuffers(int arg0, int[] arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alSourceUnqueueBuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alSourcePlayv(int[] arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alSourcePlayv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alSourcePausev(int[] arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alSourcePausev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alSourceStopv(int[] arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alSourceStopv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alSourceRewindv(int[] arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alSourceRewindv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGenBuffers(int[] arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGenBuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alDeleteBuffers(int[] arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alDeleteBuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetBufferf(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetBufferf, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetBufferi(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetBufferi, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alBufferData(int arg0, int arg1, short[] arg2, int arg3) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alBufferData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alBufferData(int arg0, int arg1, int[] arg2, int arg3) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alBufferData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alBufferData(int arg0, int arg1, float[] arg2, int arg3) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alBufferData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
