package org.lwjgl.system.jni;

// Декомпилировано с демаппингом из: org/lwjgl/system/jni/JNINativeInterface.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class JNINativeInterface {

    // ========== ПОЛЯ ==========
    public static final int JNI_VERSION_1_1 = 65537;
    public static final int JNI_VERSION_1_2 = 65538;
    public static final int JNI_VERSION_1_4 = 65540;
    public static final int JNI_VERSION_1_6 = 65542;
    public static final int JNI_VERSION_1_8 = 65544;
    public static final int JNI_VERSION_9 = 589824;
    public static final int JNI_VERSION_10 = 655360;
    public static final int JNIInvalidRefType = 0;
    public static final int JNILocalRefType = 1;
    public static final int JNIGlobalRefType = 2;
    public static final int JNIWeakGlobalRefType = 3;
    public static final int JNI_FALSE = 0;
    public static final int JNI_TRUE = 1;
    public static final int JNI_OK = 0;
    public static final int JNI_ERR = -1;
    public static final int JNI_EDETACHED = -2;
    public static final int JNI_EVERSION = -3;
    public static final int JNI_ENOMEM = -4;
    public static final int JNI_EEXIST = -5;
    public static final int JNI_EINVAL = -6;
    public static final int JNI_COMMIT = 1;
    public static final int JNI_ABORT = 2;

    // ========== МЕТОДЫ ==========

    protected JNINativeInterface() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native int GetVersion();

    public static native long FromReflectedMethod(java.lang.reflect.Method arg0);

    public static native long FromReflectedField(java.lang.reflect.Field arg0);

    public static native java.lang.reflect.Method nToReflectedMethod(java.lang.Class arg0, long arg1, boolean arg2);

    public static java.lang.reflect.Method ToReflectedMethod(java.lang.Class arg0, long arg1, boolean arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.jni.JNINativeInterface.nToReflectedMethod
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native java.lang.reflect.Field nToReflectedField(java.lang.Class arg0, long arg1, boolean arg2);

    public static java.lang.reflect.Field ToReflectedField(java.lang.Class arg0, long arg1, boolean arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.jni.JNINativeInterface.nToReflectedField
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native long NewGlobalRef(java.lang.Object arg0);

    public static native void nDeleteGlobalRef(long arg0);

    public static void DeleteGlobalRef(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.jni.JNINativeInterface.nDeleteGlobalRef
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native long nGetBooleanArrayElements(byte[] arg0, long arg1);

    public static java.nio.ByteBuffer GetBooleanArrayElements(byte[] arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.jni.JNINativeInterface.nGetBooleanArrayElements, org.lwjgl.system.MemoryUtil.memByteBufferSafe
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native void nReleaseBooleanArrayElements(byte[] arg0, long arg1, int arg2);

    public static void ReleaseBooleanArrayElements(byte[] arg0, java.nio.ByteBuffer arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.jni.JNINativeInterface.nReleaseBooleanArrayElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native long nGetByteArrayElements(byte[] arg0, long arg1);

    public static java.nio.ByteBuffer GetByteArrayElements(byte[] arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.jni.JNINativeInterface.nGetByteArrayElements, org.lwjgl.system.MemoryUtil.memByteBufferSafe
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native void nReleaseByteArrayElements(byte[] arg0, long arg1, int arg2);

    public static void ReleaseByteArrayElements(byte[] arg0, java.nio.ByteBuffer arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.jni.JNINativeInterface.nReleaseByteArrayElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native long nGetCharArrayElements(char[] arg0, long arg1);

    public static java.nio.ShortBuffer GetCharArrayElements(char[] arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.jni.JNINativeInterface.nGetCharArrayElements, org.lwjgl.system.MemoryUtil.memShortBufferSafe
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native void nReleaseCharArrayElements(char[] arg0, long arg1, int arg2);

    public static void ReleaseCharArrayElements(char[] arg0, java.nio.ShortBuffer arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.jni.JNINativeInterface.nReleaseCharArrayElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native long nGetShortArrayElements(short[] arg0, long arg1);

    public static java.nio.ShortBuffer GetShortArrayElements(short[] arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.jni.JNINativeInterface.nGetShortArrayElements, org.lwjgl.system.MemoryUtil.memShortBufferSafe
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native void nReleaseShortArrayElements(short[] arg0, long arg1, int arg2);

    public static void ReleaseShortArrayElements(short[] arg0, java.nio.ShortBuffer arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.jni.JNINativeInterface.nReleaseShortArrayElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native long nGetIntArrayElements(int[] arg0, long arg1);

    public static java.nio.IntBuffer GetIntArrayElements(int[] arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.jni.JNINativeInterface.nGetIntArrayElements, org.lwjgl.system.MemoryUtil.memIntBufferSafe
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native void nReleaseIntArrayElements(int[] arg0, long arg1, int arg2);

    public static void ReleaseIntArrayElements(int[] arg0, java.nio.IntBuffer arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.jni.JNINativeInterface.nReleaseIntArrayElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native long nGetLongArrayElements(long[] arg0, long arg1);

    public static java.nio.LongBuffer GetLongArrayElements(long[] arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.jni.JNINativeInterface.nGetLongArrayElements, org.lwjgl.system.MemoryUtil.memLongBufferSafe
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native void nReleaseLongArrayElements(long[] arg0, long arg1, int arg2);

    public static void ReleaseLongArrayElements(long[] arg0, java.nio.LongBuffer arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.jni.JNINativeInterface.nReleaseLongArrayElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native long nGetFloatArrayElements(float[] arg0, long arg1);

    public static java.nio.FloatBuffer GetFloatArrayElements(float[] arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.jni.JNINativeInterface.nGetFloatArrayElements, org.lwjgl.system.MemoryUtil.memFloatBufferSafe
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native void nReleaseFloatArrayElements(float[] arg0, long arg1, int arg2);

    public static void ReleaseFloatArrayElements(float[] arg0, java.nio.FloatBuffer arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.jni.JNINativeInterface.nReleaseFloatArrayElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native long nGetDoubleArrayElements(double[] arg0, long arg1);

    public static java.nio.DoubleBuffer GetDoubleArrayElements(double[] arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.jni.JNINativeInterface.nGetDoubleArrayElements, org.lwjgl.system.MemoryUtil.memDoubleBufferSafe
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native void nReleaseDoubleArrayElements(double[] arg0, long arg1, int arg2);

    public static void ReleaseDoubleArrayElements(double[] arg0, java.nio.DoubleBuffer arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.jni.JNINativeInterface.nReleaseDoubleArrayElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nGetBooleanArrayRegion(byte[] arg0, int arg1, int arg2, long arg3);

    public static void GetBooleanArrayRegion(byte[] arg0, int arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.jni.JNINativeInterface.nGetBooleanArrayRegion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nSetBooleanArrayRegion(byte[] arg0, int arg1, int arg2, long arg3);

    public static void SetBooleanArrayRegion(byte[] arg0, int arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.jni.JNINativeInterface.nSetBooleanArrayRegion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nGetByteArrayRegion(byte[] arg0, int arg1, int arg2, long arg3);

    public static void GetByteArrayRegion(byte[] arg0, int arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.jni.JNINativeInterface.nGetByteArrayRegion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nSetByteArrayRegion(byte[] arg0, int arg1, int arg2, long arg3);

    public static void SetByteArrayRegion(byte[] arg0, int arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.jni.JNINativeInterface.nSetByteArrayRegion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nGetCharArrayRegion(char[] arg0, int arg1, int arg2, long arg3);

    public static void GetCharArrayRegion(char[] arg0, int arg1, java.nio.ShortBuffer arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.ShortBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.jni.JNINativeInterface.nGetCharArrayRegion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nSetCharArrayRegion(char[] arg0, int arg1, int arg2, long arg3);

    public static void SetCharArrayRegion(char[] arg0, int arg1, java.nio.ShortBuffer arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.ShortBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.jni.JNINativeInterface.nSetCharArrayRegion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nGetShortArrayRegion(short[] arg0, int arg1, int arg2, long arg3);

    public static void GetShortArrayRegion(short[] arg0, int arg1, java.nio.ShortBuffer arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.ShortBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.jni.JNINativeInterface.nGetShortArrayRegion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nSetShortArrayRegion(short[] arg0, int arg1, int arg2, long arg3);

    public static void SetShortArrayRegion(short[] arg0, int arg1, java.nio.ShortBuffer arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.ShortBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.jni.JNINativeInterface.nSetShortArrayRegion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nGetIntArrayRegion(int[] arg0, int arg1, int arg2, long arg3);

    public static void GetIntArrayRegion(int[] arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.jni.JNINativeInterface.nGetIntArrayRegion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nSetIntArrayRegion(int[] arg0, int arg1, int arg2, long arg3);

    public static void SetIntArrayRegion(int[] arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.jni.JNINativeInterface.nSetIntArrayRegion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nGetLongArrayRegion(long[] arg0, int arg1, int arg2, long arg3);

    public static void GetLongArrayRegion(long[] arg0, int arg1, java.nio.LongBuffer arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.LongBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.jni.JNINativeInterface.nGetLongArrayRegion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nSetLongArrayRegion(long[] arg0, int arg1, int arg2, long arg3);

    public static void SetLongArrayRegion(long[] arg0, int arg1, java.nio.LongBuffer arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.LongBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.jni.JNINativeInterface.nSetLongArrayRegion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nGetFloatArrayRegion(float[] arg0, int arg1, int arg2, long arg3);

    public static void GetFloatArrayRegion(float[] arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.jni.JNINativeInterface.nGetFloatArrayRegion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nSetFloatArrayRegion(float[] arg0, int arg1, int arg2, long arg3);

    public static void SetFloatArrayRegion(float[] arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.jni.JNINativeInterface.nSetFloatArrayRegion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nGetDoubleArrayRegion(double[] arg0, int arg1, int arg2, long arg3);

    public static void GetDoubleArrayRegion(double[] arg0, int arg1, java.nio.DoubleBuffer arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.DoubleBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.jni.JNINativeInterface.nGetDoubleArrayRegion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nSetDoubleArrayRegion(double[] arg0, int arg1, int arg2, long arg3);

    public static void SetDoubleArrayRegion(double[] arg0, int arg1, java.nio.DoubleBuffer arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.DoubleBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.jni.JNINativeInterface.nSetDoubleArrayRegion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native int nRegisterNatives(java.lang.Class arg0, long arg1, int arg2);

    public static int RegisterNatives(java.lang.Class arg0, org.lwjgl.system.jni.JNINativeMethod$Buffer arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.system.jni.JNINativeMethod$Buffer.address, org.lwjgl.system.jni.JNINativeMethod$Buffer.remaining, org.lwjgl.system.jni.JNINativeMethod.validate, org.lwjgl.system.jni.JNINativeInterface.nRegisterNatives
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native int UnregisterNatives(java.lang.Class arg0);

    public static native int nGetJavaVM(long arg0);

    public static int GetJavaVM(org.lwjgl.PointerBuffer arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.jni.JNINativeInterface.nGetJavaVM
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nGetStringRegion(java.lang.String arg0, int arg1, int arg2, long arg3);

    public static void GetStringRegion(java.lang.String arg0, int arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.jni.JNINativeInterface.nGetStringRegion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nGetStringUTFRegion(java.lang.String arg0, int arg1, int arg2, long arg3);

    public static void GetStringUTFRegion(java.lang.String arg0, int arg1, int arg2, java.nio.ByteBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.jni.JNINativeInterface.nGetStringUTFRegion
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native long NewWeakGlobalRef(java.lang.Object arg0);

    public static native void nDeleteWeakGlobalRef(long arg0);

    public static void DeleteWeakGlobalRef(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.jni.JNINativeInterface.nDeleteWeakGlobalRef
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native java.nio.ByteBuffer nNewDirectByteBuffer(long arg0, long arg1);

    public static java.nio.ByteBuffer NewDirectByteBuffer(long arg0, long arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.jni.JNINativeInterface.nNewDirectByteBuffer
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native long GetDirectBufferAddress(java.nio.Buffer arg0);

    public static native int GetObjectRefType(java.lang.Object arg0);

}
