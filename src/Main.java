import java.io.*;
import java.util.*;
public class Main {
    public static void main(String[]args){
        try {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter file one: ");
            String fileOne = scanner.nextLine();
            File storyOne=new File(fileOne); //used "C:\\Users\\mavis\\Desktop\\Program II Lab\\Lab9\\" when testing code
            Scanner readFirstStory = new Scanner(storyOne);
            System.out.print("Enter file two: ");
            String fileTwo = scanner.nextLine();
            File storyTwo=new File(fileTwo);
            Scanner readSecondStory = new Scanner(storyTwo);
            //line count differences
            int lineCountOne=0;
            while (readFirstStory.hasNextLine()){
                readFirstStory.nextLine();
                lineCountOne++;
            }
            int lineCountTwo=0;
            while(readSecondStory.hasNextLine()){
                readSecondStory.nextLine();
                lineCountTwo++;
            }
            if (lineCountOne!=lineCountTwo){
                System.out.println("Files have different number of lines");
            }
            readFirstStory.close(); //it already read through the whole file
            readSecondStory.close();//along with the second scanner

            readFirstStory=new Scanner(storyOne);//making a new scanner to re-read the files again
            readSecondStory=new Scanner(storyTwo);
            int lineCount=0;
            while(readFirstStory.hasNextLine() && readSecondStory.hasNextLine()){
                String firstStoryLine=readFirstStory.nextLine();
                String secondStoryLine=readSecondStory.nextLine();
                lineCount++;
                if (!firstStoryLine.matches(secondStoryLine)){
                    System.out.println("Line "+lineCount);
                    System.out.println("< "+firstStoryLine+"\n> "+secondStoryLine);
                }
            }
        }
        catch (IOException exception){
            System.out.println(exception.getMessage());
        }
    }
}
