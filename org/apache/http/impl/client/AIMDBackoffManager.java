package org.apache.http.impl.client;

// Декомпилировано с демаппингом из: org/apache/http/impl/client/AIMDBackoffManager.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class AIMDBackoffManager implements org.apache.http.client.BackoffManager {

    // ========== ПОЛЯ ==========
    private final org.apache.http.pool.ConnPoolControl connPerRoute;
    private final org.apache.http.impl.client.Clock clock;
    private final java.util.Map lastRouteProbes;
    private final java.util.Map lastRouteBackoffs;
    private long coolDown;
    private double backoffFactor;
    private int cap;

    // ========== МЕТОДЫ ==========

    public AIMDBackoffManager(org.apache.http.pool.ConnPoolControl arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.client.SystemClock.<init>, org.apache.http.impl.client.AIMDBackoffManager.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    AIMDBackoffManager(org.apache.http.pool.ConnPoolControl arg0, org.apache.http.impl.client.Clock arg1) {
        // Байткод инструкций: 28
        // Числовые константы: 5000, 0.5
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>
        // Доступ к полям: org.apache.http.impl.client.AIMDBackoffManager.coolDown, org.apache.http.impl.client.AIMDBackoffManager.backoffFactor, org.apache.http.impl.client.AIMDBackoffManager.cap, org.apache.http.impl.client.AIMDBackoffManager.clock, org.apache.http.impl.client.AIMDBackoffManager.connPerRoute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void backOff(org.apache.http.conn.routing.HttpRoute arg0) {
        // Байткод инструкций: 61
        // Вызовы методов: org.apache.http.pool.ConnPoolControl.getMaxPerRoute, org.apache.http.impl.client.AIMDBackoffManager.getLastUpdate, org.apache.http.impl.client.Clock.getCurrentTime, java.lang.Long.longValue, org.apache.http.impl.client.AIMDBackoffManager.getBackedOffPoolSize и другие...
        // Доступ к полям: org.apache.http.impl.client.AIMDBackoffManager.connPerRoute, org.apache.http.impl.client.AIMDBackoffManager.lastRouteBackoffs, org.apache.http.impl.client.AIMDBackoffManager.clock, org.apache.http.impl.client.AIMDBackoffManager.coolDown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int getBackedOffPoolSize(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Math.floor
        // Доступ к полям: org.apache.http.impl.client.AIMDBackoffManager.backoffFactor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void probe(org.apache.http.conn.routing.HttpRoute arg0) {
        // Байткод инструкций: 87
        // Вызовы методов: org.apache.http.pool.ConnPoolControl.getMaxPerRoute, org.apache.http.impl.client.AIMDBackoffManager.getLastUpdate, org.apache.http.impl.client.Clock.getCurrentTime, java.lang.Long.longValue, org.apache.http.pool.ConnPoolControl.setMaxPerRoute и другие...
        // Доступ к полям: org.apache.http.impl.client.AIMDBackoffManager.connPerRoute, org.apache.http.impl.client.AIMDBackoffManager.cap, org.apache.http.impl.client.AIMDBackoffManager.lastRouteProbes, org.apache.http.impl.client.AIMDBackoffManager.lastRouteBackoffs, org.apache.http.impl.client.AIMDBackoffManager.clock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Long getLastUpdate(java.util.Map arg0, org.apache.http.conn.routing.HttpRoute arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Map.get, java.lang.Long.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setBackoffFactor(double arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "Backoff factor must be 0.0 < f..."
        // Вызовы методов: org.apache.http.util.Args.check
        // Доступ к полям: org.apache.http.impl.client.AIMDBackoffManager.backoffFactor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCooldownMillis(long arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "Cool down"
        // Вызовы методов: org.apache.http.util.Args.positive
        // Доступ к полям: org.apache.http.impl.client.AIMDBackoffManager.coolDown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setPerHostConnectionCap(int arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "Per host connection cap"
        // Вызовы методов: org.apache.http.util.Args.positive
        // Доступ к полям: org.apache.http.impl.client.AIMDBackoffManager.cap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
