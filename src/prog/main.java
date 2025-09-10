
package prog;

import java.util.Scanner;


public class main {
    static String[] pakli = new String[22];
    static Scanner scn = new Scanner(System.in);
    
    
    public static void main(String[] args) {
        osszeallitas();
        kirak();
        bekeres();
        melyikVolt();
        
        
    }
    
    public static void kirak(){
        for (int i = 0; i < pakli.length; i++) {
            System.out.printf("%-7s".formatted(pakli[i]));
            if (i % 3 == 0) {
                System.out.println("\n");
            }
        }
        
    }
    
    
    public static int bekeres(){
        boolean jo;
        int oszlop;
        do{
            System.out.println("Melyik oszlop (1-3): ");
            oszlop = scn.nextInt();
            jo = oszlop >= -1 && oszlop <3;
        }while (!jo);
        return oszlop;
    }
    
    private static void osszeallitas(){
        int db = 1;
        String[] szinek = {"P","T","Z","M"};
        String[] ertekek = {"Ász","Kir","Fel","X","IX","VIII"};
    
        for (int i = 0; i < szinek.length-1; i++) {
            for (int j = 0; j < ertekek.length; j++) {
                pakli[db++] = szinek[i] + " " + ertekek[j];
            }
        }
        
        for (int i = 0; i < 3; i++) {
            pakli[db++] = szinek[3] + " " + ertekek[i];
        }
    }
    


    private static void kever(){

    }
    
    private static void melyikVolt(){
        System.out.println("A gondolt lap: " + pakli[11]);
    }
}
