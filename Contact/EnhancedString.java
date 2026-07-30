import java.util.Scanner;
class EnhancedString{
    String name;
    String mob;
    EnhancedString(String n,String m){
        this.name=n;
        this.mob=m;
    }
    
   
   public String Titlecase(){
    String[] words=name.split(" ");
        int m=words.length;
        
        String[] title=new String[m];
        for(int j=0;j<m;j++){
            String q1=words[j];
            String first=q1.substring(0,1).toUpperCase();
            q1=first+q1.substring(1);
            title[j]=q1;
        }
        String title1=String.join(" ",title);
        return title1;

   }
   public String getname(){
    return name;
   }
   public void display(){
    System.out.println(name+":"+mob);
   }
    

   
}