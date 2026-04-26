package org.apache.http.params;

// Декомпилировано с демаппингом из: org/apache/http/params/BasicHttpParams.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BasicHttpParams extends org.apache.http.params.AbstractHttpParams implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7086398485908701455;
    private final java.util.Map parameters;

    // ========== МЕТОДЫ ==========

    public BasicHttpParams() {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.params.AbstractHttpParams.<init>, java.util.concurrent.ConcurrentHashMap.<init>
        // Доступ к полям: org.apache.http.params.BasicHttpParams.parameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getParameter(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: org.apache.http.params.BasicHttpParams.parameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.params.HttpParams setParameter(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.Map.put, java.util.Map.remove
        // Доступ к полям: org.apache.http.params.BasicHttpParams.parameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean removeParameter(java.lang.String arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Map.containsKey, java.util.Map.remove
        // Доступ к полям: org.apache.http.params.BasicHttpParams.parameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setParameters(java.lang.String[] arg0, java.lang.Object arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.http.params.BasicHttpParams.setParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isParameterSet(java.lang.String arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.http.params.BasicHttpParams.getParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isParameterSetLocally(java.lang.String arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: org.apache.http.params.BasicHttpParams.parameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Map.clear
        // Доступ к полям: org.apache.http.params.BasicHttpParams.parameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.params.HttpParams copy() {
        // Байткод инструкций: 13
        // Строковые константы: "Cloning not supported"
        // Вызовы методов: org.apache.http.params.BasicHttpParams.clone, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.clone, org.apache.http.params.BasicHttpParams.copyParams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void copyParams(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getKey
        // Доступ к полям: org.apache.http.params.BasicHttpParams.parameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set getNames() {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Map.keySet, java.util.HashSet.<init>
        // Доступ к полям: org.apache.http.params.BasicHttpParams.parameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
