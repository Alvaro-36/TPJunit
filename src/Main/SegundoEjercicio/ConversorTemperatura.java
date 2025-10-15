package Main.SegundoEjercicio;

public class ConversorTemperatura {
    public double convertirACelcius(float fahrenheit) {
        return Math.round(((fahrenheit - 32d) * 5d / 9d) * 10000d) / 10000d;
    }
    public double convertirAFahrenheit(float celcius) {

        return Math.round(( (celcius * 9 / 5 + 32)* 10000d) / 10000d);
    }
}
