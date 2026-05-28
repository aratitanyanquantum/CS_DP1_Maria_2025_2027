
//10.Write a Java program that checks if an email is valid. An email is valid if:
//1.	It contains exactly one @
//2.	There is at least one character before @
//3.	The part after  @ (domain) contains at least one  dot ` .
//4.	The domain does not start or end with a dot  .
//5.	There are no spaces in the email

public class ex10 {

    private String mail;

    public static boolean shnik(String mail){

        int count = 0;

        for(int i = 0; i < mail.length(); ++i){
            if(mail.charAt(i) == '@'){
                count++;
            }
        }
        if(count != 1){
            return false;
        }
        return true;
    }

    public static boolean spaces(String mail){

        for (int i = 0; i < mail.length(); i++) {
            if(mail.charAt(i) == ' '){
                return false;
            }
        }
        return true;
    }

    public static boolean dot(String mail){

        int count = 0;
        for (int i = mail.indexOf('@') + 1; i < mail.length(); i++) {
            if(mail.charAt(i) == '.') count++;
        }
        return(count != 0);
    }
    
    public static boolean isValid(String mail){

        if(!shnik(mail)) return false;
        if(mail.charAt(0) == '@') return false;
        if(mail.charAt(0) == '.') return false;
        if(mail.charAt(mail.length() - 1) == '.') return false;
        if(!dot(mail)) return false;
        if(!spaces(mail)) return false;

        return true;
    }
}
