package org.apache.http.impl.execchain;

// Декомпилировано с демаппингом из: org/apache/http/impl/execchain/Proxies.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class Proxies {

    // ========== МЕТОДЫ ==========

    Proxies() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void enhanceEntity(org.apache.http.HttpEntityEnclosingRequest arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: org.apache.http.HttpEntityEnclosingRequest.getEntity, org.apache.http.HttpEntity.isRepeatable, org.apache.http.impl.execchain.Proxies.isEnhanced, java.lang.Class.getClassLoader, org.apache.http.impl.execchain.RequestEntityExecHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isEnhanced(org.apache.http.HttpEntity arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.getClass, java.lang.reflect.Proxy.isProxyClass, java.lang.reflect.Proxy.getInvocationHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean isRepeatable(org.apache.http.HttpRequest arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: org.apache.http.HttpEntityEnclosingRequest.getEntity, org.apache.http.impl.execchain.Proxies.isEnhanced, java.lang.reflect.Proxy.getInvocationHandler, org.apache.http.impl.execchain.RequestEntityExecHandler.isConsumed, org.apache.http.HttpEntity.isRepeatable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static org.apache.http.client.methods.CloseableHttpResponse enhanceResponse(org.apache.http.HttpResponse arg0, org.apache.http.impl.execchain.ConnectionHolder arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Class.getClassLoader, org.apache.http.impl.execchain.ResponseProxyHandler.<init>, java.lang.reflect.Proxy.newProxyInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
