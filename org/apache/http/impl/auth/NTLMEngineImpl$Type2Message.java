package org.apache.http.impl.auth;

// Декомпилировано с демаппингом из: org/apache/http/impl/auth/NTLMEngineImpl$Type2Message.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class NTLMEngineImpl$Type2Message extends org.apache.http.impl.auth.NTLMEngineImpl$NTLMMessage {

    // ========== ПОЛЯ ==========
    protected byte[] challenge;
    protected java.lang.String target;
    protected byte[] targetInfo;
    protected int flags;

    // ========== МЕТОДЫ ==========

    NTLMEngineImpl$Type2Message(java.lang.String arg0) throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 91
        // Строковые константы: "NTLM type 2 message has flags ...", "UnicodeLittleUnmarked"
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl$NTLMMessage.<init>, org.apache.http.impl.auth.NTLMEngineImpl$Type2Message.readBytes, org.apache.http.impl.auth.NTLMEngineImpl$Type2Message.readULong, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$Type2Message.challenge, org.apache.http.impl.auth.NTLMEngineImpl$Type2Message.flags, org.apache.http.impl.auth.NTLMEngineImpl$Type2Message.target, org.apache.http.impl.auth.NTLMEngineImpl$Type2Message.targetInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    byte[] getChallenge() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$Type2Message.challenge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.String getTarget() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$Type2Message.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    byte[] getTargetInfo() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$Type2Message.targetInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int getFlags() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$Type2Message.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
