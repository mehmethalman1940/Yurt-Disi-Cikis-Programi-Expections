import expection.HarcExpection;
import expection.SiyasiExpection;
import expection.VizeExpection;

import java.util.Scanner;

public class Yolcu  {

    private int harc;
    private boolean siyasiYasak;
    private boolean vizeDurumu;

    public Yolcu(){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Yatırdığınız harç bedeli: ");
        this.harc = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Herhangi bir siyasi yasağınız bulunuyormu(evet yada hayır)");
        String cevap = scanner.nextLine();
        if(cevap.equals("evet")){
            this.siyasiYasak = true;
        }else {
            this.siyasiYasak = false;
        }

        System.out.print("Vizeniz bulunuyor mu ? (evet ya da hayır)");
        String cevap2 = scanner.nextLine();
        if (cevap2.equals("evet") ){
            this.vizeDurumu = true;
        }
        else {
            this.vizeDurumu = false;
        }
    }


    public void yurtdisiHarciKontrol() throws HarcExpection {
        if (this.harc < 15){
                throw new HarcExpection();
        }else {
            System.out.println("Yurtdısşı harc işlemi tamam.");

        }
    }


    public void siyasiYasakKontrol() throws SiyasiExpection {
        if (this.siyasiYasak == true){
            throw new SiyasiExpection();
        }else {
            System.out.println("Siyasi yasağınız bulunmuyor");

        }
    }


    public void vizeDurumuKontrol() throws VizeExpection {
        if (this.vizeDurumu == true) {
            throw new VizeExpection();
        }
        else {
            System.out.println("Vizeniz gideceğiniz ülkeye bulunmamaktadır...");

        }
    }
}
