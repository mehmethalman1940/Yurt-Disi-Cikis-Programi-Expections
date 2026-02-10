package expection;

public class VizeExpection extends Exception {
    @Override
    public void printStackTrace() {
        System.out.println("Gideceğiniz vizeniz bulunmamaktadır...");
    }
}
