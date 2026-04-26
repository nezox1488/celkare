package org.apache.commons.io.input;

// Декомпилировано с демаппингом из: org/apache/commons/io/input/ClassLoaderObjectInputStream.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ClassLoaderObjectInputStream extends java.io.ObjectInputStream {

    // ========== ПОЛЯ ==========
    private final java.lang.ClassLoader classLoader;

    // ========== МЕТОДЫ ==========

    public ClassLoaderObjectInputStream(java.lang.ClassLoader arg0, java.io.InputStream arg1) throws java.io.IOException, java.io.StreamCorruptedException {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.ObjectInputStream.<init>
        // Доступ к полям: org.apache.commons.io.input.ClassLoaderObjectInputStream.classLoader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.Class resolveClass(java.io.ObjectStreamClass arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 15
        // Вызовы методов: java.io.ObjectStreamClass.getName, java.lang.Class.forName, java.io.ObjectInputStream.resolveClass
        // Доступ к полям: org.apache.commons.io.input.ClassLoaderObjectInputStream.classLoader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Class resolveProxyClass(java.lang.String[] arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Class.forName, java.lang.reflect.Proxy.getProxyClass, java.io.ObjectInputStream.resolveProxyClass
        // Доступ к полям: org.apache.commons.io.input.ClassLoaderObjectInputStream.classLoader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
