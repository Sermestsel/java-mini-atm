import java.util.Scanner;

public class ATMApp {
    public static void bakiyeGoster(int bakiye) {
        System.out.println("Güncel Tutarınız: " + bakiye);
    }

    static void menu() {
        System.out.println("================");
        System.out.println("    JAVA ATM");
        System.out.println("================");
        System.out.println("Hoş geldiniz. Ne yapmak istiyorsunuz?");
        System.out.println("1- Bakiye Görüntüle");
        System.out.println("2- Para Yatır");
        System.out.println("3- Para Çek");
        System.out.println("4 -Çıkış");
        System.out.println("================");
        System.out.print("Seçiminiz :");
    }

    static int paraYatir(int para, int bakiye) {

        if (para <= 0) {
            System.out.print("0 veya eksi tutarda para yatıramazsınız.");
            return bakiye;

        }
        bakiye += para;
        return bakiye;
    }

    static int paraCek(int para, int bakiye) {
        if (para > bakiye) {
            System.out.println("Bakiyenizden daha büyük bir para çekimi yapamazsınız.");
            return bakiye;
        }

        if (para <= 0) {

            System.out.println("0 veya eksi tutarda para çekemezsiniz.  ");
            return bakiye;
        }
        bakiye -= para;
        return bakiye;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int bakiye = 5000;
        boolean devam=true;
        while (devam) {
            menu();
            int secim = sc.nextInt();
            switch (secim) {
                case 1:
                    bakiyeGoster(bakiye);
                    break;
                case 2:
                    System.out.print("Ne kadar yatıracaksınız? ");

                    int eskiBakiyeYatir = bakiye;
                    int yatirilacakPara = sc.nextInt();
                    bakiye = paraYatir(yatirilacakPara, bakiye);
                    if (eskiBakiyeYatir != bakiye) {
                        System.out.println(yatirilacakPara + " TL Başarıyla Yatırıldı.");
                    }
                    bakiyeGoster(bakiye);
                    break;

                case 3:
                    int eskiBakiyeCek=bakiye;
                    System.out.print("Ne kadar çekeceksiniz? ");
                    eskiBakiyeCek = bakiye;
                    int cekilecekPara = sc.nextInt();

                    bakiye = paraCek(cekilecekPara, bakiye);

                    if (eskiBakiyeCek != bakiye) {
                        System.out.println(cekilecekPara + " Tl Başarıyla Çekildi.");
                    }
                    bakiyeGoster(bakiye);
                    break;
                case 4: {
                    System.out.println("Çıkış yapılıyor...");
                    devam = false;
                    break;
                }
                default:
                    System.out.print("Eksik ya da hatalı tuşladınız.");
                    break;
            }
        }
        sc.close();
        System.out.println("ATM uygulamasını kullandığınız için teşekkür ederiz.");

    }
}
