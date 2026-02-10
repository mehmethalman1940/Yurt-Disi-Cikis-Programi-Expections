package expection;

import java.sql.SQLOutput;

public class HarcExpection extends Exception {

    @Override
    public void printStackTrace() {
        System.out.println("Lütfen Harç Ücretinizi tam yatırın...");
    }
}
