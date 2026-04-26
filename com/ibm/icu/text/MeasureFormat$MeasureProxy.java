package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/MeasureFormat$MeasureProxy.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class MeasureFormat$MeasureProxy implements java.io.Externalizable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -6033308329886716770;
    private com.ibm.icu.util.ULocale locale;
    private com.ibm.icu.text.MeasureFormat$FormatWidth formatWidth;
    private com.ibm.icu.text.NumberFormat numberFormat;
    private int subClass;
    private java.util.HashMap keyValues;

    // ========== МЕТОДЫ ==========

    public MeasureFormat$MeasureProxy(com.ibm.icu.util.ULocale arg0, com.ibm.icu.text.MeasureFormat$FormatWidth arg1, com.ibm.icu.text.NumberFormat arg2, int arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>
        // Доступ к полям: com.ibm.icu.text.MeasureFormat$MeasureProxy.locale, com.ibm.icu.text.MeasureFormat$MeasureProxy.formatWidth, com.ibm.icu.text.MeasureFormat$MeasureProxy.numberFormat, com.ibm.icu.text.MeasureFormat$MeasureProxy.subClass, com.ibm.icu.text.MeasureFormat$MeasureProxy.keyValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MeasureFormat$MeasureProxy() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeExternal(java.io.ObjectOutput arg0) throws java.io.IOException {
        // Байткод инструкций: 26
        // Вызовы методов: java.io.ObjectOutput.writeByte, com.ibm.icu.util.ULocale.toLanguageTag, java.io.ObjectOutput.writeUTF, com.ibm.icu.text.MeasureFormat$FormatWidth.ordinal, java.io.ObjectOutput.writeObject
        // Доступ к полям: com.ibm.icu.text.MeasureFormat$MeasureProxy.locale, com.ibm.icu.text.MeasureFormat$MeasureProxy.formatWidth, com.ibm.icu.text.MeasureFormat$MeasureProxy.numberFormat, com.ibm.icu.text.MeasureFormat$MeasureProxy.subClass, com.ibm.icu.text.MeasureFormat$MeasureProxy.keyValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void readExternal(java.io.ObjectInput arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Строковые константы: "Missing number format.", "Missing optional values map."
        // Вызовы методов: java.io.ObjectInput.readByte, java.io.ObjectInput.readUTF, com.ibm.icu.util.ULocale.forLanguageTag, com.ibm.icu.text.MeasureFormat.access$000, java.io.ObjectInput.readObject
        // Доступ к полям: com.ibm.icu.text.MeasureFormat$MeasureProxy.locale, com.ibm.icu.text.MeasureFormat$MeasureProxy.formatWidth, com.ibm.icu.text.MeasureFormat$MeasureProxy.numberFormat, com.ibm.icu.text.MeasureFormat$MeasureProxy.subClass, com.ibm.icu.text.MeasureFormat$MeasureProxy.keyValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.ibm.icu.text.TimeUnitFormat createTimeUnitFormat() throws java.io.InvalidObjectException {
        // Байткод инструкций: 44
        // Строковые константы: "Bad width: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.io.InvalidObjectException.<init>, com.ibm.icu.text.TimeUnitFormat.<init>
        // Доступ к полям: com.ibm.icu.text.MeasureFormat$MeasureProxy.formatWidth, com.ibm.icu.text.MeasureFormat$FormatWidth.WIDE, com.ibm.icu.text.MeasureFormat$FormatWidth.SHORT, com.ibm.icu.text.MeasureFormat$MeasureProxy.locale, com.ibm.icu.text.MeasureFormat$MeasureProxy.numberFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object readResolve() throws java.io.ObjectStreamException {
        // Байткод инструкций: 35
        // Строковые константы: "Unknown subclass: "
        // Вызовы методов: com.ibm.icu.text.MeasureFormat.getInstance, com.ibm.icu.text.MeasureFormat$MeasureProxy.createTimeUnitFormat, com.ibm.icu.text.MeasureFormat.getCurrencyFormat, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // Доступ к полям: com.ibm.icu.text.MeasureFormat$MeasureProxy.subClass, com.ibm.icu.text.MeasureFormat$MeasureProxy.locale, com.ibm.icu.text.MeasureFormat$MeasureProxy.formatWidth, com.ibm.icu.text.MeasureFormat$MeasureProxy.numberFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
