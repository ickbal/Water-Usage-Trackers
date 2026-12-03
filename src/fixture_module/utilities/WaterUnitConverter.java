
package utilities;

public class WaterUnitConverter {

    public static double litresToCubicMetres(double litres) {
        return litres / 1000.0;
    }

    public static double cubicMetresToLitres(double cubicMetres) {
        return cubicMetres * 1000.0;
    }
}

