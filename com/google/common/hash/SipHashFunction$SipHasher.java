package com.google.common.hash;

// Декомпилировано с демаппингом из: com/google/common/hash/SipHashFunction$SipHasher.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class SipHashFunction$SipHasher extends com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher {

    // ========== ПОЛЯ ==========
    private static final int CHUNK_SIZE = 8;
    private final int field10;
    private final int field34;
    private long field35;
    private long field36;
    private long field37;
    private long field38;
    private long config6;
    private long finalM;

    // ========== МЕТОДЫ ==========

    SipHashFunction$SipHasher(int arg0, int arg1, long arg2, long arg3) {
        // Байткод инструкций: 52
        // Числовые константы: 8317987319222330741, 7237128888997146477, 7816392313619706465, 8387220255154660723
        // Вызовы методов: com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher.<init> и другие...
        // Доступ к полям: com.google.common.hash.SipHashFunction$SipHasher.v0, com.google.common.hash.SipHashFunction$SipHasher.v1, com.google.common.hash.SipHashFunction$SipHasher.v2, com.google.common.hash.SipHashFunction$SipHasher.v3, com.google.common.hash.SipHashFunction$SipHasher.b
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void process(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 11
        // Числовые константы: 8
        // Вызовы методов: java.nio.ByteBuffer.getLong, com.google.common.hash.SipHashFunction$SipHasher.processM
        // Доступ к полям: com.google.common.hash.SipHashFunction$SipHasher.b
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void processRemaining(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 30
        // Числовые константы: 255
        // Вызовы методов: java.nio.ByteBuffer.remaining, java.nio.ByteBuffer.hasRemaining, java.nio.ByteBuffer.get
        // Доступ к полям: com.google.common.hash.SipHashFunction$SipHasher.b, com.google.common.hash.SipHashFunction$SipHasher.finalM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.hash.HashCode makeHash() {
        // Байткод инструкций: 36
        // Числовые константы: 255
        // Вызовы методов: com.google.common.hash.SipHashFunction$SipHasher.processM, com.google.common.hash.SipHashFunction$SipHasher.sipRound, com.google.common.hash.HashCode.fromLong
        // Доступ к полям: com.google.common.hash.SipHashFunction$SipHasher.finalM, com.google.common.hash.SipHashFunction$SipHasher.b, com.google.common.hash.SipHashFunction$SipHasher.v2, com.google.common.hash.SipHashFunction$SipHasher.d, com.google.common.hash.SipHashFunction$SipHasher.v0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void processM(long arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.hash.SipHashFunction$SipHasher.sipRound
        // Доступ к полям: com.google.common.hash.SipHashFunction$SipHasher.v3, com.google.common.hash.SipHashFunction$SipHasher.c, com.google.common.hash.SipHashFunction$SipHasher.v0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void sipRound(int arg0) {
        // Байткод инструкций: 102
        // Вызовы методов: java.lang.Long.rotateLeft и другие...
        // Доступ к полям: com.google.common.hash.SipHashFunction$SipHasher.v0, com.google.common.hash.SipHashFunction$SipHasher.v1, com.google.common.hash.SipHashFunction$SipHasher.v2, com.google.common.hash.SipHashFunction$SipHasher.v3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
