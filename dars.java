import java.util.InputMismatchException;
import java.util.Scanner;

public class dars {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean davomEtish = true;

        while (davomEtish) {
            // Menyuni chiqarish
            System.out.println("\n=== MATEMATIK KALKULYATOR ===");
            System.out.println("1. Qo'shish (+)");
            System.out.println("2. Ayirish (-)");
            System.out.println("3. Ko'paytirish (*)");
            System.out.println("4. Bo'lish (/)");
            System.out.println("5. Darajaga oshirish (^)");
            System.out.println("6. Qoldiqni aniqlash (%)");
            System.out.println("0. Dasturdan chiqish");
            System.out.print("Amalni tanlang (0-6): ");

            int tanlov;
            try {
                tanlov = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Xatolik: Iltimos, faqat 0 dan 6 gacha bo'lgan butun son kiriting!");
                scanner.next(); // Noto'g'ri kiritilgan ma'lumotni tozalash
                continue;
            }


            if (tanlov == 0) {
                System.out.println("Dastur yakunlandi. Xayr!");
                davomEtish = false;
                continue;
            }

            // Menyu diapazonini tekshirish
            if (tanlov < 1 || tanlov > 6) {
                System.out.println("Xatolik: Noto'g'ri menyu raqami tanlandi! Qaytadan urinib ko'ring.");
                continue;
            }


            double son1, son2;
            try {
                System.out.print("Birinchi sonni kiriting: ");
                son1 = scanner.nextDouble();
                System.out.print("Ikkinchi sonni kiriting: ");
                son2 = scanner.nextDouble();
            } catch (InputMismatchException e) {
                System.out.println("Xatolik: Iltimos, faqat son kiriting!");
                scanner.next(); // Noto'g'ri kiritilgan ma'lumotni tozalash
                continue;
            }


            switch (tanlov) {
                case 1:
                    System.out.println("Natija: " + son1 + " + " + son2 + " = " + (son1 + son2));
                    break;
                case 2:
                    System.out.println("Natija: " + son1 + " - " + son2 + " = " + (son1 - son2));
                    break;
                case 3:
                    System.out.println("Natija: " + son1 + " * " + son2 + " = " + (son1 * son2));
                    break;
                case 4:
                    if (son2 == 0) {
                        System.out.println("Xatolik: Sonni nolga (0) bo'lish mumkin emas!");
                    } else {
                        System.out.println("Natija: " + son1 + " / " + son2 + " = " + (son1 / son2));
                    }
                    break;
                case 5:
                    double darajaNatija = Math.pow(son1, son2);
                    System.out.println("Natija: " + son1 + " ^ " + son2 + " = " + darajaNatija);
                    break;
                case 6:
                    if (son2 == 0) {
                        System.out.println("Xatolik: Nolga (0) bo'lgandagi qoldiqni topib bo'lmaydi!");
                    } else {
                        System.out.println("Natija: " + son1 + " % " + son2 + " = " + (son1 % son2));
                    }
                    break;
            }
        }

        scanner.close();
    }
}