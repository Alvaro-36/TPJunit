package Test;
import Main.SegundoEjercicio.ConversorTemperatura;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.RoundingMode;

public class ConversorTemperaturaTest {

    //Compruebo que la salida sea correcta comparando con un valor conocido
    @Test
    public void fahrACelcius() {
        ConversorTemperatura conversor = new ConversorTemperatura();
        double fahrenheitACelcius = conversor.convertirACelcius(99);
        Assertions.assertEquals(37.2222, fahrenheitACelcius);
    }

    @Test
    public void celciusAFahrenheit() {
        ConversorTemperatura conversor = new ConversorTemperatura();
        double celciusAFahrenheit = conversor.convertirAFahrenheit(80);
        Assertions.assertEquals(176, celciusAFahrenheit);
    }

    @Test
    public void celciusAFahrenheit2() {
        ConversorTemperatura conversor = new ConversorTemperatura();
        double celciusAFahrenheit = conversor.convertirAFahrenheit(0);
        Assertions.assertEquals(32, celciusAFahrenheit);
    }


}
