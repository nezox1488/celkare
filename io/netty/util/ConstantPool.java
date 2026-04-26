package io.netty.util;

// Декомпилировано с демаппингом из: io/netty/util/ConstantPool.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class ConstantPool {

    // ========== ПОЛЯ ==========
    private final java.util.concurrent.ConcurrentMap constants;
    private final java.util.concurrent.atomic.AtomicInteger nextId;

    // ========== МЕТОДЫ ==========

    public ConstantPool() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.PlatformDependent.newConcurrentHashMap, java.util.concurrent.atomic.AtomicInteger.<init>
        // Доступ к полям: io.netty.util.ConstantPool.constants, io.netty.util.ConstantPool.nextId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.util.Constant valueOf(java.lang.Class arg0, java.lang.String arg1) {
        // Байткод инструкций: 30
        // Строковые константы: "firstNameComponent", "secondNameComponent"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.lang.StringBuilder.<init>, java.lang.Class.getName, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.Constant valueOf(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.ConstantPool.checkNotNullAndNotEmpty, io.netty.util.ConstantPool.getOrCreate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.util.Constant getOrCreate(java.lang.String arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.util.concurrent.ConcurrentMap.get, io.netty.util.ConstantPool.nextId, io.netty.util.ConstantPool.newConstant, java.util.concurrent.ConcurrentMap.putIfAbsent
        // Доступ к полям: io.netty.util.ConstantPool.constants
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean exists(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.util.ConstantPool.checkNotNullAndNotEmpty, java.util.concurrent.ConcurrentMap.containsKey
        // Доступ к полям: io.netty.util.ConstantPool.constants
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.util.Constant newInstance(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.ConstantPool.checkNotNullAndNotEmpty, io.netty.util.ConstantPool.createOrThrow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.util.Constant createOrThrow(java.lang.String arg0) {
        // Байткод инструкций: 38
        // Строковые константы: "'%s' is already in use"
        // Вызовы методов: java.util.concurrent.ConcurrentMap.get, io.netty.util.ConstantPool.nextId, io.netty.util.ConstantPool.newConstant, java.util.concurrent.ConcurrentMap.putIfAbsent, java.lang.String.format
        // Доступ к полям: io.netty.util.ConstantPool.constants
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String checkNotNullAndNotEmpty(java.lang.String arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "name", "empty name"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, java.lang.String.isEmpty, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract io.netty.util.Constant newConstant(int arg0, java.lang.String arg1);

    public final int nextId() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.atomic.AtomicInteger.getAndIncrement
        // Доступ к полям: io.netty.util.ConstantPool.nextId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
