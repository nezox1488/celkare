package io.netty.handler.codec;

// Декомпилировано с демаппингом из: io/netty/handler/codec/DefaultHeaders$HeaderEntry.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultHeaders$HeaderEntry implements java.util.Map$Entry {

    // ========== ПОЛЯ ==========
    protected final int hash;
    protected final java.lang.Object key;
    protected java.lang.Object value;
    protected io.netty.handler.codec.DefaultHeaders$HeaderEntry next;
    protected io.netty.handler.codec.DefaultHeaders$HeaderEntry before;
    protected io.netty.handler.codec.DefaultHeaders$HeaderEntry after;

    // ========== МЕТОДЫ ==========

    protected DefaultHeaders$HeaderEntry(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.DefaultHeaders$HeaderEntry.hash, io.netty.handler.codec.DefaultHeaders$HeaderEntry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    DefaultHeaders$HeaderEntry(int arg0, java.lang.Object arg1, java.lang.Object arg2, io.netty.handler.codec.DefaultHeaders$HeaderEntry arg3, io.netty.handler.codec.DefaultHeaders$HeaderEntry arg4) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>, io.netty.handler.codec.DefaultHeaders$HeaderEntry.pointNeighborsToThis
        // Доступ к полям: io.netty.handler.codec.DefaultHeaders$HeaderEntry.hash, io.netty.handler.codec.DefaultHeaders$HeaderEntry.key, io.netty.handler.codec.DefaultHeaders$HeaderEntry.value, io.netty.handler.codec.DefaultHeaders$HeaderEntry.next, io.netty.handler.codec.DefaultHeaders$HeaderEntry.after
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    DefaultHeaders$HeaderEntry() {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.DefaultHeaders$HeaderEntry.hash, io.netty.handler.codec.DefaultHeaders$HeaderEntry.key, io.netty.handler.codec.DefaultHeaders$HeaderEntry.after, io.netty.handler.codec.DefaultHeaders$HeaderEntry.before
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void pointNeighborsToThis() {
        // Байткод инструкций: 9
        // Доступ к полям: io.netty.handler.codec.DefaultHeaders$HeaderEntry.before, io.netty.handler.codec.DefaultHeaders$HeaderEntry.after
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final io.netty.handler.codec.DefaultHeaders$HeaderEntry before() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.DefaultHeaders$HeaderEntry.before
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.handler.codec.DefaultHeaders$HeaderEntry after() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.DefaultHeaders$HeaderEntry.after
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void remove() {
        // Байткод инструкций: 11
        // Доступ к полям: io.netty.handler.codec.DefaultHeaders$HeaderEntry.before, io.netty.handler.codec.DefaultHeaders$HeaderEntry.after
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.Object getKey() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.DefaultHeaders$HeaderEntry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.Object getValue() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.DefaultHeaders$HeaderEntry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.Object setValue(java.lang.Object arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "value"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.DefaultHeaders$HeaderEntry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String toString() {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Object.toString, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.handler.codec.DefaultHeaders$HeaderEntry.key, io.netty.handler.codec.DefaultHeaders$HeaderEntry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: io.netty.handler.codec.DefaultHeaders$HeaderEntry.getKey, java.util.Map$Entry.getKey, java.lang.Object.equals, io.netty.handler.codec.DefaultHeaders$HeaderEntry.getValue, java.util.Map$Entry.getValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Object.hashCode
        // Доступ к полям: io.netty.handler.codec.DefaultHeaders$HeaderEntry.key, io.netty.handler.codec.DefaultHeaders$HeaderEntry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
