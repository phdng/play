import java.util.Arrays;

public final class E4 {
    public final int a;
    public int b;
    public Object c;

    public E4(int v) {
        this.a = v;
        if(v != 3) {
            super();
            this.b = 0;
            this.c = new StringBuilder();
            return;
        }
        super();
    }

    public E4(int v, int v1, Object object0) {
        this.a = v1;
        this.c = object0;
        this.b = v;
        super();
    }

    public E4(int v, Wi[] arr_wi) {
        this.a = 2;
        super();
        this.b = v;
        this.c = arr_wi;
    }

    public void a(long v) {
        int v1 = this.b;
        for(int v2 = 0; true; ++v2) {
            if(v2 >= v1) {
                int v3 = this.b;
                long[] arr_v = (long[])this.c;
                if(v3 >= arr_v.length) {
                    this.c = Arrays.copyOf(arr_v, Math.max(v3 + 1, arr_v.length * 2));
                }
                ((long[])this.c)[v3] = v;
                if(v3 < this.b) {
                    break;
                }
                this.b = v3 + 1;
                break;
            }
            if(((long[])this.c)[v2] == v) {
                break;
            }
        }
    }

    public void b(int v) {
        int v1 = this.b;
        if(v < v1) {
            while(v < v1 - 1) {
                long[] arr_v = (long[])this.c;
                arr_v[v] = arr_v[v + 1];
                ++v;
            }
            --this.b;
        }
    }

    @Override
    public String toString() {
        String s;
        if(this.a != 0) {
            return super.toString();
        }
        StringBuilder stringBuilder0 = new StringBuilder("AnimationResult(endReason=");
        switch(this.b) {
            case 1: {
                s = "BoundReached";
                break;
            }
            case 2: {
                s = "Finished";
                break;
            }
            default: {
                s = "null";
            }
        }
        stringBuilder0.append(s);
        stringBuilder0.append(", endState=");
        stringBuilder0.append(((H4)this.c));
        stringBuilder0.append(')');
        return stringBuilder0.toString();
    }
}

