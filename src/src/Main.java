package src;
public class Main {
    public static void main(String[] args) {
        System.out.println("APPLICATION DEVELOPMENT AND DEPLOYMENT LAB FAT");
        System.out.println("NAME:A.KARISHMA");
        System.out.println("REG NO:23MIC0057");
        System.out.println("Input1: MADAM");
        String str="MADAM";
        String reversed="";
        for(int i=str.length()-1;i>=0;i--){
            reversed=reversed+str.charAt(i);
        }
        if(str.equals(reversed)){
        System.out.println("The give string "+ str+" is palindrome");
        }
        else{
            System.out.println("The give string "+str+" is not a palindrome");
        }
        System.out.println("Input2: KARISHMA");
        String str2="KARISHMA";
        String reversed2="";
        for(int i=str2.length()-1;i>=0;i--){
            reversed2=reversed2+str2.charAt(i);
        }
        if(str2.equals(reversed2)){
            System.out.println("The give string "+ str2+" is palindrome");
        }
        else{
            System.out.println("The give string "+str2+" is not a palindrome");
        }

    }
}

