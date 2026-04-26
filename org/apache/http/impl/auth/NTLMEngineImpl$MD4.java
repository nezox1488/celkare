package org.apache.http.impl.auth;

// Декомпилировано с демаппингом из: org/apache/http/impl/auth/NTLMEngineImpl$MD4.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class NTLMEngineImpl$MD4 {

    // ========== ПОЛЯ ==========
    protected int field60;
    protected int field61;
    protected int field99;
    protected int field100;
    protected long count;
    protected byte[] dataBuffer;

    // ========== МЕТОДЫ ==========

    NTLMEngineImpl$MD4() {
        // Байткод инструкций: 22
        // Числовые константы: 1732584193, -271733879, -1732584194, 271733878
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$MD4.A, org.apache.http.impl.auth.NTLMEngineImpl$MD4.B, org.apache.http.impl.auth.NTLMEngineImpl$MD4.C, org.apache.http.impl.auth.NTLMEngineImpl$MD4.D, org.apache.http.impl.auth.NTLMEngineImpl$MD4.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void update(byte[] arg0) {
        // Байткод инструкций: 78
        // Числовые константы: 63
        // Вызовы методов: java.lang.System.arraycopy, org.apache.http.impl.auth.NTLMEngineImpl$MD4.processBuffer и другие...
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$MD4.count, org.apache.http.impl.auth.NTLMEngineImpl$MD4.dataBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    byte[] getOutput() {
        // Байткод инструкций: 80
        // Числовые константы: 63, 8
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl$MD4.update, org.apache.http.impl.auth.NTLMEngineImpl.writeULong и другие...
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$MD4.count, org.apache.http.impl.auth.NTLMEngineImpl$MD4.A, org.apache.http.impl.auth.NTLMEngineImpl$MD4.B, org.apache.http.impl.auth.NTLMEngineImpl$MD4.C, org.apache.http.impl.auth.NTLMEngineImpl$MD4.D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void processBuffer() {
        // Байткод инструкций: 108
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl$MD4.round1, org.apache.http.impl.auth.NTLMEngineImpl$MD4.round2, org.apache.http.impl.auth.NTLMEngineImpl$MD4.round3 и другие...
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$MD4.dataBuffer, org.apache.http.impl.auth.NTLMEngineImpl$MD4.A, org.apache.http.impl.auth.NTLMEngineImpl$MD4.B, org.apache.http.impl.auth.NTLMEngineImpl$MD4.C, org.apache.http.impl.auth.NTLMEngineImpl$MD4.D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void round1(int[] arg0) {
        // Байткод инструкций: 289
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl.F, org.apache.http.impl.auth.NTLMEngineImpl.rotintlft и другие...
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$MD4.A, org.apache.http.impl.auth.NTLMEngineImpl$MD4.B, org.apache.http.impl.auth.NTLMEngineImpl$MD4.C, org.apache.http.impl.auth.NTLMEngineImpl$MD4.D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void round2(int[] arg0) {
        // Байткод инструкций: 321
        // Числовые константы: 1518500249, 1518500249, 1518500249, 1518500249, 1518500249 и еще 11
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl.G, org.apache.http.impl.auth.NTLMEngineImpl.rotintlft и другие...
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$MD4.A, org.apache.http.impl.auth.NTLMEngineImpl$MD4.B, org.apache.http.impl.auth.NTLMEngineImpl$MD4.C, org.apache.http.impl.auth.NTLMEngineImpl$MD4.D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void round3(int[] arg0) {
        // Байткод инструкций: 321
        // Числовые константы: 1859775393, 1859775393, 1859775393, 1859775393, 1859775393 и еще 11
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl.H, org.apache.http.impl.auth.NTLMEngineImpl.rotintlft и другие...
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$MD4.A, org.apache.http.impl.auth.NTLMEngineImpl$MD4.B, org.apache.http.impl.auth.NTLMEngineImpl$MD4.C, org.apache.http.impl.auth.NTLMEngineImpl$MD4.D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
