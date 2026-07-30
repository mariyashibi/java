import java.util.Scanner;

public class Contact{
    public static void main(String[] args) { 
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the number of contacts to add:");
    int num=sc.nextInt();
    sc.nextLine();
    EnhancedString[] contact= new EnhancedString[num];
    for(int i=0;i<num;i++){
        System.out.println("Enter name:");
        String name1=sc.next();
        System.out.println("Enter mobile Number:");
        String mob1=sc.next();
        contact[i]=new EnhancedString(name1,mob1);
        String name2=contact[i].Titlecase();
        contact[i]=new EnhancedString(name2,mob1);
        
    }
    
    for(EnhancedString i:contact){
      i.display();
    }
    int f=0;
    System.out.println("Enter prefix to search:");
    String pre=sc.next();
    for(int i=0;i<num;i++){
        if(contact[i].getname().startsWith(pre)){
            contact[i].display();
            f=1;
        }
    }
    if(f==0){
        System.out.println("Contacts not found");
    }
    for(int i=0;i<num;i++){
        for(int j=i+1;j<num;j++){
            if(contact[i].getname().compareTo(contact[j].getname())>0){
           EnhancedString temp;
           temp=contact[i];
           contact[i]=contact[j];
           contact[j]=temp;
        }
    }}
    System.out.println("Sorted Order:");
    for(EnhancedString i:contact){
      i.display();
    }


    }
}