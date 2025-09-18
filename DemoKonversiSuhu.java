public class DemoKonversiSuhu {
    public static void main(String[] args) {
        KonversiSuhu2 suhu = new KonversiSuhu2();

        double c = 25;  // contoh input Celcius
        double f = suhu.celciusToFahrenheit(c);
        double r1 = suhu.celciusToReamur(c);
        double r2 = suhu.fahrenheitToReamur(f);

        System.out.println("Konversi Suhu dari Celcius:");
        System.out.println(c + " C = " + f + " F");
        System.out.println(c + " C = " + r1 + " R");
        System.out.println("\nKonversi Suhu dari Fahrenheit:");
        System.out.println(f + " F = " + r2 + " R");
    }
}
