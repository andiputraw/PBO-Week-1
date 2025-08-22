package part_2.soal4;

class ConvertDataType {
    static short methodOne(long l) {
        int i = (int) l;
        return (short) i;
    }

    public static void main(String[] args) {
        double d = 10.25;
        float f = (float) d;
                                // Disini, value 10.25 berubah menjadi 10 karena casting
        byte b = (byte) methodOne((long) f);
        System.out.println(b);
    }
}