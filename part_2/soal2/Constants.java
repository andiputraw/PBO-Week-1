package part_2.soal2;

public class Constants {
    public static void main(String[] args) {
        // Constant ini hanya tersedia di scope method ini.
        final double CM_PER_INCH = 2.54;
        double paperWidth = 8.5;
        double paperHeight = 11;
        System.out.println("Paper size in centimeters: " +
                paperWidth * CM_PER_INCH + " by " + paperHeight *
                        CM_PER_INCH);
    }
}
