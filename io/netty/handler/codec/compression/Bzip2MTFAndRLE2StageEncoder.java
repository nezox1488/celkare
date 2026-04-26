package io.netty.handler.codec.compression;

// Декомпилировано с демаппингом из: io/netty/handler/codec/compression/Bzip2MTFAndRLE2StageEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class Bzip2MTFAndRLE2StageEncoder {

    // ========== ПОЛЯ ==========
    private final int[] bwtBlock;
    private final int bwtLength;
    private final boolean[] bwtValuesPresent;
    private final char[] mtfBlock;
    private int mtfLength;
    private final int[] mtfSymbolFrequencies;
    private int alphabetSize;

    // ========== МЕТОДЫ ==========

    Bzip2MTFAndRLE2StageEncoder(int[] arg0, int arg1, boolean[] arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2MTFAndRLE2StageEncoder.mtfSymbolFrequencies, io.netty.handler.codec.compression.Bzip2MTFAndRLE2StageEncoder.bwtBlock, io.netty.handler.codec.compression.Bzip2MTFAndRLE2StageEncoder.bwtLength, io.netty.handler.codec.compression.Bzip2MTFAndRLE2StageEncoder.bwtValuesPresent, io.netty.handler.codec.compression.Bzip2MTFAndRLE2StageEncoder.mtfBlock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void encode() {
        // Байткод инструкций: 211
        // Вызовы методов: io.netty.handler.codec.compression.Bzip2MoveToFrontTable.<init>, io.netty.handler.codec.compression.Bzip2MoveToFrontTable.valueToFront и другие...
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2MTFAndRLE2StageEncoder.bwtLength, io.netty.handler.codec.compression.Bzip2MTFAndRLE2StageEncoder.bwtValuesPresent, io.netty.handler.codec.compression.Bzip2MTFAndRLE2StageEncoder.bwtBlock, io.netty.handler.codec.compression.Bzip2MTFAndRLE2StageEncoder.mtfBlock, io.netty.handler.codec.compression.Bzip2MTFAndRLE2StageEncoder.mtfSymbolFrequencies
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    char[] mtfBlock() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2MTFAndRLE2StageEncoder.mtfBlock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int mtfLength() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2MTFAndRLE2StageEncoder.mtfLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int mtfAlphabetSize() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2MTFAndRLE2StageEncoder.alphabetSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int[] mtfSymbolFrequencies() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2MTFAndRLE2StageEncoder.mtfSymbolFrequencies
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
