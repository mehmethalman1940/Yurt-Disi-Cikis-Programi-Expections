package expection;

import java.io.PrintWriter;

public class SiyasiExpection extends Exception {
    @Override
    public void printStackTrace() {
        System.out.println("Siyasi Yasağınız Bulunuyor...");
    }
}
