package com.sun.jna.platform.unix;

// Декомпилировано с демаппингом из: com/sun/jna/platform/unix/X11.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface X11 implements com.sun.jna.Library {

    // ========== ПОЛЯ ==========
    public static final com.sun.jna.platform.unix.X11 INSTANCE;
    public static final int XK_0 = 48;
    public static final int XK_9 = 57;
    public static final int XK_A = 65;
    public static final int XK_Z = 90;
    public static final int XK_a = 97;
    public static final int XK_z = 122;
    public static final int XK_Shift_L = 65505;
    public static final int XK_Shift_R = 65505;
    public static final int XK_Control_L = 65507;
    public static final int XK_Control_R = 65508;
    public static final int XK_CapsLock = 65509;
    public static final int XK_ShiftLock = 65510;
    public static final int XK_Meta_L = 65511;
    public static final int XK_Meta_R = 65512;
    public static final int XK_Alt_L = 65513;
    public static final int XK_Alt_R = 65514;
    public static final int VisualNoMask = 0;
    public static final int VisualIDMask = 1;
    public static final int VisualScreenMask = 2;
    public static final int VisualDepthMask = 4;
    public static final int VisualClassMask = 8;
    public static final int VisualRedMaskMask = 16;
    public static final int VisualGreenMaskMask = 32;
    public static final int VisualBlueMaskMask = 64;
    public static final int VisualColormapSizeMask = 128;
    public static final int VisualBitsPerRGBMask = 256;
    public static final int VisualAllMask = 511;
    public static final com.sun.jna.platform.unix.X11$Atom XA_PRIMARY;
    public static final com.sun.jna.platform.unix.X11$Atom XA_SECONDARY;
    public static final com.sun.jna.platform.unix.X11$Atom XA_ARC;
    public static final com.sun.jna.platform.unix.X11$Atom XA_ATOM;
    public static final com.sun.jna.platform.unix.X11$Atom XA_BITMAP;
    public static final com.sun.jna.platform.unix.X11$Atom XA_CARDINAL;
    public static final com.sun.jna.platform.unix.X11$Atom XA_COLORMAP;
    public static final com.sun.jna.platform.unix.X11$Atom XA_CURSOR;
    public static final com.sun.jna.platform.unix.X11$Atom XA_CUT_BUFFER0;
    public static final com.sun.jna.platform.unix.X11$Atom XA_CUT_BUFFER1;
    public static final com.sun.jna.platform.unix.X11$Atom XA_CUT_BUFFER2;
    public static final com.sun.jna.platform.unix.X11$Atom XA_CUT_BUFFER3;
    public static final com.sun.jna.platform.unix.X11$Atom XA_CUT_BUFFER4;
    public static final com.sun.jna.platform.unix.X11$Atom XA_CUT_BUFFER5;
    public static final com.sun.jna.platform.unix.X11$Atom XA_CUT_BUFFER6;
    public static final com.sun.jna.platform.unix.X11$Atom XA_CUT_BUFFER7;
    public static final com.sun.jna.platform.unix.X11$Atom XA_DRAWABLE;
    public static final com.sun.jna.platform.unix.X11$Atom XA_FONT;
    public static final com.sun.jna.platform.unix.X11$Atom XA_INTEGER;
    public static final com.sun.jna.platform.unix.X11$Atom XA_PIXMAP;
    public static final com.sun.jna.platform.unix.X11$Atom XA_POINT;
    public static final com.sun.jna.platform.unix.X11$Atom XA_RECTANGLE;
    public static final com.sun.jna.platform.unix.X11$Atom XA_RESOURCE_MANAGER;
    public static final com.sun.jna.platform.unix.X11$Atom XA_RGB_COLOR_MAP;
    public static final com.sun.jna.platform.unix.X11$Atom XA_RGB_BEST_MAP;
    public static final com.sun.jna.platform.unix.X11$Atom XA_RGB_BLUE_MAP;
    public static final com.sun.jna.platform.unix.X11$Atom XA_RGB_DEFAULT_MAP;
    public static final com.sun.jna.platform.unix.X11$Atom XA_RGB_GRAY_MAP;
    public static final com.sun.jna.platform.unix.X11$Atom XA_RGB_GREEN_MAP;
    public static final com.sun.jna.platform.unix.X11$Atom XA_RGB_RED_MAP;
    public static final com.sun.jna.platform.unix.X11$Atom XA_STRING;
    public static final com.sun.jna.platform.unix.X11$Atom XA_VISUALID;
    public static final com.sun.jna.platform.unix.X11$Atom XA_WINDOW;
    public static final com.sun.jna.platform.unix.X11$Atom XA_WM_COMMAND;
    public static final com.sun.jna.platform.unix.X11$Atom XA_WM_HINTS;
    public static final com.sun.jna.platform.unix.X11$Atom XA_WM_CLIENT_MACHINE;
    public static final com.sun.jna.platform.unix.X11$Atom XA_WM_ICON_NAME;
    public static final com.sun.jna.platform.unix.X11$Atom XA_WM_ICON_SIZE;
    public static final com.sun.jna.platform.unix.X11$Atom XA_WM_NAME;
    public static final com.sun.jna.platform.unix.X11$Atom XA_WM_NORMAL_HINTS;
    public static final com.sun.jna.platform.unix.X11$Atom XA_WM_SIZE_HINTS;
    public static final com.sun.jna.platform.unix.X11$Atom XA_WM_ZOOM_HINTS;
    public static final com.sun.jna.platform.unix.X11$Atom XA_MIN_SPACE;
    public static final com.sun.jna.platform.unix.X11$Atom XA_NORM_SPACE;
    public static final com.sun.jna.platform.unix.X11$Atom XA_MAX_SPACE;
    public static final com.sun.jna.platform.unix.X11$Atom XA_END_SPACE;
    public static final com.sun.jna.platform.unix.X11$Atom XA_SUPERSCRIPT_X;
    public static final com.sun.jna.platform.unix.X11$Atom XA_SUPERSCRIPT_Y;
    public static final com.sun.jna.platform.unix.X11$Atom XA_SUBSCRIPT_X;
    public static final com.sun.jna.platform.unix.X11$Atom XA_SUBSCRIPT_Y;
    public static final com.sun.jna.platform.unix.X11$Atom XA_UNDERLINE_POSITION;
    public static final com.sun.jna.platform.unix.X11$Atom XA_UNDERLINE_THICKNESS;
    public static final com.sun.jna.platform.unix.X11$Atom XA_STRIKEOUT_ASCENT;
    public static final com.sun.jna.platform.unix.X11$Atom XA_STRIKEOUT_DESCENT;
    public static final com.sun.jna.platform.unix.X11$Atom XA_ITALIC_ANGLE;
    public static final com.sun.jna.platform.unix.X11$Atom XA_X_HEIGHT;
    public static final com.sun.jna.platform.unix.X11$Atom XA_QUAD_WIDTH;
    public static final com.sun.jna.platform.unix.X11$Atom XA_WEIGHT;
    public static final com.sun.jna.platform.unix.X11$Atom XA_POINT_SIZE;
    public static final com.sun.jna.platform.unix.X11$Atom XA_RESOLUTION;
    public static final com.sun.jna.platform.unix.X11$Atom XA_COPYRIGHT;
    public static final com.sun.jna.platform.unix.X11$Atom XA_NOTICE;
    public static final com.sun.jna.platform.unix.X11$Atom XA_FONT_NAME;
    public static final com.sun.jna.platform.unix.X11$Atom XA_FAMILY_NAME;
    public static final com.sun.jna.platform.unix.X11$Atom XA_FULL_NAME;
    public static final com.sun.jna.platform.unix.X11$Atom XA_CAP_HEIGHT;
    public static final com.sun.jna.platform.unix.X11$Atom XA_WM_CLASS;
    public static final com.sun.jna.platform.unix.X11$Atom XA_WM_TRANSIENT_FOR;
    public static final com.sun.jna.platform.unix.X11$Atom XA_LAST_PREDEFINED;
    public static final int None = 0;
    public static final int ParentRelative = 1;
    public static final int CopyFromParent = 0;
    public static final int PointerWindow = 0;
    public static final int InputFocus = 1;
    public static final int PointerRoot = 1;
    public static final int AnyPropertyType = 0;
    public static final int AnyKey = 0;
    public static final int AnyButton = 0;
    public static final int AllTemporary = 0;
    public static final int CurrentTime = 0;
    public static final int NoSymbol = 0;
    public static final int NoEventMask = 0;
    public static final int KeyPressMask = 1;
    public static final int KeyReleaseMask = 2;
    public static final int ButtonPressMask = 4;
    public static final int ButtonReleaseMask = 8;
    public static final int EnterWindowMask = 16;
    public static final int LeaveWindowMask = 32;
    public static final int PointerMotionMask = 64;
    public static final int PointerMotionHintMask = 128;
    public static final int Button1MotionMask = 256;
    public static final int Button2MotionMask = 512;
    public static final int Button3MotionMask = 1024;
    public static final int Button4MotionMask = 2048;
    public static final int Button5MotionMask = 4096;
    public static final int ButtonMotionMask = 8192;
    public static final int KeymapStateMask = 16384;
    public static final int ExposureMask = 32768;
    public static final int VisibilityChangeMask = 65536;
    public static final int StructureNotifyMask = 131072;
    public static final int ResizeRedirectMask = 262144;
    public static final int SubstructureNotifyMask = 524288;
    public static final int SubstructureRedirectMask = 1048576;
    public static final int FocusChangeMask = 2097152;
    public static final int PropertyChangeMask = 4194304;
    public static final int ColormapChangeMask = 8388608;
    public static final int OwnerGrabButtonMask = 16777216;
    public static final int KeyPress = 2;
    public static final int KeyRelease = 3;
    public static final int ButtonPress = 4;
    public static final int ButtonRelease = 5;
    public static final int MotionNotify = 6;
    public static final int EnterNotify = 7;
    public static final int LeaveNotify = 8;
    public static final int FocusIn = 9;
    public static final int FocusOut = 10;
    public static final int KeymapNotify = 11;
    public static final int Expose = 12;
    public static final int GraphicsExpose = 13;
    public static final int NoExpose = 14;
    public static final int VisibilityNotify = 15;
    public static final int CreateNotify = 16;
    public static final int DestroyNotify = 17;
    public static final int UnmapNotify = 18;
    public static final int MapNotify = 19;
    public static final int MapRequest = 20;
    public static final int ReparentNotify = 21;
    public static final int ConfigureNotify = 22;
    public static final int ConfigureRequest = 23;
    public static final int GravityNotify = 24;
    public static final int ResizeRequest = 25;
    public static final int CirculateNotify = 26;
    public static final int CirculateRequest = 27;
    public static final int PropertyNotify = 28;
    public static final int SelectionClear = 29;
    public static final int SelectionRequest = 30;
    public static final int SelectionNotify = 31;
    public static final int ColormapNotify = 32;
    public static final int ClientMessage = 33;
    public static final int MappingNotify = 34;
    public static final int LASTEvent = 35;
    public static final int ShiftMask = 1;
    public static final int LockMask = 2;
    public static final int ControlMask = 4;
    public static final int Mod1Mask = 8;
    public static final int Mod2Mask = 16;
    public static final int Mod3Mask = 32;
    public static final int Mod4Mask = 64;
    public static final int Mod5Mask = 128;
    public static final int ShiftMapIndex = 0;
    public static final int LockMapIndex = 1;
    public static final int ControlMapIndex = 2;
    public static final int Mod1MapIndex = 3;
    public static final int Mod2MapIndex = 4;
    public static final int Mod3MapIndex = 5;
    public static final int Mod4MapIndex = 6;
    public static final int Mod5MapIndex = 7;
    public static final int Button1Mask = 256;
    public static final int Button2Mask = 512;
    public static final int Button3Mask = 1024;
    public static final int Button4Mask = 2048;
    public static final int Button5Mask = 4096;
    public static final int AnyModifier = 32768;
    public static final int Button1 = 1;
    public static final int Button2 = 2;
    public static final int Button3 = 3;
    public static final int Button4 = 4;
    public static final int Button5 = 5;
    public static final int NotifyNormal = 0;
    public static final int NotifyGrab = 1;
    public static final int NotifyUngrab = 2;
    public static final int NotifyWhileGrabbed = 3;
    public static final int NotifyHint = 1;
    public static final int NotifyAncestor = 0;
    public static final int NotifyVirtual = 1;
    public static final int NotifyInferior = 2;
    public static final int NotifyNonlinear = 3;
    public static final int NotifyNonlinearVirtual = 4;
    public static final int NotifyPointer = 5;
    public static final int NotifyPointerRoot = 6;
    public static final int NotifyDetailNone = 7;
    public static final int VisibilityUnobscured = 0;
    public static final int VisibilityPartiallyObscured = 1;
    public static final int VisibilityFullyObscured = 2;
    public static final int PlaceOnTop = 0;
    public static final int PlaceOnBottom = 1;
    public static final int FamilyInternet = 0;
    public static final int FamilyDECnet = 1;
    public static final int FamilyChaos = 2;
    public static final int FamilyInternet6 = 6;
    public static final int FamilyServerInterpreted = 5;
    public static final int PropertyNewValue = 0;
    public static final int PropertyDelete = 1;
    public static final int ColormapUninstalled = 0;
    public static final int ColormapInstalled = 1;
    public static final int GrabModeSync = 0;
    public static final int GrabModeAsync = 1;
    public static final int GrabSuccess = 0;
    public static final int AlreadyGrabbed = 1;
    public static final int GrabInvalidTime = 2;
    public static final int GrabNotViewable = 3;
    public static final int GrabFrozen = 4;
    public static final int AsyncPointer = 0;
    public static final int SyncPointer = 1;
    public static final int ReplayPointer = 2;
    public static final int AsyncKeyboard = 3;
    public static final int SyncKeyboard = 4;
    public static final int ReplayKeyboard = 5;
    public static final int AsyncBoth = 6;
    public static final int SyncBoth = 7;
    public static final int RevertToNone = 0;
    public static final int RevertToPointerRoot = 1;
    public static final int RevertToParent = 2;
    public static final int Success = 0;
    public static final int BadRequest = 1;
    public static final int BadValue = 2;
    public static final int BadWindow = 3;
    public static final int BadPixmap = 4;
    public static final int BadAtom = 5;
    public static final int BadCursor = 6;
    public static final int BadFont = 7;
    public static final int BadMatch = 8;
    public static final int BadDrawable = 9;
    public static final int BadAccess = 10;
    public static final int BadAlloc = 11;
    public static final int BadColor = 12;
    public static final int BadGC = 13;
    public static final int BadIDChoice = 14;
    public static final int BadName = 15;
    public static final int BadLength = 16;
    public static final int BadImplementation = 17;
    public static final int FirstExtensionError = 128;
    public static final int LastExtensionError = 255;
    public static final int InputOutput = 1;
    public static final int InputOnly = 2;
    public static final int CWBackPixmap = 1;
    public static final int CWBackPixel = 2;
    public static final int CWBorderPixmap = 4;
    public static final int CWBorderPixel = 8;
    public static final int CWBitGravity = 16;
    public static final int CWWinGravity = 32;
    public static final int CWBackingStore = 64;
    public static final int CWBackingPlanes = 128;
    public static final int CWBackingPixel = 256;
    public static final int CWOverrideRedirect = 512;
    public static final int CWSaveUnder = 1024;
    public static final int CWEventMask = 2048;
    public static final int CWDontPropagate = 4096;
    public static final int CWColormap = 8192;
    public static final int CWCursor = 16384;
    public static final int CWX = 1;
    public static final int CWY = 2;
    public static final int CWWidth = 4;
    public static final int CWHeight = 8;
    public static final int CWBorderWidth = 16;
    public static final int CWSibling = 32;
    public static final int CWStackMode = 64;
    public static final int ForgetGravity = 0;
    public static final int NorthWestGravity = 1;
    public static final int NorthGravity = 2;
    public static final int NorthEastGravity = 3;
    public static final int WestGravity = 4;
    public static final int CenterGravity = 5;
    public static final int EastGravity = 6;
    public static final int SouthWestGravity = 7;
    public static final int SouthGravity = 8;
    public static final int SouthEastGravity = 9;
    public static final int StaticGravity = 10;
    public static final int UnmapGravity = 0;
    public static final int NotUseful = 0;
    public static final int WhenMapped = 1;
    public static final int Always = 2;
    public static final int IsUnmapped = 0;
    public static final int IsUnviewable = 1;
    public static final int IsViewable = 2;
    public static final int SetModeInsert = 0;
    public static final int SetModeDelete = 1;
    public static final int DestroyAll = 0;
    public static final int RetainPermanent = 1;
    public static final int RetainTemporary = 2;
    public static final int Above = 0;
    public static final int Below = 1;
    public static final int TopIf = 2;
    public static final int BottomIf = 3;
    public static final int Opposite = 4;
    public static final int RaiseLowest = 0;
    public static final int LowerHighest = 1;
    public static final int PropModeReplace = 0;
    public static final int PropModePrepend = 1;
    public static final int PropModeAppend = 2;
    public static final int GXclear = 0;
    public static final int GXand = 1;
    public static final int GXandReverse = 2;
    public static final int GXcopy = 3;
    public static final int GXandInverted = 4;
    public static final int GXnoop = 5;
    public static final int GXxor = 6;
    public static final int GXor = 7;
    public static final int GXnor = 8;
    public static final int GXequiv = 9;
    public static final int GXinvert = 10;
    public static final int GXorReverse = 11;
    public static final int GXcopyInverted = 12;
    public static final int GXorInverted = 13;
    public static final int GXnand = 14;
    public static final int GXset = 15;
    public static final int LineSolid = 0;
    public static final int LineOnOffDash = 1;
    public static final int LineDoubleDash = 2;
    public static final int CapNotLast = 0;
    public static final int CapButt = 1;
    public static final int CapRound = 2;
    public static final int CapProjecting = 3;
    public static final int JoinMiter = 0;
    public static final int JoinRound = 1;
    public static final int JoinBevel = 2;
    public static final int FillSolid = 0;
    public static final int FillTiled = 1;
    public static final int FillStippled = 2;
    public static final int FillOpaqueStippled = 3;
    public static final int EvenOddRule = 0;
    public static final int WindingRule = 1;
    public static final int ClipByChildren = 0;
    public static final int IncludeInferiors = 1;
    public static final int Unsorted = 0;
    public static final int YSorted = 1;
    public static final int YXSorted = 2;
    public static final int YXBanded = 3;
    public static final int CoordModeOrigin = 0;
    public static final int CoordModePrevious = 1;
    public static final int Complex = 0;
    public static final int Nonconvex = 1;
    public static final int Convex = 2;
    public static final int ArcChord = 0;
    public static final int ArcPieSlice = 1;
    public static final int GCFunction = 1;
    public static final int GCPlaneMask = 2;
    public static final int GCForeground = 4;
    public static final int GCBackground = 8;
    public static final int GCLineWidth = 16;
    public static final int GCLineStyle = 32;
    public static final int GCCapStyle = 64;
    public static final int GCJoinStyle = 128;
    public static final int GCFillStyle = 256;
    public static final int GCFillRule = 512;
    public static final int GCTile = 1024;
    public static final int GCStipple = 2048;
    public static final int GCTileStipXOrigin = 4096;
    public static final int GCTileStipYOrigin = 8192;
    public static final int GCFont = 16384;
    public static final int GCSubwindowMode = 32768;
    public static final int GCGraphicsExposures = 65536;
    public static final int GCClipXOrigin = 131072;
    public static final int GCClipYOrigin = 262144;
    public static final int GCClipMask = 524288;
    public static final int GCDashOffset = 1048576;
    public static final int GCDashList = 2097152;
    public static final int GCArcMode = 4194304;
    public static final int GCLastBit = 22;
    public static final int FontLeftToRight = 0;
    public static final int FontRightToLeft = 1;
    public static final int FontChange = 255;
    public static final int XYBitmap = 0;
    public static final int XYPixmap = 1;
    public static final int ZPixmap = 2;
    public static final int AllocNone = 0;
    public static final int AllocAll = 1;
    public static final int DoRed = 1;
    public static final int DoGreen = 2;
    public static final int DoBlue = 4;
    public static final int CursorShape = 0;
    public static final int TileShape = 1;
    public static final int StippleShape = 2;
    public static final int AutoRepeatModeOff = 0;
    public static final int AutoRepeatModeOn = 1;
    public static final int AutoRepeatModeDefault = 2;
    public static final int LedModeOff = 0;
    public static final int LedModeOn = 1;
    public static final int KBKeyClickPercent = 1;
    public static final int KBBellPercent = 2;
    public static final int KBBellPitch = 4;
    public static final int KBBellDuration = 8;
    public static final int KBLed = 16;
    public static final int KBLedMode = 32;
    public static final int KBKey = 64;
    public static final int KBAutoRepeatMode = 128;
    public static final int MappingSuccess = 0;
    public static final int MappingBusy = 1;
    public static final int MappingFailed = 2;
    public static final int MappingModifier = 0;
    public static final int MappingKeyboard = 1;
    public static final int MappingPointer = 2;
    public static final int DontPreferBlanking = 0;
    public static final int PreferBlanking = 1;
    public static final int DefaultBlanking = 2;
    public static final int DisableScreenSaver = 0;
    public static final int DisableScreenInterval = 0;
    public static final int DontAllowExposures = 0;
    public static final int AllowExposures = 1;
    public static final int DefaultExposures = 2;
    public static final int ScreenSaverReset = 0;
    public static final int ScreenSaverActive = 1;
    public static final int HostInsert = 0;
    public static final int HostDelete = 1;
    public static final int EnableAccess = 1;
    public static final int DisableAccess = 0;
    public static final int StaticGray = 0;
    public static final int GrayScale = 1;
    public static final int StaticColor = 2;
    public static final int PseudoColor = 3;
    public static final int TrueColor = 4;
    public static final int DirectColor = 5;
    public static final int LSBFirst = 0;
    public static final int MSBFirst = 1;

    // ========== МЕТОДЫ ==========

    public abstract com.sun.jna.platform.unix.X11$Display XOpenDisplay(java.lang.String arg0);

    public abstract int XGetErrorText(com.sun.jna.platform.unix.X11$Display arg0, int arg1, byte[] arg2, int arg3);

    public abstract int XDefaultScreen(com.sun.jna.platform.unix.X11$Display arg0);

    public abstract com.sun.jna.platform.unix.X11$Screen DefaultScreenOfDisplay(com.sun.jna.platform.unix.X11$Display arg0);

    public abstract com.sun.jna.platform.unix.X11$Visual XDefaultVisual(com.sun.jna.platform.unix.X11$Display arg0, int arg1);

    public abstract com.sun.jna.platform.unix.X11$Colormap XDefaultColormap(com.sun.jna.platform.unix.X11$Display arg0, int arg1);

    public abstract int XDisplayWidth(com.sun.jna.platform.unix.X11$Display arg0, int arg1);

    public abstract int XDisplayHeight(com.sun.jna.platform.unix.X11$Display arg0, int arg1);

    public abstract com.sun.jna.platform.unix.X11$Window XDefaultRootWindow(com.sun.jna.platform.unix.X11$Display arg0);

    public abstract com.sun.jna.platform.unix.X11$Window XRootWindow(com.sun.jna.platform.unix.X11$Display arg0, int arg1);

    public abstract int XAllocNamedColor(com.sun.jna.platform.unix.X11$Display arg0, int arg1, java.lang.String arg2, com.sun.jna.Pointer arg3, com.sun.jna.Pointer arg4);

    public abstract com.sun.jna.platform.unix.X11$XSizeHints XAllocSizeHints();

    public abstract void XSetWMProperties(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Window arg1, java.lang.String arg2, java.lang.String arg3, java.lang.String[] arg4, int arg5, com.sun.jna.platform.unix.X11$XSizeHints arg6, com.sun.jna.Pointer arg7, com.sun.jna.Pointer arg8);

    public abstract int XFree(com.sun.jna.Pointer arg0);

    public abstract com.sun.jna.platform.unix.X11$Window XCreateSimpleWindow(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Window arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8);

    public abstract com.sun.jna.platform.unix.X11$Pixmap XCreateBitmapFromData(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Window arg1, com.sun.jna.Pointer arg2, int arg3, int arg4);

    public abstract int XMapWindow(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Window arg1);

    public abstract int XMapRaised(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Window arg1);

    public abstract int XMapSubwindows(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Window arg1);

    public abstract int XFlush(com.sun.jna.platform.unix.X11$Display arg0);

    public abstract int XSync(com.sun.jna.platform.unix.X11$Display arg0, boolean arg1);

    public abstract int XEventsQueued(com.sun.jna.platform.unix.X11$Display arg0, int arg1);

    public abstract int XPending(com.sun.jna.platform.unix.X11$Display arg0);

    public abstract int XUnmapWindow(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Window arg1);

    public abstract int XDestroyWindow(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Window arg1);

    public abstract int XCloseDisplay(com.sun.jna.platform.unix.X11$Display arg0);

    public abstract int XClearWindow(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Window arg1);

    public abstract int XClearArea(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Window arg1, int arg2, int arg3, int arg4, int arg5, int arg6);

    public abstract com.sun.jna.platform.unix.X11$Pixmap XCreatePixmap(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Drawable arg1, int arg2, int arg3, int arg4);

    public abstract int XFreePixmap(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Pixmap arg1);

    public abstract com.sun.jna.platform.unix.X11$GC XCreateGC(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Drawable arg1, com.sun.jna.NativeLong arg2, com.sun.jna.platform.unix.X11$XGCValues arg3);

    public abstract int XSetFillRule(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$GC arg1, int arg2);

    public abstract int XFreeGC(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$GC arg1);

    public abstract int XDrawPoint(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Drawable arg1, com.sun.jna.platform.unix.X11$GC arg2, int arg3, int arg4);

    public abstract int XDrawPoints(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Drawable arg1, com.sun.jna.platform.unix.X11$GC arg2, com.sun.jna.platform.unix.X11$XPoint[] arg3, int arg4, int arg5);

    public abstract int XFillRectangle(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Drawable arg1, com.sun.jna.platform.unix.X11$GC arg2, int arg3, int arg4, int arg5, int arg6);

    public abstract int XFillRectangles(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Drawable arg1, com.sun.jna.platform.unix.X11$GC arg2, com.sun.jna.platform.unix.X11$XRectangle[] arg3, int arg4);

    public abstract int XSetForeground(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$GC arg1, com.sun.jna.NativeLong arg2);

    public abstract int XSetBackground(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$GC arg1, com.sun.jna.NativeLong arg2);

    public abstract int XFillArc(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Drawable arg1, com.sun.jna.platform.unix.X11$GC arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8);

    public abstract int XFillPolygon(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Drawable arg1, com.sun.jna.platform.unix.X11$GC arg2, com.sun.jna.platform.unix.X11$XPoint[] arg3, int arg4, int arg5, int arg6);

    public abstract int XQueryTree(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Window arg1, com.sun.jna.platform.unix.X11$WindowByReference arg2, com.sun.jna.platform.unix.X11$WindowByReference arg3, com.sun.jna.ptr.PointerByReference arg4, com.sun.jna.ptr.IntByReference arg5);

    public abstract boolean XQueryPointer(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Window arg1, com.sun.jna.platform.unix.X11$WindowByReference arg2, com.sun.jna.platform.unix.X11$WindowByReference arg3, com.sun.jna.ptr.IntByReference arg4, com.sun.jna.ptr.IntByReference arg5, com.sun.jna.ptr.IntByReference arg6, com.sun.jna.ptr.IntByReference arg7, com.sun.jna.ptr.IntByReference arg8);

    public abstract int XGetWindowAttributes(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Window arg1, com.sun.jna.platform.unix.X11$XWindowAttributes arg2);

    public abstract int XChangeWindowAttributes(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Window arg1, com.sun.jna.NativeLong arg2, com.sun.jna.platform.unix.X11$XSetWindowAttributes arg3);

    public abstract int XGetGeometry(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Drawable arg1, com.sun.jna.platform.unix.X11$WindowByReference arg2, com.sun.jna.ptr.IntByReference arg3, com.sun.jna.ptr.IntByReference arg4, com.sun.jna.ptr.IntByReference arg5, com.sun.jna.ptr.IntByReference arg6, com.sun.jna.ptr.IntByReference arg7, com.sun.jna.ptr.IntByReference arg8);

    public abstract boolean XTranslateCoordinates(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Window arg1, com.sun.jna.platform.unix.X11$Window arg2, int arg3, int arg4, com.sun.jna.ptr.IntByReference arg5, com.sun.jna.ptr.IntByReference arg6, com.sun.jna.platform.unix.X11$WindowByReference arg7);

    public abstract int XSelectInput(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Window arg1, com.sun.jna.NativeLong arg2);

    public abstract int XSendEvent(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Window arg1, int arg2, com.sun.jna.NativeLong arg3, com.sun.jna.platform.unix.X11$XEvent arg4);

    public abstract int XNextEvent(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$XEvent arg1);

    public abstract int XPeekEvent(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$XEvent arg1);

    public abstract int XWindowEvent(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Window arg1, com.sun.jna.NativeLong arg2, com.sun.jna.platform.unix.X11$XEvent arg3);

    public abstract boolean XCheckWindowEvent(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Window arg1, com.sun.jna.NativeLong arg2, com.sun.jna.platform.unix.X11$XEvent arg3);

    public abstract int XMaskEvent(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.NativeLong arg1, com.sun.jna.platform.unix.X11$XEvent arg2);

    public abstract boolean XCheckMaskEvent(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.NativeLong arg1, com.sun.jna.platform.unix.X11$XEvent arg2);

    public abstract boolean XCheckTypedEvent(com.sun.jna.platform.unix.X11$Display arg0, int arg1, com.sun.jna.platform.unix.X11$XEvent arg2);

    public abstract boolean XCheckTypedWindowEvent(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Window arg1, int arg2, com.sun.jna.platform.unix.X11$XEvent arg3);

    public abstract com.sun.jna.platform.unix.X11$XWMHints XGetWMHints(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Window arg1);

    public abstract int XGetWMName(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Window arg1, com.sun.jna.platform.unix.X11$XTextProperty arg2);

    public abstract com.sun.jna.platform.unix.X11$XVisualInfo XGetVisualInfo(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.NativeLong arg1, com.sun.jna.platform.unix.X11$XVisualInfo arg2, com.sun.jna.ptr.IntByReference arg3);

    public abstract com.sun.jna.platform.unix.X11$Colormap XCreateColormap(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Window arg1, com.sun.jna.platform.unix.X11$Visual arg2, int arg3);

    public abstract int XGetWindowProperty(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Window arg1, com.sun.jna.platform.unix.X11$Atom arg2, com.sun.jna.NativeLong arg3, com.sun.jna.NativeLong arg4, boolean arg5, com.sun.jna.platform.unix.X11$Atom arg6, com.sun.jna.platform.unix.X11$AtomByReference arg7, com.sun.jna.ptr.IntByReference arg8, com.sun.jna.ptr.NativeLongByReference arg9, com.sun.jna.ptr.NativeLongByReference arg10, com.sun.jna.ptr.PointerByReference arg11);

    public abstract int XChangeProperty(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Window arg1, com.sun.jna.platform.unix.X11$Atom arg2, com.sun.jna.platform.unix.X11$Atom arg3, int arg4, int arg5, com.sun.jna.Pointer arg6, int arg7);

    public abstract int XDeleteProperty(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Window arg1, com.sun.jna.platform.unix.X11$Atom arg2);

    public abstract com.sun.jna.platform.unix.X11$Atom XInternAtom(com.sun.jna.platform.unix.X11$Display arg0, java.lang.String arg1, boolean arg2);

    public abstract java.lang.String XGetAtomName(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Atom arg1);

    public abstract int XCopyArea(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Drawable arg1, com.sun.jna.platform.unix.X11$Drawable arg2, com.sun.jna.platform.unix.X11$GC arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9);

    public abstract com.sun.jna.platform.unix.X11$XImage XCreateImage(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Visual arg1, int arg2, int arg3, int arg4, com.sun.jna.Pointer arg5, int arg6, int arg7, int arg8, int arg9);

    public abstract int XPutImage(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Drawable arg1, com.sun.jna.platform.unix.X11$GC arg2, com.sun.jna.platform.unix.X11$XImage arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9);

    public abstract int XDestroyImage(com.sun.jna.platform.unix.X11$XImage arg0);

    public abstract com.sun.jna.platform.unix.X11$XErrorHandler XSetErrorHandler(com.sun.jna.platform.unix.X11$XErrorHandler arg0);

    public abstract java.lang.String XKeysymToString(com.sun.jna.platform.unix.X11$KeySym arg0);

    public abstract com.sun.jna.platform.unix.X11$KeySym XStringToKeysym(java.lang.String arg0);

    public abstract byte XKeysymToKeycode(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$KeySym arg1);

    public abstract com.sun.jna.platform.unix.X11$KeySym XKeycodeToKeysym(com.sun.jna.platform.unix.X11$Display arg0, byte arg1, int arg2);

    public abstract int XGrabKey(com.sun.jna.platform.unix.X11$Display arg0, int arg1, int arg2, com.sun.jna.platform.unix.X11$Window arg3, int arg4, int arg5, int arg6);

    public abstract int XUngrabKey(com.sun.jna.platform.unix.X11$Display arg0, int arg1, int arg2, com.sun.jna.platform.unix.X11$Window arg3);

    public abstract int XChangeKeyboardMapping(com.sun.jna.platform.unix.X11$Display arg0, int arg1, int arg2, com.sun.jna.platform.unix.X11$KeySym[] arg3, int arg4);

    public abstract com.sun.jna.platform.unix.X11$KeySym XGetKeyboardMapping(com.sun.jna.platform.unix.X11$Display arg0, byte arg1, int arg2, com.sun.jna.ptr.IntByReference arg3);

    public abstract int XDisplayKeycodes(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.ptr.IntByReference arg1, com.sun.jna.ptr.IntByReference arg2);

    public abstract int XSetModifierMapping(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$XModifierKeymapRef arg1);

    public abstract com.sun.jna.platform.unix.X11$XModifierKeymapRef XGetModifierMapping(com.sun.jna.platform.unix.X11$Display arg0);

    public abstract com.sun.jna.platform.unix.X11$XModifierKeymapRef XNewModifiermap(int arg0);

    public abstract com.sun.jna.platform.unix.X11$XModifierKeymapRef XInsertModifiermapEntry(com.sun.jna.platform.unix.X11$XModifierKeymapRef arg0, byte arg1, int arg2);

    public abstract com.sun.jna.platform.unix.X11$XModifierKeymapRef XDeleteModifiermapEntry(com.sun.jna.platform.unix.X11$XModifierKeymapRef arg0, byte arg1, int arg2);

    public abstract int XFreeModifiermap(com.sun.jna.platform.unix.X11$XModifierKeymapRef arg0);

    public abstract int XChangeKeyboardControl(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.NativeLong arg1, com.sun.jna.platform.unix.X11$XKeyboardControlRef arg2);

    public abstract int XGetKeyboardControl(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$XKeyboardStateRef arg1);

    public abstract int XAutoRepeatOn(com.sun.jna.platform.unix.X11$Display arg0);

    public abstract int XAutoRepeatOff(com.sun.jna.platform.unix.X11$Display arg0);

    public abstract int XBell(com.sun.jna.platform.unix.X11$Display arg0, int arg1);

    public abstract int XQueryKeymap(com.sun.jna.platform.unix.X11$Display arg0, byte[] arg1);

}
