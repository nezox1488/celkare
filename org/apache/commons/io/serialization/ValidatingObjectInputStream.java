package org.apache.commons.io.serialization;

// Декомпилировано с демаппингом из: org/apache/commons/io/serialization/ValidatingObjectInputStream.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ValidatingObjectInputStream extends java.io.ObjectInputStream {

    // ========== ПОЛЯ ==========
    private final java.util.List acceptMatchers;
    private final java.util.List rejectMatchers;

    // ========== МЕТОДЫ ==========

    public ValidatingObjectInputStream(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: java.io.ObjectInputStream.<init>, java.util.ArrayList.<init>
        // Доступ к полям: org.apache.commons.io.serialization.ValidatingObjectInputStream.acceptMatchers, org.apache.commons.io.serialization.ValidatingObjectInputStream.rejectMatchers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void validateClassName(java.lang.String arg0) throws java.io.InvalidClassException {
        // Байткод инструкций: 53
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.commons.io.serialization.ClassNameMatcher.matches, org.apache.commons.io.serialization.ValidatingObjectInputStream.invalidClassNameFound и другие...
        // Доступ к полям: org.apache.commons.io.serialization.ValidatingObjectInputStream.rejectMatchers, org.apache.commons.io.serialization.ValidatingObjectInputStream.acceptMatchers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void invalidClassNameFound(java.lang.String arg0) throws java.io.InvalidClassException {
        // Байткод инструкций: 12
        // Строковые константы: "Class name not accepted: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.io.InvalidClassException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.Class resolveClass(java.io.ObjectStreamClass arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 8
        // Вызовы методов: java.io.ObjectStreamClass.getName, org.apache.commons.io.serialization.ValidatingObjectInputStream.validateClassName, java.io.ObjectInputStream.resolveClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.io.serialization.ValidatingObjectInputStream accept(java.lang.Class[] arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: java.lang.Class.getName, org.apache.commons.io.serialization.FullClassNameMatcher.<init>, java.util.List.add
        // Доступ к полям: org.apache.commons.io.serialization.ValidatingObjectInputStream.acceptMatchers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.io.serialization.ValidatingObjectInputStream reject(java.lang.Class[] arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: java.lang.Class.getName, org.apache.commons.io.serialization.FullClassNameMatcher.<init>, java.util.List.add
        // Доступ к полям: org.apache.commons.io.serialization.ValidatingObjectInputStream.rejectMatchers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.io.serialization.ValidatingObjectInputStream accept(java.lang.String[] arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: org.apache.commons.io.serialization.WildcardClassNameMatcher.<init>, java.util.List.add
        // Доступ к полям: org.apache.commons.io.serialization.ValidatingObjectInputStream.acceptMatchers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.io.serialization.ValidatingObjectInputStream reject(java.lang.String[] arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: org.apache.commons.io.serialization.WildcardClassNameMatcher.<init>, java.util.List.add
        // Доступ к полям: org.apache.commons.io.serialization.ValidatingObjectInputStream.rejectMatchers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.io.serialization.ValidatingObjectInputStream accept(java.util.regex.Pattern arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.io.serialization.RegexpClassNameMatcher.<init>, java.util.List.add
        // Доступ к полям: org.apache.commons.io.serialization.ValidatingObjectInputStream.acceptMatchers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.io.serialization.ValidatingObjectInputStream reject(java.util.regex.Pattern arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.io.serialization.RegexpClassNameMatcher.<init>, java.util.List.add
        // Доступ к полям: org.apache.commons.io.serialization.ValidatingObjectInputStream.rejectMatchers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.io.serialization.ValidatingObjectInputStream accept(org.apache.commons.io.serialization.ClassNameMatcher arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.List.add
        // Доступ к полям: org.apache.commons.io.serialization.ValidatingObjectInputStream.acceptMatchers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.io.serialization.ValidatingObjectInputStream reject(org.apache.commons.io.serialization.ClassNameMatcher arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.List.add
        // Доступ к полям: org.apache.commons.io.serialization.ValidatingObjectInputStream.rejectMatchers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
