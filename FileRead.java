import java.io.*;
import java.util.Scanner;
public class FileRead{
    public FileRead(String filename)throws Exception{
        File f = new File(filename);
        Scanner s = new Scanner(f);
        int total=0;
        String user="";
        int countdays=0;
        while(s.hasNextLine()){
            String line = s.nextLine();
            String[] tokens = line.split(regex: ",");
            if(user.equals(anObject:"")||user.equals(tokens[0])){
                user=tokens[0];
                total=0;
                countdays=0;
                countdays++;
                total=total+Integer.parseInt(tokens[2]);
            }else if (user.equals(tokens[0])){
                total=total+Integer.parseInt(tokens[2]);
                countdays++;
            }
        }
    }
    public static void main(String[] args){
        FileRead file = new FileRead(filename:"sleep.csv");
    }
}