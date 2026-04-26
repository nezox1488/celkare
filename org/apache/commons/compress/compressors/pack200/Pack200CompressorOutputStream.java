package org.apache.commons.compress.compressors.pack200;

// Декомпилировано с демаппингом из: org/apache/commons/compress/compressors/pack200/Pack200CompressorOutputStream.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class Pack200CompressorOutputStream extends org.apache.commons.compress.compressors.CompressorOutputStream {

    // ========== ПОЛЯ ==========
    private boolean finished;
    private final java.io.OutputStream originalOutput;
    private final org.apache.commons.compress.compressors.pack200.StreamBridge streamBridge;
    private final java.util.Map properties;

    // ========== МЕТОДЫ ==========

    public Pack200CompressorOutputStream(java.io.OutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.compressors.pack200.Pack200CompressorOutputStream.<init>
        // Доступ к полям: org.apache.commons.compress.compressors.pack200.Pack200Strategy.IN_MEMORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Pack200CompressorOutputStream(java.io.OutputStream arg0, org.apache.commons.compress.compressors.pack200.Pack200Strategy arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.compress.compressors.pack200.Pack200CompressorOutputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Pack200CompressorOutputStream(java.io.OutputStream arg0, java.util.Map arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.compress.compressors.pack200.Pack200CompressorOutputStream.<init>
        // Доступ к полям: org.apache.commons.compress.compressors.pack200.Pack200Strategy.IN_MEMORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Pack200CompressorOutputStream(java.io.OutputStream arg0, org.apache.commons.compress.compressors.pack200.Pack200Strategy arg1, java.util.Map arg2) throws java.io.IOException {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.commons.compress.compressors.CompressorOutputStream.<init>, org.apache.commons.compress.compressors.pack200.Pack200Strategy.newStreamBridge
        // Доступ к полям: org.apache.commons.compress.compressors.pack200.Pack200CompressorOutputStream.finished, org.apache.commons.compress.compressors.pack200.Pack200CompressorOutputStream.originalOutput, org.apache.commons.compress.compressors.pack200.Pack200CompressorOutputStream.streamBridge, org.apache.commons.compress.compressors.pack200.Pack200CompressorOutputStream.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(int arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.compressors.pack200.StreamBridge.write
        // Доступ к полям: org.apache.commons.compress.compressors.pack200.Pack200CompressorOutputStream.streamBridge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.compressors.pack200.StreamBridge.write
        // Доступ к полям: org.apache.commons.compress.compressors.pack200.Pack200CompressorOutputStream.streamBridge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.compress.compressors.pack200.StreamBridge.write
        // Доступ к полям: org.apache.commons.compress.compressors.pack200.Pack200CompressorOutputStream.streamBridge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: org.apache.commons.compress.compressors.pack200.Pack200CompressorOutputStream.finish, org.apache.commons.compress.compressors.pack200.StreamBridge.stop, java.io.OutputStream.close
        // Доступ к полям: org.apache.commons.compress.compressors.pack200.Pack200CompressorOutputStream.streamBridge, org.apache.commons.compress.compressors.pack200.Pack200CompressorOutputStream.originalOutput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void finish() throws java.io.IOException {
        // Байткод инструкций: 54
        // Вызовы методов: java.util.jar.Pack200.newPacker, java.util.jar.Pack200$Packer.properties, java.util.SortedMap.putAll, org.apache.commons.compress.compressors.pack200.StreamBridge.getInput, java.util.jar.JarInputStream.<init> и другие...
        // Доступ к полям: org.apache.commons.compress.compressors.pack200.Pack200CompressorOutputStream.finished, org.apache.commons.compress.compressors.pack200.Pack200CompressorOutputStream.properties, org.apache.commons.compress.compressors.pack200.Pack200CompressorOutputStream.streamBridge, org.apache.commons.compress.compressors.pack200.Pack200CompressorOutputStream.originalOutput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
