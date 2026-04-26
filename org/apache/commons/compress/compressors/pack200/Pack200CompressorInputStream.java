package org.apache.commons.compress.compressors.pack200;

// Декомпилировано с демаппингом из: org/apache/commons/compress/compressors/pack200/Pack200CompressorInputStream.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class Pack200CompressorInputStream extends org.apache.commons.compress.compressors.CompressorInputStream {

    // ========== ПОЛЯ ==========
    private final java.io.InputStream originalInput;
    private final org.apache.commons.compress.compressors.pack200.StreamBridge streamBridge;
    private static final byte[] CAFE_DOOD;
    private static final int SIG_LENGTH;

    // ========== МЕТОДЫ ==========

    public Pack200CompressorInputStream(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.compressors.pack200.Pack200CompressorInputStream.<init>
        // Доступ к полям: org.apache.commons.compress.compressors.pack200.Pack200Strategy.IN_MEMORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Pack200CompressorInputStream(java.io.InputStream arg0, org.apache.commons.compress.compressors.pack200.Pack200Strategy arg1) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.compress.compressors.pack200.Pack200CompressorInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Pack200CompressorInputStream(java.io.InputStream arg0, java.util.Map arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.compress.compressors.pack200.Pack200CompressorInputStream.<init>
        // Доступ к полям: org.apache.commons.compress.compressors.pack200.Pack200Strategy.IN_MEMORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Pack200CompressorInputStream(java.io.InputStream arg0, org.apache.commons.compress.compressors.pack200.Pack200Strategy arg1, java.util.Map arg2) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.compress.compressors.pack200.Pack200CompressorInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Pack200CompressorInputStream(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.compressors.pack200.Pack200CompressorInputStream.<init>
        // Доступ к полям: org.apache.commons.compress.compressors.pack200.Pack200Strategy.IN_MEMORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Pack200CompressorInputStream(java.io.File arg0, org.apache.commons.compress.compressors.pack200.Pack200Strategy arg1) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.compress.compressors.pack200.Pack200CompressorInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Pack200CompressorInputStream(java.io.File arg0, java.util.Map arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.compress.compressors.pack200.Pack200CompressorInputStream.<init>
        // Доступ к полям: org.apache.commons.compress.compressors.pack200.Pack200Strategy.IN_MEMORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Pack200CompressorInputStream(java.io.File arg0, org.apache.commons.compress.compressors.pack200.Pack200Strategy arg1, java.util.Map arg2) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.compress.compressors.pack200.Pack200CompressorInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private Pack200CompressorInputStream(java.io.InputStream arg0, java.io.File arg1, org.apache.commons.compress.compressors.pack200.Pack200Strategy arg2, java.util.Map arg3) throws java.io.IOException {
        // Байткод инструкций: 44
        // Вызовы методов: org.apache.commons.compress.compressors.CompressorInputStream.<init>, org.apache.commons.compress.compressors.pack200.Pack200Strategy.newStreamBridge, java.util.jar.JarOutputStream.<init>, java.util.jar.Pack200.newUnpacker, java.util.jar.Pack200$Unpacker.properties
        // Доступ к полям: org.apache.commons.compress.compressors.pack200.Pack200CompressorInputStream.originalInput, org.apache.commons.compress.compressors.pack200.Pack200CompressorInputStream.streamBridge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.compressors.pack200.StreamBridge.getInput, java.io.InputStream.read
        // Доступ к полям: org.apache.commons.compress.compressors.pack200.Pack200CompressorInputStream.streamBridge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.compress.compressors.pack200.StreamBridge.getInput, java.io.InputStream.read
        // Доступ к полям: org.apache.commons.compress.compressors.pack200.Pack200CompressorInputStream.streamBridge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.compress.compressors.pack200.StreamBridge.getInput, java.io.InputStream.read
        // Доступ к полям: org.apache.commons.compress.compressors.pack200.Pack200CompressorInputStream.streamBridge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int available() throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.compressors.pack200.StreamBridge.getInput, java.io.InputStream.available
        // Доступ к полям: org.apache.commons.compress.compressors.pack200.Pack200CompressorInputStream.streamBridge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean markSupported() {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.compress.compressors.pack200.StreamBridge.getInput, java.io.InputStream.markSupported
        // Доступ к полям: org.apache.commons.compress.compressors.pack200.Pack200CompressorInputStream.streamBridge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void mark(int arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.commons.compress.compressors.pack200.StreamBridge.getInput, java.io.InputStream.mark, java.lang.RuntimeException.<init>
        // Доступ к полям: org.apache.commons.compress.compressors.pack200.Pack200CompressorInputStream.streamBridge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void reset() throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.compressors.pack200.StreamBridge.getInput, java.io.InputStream.reset
        // Доступ к полям: org.apache.commons.compress.compressors.pack200.Pack200CompressorInputStream.streamBridge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long skip(long arg0) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.compress.compressors.pack200.StreamBridge.getInput, java.io.InputStream.skip
        // Доступ к полям: org.apache.commons.compress.compressors.pack200.Pack200CompressorInputStream.streamBridge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 26
        // Вызовы методов: org.apache.commons.compress.compressors.pack200.StreamBridge.stop, java.io.InputStream.close
        // Доступ к полям: org.apache.commons.compress.compressors.pack200.Pack200CompressorInputStream.streamBridge, org.apache.commons.compress.compressors.pack200.Pack200CompressorInputStream.originalInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean matches(byte[] arg0, int arg1) {
        // Байткод инструкций: 27
        // Доступ к полям: org.apache.commons.compress.compressors.pack200.Pack200CompressorInputStream.SIG_LENGTH, org.apache.commons.compress.compressors.pack200.Pack200CompressorInputStream.CAFE_DOOD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
