package org.apache.http.impl.client;

// Декомпилировано с демаппингом из: org/apache/http/impl/client/BasicCredentialsProvider.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BasicCredentialsProvider implements org.apache.http.client.CredentialsProvider {

    // ========== ПОЛЯ ==========
    private final java.util.concurrent.ConcurrentHashMap credMap;

    // ========== МЕТОДЫ ==========

    public BasicCredentialsProvider() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.ConcurrentHashMap.<init>
        // Доступ к полям: org.apache.http.impl.client.BasicCredentialsProvider.credMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCredentials(org.apache.http.auth.AuthScope arg0, org.apache.http.auth.Credentials arg1) {
        // Байткод инструкций: 11
        // Строковые константы: "Authentication scope"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.util.concurrent.ConcurrentHashMap.put
        // Доступ к полям: org.apache.http.impl.client.BasicCredentialsProvider.credMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static org.apache.http.auth.Credentials matchCredentials(java.util.Map arg0, org.apache.http.auth.AuthScope arg1) {
        // Байткод инструкций: 47
        // Вызовы методов: java.util.Map.get, java.util.Map.keySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.auth.Credentials getCredentials(org.apache.http.auth.AuthScope arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "Authentication scope"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.client.BasicCredentialsProvider.matchCredentials
        // Доступ к полям: org.apache.http.impl.client.BasicCredentialsProvider.credMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.ConcurrentHashMap.clear
        // Доступ к полям: org.apache.http.impl.client.BasicCredentialsProvider.credMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.ConcurrentHashMap.toString
        // Доступ к полям: org.apache.http.impl.client.BasicCredentialsProvider.credMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
