import java.util.Scanner;

public class SongLoop { public static void main(String[] args) {

    Scanner scanner = new Scanner(System.in);
    boolean isSongOnRepeat=true; // puts argument that i playing a song

    while(isSongOnRepeat){ // do this in while as long as the song is playing
        System.out.println("playing current song springsteen with streets of now");
        System.out.println("Would you like to stop with this song ?" +
                " if yes we stop the music otherwise we just keep playing ");
        String input = scanner.next(); // assign next answer from the user to a variable

        if ("yes".equals(input)) { // assign input variable if the answer is yes then stop playing ends loop
            isSongOnRepeat=false;

        }


    } // printline outside the while loop
    System.out.println("okay we stop the music"); // now when if state is triggerd this will be print out in console

  }
}
