package org.apache.http.protocol;

// Декомпилировано с демаппингом из: org/apache/http/protocol/BasicHttpProcessor.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public final class BasicHttpProcessor implements org.apache.http.protocol.HttpProcessor, org.apache.http.protocol.HttpRequestInterceptorList, org.apache.http.protocol.HttpResponseInterceptorList, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    protected final java.util.List requestInterceptors;
    protected final java.util.List responseInterceptors;

    // ========== МЕТОДЫ ==========

    public BasicHttpProcessor() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>
        // Доступ к полям: org.apache.http.protocol.BasicHttpProcessor.requestInterceptors, org.apache.http.protocol.BasicHttpProcessor.responseInterceptors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addRequestInterceptor(org.apache.http.HttpRequestInterceptor arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.List.add
        // Доступ к полям: org.apache.http.protocol.BasicHttpProcessor.requestInterceptors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addRequestInterceptor(org.apache.http.HttpRequestInterceptor arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.List.add
        // Доступ к полям: org.apache.http.protocol.BasicHttpProcessor.requestInterceptors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addResponseInterceptor(org.apache.http.HttpResponseInterceptor arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.List.add
        // Доступ к полям: org.apache.http.protocol.BasicHttpProcessor.responseInterceptors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeRequestInterceptorByClass(java.lang.Class arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.Object.getClass, java.lang.Object.equals
        // Доступ к полям: org.apache.http.protocol.BasicHttpProcessor.requestInterceptors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeResponseInterceptorByClass(java.lang.Class arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.Object.getClass, java.lang.Object.equals
        // Доступ к полям: org.apache.http.protocol.BasicHttpProcessor.responseInterceptors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void addInterceptor(org.apache.http.HttpRequestInterceptor arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.protocol.BasicHttpProcessor.addRequestInterceptor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void addInterceptor(org.apache.http.HttpRequestInterceptor arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.protocol.BasicHttpProcessor.addRequestInterceptor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getRequestInterceptorCount() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.List.size
        // Доступ к полям: org.apache.http.protocol.BasicHttpProcessor.requestInterceptors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.apache.http.HttpRequestInterceptor getRequestInterceptor(int arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.List.size, java.util.List.get
        // Доступ к полям: org.apache.http.protocol.BasicHttpProcessor.requestInterceptors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clearRequestInterceptors() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.List.clear
        // Доступ к полям: org.apache.http.protocol.BasicHttpProcessor.requestInterceptors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addResponseInterceptor(org.apache.http.HttpResponseInterceptor arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.List.add
        // Доступ к полям: org.apache.http.protocol.BasicHttpProcessor.responseInterceptors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void addInterceptor(org.apache.http.HttpResponseInterceptor arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.protocol.BasicHttpProcessor.addResponseInterceptor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void addInterceptor(org.apache.http.HttpResponseInterceptor arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.protocol.BasicHttpProcessor.addResponseInterceptor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getResponseInterceptorCount() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.List.size
        // Доступ к полям: org.apache.http.protocol.BasicHttpProcessor.responseInterceptors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.apache.http.HttpResponseInterceptor getResponseInterceptor(int arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.List.size, java.util.List.get
        // Доступ к полям: org.apache.http.protocol.BasicHttpProcessor.responseInterceptors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clearResponseInterceptors() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.List.clear
        // Доступ к полям: org.apache.http.protocol.BasicHttpProcessor.responseInterceptors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setInterceptors(java.util.List arg0) {
        // Байткод инструкций: 39
        // Строковые константы: "Inteceptor list"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.util.List.clear, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: org.apache.http.protocol.BasicHttpProcessor.requestInterceptors, org.apache.http.protocol.BasicHttpProcessor.responseInterceptors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clearInterceptors() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.protocol.BasicHttpProcessor.clearRequestInterceptors, org.apache.http.protocol.BasicHttpProcessor.clearResponseInterceptors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void process(org.apache.http.HttpRequest arg0, org.apache.http.protocol.HttpContext arg1) throws java.io.IOException, org.apache.http.HttpException {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.http.HttpRequestInterceptor.process
        // Доступ к полям: org.apache.http.protocol.BasicHttpProcessor.requestInterceptors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void process(org.apache.http.HttpResponse arg0, org.apache.http.protocol.HttpContext arg1) throws java.io.IOException, org.apache.http.HttpException {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.http.HttpResponseInterceptor.process
        // Доступ к полям: org.apache.http.protocol.BasicHttpProcessor.responseInterceptors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void copyInterceptors(org.apache.http.protocol.BasicHttpProcessor arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.List.clear, java.util.List.addAll
        // Доступ к полям: org.apache.http.protocol.BasicHttpProcessor.requestInterceptors, org.apache.http.protocol.BasicHttpProcessor.responseInterceptors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.protocol.BasicHttpProcessor copy() {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.http.protocol.BasicHttpProcessor.<init>, org.apache.http.protocol.BasicHttpProcessor.copyInterceptors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.clone, org.apache.http.protocol.BasicHttpProcessor.copyInterceptors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
