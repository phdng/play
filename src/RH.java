import android.graphics.Rect;
import android.view.ActionMode.Callback2;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;

public final class Rh extends ActionMode.Callback2 {
    public final bH a;

    public Rh(bH bH0) {
        this.a = bH0;
    }

    @Override  // android.view.ActionMode$Callback
    public final boolean onActionItemClicked(ActionMode actionMode0, MenuItem menuItem0) {
        bH bH0 = this.a;
        bH0.getClass();
        int v = menuItem0.getItemId();
        if(v == 0) {
            Zi zi0 = bH0.c;
            if(zi0 != null) {
                zi0.c();
            }
        }
        else if(v == 1) {
            Zi zi1 = bH0.d;
            if(zi1 != null) {
                zi1.c();
            }
        }
        else {
            switch(v) {
                case 2: {
                    Zi zi2 = bH0.e;
                    if(zi2 != null) {
                        zi2.c();
                    }
                    break;
                }
                case 3: {
                    Zi zi3 = bH0.f;
                    if(zi3 != null) {
                        zi3.c();
                    }
                    break;
                }
                default: {
                    return false;
                }
            }
        }
        if(actionMode0 != null) {
            actionMode0.finish();
            return true;
        }
        return true;
    }

    @Override  // android.view.ActionMode$Callback
    public final boolean onCreateActionMode(ActionMode actionMode0, Menu menu0) {
        bH bH0 = this.a;
        bH0.getClass();
        if(menu0 == null) {
            throw new IllegalArgumentException("onCreateActionMode requires a non-null menu");
        }
        if(actionMode0 == null) {
            throw new IllegalArgumentException("onCreateActionMode requires a non-null mode");
        }
        if(bH0.c != null) {
            bH.a(1, menu0);
        }
        if(bH0.d != null) {
            bH.a(2, menu0);
        }
        if(bH0.e != null) {
            bH.a(3, menu0);
        }
        if(bH0.f != null) {
            bH.a(4, menu0);
        }
        return true;
    }

    @Override  // android.view.ActionMode$Callback
    public final void onDestroyActionMode(ActionMode actionMode0) {
        Zi zi0 = this.a.a;
        if(zi0 != null) {
            zi0.c();
        }
    }

    @Override  // android.view.ActionMode$Callback2
    public final void onGetContentRect(ActionMode actionMode0, View view0, Rect rect0) {
        Vy vy0 = this.a.b;
        if(rect0 != null) {
            rect0.set(((int)vy0.a), ((int)vy0.b), ((int)vy0.c), ((int)vy0.d));
        }
    }

    @Override  // android.view.ActionMode$Callback
    public final boolean onPrepareActionMode(ActionMode actionMode0, Menu menu0) {
        bH bH0 = this.a;
        bH0.getClass();
        if(actionMode0 != null && menu0 != null) {
            bH.b(menu0, 1, bH0.c);
            bH.b(menu0, 2, bH0.d);
            bH.b(menu0, 3, bH0.e);
            bH.b(menu0, 4, bH0.f);
            return true;
        }
        return false;
    }
}

