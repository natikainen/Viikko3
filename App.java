package main;

import java.util.ArrayList;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Safe safe = new Safe("0000");

        boolean exit = false;

        while (!exit) {
            
            System.out.println("1) Aseta PIN-koodi");
            System.out.println("2) Lisää tietoja kansioon");
            System.out.println("3) Listaa tiedot kansiosta");
            System.out.println("0) Lopeta ohjelma");

            if(sc.hasNext()){
                int i = 0;
                String stringInput = sc.nextLine();
                i = Integer.parseInt(stringInput);

                switch(i) {
                    case 1:     //pin-koodin asetus //
                        System.out.println("Anna uusi PIN-Koodi: ");
                        String newPin = sc.nextLine();

                        safe.changePin(newPin);
                        break;
                    case 2:     //Tiedon lisääminen kansioon //
                        System.out.println("Anna kansioon lisättävä tieto: ");
                        String newData = sc.nextLine();

                        safe.addData(newData);
                        break;

                    case 3:     //PIN-koodin kysyminen, syöttö ja Tietojen listaaminen //
                        System.out.println("Anna PIN-Koodi: ");
                        String inputPin = sc.nextLine();
                        
                        ArrayList<String> datat = safe.listData(inputPin);

                        if (datat == null ){
                            System.out.println("Väärä PIN-koodi");
                        } else {
                            for (String j : datat) {
                                System.out.println(j);
                            }
                        }
                        break;

                    case 0:
                        System.out.println("Kiitos ohjelman käytöstä.");
                        exit = true;
                        break;
                    default:
                        System.out.println("Syöte oli väärä.");
                        break;

                }
            }
        }sc.close();
    }   
}