package io.netty.handler.codec.http.multipart;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/multipart/CaseIgnoringComparator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class CaseIgnoringComparator implements java.util.Comparator, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 4582133183775373862;
    static final io.netty.handler.codec.http.multipart.CaseIgnoringComparator INSTANCE;

    // ========== МЕТОДЫ ==========

    private CaseIgnoringComparator() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int compare(java.lang.CharSequence arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 57
        // Вызовы методов: java.lang.CharSequence.length, java.lang.Math.min, java.lang.CharSequence.charAt, java.lang.Character.toUpperCase, java.lang.Character.toLowerCase и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private java.lang.Object readResolve() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.codec.http.multipart.CaseIgnoringComparator.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compare(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http.multipart.CaseIgnoringComparator.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
