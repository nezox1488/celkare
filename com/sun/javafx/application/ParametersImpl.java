package com.sun.javafx.application;

// Декомпилировано с демаппингом из: com/sun/javafx/application/ParametersImpl.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class ParametersImpl extends javafx.application.Application$Parameters {

    // ========== ПОЛЯ ==========
    private java.util.List rawArgs;
    private java.util.Map namedParams;
    private java.util.List unnamedParams;
    private java.util.List readonlyRawArgs;
    private java.util.Map readonlyNamedParams;
    private java.util.List readonlyUnnamedParams;
    private static java.util.Map params;

    // ========== МЕТОДЫ ==========

    public ParametersImpl() {
        // Байткод инструкций: 27
        // Вызовы методов: javafx.application.Application$Parameters.<init>, java.util.ArrayList.<init>, java.util.HashMap.<init>
        // Доступ к полям: com.sun.javafx.application.ParametersImpl.rawArgs, com.sun.javafx.application.ParametersImpl.namedParams, com.sun.javafx.application.ParametersImpl.unnamedParams, com.sun.javafx.application.ParametersImpl.readonlyRawArgs, com.sun.javafx.application.ParametersImpl.readonlyNamedParams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ParametersImpl(java.util.List arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: javafx.application.Application$Parameters.<init>, java.util.ArrayList.<init>, java.util.HashMap.<init>, com.sun.javafx.application.ParametersImpl.init
        // Доступ к полям: com.sun.javafx.application.ParametersImpl.rawArgs, com.sun.javafx.application.ParametersImpl.namedParams, com.sun.javafx.application.ParametersImpl.unnamedParams, com.sun.javafx.application.ParametersImpl.readonlyRawArgs, com.sun.javafx.application.ParametersImpl.readonlyNamedParams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ParametersImpl(java.lang.String[] arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: javafx.application.Application$Parameters.<init>, java.util.ArrayList.<init>, java.util.HashMap.<init>, java.util.Arrays.asList, com.sun.javafx.application.ParametersImpl.init
        // Доступ к полям: com.sun.javafx.application.ParametersImpl.rawArgs, com.sun.javafx.application.ParametersImpl.namedParams, com.sun.javafx.application.ParametersImpl.unnamedParams, com.sun.javafx.application.ParametersImpl.readonlyRawArgs, com.sun.javafx.application.ParametersImpl.readonlyNamedParams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ParametersImpl(java.util.Map arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: javafx.application.Application$Parameters.<init>, java.util.ArrayList.<init>, java.util.HashMap.<init>, com.sun.javafx.application.ParametersImpl.init
        // Доступ к полям: com.sun.javafx.application.ParametersImpl.rawArgs, com.sun.javafx.application.ParametersImpl.namedParams, com.sun.javafx.application.ParametersImpl.unnamedParams, com.sun.javafx.application.ParametersImpl.readonlyRawArgs, com.sun.javafx.application.ParametersImpl.readonlyNamedParams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void init(java.util.List arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.List.add, com.sun.javafx.application.ParametersImpl.computeNamedParams
        // Доступ к полям: com.sun.javafx.application.ParametersImpl.rawArgs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void init(java.util.Map arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 70
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getKey и другие...
        // Доступ к полям: com.sun.javafx.application.ParametersImpl.namedParams, com.sun.javafx.application.ParametersImpl.unnamedParams, com.sun.javafx.application.ParametersImpl.rawArgs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean validFirstChar(char arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Character.isLetter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean validKey(java.lang.Object arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.String.length, java.lang.String.indexOf, java.lang.String.charAt, com.sun.javafx.application.ParametersImpl.validFirstChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isNamedParam(java.lang.String arg0) {
        // Байткод инструкций: 24
        // Строковые константы: "--"
        // Вызовы методов: java.lang.String.startsWith, java.lang.String.indexOf, java.lang.String.charAt, com.sun.javafx.application.ParametersImpl.validFirstChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void computeUnnamedParams() {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.sun.javafx.application.ParametersImpl.isNamedParam, java.util.List.add
        // Доступ к полям: com.sun.javafx.application.ParametersImpl.rawArgs, com.sun.javafx.application.ParametersImpl.unnamedParams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void computeNamedParams() {
        // Байткод инструкций: 41
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.sun.javafx.application.ParametersImpl.isNamedParam, java.lang.String.indexOf
        // Доступ к полям: com.sun.javafx.application.ParametersImpl.rawArgs, com.sun.javafx.application.ParametersImpl.namedParams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void computeRawArgs() {
        // Байткод инструкций: 37
        // Вызовы методов: java.util.ArrayList.<init>, java.util.Map.keySet, java.util.ArrayList.addAll, java.util.Collections.sort, java.util.ArrayList.iterator
        // Доступ к полям: com.sun.javafx.application.ParametersImpl.namedParams, com.sun.javafx.application.ParametersImpl.rawArgs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List getRaw() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.Collections.unmodifiableList
        // Доступ к полям: com.sun.javafx.application.ParametersImpl.readonlyRawArgs, com.sun.javafx.application.ParametersImpl.rawArgs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getNamed() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.Collections.unmodifiableMap
        // Доступ к полям: com.sun.javafx.application.ParametersImpl.readonlyNamedParams, com.sun.javafx.application.ParametersImpl.namedParams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getUnnamed() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.Collections.unmodifiableList
        // Доступ к полям: com.sun.javafx.application.ParametersImpl.readonlyUnnamedParams, com.sun.javafx.application.ParametersImpl.unnamedParams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.application.Application$Parameters getParameters(javafx.application.Application arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: com.sun.javafx.application.ParametersImpl.params
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void registerParameters(javafx.application.Application arg0, javafx.application.Application$Parameters arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.put
        // Доступ к полям: com.sun.javafx.application.ParametersImpl.params
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
