package com.ibm.icu.impl.number;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/number/LocalizedNumberFormatterAsFormat$Proxy.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class LocalizedNumberFormatterAsFormat$Proxy implements java.io.Externalizable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    java.lang.String languageTag;
    java.lang.String skeleton;

    // ========== МЕТОДЫ ==========

    public LocalizedNumberFormatterAsFormat$Proxy() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeExternal(java.io.ObjectOutput arg0) throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: java.io.ObjectOutput.writeByte, java.io.ObjectOutput.writeUTF
        // Доступ к полям: com.ibm.icu.impl.number.LocalizedNumberFormatterAsFormat$Proxy.languageTag, com.ibm.icu.impl.number.LocalizedNumberFormatterAsFormat$Proxy.skeleton
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void readExternal(java.io.ObjectInput arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 12
        // Вызовы методов: java.io.ObjectInput.readByte, java.io.ObjectInput.readUTF
        // Доступ к полям: com.ibm.icu.impl.number.LocalizedNumberFormatterAsFormat$Proxy.languageTag, com.ibm.icu.impl.number.LocalizedNumberFormatterAsFormat$Proxy.skeleton
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Object readResolve() throws java.io.ObjectStreamException {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.number.NumberFormatter.forSkeleton, com.ibm.icu.util.ULocale.forLanguageTag, com.ibm.icu.number.UnlocalizedNumberFormatter.locale, com.ibm.icu.number.LocalizedNumberFormatter.toFormat
        // Доступ к полям: com.ibm.icu.impl.number.LocalizedNumberFormatterAsFormat$Proxy.skeleton, com.ibm.icu.impl.number.LocalizedNumberFormatterAsFormat$Proxy.languageTag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
