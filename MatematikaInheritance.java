public class MatematikaInheritance {
    public static void main(String[] args) {
        Matematika2 mtk = new Matematika2();

        System.out.println("Pertambahan: 20 + 10 = " + mtk.pertambahan(20, 10));
        System.out.println("Pengurangan: 20 - 10 = " + mtk.pengurangan(20, 10));
        System.out.println("Perkalian  : 10 * 3 = " + mtk.perkalian(10, 3));
        System.out.println("Pembagian  : 21 / 2 = " + mtk.pembagian(21, 2));
        System.out.println("Modulus    : 21 % 2 = " + mtk.modulus(21, 2));
    }
}
