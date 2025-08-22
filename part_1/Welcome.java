package part_1;
class Welcome {
    public static void main(String[] args){
        String greeting = "Welcome to core java";
        System.out.println(greeting);
                            /* fungsi mengambil panjang string */
        for(int i = 0;  i < greeting.length() ; i++) {
            System.out.print("=");
        }
        System.out.println();
    }
}