package org.apache.logging.log4j.spi;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/spi/ExtendedLogger.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface ExtendedLogger implements org.apache.logging.log4j.Logger {

    // ========== МЕТОДЫ ==========

    public abstract boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, org.apache.logging.log4j.message.Message arg2, java.lang.Throwable arg3);

    public abstract boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.CharSequence arg2, java.lang.Throwable arg3);

    public abstract boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.Object arg2, java.lang.Throwable arg3);

    public abstract boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Throwable arg3);

    public abstract boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2);

    public abstract boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object[] arg3);

    public abstract boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3);

    public abstract boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4);

    public abstract boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5);

    public abstract boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6);

    public abstract boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7);

    public abstract boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8);

    public abstract boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9);

    public abstract boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10);

    public abstract boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11);

    public abstract boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11, java.lang.Object arg12);

    public abstract void logIfEnabled(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, org.apache.logging.log4j.message.Message arg3, java.lang.Throwable arg4);

    public abstract void logIfEnabled(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.CharSequence arg3, java.lang.Throwable arg4);

    public abstract void logIfEnabled(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.Object arg3, java.lang.Throwable arg4);

    public abstract void logIfEnabled(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Throwable arg4);

    public abstract void logIfEnabled(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3);

    public abstract void logIfEnabled(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object[] arg4);

    public abstract void logIfEnabled(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4);

    public abstract void logIfEnabled(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5);

    public abstract void logIfEnabled(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6);

    public abstract void logIfEnabled(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7);

    public abstract void logIfEnabled(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8);

    public abstract void logIfEnabled(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9);

    public abstract void logIfEnabled(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10);

    public abstract void logIfEnabled(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11);

    public abstract void logIfEnabled(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11, java.lang.Object arg12);

    public abstract void logIfEnabled(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11, java.lang.Object arg12, java.lang.Object arg13);

    public abstract void logMessage(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, org.apache.logging.log4j.message.Message arg3, java.lang.Throwable arg4);

    public abstract void logIfEnabled(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, org.apache.logging.log4j.util.MessageSupplier arg3, java.lang.Throwable arg4);

    public abstract void logIfEnabled(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, org.apache.logging.log4j.util.Supplier[] arg4);

    public abstract void logIfEnabled(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, org.apache.logging.log4j.util.Supplier arg3, java.lang.Throwable arg4);

}
