
import java.util.Scanner;

public class FileOrganizer {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter file names (end with blank):");
        String[] files=new String[50]; int n=0;
        while(true){
            String s=sc.nextLine();
            if(s.isEmpty()) break;
            files[n++]=s;
        }

        int doc=0,img=0,other=0;
        System.out.printf("%-15s %-10s %-15s\n","Original","Category","New Name");
        for(int i=0;i<n;i++){
            String f=files[i];
            int d=f.lastIndexOf('.');
            String ext=d==-1?"":f.substring(d+1).toLowerCase();
            String cat,newName;
            if(ext.equals("txt")||ext.equals("doc")){cat="Document";doc++;}
            else if(ext.equals("jpg")||ext.equals("png")){cat="Image";img++;}
            else {cat="Other";other++;}
            newName=cat+"_"+(i+1)+(ext.isEmpty()?"":"."+ext);
            System.out.printf("%-15s %-10s %-15s\n",f,cat,newName);
        }
        System.out.println("\nCounts: Documents="+doc+" Images="+img+" Others="+other);
    }
}
