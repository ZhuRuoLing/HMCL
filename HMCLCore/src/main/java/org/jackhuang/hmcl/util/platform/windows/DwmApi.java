package org.jackhuang.hmcl.util.platform.windows;

import com.sun.jna.Pointer;
import com.sun.jna.win32.StdCallLibrary;
import com.sun.jna.win32.W32APIOptions;
import org.jackhuang.hmcl.util.platform.NativeUtils;

public interface DwmApi extends StdCallLibrary {
    int DWMWA_SYSTEMBACKDROP_TYPE = 38;
    int DWM_WINDOW_CORNER_PREFERENCE = 33;

    DwmApi INSTANCE = com.sun.jna.Platform.isWindows() ? NativeUtils.load("Dwmapi", DwmApi.class, W32APIOptions.DEFAULT_OPTIONS) : null;

    long DwmSetWindowAttribute(
            long hwnd,
            int dwAttribute,
            Pointer pvAttribute,
            int cbAttribute
    );

    long DwmExtendFrameIntoClientArea(
            long hwnd,
            WinTypes.MARGIN margin
    );

    enum DWM_SYSTEMBACKDROP_TYPE {
        DWMSBT_AUTO,
        DWMSBT_NONE,
        DWMSBT_MAINWINDOW,
        DWMSBT_TRANSIENTWINDOW,
        DWMSBT_TABBEDWINDOW
    }

    enum DWM_WINDOW_CORNER_PREFERENCE_ENUM {
        DWMWCP_DEFAULT,
        DWMWCP_DONOTROUND,
        DWMWCP_ROUND,
        DWMWCP_ROUNDSMALL
    }
}
