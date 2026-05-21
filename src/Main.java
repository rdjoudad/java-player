import javax.sound.sampled.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {




        String filePath = "src\\lipstick.wav";
        File file = new File(filePath);


        try(Scanner sc = new Scanner(System.in);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(file)) {


            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);



            String response = "";

            while (!response.equals("Q")){
                System.out.println("P = Play");
                System.out.println("S = Stop");
                System.out.println("R = Reset");
                System.out.println("Q = Quit");

                System.out.print("Enter your choice: ");
                response = sc.next().toUpperCase();


                switch (response){
                    case "P" -> clip.start();
                    case "S" -> clip.stop();
                    case "R" -> clip.setMicrosecondPosition(0);
                    case "Q" -> clip.close();
                    default -> System.out.println("Invalid choice.");
                }
            }

            System.out.println("No problems detected.");

        }catch (FileNotFoundException e){
            System.out.println("Could not locate file");
        } catch (IOException e){
            System.out.println("Something went wrong.");
        } catch (UnsupportedAudioFileException e) {
            System.out.println("Unsupported file audio format.");
        } catch (LineUnavailableException e) {
            System.out.println("Track unavailable.");
        } finally {
            System.out.println("Goodbye.");

        }



    }
    }
