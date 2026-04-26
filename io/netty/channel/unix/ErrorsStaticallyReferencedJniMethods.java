package io.netty.channel.unix;

// Декомпилировано с демаппингом из: io/netty/channel/unix/ErrorsStaticallyReferencedJniMethods.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class ErrorsStaticallyReferencedJniMethods {

    // ========== МЕТОДЫ ==========

    private ErrorsStaticallyReferencedJniMethods() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static native int errnoENOENT();

    static native int errnoEBADF();

    static native int errnoEPIPE();

    static native int errnoECONNRESET();

    static native int errnoENOTCONN();

    static native int errnoEAGAIN();

    static native int errnoEWOULDBLOCK();

    static native int errnoEINPROGRESS();

    static native int errorECONNREFUSED();

    static native int errorEISCONN();

    static native int errorEALREADY();

    static native int errorENETUNREACH();

    static native java.lang.String strError(int arg0);

}
