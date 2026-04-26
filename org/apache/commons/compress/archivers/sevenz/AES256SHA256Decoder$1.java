package org.apache.commons.compress.archivers.sevenz;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/sevenz/AES256SHA256Decoder$1.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class AES256SHA256Decoder$1 extends java.io.InputStream {

    // ========== ПОЛЯ ==========
    private boolean isInitialized;
    private javax.crypto.CipherInputStream cipherInputStream;
    final org.apache.commons.compress.archivers.sevenz.Coder val$coder;
    final byte[] val$passwordBytes;
    final java.io.InputStream val$in;
    final org.apache.commons.compress.archivers.sevenz.AES256SHA256Decoder this$0;

    // ========== МЕТОДЫ ==========

    AES256SHA256Decoder$1(org.apache.commons.compress.archivers.sevenz.AES256SHA256Decoder arg0, org.apache.commons.compress.archivers.sevenz.Coder arg1, byte[] arg2, java.io.InputStream arg3) {
        // Байткод инструкций: 21
        // Вызовы методов: java.io.InputStream.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.AES256SHA256Decoder$1.this$0, org.apache.commons.compress.archivers.sevenz.AES256SHA256Decoder$1.val$coder, org.apache.commons.compress.archivers.sevenz.AES256SHA256Decoder$1.val$passwordBytes, org.apache.commons.compress.archivers.sevenz.AES256SHA256Decoder$1.val$in, org.apache.commons.compress.archivers.sevenz.AES256SHA256Decoder$1.isInitialized
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private javax.crypto.CipherInputStream init() throws java.io.IOException {
        // Байткод инструкций: 245
        // Строковые константы: "Salt size + IV size too long", "Cannot read encrypted files wi...", "SHA-256" и еще 4
        // Вызовы методов: java.io.IOException.<init>, java.lang.System.arraycopy, java.lang.Math.min, java.security.MessageDigest.getInstance, java.io.IOException.initCause и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.AES256SHA256Decoder$1.isInitialized, org.apache.commons.compress.archivers.sevenz.AES256SHA256Decoder$1.cipherInputStream, org.apache.commons.compress.archivers.sevenz.AES256SHA256Decoder$1.val$coder, org.apache.commons.compress.archivers.sevenz.Coder.properties, org.apache.commons.compress.archivers.sevenz.AES256SHA256Decoder$1.val$passwordBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.compress.archivers.sevenz.AES256SHA256Decoder$1.init, javax.crypto.CipherInputStream.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.compress.archivers.sevenz.AES256SHA256Decoder$1.init, javax.crypto.CipherInputStream.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void close() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
