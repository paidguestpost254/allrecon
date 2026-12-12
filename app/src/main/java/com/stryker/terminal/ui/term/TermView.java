package com.stryker.terminal.ui.term;
import android.content.Context;
import android.widget.FrameLayout;
public class TermView extends FrameLayout {
    public TermView(Context ctx) { super(ctx); }
    public void write(String text) {}
    public void send(String text) {}
    public void resize(int cols, int rows) {}
}
