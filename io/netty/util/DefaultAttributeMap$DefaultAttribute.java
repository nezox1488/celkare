package io.netty.util;

// Декомпилировано с демаппингом из: io/netty/util/DefaultAttributeMap$DefaultAttribute.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class DefaultAttributeMap$DefaultAttribute extends java.util.concurrent.atomic.AtomicReference implements io.netty.util.Attribute {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -2661411462200283011;
    private final io.netty.util.DefaultAttributeMap$DefaultAttribute head;
    private final io.netty.util.AttributeKey key;
    private io.netty.util.DefaultAttributeMap$DefaultAttribute prev;
    private io.netty.util.DefaultAttributeMap$DefaultAttribute next;
    private volatile boolean removed;

    // ========== МЕТОДЫ ==========

    DefaultAttributeMap$DefaultAttribute(io.netty.util.DefaultAttributeMap$DefaultAttribute arg0, io.netty.util.AttributeKey arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.concurrent.atomic.AtomicReference.<init>
        // Доступ к полям: io.netty.util.DefaultAttributeMap$DefaultAttribute.head, io.netty.util.DefaultAttributeMap$DefaultAttribute.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    DefaultAttributeMap$DefaultAttribute() {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.concurrent.atomic.AtomicReference.<init>
        // Доступ к полям: io.netty.util.DefaultAttributeMap$DefaultAttribute.head, io.netty.util.DefaultAttributeMap$DefaultAttribute.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.util.AttributeKey key() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.DefaultAttributeMap$DefaultAttribute.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object setIfAbsent(java.lang.Object arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.util.DefaultAttributeMap$DefaultAttribute.compareAndSet, io.netty.util.DefaultAttributeMap$DefaultAttribute.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getAndRemove() {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.util.DefaultAttributeMap$DefaultAttribute.getAndSet, io.netty.util.DefaultAttributeMap$DefaultAttribute.remove0
        // Доступ к полям: io.netty.util.DefaultAttributeMap$DefaultAttribute.removed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remove() {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.util.DefaultAttributeMap$DefaultAttribute.set, io.netty.util.DefaultAttributeMap$DefaultAttribute.remove0
        // Доступ к полям: io.netty.util.DefaultAttributeMap$DefaultAttribute.removed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void remove0() {
        // Байткод инструкций: 47
        // Доступ к полям: io.netty.util.DefaultAttributeMap$DefaultAttribute.head, io.netty.util.DefaultAttributeMap$DefaultAttribute.prev, io.netty.util.DefaultAttributeMap$DefaultAttribute.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.util.DefaultAttributeMap$DefaultAttribute access$002(io.netty.util.DefaultAttributeMap$DefaultAttribute arg0, io.netty.util.DefaultAttributeMap$DefaultAttribute arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.util.DefaultAttributeMap$DefaultAttribute.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.util.DefaultAttributeMap$DefaultAttribute access$102(io.netty.util.DefaultAttributeMap$DefaultAttribute arg0, io.netty.util.DefaultAttributeMap$DefaultAttribute arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.util.DefaultAttributeMap$DefaultAttribute.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.util.DefaultAttributeMap$DefaultAttribute access$000(io.netty.util.DefaultAttributeMap$DefaultAttribute arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.DefaultAttributeMap$DefaultAttribute.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.util.AttributeKey access$200(io.netty.util.DefaultAttributeMap$DefaultAttribute arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.DefaultAttributeMap$DefaultAttribute.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$300(io.netty.util.DefaultAttributeMap$DefaultAttribute arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.DefaultAttributeMap$DefaultAttribute.removed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
