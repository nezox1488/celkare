package com.google.common.hash;

// Декомпилировано с демаппингом из: com/google/common/hash/FarmHashFingerprint64.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class FarmHashFingerprint64 extends com.google.common.hash.AbstractNonStreamingHashFunction {

    // ========== ПОЛЯ ==========
    private static final long K0 = -4348849565147123417;
    private static final long K1 = -5435081209227447693;
    private static final long K2 = -7286425919675154353;

    // ========== МЕТОДЫ ==========

    FarmHashFingerprint64() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.hash.AbstractNonStreamingHashFunction.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.hash.HashCode hashBytes(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.base.Preconditions.checkPositionIndexes, com.google.common.hash.FarmHashFingerprint64.fingerprint, com.google.common.hash.HashCode.fromLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int bits() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Hashing.farmHashFingerprint64(..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static long fingerprint(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 32
        // Вызовы методов: com.google.common.hash.FarmHashFingerprint64.hashLength0to16, com.google.common.hash.FarmHashFingerprint64.hashLength17to32, com.google.common.hash.FarmHashFingerprint64.hashLength33To64, com.google.common.hash.FarmHashFingerprint64.hashLength65Plus
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long shiftMix(long arg0) {
        // Байткод инструкций: 6
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long hashLength16(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 30
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static void weakHashLength32WithSeeds(byte[] arg0, int arg1, long arg2, long arg3, long[] arg4) {
        // Байткод инструкций: 63
        // Вызовы методов: com.google.common.hash.LittleEndianByteArray.load64, java.lang.Long.rotateRight и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static long hashLength0to16(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 139
        // Числовые константы: -7286425919675154353, -7286425919675154353, -7286425919675154353, 4294967295, 4294967295 и еще 4
        // Вызовы методов: com.google.common.hash.LittleEndianByteArray.load64, java.lang.Long.rotateRight, com.google.common.hash.FarmHashFingerprint64.hashLength16, com.google.common.hash.LittleEndianByteArray.load32, com.google.common.hash.FarmHashFingerprint64.shiftMix и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long hashLength17to32(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 62
        // Числовые константы: -7286425919675154353, -5435081209227447693, -7286425919675154353, -7286425919675154353
        // Вызовы методов: com.google.common.hash.LittleEndianByteArray.load64, java.lang.Long.rotateRight, com.google.common.hash.FarmHashFingerprint64.hashLength16 и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long hashLength33To64(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 125
        // Числовые константы: -7286425919675154353, -7286425919675154353, -7286425919675154353, -7286425919675154353
        // Вызовы методов: com.google.common.hash.LittleEndianByteArray.load64, java.lang.Long.rotateRight, com.google.common.hash.FarmHashFingerprint64.hashLength16 и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long hashLength65Plus(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 320
        // Числовые константы: 81, 2480279821605975764, -7286425919675154353, 113, -7286425919675154353 и еще 10
        // Вызовы методов: com.google.common.hash.FarmHashFingerprint64.shiftMix, com.google.common.hash.LittleEndianByteArray.load64, java.lang.Long.rotateRight, com.google.common.hash.FarmHashFingerprint64.weakHashLength32WithSeeds, com.google.common.hash.FarmHashFingerprint64.hashLength16 и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
