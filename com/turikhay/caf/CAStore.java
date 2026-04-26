package com.turikhay.caf;

// Декомпилировано с демаппингом из: com/turikhay/caf/CAStore.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class CAStore {

    // ========== ПОЛЯ ==========
    private final java.util.Set certs;

    // ========== МЕТОДЫ ==========

    public static com.turikhay.caf.CAStore load(java.io.InputStream arg0, java.lang.String arg1, java.lang.String arg2) throws java.lang.Exception {
        // Байткод инструкций: 27
        // Вызовы методов: java.security.KeyStore.getInstance, java.lang.String.toCharArray, java.security.KeyStore.load, java.io.InputStream.close, com.turikhay.caf.CAStore.keyStoreToCertSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Set keyStoreToCertSet(java.security.KeyStore arg0) throws java.security.KeyStoreException {
        // Байткод инструкций: 36
        // Вызовы методов: java.util.HashMap.<init>, java.security.KeyStore.aliases, java.util.Enumeration.hasMoreElements, java.util.Enumeration.nextElement, java.security.KeyStore.getCertificate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private CAStore(java.util.Set arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.turikhay.caf.CAStore.certs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasCert(com.turikhay.caf.Cert arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Set.contains
        // Доступ к полям: com.turikhay.caf.CAStore.certs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Set getCerts() {
        // Байткод инструкций: 3
        // Доступ к полям: com.turikhay.caf.CAStore.certs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.turikhay.caf.CAStore merge(com.turikhay.caf.CAStore arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.turikhay.caf.CAStore.newCertSet, java.util.Set.addAll, com.turikhay.caf.CAStore.<init>
        // Доступ к полям: com.turikhay.caf.CAStore.certs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.security.KeyStore toKeyStore() throws java.security.KeyStoreException {
        // Байткод инструкций: 55
        // Строковые константы: "Couldn't init empty KeyStore"
        // Вызовы методов: java.security.KeyStore.getDefaultType, java.security.KeyStore.getInstance, java.security.KeyStore.load, java.security.KeyStoreException.<init>, java.util.Set.iterator и другие...
        // Доступ к полям: com.turikhay.caf.CAStore.certs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Set newCertSet() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.HashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.turikhay.caf.Cert lambda$keyStoreToCertSet$1(java.util.Map$Entry arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Map$Entry.getKey, java.util.Map$Entry.getValue, com.turikhay.caf.Cert.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Set lambda$keyStoreToCertSet$0(java.lang.String arg0, java.security.cert.Certificate arg1, java.util.Set arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.HashSet.<init>, java.util.Set.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
