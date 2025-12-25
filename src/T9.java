import android.graphics.ColorSpace.Named;
import android.graphics.ColorSpace.Rgb.TransferParameters;
import android.graphics.ColorSpace.Rgb;
import android.graphics.ColorSpace;

public abstract class T9 {
    public static float b(ColorSpace colorSpace0) {
        return colorSpace0.getMinValue(0);
    }

    public static int c(ColorSpace.Named colorSpace$Named0) [...] // Potential decryptor

    public static ColorSpace.Rgb.TransferParameters g(double f, double f1, double f2, double f3, double f4, double f5, double f6) {
        return new ColorSpace.Rgb.TransferParameters(f, f1, f2, f3, f4, f5, f6);
    }

    public static ColorSpace.Rgb i(Object object0) [...] // Inlined contents

    public static ColorSpace.Rgb j(String s, float[] arr_f, float[] arr_f1, ColorSpace.Rgb.TransferParameters colorSpace$Rgb$TransferParameters0) {
        return new ColorSpace.Rgb(s, arr_f, arr_f1, colorSpace$Rgb$TransferParameters0);
    }

    public static ColorSpace l(Object object0) [...] // Inlined contents

    public static boolean o(Object object0) {
        return object0 instanceof ColorSpace.Rgb;
    }

    public static float r(ColorSpace colorSpace0) {
        return colorSpace0.getMaxValue(0);
    }
}

