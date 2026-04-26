package io.netty.handler.codec;

// Декомпилировано с демаппингом из: io/netty/handler/codec/ValueConverter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface ValueConverter {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.Object convertObject(java.lang.Object arg0);

    public abstract java.lang.Object convertBoolean(boolean arg0);

    public abstract boolean convertToBoolean(java.lang.Object arg0);

    public abstract java.lang.Object convertByte(byte arg0);

    public abstract byte convertToByte(java.lang.Object arg0);

    public abstract java.lang.Object convertChar(char arg0);

    public abstract char convertToChar(java.lang.Object arg0);

    public abstract java.lang.Object convertShort(short arg0);

    public abstract short convertToShort(java.lang.Object arg0);

    public abstract java.lang.Object convertInt(int arg0);

    public abstract int convertToInt(java.lang.Object arg0);

    public abstract java.lang.Object convertLong(long arg0);

    public abstract long convertToLong(java.lang.Object arg0);

    public abstract java.lang.Object convertTimeMillis(long arg0);

    public abstract long convertToTimeMillis(java.lang.Object arg0);

    public abstract java.lang.Object convertFloat(float arg0);

    public abstract float convertToFloat(java.lang.Object arg0);

    public abstract java.lang.Object convertDouble(double arg0);

    public abstract double convertToDouble(java.lang.Object arg0);

}
