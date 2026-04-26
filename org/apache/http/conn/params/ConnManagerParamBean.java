package org.apache.http.conn.params;

// Декомпилировано с демаппингом из: org/apache/http/conn/params/ConnManagerParamBean.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class ConnManagerParamBean extends org.apache.http.params.HttpAbstractParamBean {

    // ========== МЕТОДЫ ==========

    public ConnManagerParamBean(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.params.HttpAbstractParamBean.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTimeout(long arg0) {
        // Байткод инструкций: 7
        // Строковые константы: "http.conn-manager.timeout"
        // Вызовы методов: org.apache.http.params.HttpParams.setLongParameter
        // Доступ к полям: org.apache.http.conn.params.ConnManagerParamBean.params
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setMaxTotalConnections(int arg0) {
        // Байткод инструкций: 7
        // Строковые константы: "http.conn-manager.max-total"
        // Вызовы методов: org.apache.http.params.HttpParams.setIntParameter
        // Доступ к полям: org.apache.http.conn.params.ConnManagerParamBean.params
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setConnectionsPerRoute(org.apache.http.conn.params.ConnPerRouteBean arg0) {
        // Байткод инструкций: 7
        // Строковые константы: "http.conn-manager.max-per-rout..."
        // Вызовы методов: org.apache.http.params.HttpParams.setParameter
        // Доступ к полям: org.apache.http.conn.params.ConnManagerParamBean.params
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
