package io.netty.util;

// Декомпилировано с демаппингом из: io/netty/util/DefaultAttributeMap.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultAttributeMap implements io.netty.util.AttributeMap {

    // ========== ПОЛЯ ==========
    private static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater updater;
    private static final int BUCKET_SIZE = 4;
    private static final int MASK = 3;
    private volatile java.util.concurrent.atomic.AtomicReferenceArray attributes;

    // ========== МЕТОДЫ ==========

    public DefaultAttributeMap() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.util.Attribute attr(io.netty.util.AttributeKey arg0) {
        // Байткод инструкций: 127
        // Строковые константы: "key"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.util.concurrent.atomic.AtomicReferenceArray.<init>, java.util.concurrent.atomic.AtomicReferenceFieldUpdater.compareAndSet, io.netty.util.DefaultAttributeMap.index, java.util.concurrent.atomic.AtomicReferenceArray.get и другие...
        // Доступ к полям: io.netty.util.DefaultAttributeMap.attributes, io.netty.util.DefaultAttributeMap.updater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasAttr(io.netty.util.AttributeKey arg0) {
        // Байткод инструкций: 70
        // Строковые константы: "key"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.util.DefaultAttributeMap.index, java.util.concurrent.atomic.AtomicReferenceArray.get, io.netty.util.DefaultAttributeMap$DefaultAttribute.access$000, io.netty.util.DefaultAttributeMap$DefaultAttribute.access$200 и другие...
        // Доступ к полям: io.netty.util.DefaultAttributeMap.attributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static int index(io.netty.util.AttributeKey arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.AttributeKey.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
