package com.viaversion.viaversion.util;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/util/ReflectionUtil$ClassReflection.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class ReflectionUtil$ClassReflection {

    // ========== ПОЛЯ ==========
    private final java.lang.Class handle;
    private final java.util.Map fields;
    private final java.util.Map methods;

    // ========== МЕТОДЫ ==========

    public ReflectionUtil$ClassReflection(java.lang.Class arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.util.ReflectionUtil$ClassReflection.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReflectionUtil$ClassReflection(java.lang.Class arg0, boolean arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.ConcurrentHashMap.<init>, com.viaversion.viaversion.util.ReflectionUtil$ClassReflection.scanFields, com.viaversion.viaversion.util.ReflectionUtil$ClassReflection.scanMethods
        // Доступ к полям: com.viaversion.viaversion.util.ReflectionUtil$ClassReflection.fields, com.viaversion.viaversion.util.ReflectionUtil$ClassReflection.methods, com.viaversion.viaversion.util.ReflectionUtil$ClassReflection.handle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void scanFields(java.lang.Class arg0, boolean arg1) {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.Class.getSuperclass, com.viaversion.viaversion.util.ReflectionUtil$ClassReflection.scanFields, java.lang.Class.getDeclaredFields, java.lang.reflect.Field.setAccessible, java.lang.reflect.Field.getName
        // Доступ к полям: com.viaversion.viaversion.util.ReflectionUtil$ClassReflection.fields
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void scanMethods(java.lang.Class arg0, boolean arg1) {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.Class.getSuperclass, com.viaversion.viaversion.util.ReflectionUtil$ClassReflection.scanMethods, java.lang.Class.getDeclaredMethods, java.lang.reflect.Method.setAccessible, java.lang.reflect.Method.getName
        // Доступ к полям: com.viaversion.viaversion.util.ReflectionUtil$ClassReflection.methods
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object newInstance() throws java.lang.ReflectiveOperationException {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Class.getConstructor, java.lang.reflect.Constructor.newInstance
        // Доступ к полям: com.viaversion.viaversion.util.ReflectionUtil$ClassReflection.handle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.reflect.Field getField(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: com.viaversion.viaversion.util.ReflectionUtil$ClassReflection.fields
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setFieldValue(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2) throws java.lang.IllegalAccessException {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.util.ReflectionUtil$ClassReflection.getField, java.lang.reflect.Field.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getFieldValue(java.lang.String arg0, java.lang.Object arg1, java.lang.Class arg2) throws java.lang.IllegalAccessException {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.util.ReflectionUtil$ClassReflection.getField, java.lang.reflect.Field.get, java.lang.Class.cast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object invokeMethod(java.lang.Class arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object[] arg3) throws java.lang.reflect.InvocationTargetException, java.lang.IllegalAccessException {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.util.ReflectionUtil$ClassReflection.getMethod, java.lang.reflect.Method.invoke, java.lang.Class.cast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.reflect.Method getMethod(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: com.viaversion.viaversion.util.ReflectionUtil$ClassReflection.methods
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection getFields() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.values, java.util.Collections.unmodifiableCollection
        // Доступ к полям: com.viaversion.viaversion.util.ReflectionUtil$ClassReflection.fields
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection getMethods() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.values, java.util.Collections.unmodifiableCollection
        // Доступ к полям: com.viaversion.viaversion.util.ReflectionUtil$ClassReflection.methods
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
