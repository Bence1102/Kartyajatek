
package prog;


public class main {
    static String[] pakli = new String[22];
    
    
    public static void main(String[] args) {
        kirak();
        osszeallitas();
        for (int db = 0; db < pakli.length; db++) {
            System.out.println(pakli[db]);
        }
        
    }
    
    public static void kirak(){
        for (int i = 0; i < pakli.length; i++) {
            System.out.println("%-7s".formatted(pakli[i]));
            if (i == 3) {
                System.out.println("\n");
            }
        }
        
    }
    
    private static void osszeallitas(){
        String[] szinek = {"P","T","Z","M"};
        String[] ertekek = {"Ász","Kir","Fel","X","IX","VIII"};
    
        int index = 1;
        for (int i = 0; i < szinek.length-1; i++) {
            for (int j = 0; j < ertekek.length; j++) {
                pakli[index++] = szinek[i] + "_" + ertekek[j];
            }
        }
        
        for (int i = 0; i < 3; i++) {
            pakli[index++] = szinek[3] + "_" + ertekek[i];
        }
    }
    
}
