import com.allrecon.utils.AllReconLog;
package com.allrecon.utils;

import android.util.Log;

public class AllReconLog {
    public static void d(String tag, String msg) { Log.d(tag, msg); }
    public static void e(String tag, String msg) { Log.e(tag, msg); }
    public static void e(String tag, String msg, Throwable t) { Log.e(tag, msg, t); }
    public static void w(String tag, String msg) { Log.w(tag, msg); }
    public static void w(String tag, String msg, Throwable t) { Log.w(tag, msg, t); }
    public static void i(String tag, String msg) { Log.i(tag, msg); }
    public static void v(String tag, String msg) { Log.v(tag, msg); }
}
