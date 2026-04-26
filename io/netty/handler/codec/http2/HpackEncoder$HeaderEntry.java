package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/HpackEncoder$HeaderEntry.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class HpackEncoder$HeaderEntry extends io.netty.handler.codec.http2.HpackHeaderField {

    // ========== ПОЛЯ ==========
    io.netty.handler.codec.http2.HpackEncoder$HeaderEntry before;
    io.netty.handler.codec.http2.HpackEncoder$HeaderEntry after;
    io.netty.handler.codec.http2.HpackEncoder$HeaderEntry next;
    int hash;
    int index;

    // ========== МЕТОДЫ ==========

    HpackEncoder$HeaderEntry(int arg0, java.lang.CharSequence arg1, java.lang.CharSequence arg2, int arg3, io.netty.handler.codec.http2.HpackEncoder$HeaderEntry arg4) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.codec.http2.HpackHeaderField.<init>
        // Доступ к полям: io.netty.handler.codec.http2.HpackEncoder$HeaderEntry.index, io.netty.handler.codec.http2.HpackEncoder$HeaderEntry.hash, io.netty.handler.codec.http2.HpackEncoder$HeaderEntry.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void remove() {
        // Байткод инструкций: 20
        // Доступ к полям: io.netty.handler.codec.http2.HpackEncoder$HeaderEntry.before, io.netty.handler.codec.http2.HpackEncoder$HeaderEntry.after, io.netty.handler.codec.http2.HpackEncoder$HeaderEntry.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void addBefore(io.netty.handler.codec.http2.HpackEncoder$HeaderEntry arg0) {
        // Байткод инструкций: 16
        // Доступ к полям: io.netty.handler.codec.http2.HpackEncoder$HeaderEntry.after, io.netty.handler.codec.http2.HpackEncoder$HeaderEntry.before
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$000(io.netty.handler.codec.http2.HpackEncoder$HeaderEntry arg0, io.netty.handler.codec.http2.HpackEncoder$HeaderEntry arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.HpackEncoder$HeaderEntry.addBefore
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$100(io.netty.handler.codec.http2.HpackEncoder$HeaderEntry arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http2.HpackEncoder$HeaderEntry.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
