package io.netty.util;

// Декомпилировано с демаппингом из: io/netty/util/ResourceLeakDetector$Record.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class ResourceLeakDetector$Record extends java.lang.Throwable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 6065153674892850720;
    private static final io.netty.util.ResourceLeakDetector$Record BOTTOM;
    private final java.lang.String hintString;
    private final io.netty.util.ResourceLeakDetector$Record next;
    private final int pos;

    // ========== МЕТОДЫ ==========

    ResourceLeakDetector$Record(io.netty.util.ResourceLeakDetector$Record arg0, java.lang.Object arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Throwable.<init>, io.netty.util.ResourceLeakHint.toHintString, java.lang.Object.toString
        // Доступ к полям: io.netty.util.ResourceLeakDetector$Record.hintString, io.netty.util.ResourceLeakDetector$Record.next, io.netty.util.ResourceLeakDetector$Record.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ResourceLeakDetector$Record(io.netty.util.ResourceLeakDetector$Record arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Throwable.<init>
        // Доступ к полям: io.netty.util.ResourceLeakDetector$Record.hintString, io.netty.util.ResourceLeakDetector$Record.next, io.netty.util.ResourceLeakDetector$Record.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private ResourceLeakDetector$Record() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Throwable.<init>
        // Доступ к полям: io.netty.util.ResourceLeakDetector$Record.hintString, io.netty.util.ResourceLeakDetector$Record.next, io.netty.util.ResourceLeakDetector$Record.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 84
        // Строковые константы: "	Hint: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, io.netty.util.ResourceLeakDetector$Record.getStackTrace, io.netty.util.ResourceLeakDetector.access$500, java.util.concurrent.atomic.AtomicReference.get и другие...
        // Доступ к полям: io.netty.util.ResourceLeakDetector$Record.hintString, io.netty.util.internal.StringUtil.NEWLINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.util.ResourceLeakDetector$Record access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.ResourceLeakDetector$Record.BOTTOM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$300(io.netty.util.ResourceLeakDetector$Record arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.ResourceLeakDetector$Record.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static io.netty.util.ResourceLeakDetector$Record access$400(io.netty.util.ResourceLeakDetector$Record arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.ResourceLeakDetector$Record.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
