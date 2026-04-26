package org.apache.commons.lang3;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/SerializationUtils$ClassLoaderAwareObjectInputStream.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class SerializationUtils$ClassLoaderAwareObjectInputStream extends java.io.ObjectInputStream {

    // ========== ПОЛЯ ==========
    private static final java.util.Map primitiveTypes;
    private final java.lang.ClassLoader classLoader;

    // ========== МЕТОДЫ ==========

    public SerializationUtils$ClassLoaderAwareObjectInputStream(java.io.InputStream arg0, java.lang.ClassLoader arg1) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.ObjectInputStream.<init>
        // Доступ к полям: org.apache.commons.lang3.SerializationUtils$ClassLoaderAwareObjectInputStream.classLoader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.Class resolveClass(java.io.ObjectStreamClass arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 35
        // Вызовы методов: java.io.ObjectStreamClass.getName, java.lang.Class.forName, java.lang.Thread.currentThread, java.lang.Thread.getContextClassLoader, java.util.Map.get
        // Доступ к полям: org.apache.commons.lang3.SerializationUtils$ClassLoaderAwareObjectInputStream.classLoader, org.apache.commons.lang3.SerializationUtils$ClassLoaderAwareObjectInputStream.primitiveTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
