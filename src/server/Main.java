package server;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        boolean exit=false;
        //ogetto Scaner
        Scanner scanner = new Scanner(System.in);
        //creazione ogetto array database
        String[] database = new String[1000];

        //inizio ciclo
        while(!exit){
            String input= scanner.nextLine();
            String[] parts=input.split(" ");

            //inizio switch
            String command=parts[0];
            switch (command){
                case "set":

                    int index = Integer.parseInt(parts[1]);
                    if (index < 1 || index > 1000) {
                        System.out.println("ERROR");
                    } else {

                        int arrayIndex = index - 1;

                        String text = "";

                        for (int i = 2; i < parts.length; i++) {

                            if (i > 2) {
                                text = text + " ";
                            }

                            text = text + parts[i];
                        }

                        database[arrayIndex] = text;

                        System.out.println("OK");
                    }

                    break;


                case "get":

                    int gIndex = Integer.parseInt(parts[1]);

                    if (gIndex < 1 || gIndex > 1000) {
                        System.out.println("ERROR");
                    } else {

                        int arrayIndex = gIndex - 1;

                        if (database[arrayIndex] == null || database[arrayIndex].equals("")) {
                            System.out.println("ERROR");
                        } else {
                            System.out.println(database[arrayIndex]);
                        }

                    }

                    break;
                case "delete":
                    int dIndex = Integer.parseInt(parts[1]);
                    if (dIndex < 1 || dIndex > 1000) {
                        System.out.println("ERROR");
                        break;
                    } else {

                        int arrayIndex = dIndex - 1;
                        database[arrayIndex]=null;
                        System.out.println("OK");
                        break;
                    }
                case "exit":
                    exit=true;
                    break;
            }

        }


    }
}
