package com.sun.jna.platform.unix;

// Декомпилировано с демаппингом из: com/sun/jna/platform/unix/X11$XEvent.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class X11$XEvent extends com.sun.jna.Union {

    // ========== ПОЛЯ ==========
    public int type;
    public com.sun.jna.platform.unix.X11$XAnyEvent xany;
    public com.sun.jna.platform.unix.X11$XKeyEvent xkey;
    public com.sun.jna.platform.unix.X11$XButtonEvent xbutton;
    public com.sun.jna.platform.unix.X11$XMotionEvent xmotion;
    public com.sun.jna.platform.unix.X11$XCrossingEvent xcrossing;
    public com.sun.jna.platform.unix.X11$XFocusChangeEvent xfocus;
    public com.sun.jna.platform.unix.X11$XExposeEvent xexpose;
    public com.sun.jna.platform.unix.X11$XGraphicsExposeEvent xgraphicsexpose;
    public com.sun.jna.platform.unix.X11$XNoExposeEvent xnoexpose;
    public com.sun.jna.platform.unix.X11$XVisibilityEvent xvisibility;
    public com.sun.jna.platform.unix.X11$XCreateWindowEvent xcreatewindow;
    public com.sun.jna.platform.unix.X11$XDestroyWindowEvent xdestroywindow;
    public com.sun.jna.platform.unix.X11$XUnmapEvent xunmap;
    public com.sun.jna.platform.unix.X11$XMapEvent xmap;
    public com.sun.jna.platform.unix.X11$XMapRequestEvent xmaprequest;
    public com.sun.jna.platform.unix.X11$XReparentEvent xreparent;
    public com.sun.jna.platform.unix.X11$XConfigureEvent xconfigure;
    public com.sun.jna.platform.unix.X11$XGravityEvent xgravity;
    public com.sun.jna.platform.unix.X11$XResizeRequestEvent xresizerequest;
    public com.sun.jna.platform.unix.X11$XConfigureRequestEvent xconfigurerequest;
    public com.sun.jna.platform.unix.X11$XCirculateEvent xcirculate;
    public com.sun.jna.platform.unix.X11$XCirculateRequestEvent xcirculaterequest;
    public com.sun.jna.platform.unix.X11$XPropertyEvent xproperty;
    public com.sun.jna.platform.unix.X11$XSelectionClearEvent xselectionclear;
    public com.sun.jna.platform.unix.X11$XSelectionRequestEvent xselectionrequest;
    public com.sun.jna.platform.unix.X11$XSelectionEvent xselection;
    public com.sun.jna.platform.unix.X11$XColormapEvent xcolormap;
    public com.sun.jna.platform.unix.X11$XClientMessageEvent xclient;
    public com.sun.jna.platform.unix.X11$XMappingEvent xmapping;
    public com.sun.jna.platform.unix.X11$XErrorEvent xerror;
    public com.sun.jna.platform.unix.X11$XKeymapEvent xkeymap;
    public com.sun.jna.NativeLong[] pad;

    // ========== МЕТОДЫ ==========

    public X11$XEvent() {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.jna.Union.<init>
        // Доступ к полям: com.sun.jna.platform.unix.X11$XEvent.pad
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
