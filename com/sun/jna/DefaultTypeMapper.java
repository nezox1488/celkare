package com.sun.jna;

// Декомпилировано с демаппингом из: com/sun/jna/DefaultTypeMapper.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultTypeMapper implements com.sun.jna.TypeMapper {

    // ========== ПОЛЯ ==========
    private java.util.List toNativeConverters;
    private java.util.List fromNativeConverters;

    // ========== МЕТОДЫ ==========

    public DefaultTypeMapper() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>
        // Доступ к полям: com.sun.jna.DefaultTypeMapper.toNativeConverters, com.sun.jna.DefaultTypeMapper.fromNativeConverters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Class getAltClass(java.lang.Class arg0) {
        // Байткод инструкций: 98
        // Доступ к полям: java.lang.Boolean.TYPE, java.lang.Byte.TYPE, java.lang.Character.TYPE, java.lang.Short.TYPE, java.lang.Integer.TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addToNativeConverter(java.lang.Class arg0, com.sun.jna.ToNativeConverter arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: com.sun.jna.DefaultTypeMapper$Entry.<init>, java.util.List.add, com.sun.jna.DefaultTypeMapper.getAltClass
        // Доступ к полям: com.sun.jna.DefaultTypeMapper.toNativeConverters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addFromNativeConverter(java.lang.Class arg0, com.sun.jna.FromNativeConverter arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: com.sun.jna.DefaultTypeMapper$Entry.<init>, java.util.List.add, com.sun.jna.DefaultTypeMapper.getAltClass
        // Доступ к полям: com.sun.jna.DefaultTypeMapper.fromNativeConverters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addTypeConverter(java.lang.Class arg0, com.sun.jna.TypeConverter arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.jna.DefaultTypeMapper.addFromNativeConverter, com.sun.jna.DefaultTypeMapper.addToNativeConverter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Object lookupConverter(java.lang.Class arg0, java.util.Collection arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.Class.isAssignableFrom
        // Доступ к полям: com.sun.jna.DefaultTypeMapper$Entry.type, com.sun.jna.DefaultTypeMapper$Entry.converter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.jna.FromNativeConverter getFromNativeConverter(java.lang.Class arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.jna.DefaultTypeMapper.lookupConverter
        // Доступ к полям: com.sun.jna.DefaultTypeMapper.fromNativeConverters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.jna.ToNativeConverter getToNativeConverter(java.lang.Class arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.jna.DefaultTypeMapper.lookupConverter
        // Доступ к полям: com.sun.jna.DefaultTypeMapper.toNativeConverters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
