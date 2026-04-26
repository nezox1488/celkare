package org.lwjgl.system;

// Декомпилировано с демаппингом из: org/lwjgl/system/Checks.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Checks {

    // ========== ПОЛЯ ==========
    public static final boolean CHECKS;
    public static final boolean DEBUG;
    public static final boolean DEBUG_FUNCTIONS;

    // ========== МЕТОДЫ ==========

    private Checks() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int lengthSafe(short[] arg0) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int lengthSafe(int[] arg0) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int lengthSafe(long[] arg0) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int lengthSafe(float[] arg0) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int lengthSafe(double[] arg0) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int remainingSafe(java.nio.Buffer arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.Buffer.remaining
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int remainingSafe(org.lwjgl.system.CustomBuffer arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.CustomBuffer.remaining
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean checkFunctions(long[] arg0) {
        // Байткод инструкций: 27
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static long check(long arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.NullPointerException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static void assertNT(boolean arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "Missing termination"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void checkNT(int[] arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.system.Checks.checkBuffer, org.lwjgl.system.Checks.assertNT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void checkNT(int[] arg0, int arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.system.Checks.checkBuffer, org.lwjgl.system.Checks.assertNT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void checkNT(long[] arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.system.Checks.checkBuffer, org.lwjgl.system.Checks.assertNT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void checkNT(float[] arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.system.Checks.checkBuffer, org.lwjgl.system.Checks.assertNT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void checkNT1(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.Checks.checkBuffer, java.nio.ByteBuffer.limit, java.nio.ByteBuffer.get, org.lwjgl.system.Checks.assertNT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void checkNT2(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.Checks.checkBuffer, java.nio.ByteBuffer.limit, java.nio.ByteBuffer.get, org.lwjgl.system.Checks.assertNT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void checkNT(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.Checks.checkBuffer, java.nio.IntBuffer.limit, java.nio.IntBuffer.get, org.lwjgl.system.Checks.assertNT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void checkNT(java.nio.IntBuffer arg0, int arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.Checks.checkBuffer, java.nio.IntBuffer.limit, java.nio.IntBuffer.get, org.lwjgl.system.Checks.assertNT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void checkNT(java.nio.LongBuffer arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.nio.LongBuffer.remaining, org.lwjgl.system.Checks.checkBuffer, java.nio.LongBuffer.limit, java.nio.LongBuffer.get, org.lwjgl.system.Checks.assertNT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void checkNT(java.nio.FloatBuffer arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.Checks.checkBuffer, java.nio.FloatBuffer.limit, java.nio.FloatBuffer.get, org.lwjgl.system.Checks.assertNT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void checkNT(org.lwjgl.PointerBuffer arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.PointerBuffer.remaining, org.lwjgl.system.Checks.checkBuffer, org.lwjgl.PointerBuffer.limit, org.lwjgl.PointerBuffer.get, org.lwjgl.system.Checks.assertNT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void checkNT(org.lwjgl.PointerBuffer arg0, long arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.PointerBuffer.remaining, org.lwjgl.system.Checks.checkBuffer, org.lwjgl.PointerBuffer.limit, org.lwjgl.PointerBuffer.get, org.lwjgl.system.Checks.assertNT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void checkNTSafe(int[] arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.system.Checks.checkBuffer, org.lwjgl.system.Checks.assertNT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void checkNTSafe(int[] arg0, int arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.system.Checks.checkBuffer, org.lwjgl.system.Checks.assertNT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void checkNTSafe(long[] arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: org.lwjgl.system.Checks.checkBuffer, org.lwjgl.system.Checks.assertNT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void checkNTSafe(float[] arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: org.lwjgl.system.Checks.checkBuffer, org.lwjgl.system.Checks.assertNT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void checkNT1Safe(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.Checks.checkBuffer, java.nio.ByteBuffer.limit, java.nio.ByteBuffer.get, org.lwjgl.system.Checks.assertNT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void checkNT2Safe(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.Checks.checkBuffer, java.nio.ByteBuffer.limit, java.nio.ByteBuffer.get, org.lwjgl.system.Checks.assertNT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void checkNTSafe(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.Checks.checkBuffer, java.nio.IntBuffer.limit, java.nio.IntBuffer.get, org.lwjgl.system.Checks.assertNT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void checkNTSafe(java.nio.IntBuffer arg0, int arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.Checks.checkBuffer, java.nio.IntBuffer.limit, java.nio.IntBuffer.get, org.lwjgl.system.Checks.assertNT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void checkNTSafe(java.nio.LongBuffer arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.nio.LongBuffer.remaining, org.lwjgl.system.Checks.checkBuffer, java.nio.LongBuffer.limit, java.nio.LongBuffer.get, org.lwjgl.system.Checks.assertNT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void checkNTSafe(java.nio.FloatBuffer arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.Checks.checkBuffer, java.nio.FloatBuffer.limit, java.nio.FloatBuffer.get, org.lwjgl.system.Checks.assertNT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void checkNTSafe(org.lwjgl.PointerBuffer arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: org.lwjgl.PointerBuffer.remaining, org.lwjgl.system.Checks.checkBuffer, org.lwjgl.PointerBuffer.limit, org.lwjgl.PointerBuffer.get, org.lwjgl.system.Checks.assertNT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void checkNTSafe(org.lwjgl.PointerBuffer arg0, long arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: org.lwjgl.PointerBuffer.remaining, org.lwjgl.system.Checks.checkBuffer, org.lwjgl.PointerBuffer.limit, org.lwjgl.PointerBuffer.get, org.lwjgl.system.Checks.assertNT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void checkBuffer(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.Checks.throwIAE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void check(byte[] arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.Checks.checkBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void check(short[] arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.Checks.checkBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void check(int[] arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.Checks.checkBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void check(long[] arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.Checks.checkBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void check(float[] arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.Checks.checkBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void check(double[] arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.Checks.checkBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void check(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.CharSequence.length, org.lwjgl.system.Checks.checkBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void check(java.nio.Buffer arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.nio.Buffer.remaining, org.lwjgl.system.Checks.checkBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void check(java.nio.Buffer arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.Buffer.remaining, org.lwjgl.system.Checks.checkBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void check(org.lwjgl.system.CustomBuffer arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.CustomBuffer.remaining, org.lwjgl.system.Checks.checkBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void check(org.lwjgl.system.CustomBuffer arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.CustomBuffer.remaining, org.lwjgl.system.Checks.checkBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void checkSafe(short[] arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.Checks.checkBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void checkSafe(int[] arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.Checks.checkBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void checkSafe(long[] arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.Checks.checkBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void checkSafe(float[] arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.Checks.checkBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void checkSafe(double[] arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.Checks.checkBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void checkSafe(java.nio.Buffer arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.Buffer.remaining, org.lwjgl.system.Checks.checkBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void checkSafe(java.nio.Buffer arg0, long arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.Buffer.remaining, org.lwjgl.system.Checks.checkBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void checkSafe(org.lwjgl.system.CustomBuffer arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.CustomBuffer.remaining, org.lwjgl.system.Checks.checkBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void checkSafe(org.lwjgl.system.CustomBuffer arg0, long arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.CustomBuffer.remaining, org.lwjgl.system.Checks.checkBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void check(java.lang.Object[] arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.Checks.checkBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void checkBufferGT(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.Checks.throwIAEGT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void checkGT(java.nio.Buffer arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.nio.Buffer.remaining, org.lwjgl.system.Checks.checkBufferGT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void checkGT(org.lwjgl.system.CustomBuffer arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.CustomBuffer.remaining, org.lwjgl.system.Checks.checkBufferGT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long check(int arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.CheckIntrinsics.checkIndex, java.lang.Integer.toUnsignedLong
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static void throwIAE(int arg0, int arg1) {
        // Байткод инструкций: 16
        // Строковые константы: "Number of remaining elements i...", ", must be at least "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void throwIAEGT(int arg0, int arg1) {
        // Байткод инструкций: 16
        // Строковые константы: "Number of remaining buffer ele...", ", must be at most "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
