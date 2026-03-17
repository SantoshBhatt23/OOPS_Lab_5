package ques7;

public class Main {
    public static void main(String [] args){
        if(args.length!=8){
            System.out.println("Error: please provide exactly 8 answers as commanded!");
            return;
        }

        String[]correct = {"C","A","B","D","D","C","C","A"};
        int corr = 0;
        int incorr = 0;
        int unatt = 0;

        String[] result = new String[8];
        for(int i = 0 ; i<8 ; i++){
            if(args[i].equalsIgnoreCase("X")){
                result[i]="Unattempted";
                unatt++;
            }
            else if(correct[i].equalsIgnoreCase(args[i])){
                result[i] = "Correct";
                corr++;
            }else{
                result[i]= "Incorrect";
                incorr++;
            }
        }
        System.out.println("-----------------------------------------------------");
        System.out.println("Question Submitted_Ans Correct_Ans         Result");
        System.out.println("-----------------------------------------------------");
        for(int i = 0 ; i<8 ; i++){
            System.out.printf("%8d %13s %11s %15s",i+1,args[i],correct[i],result[i]);
            System.out.println();
        }
        System.out.println("------------------------------------------------------");
        System.out.println("Number of correct ans: "+corr);
        System.out.println("Number of incorrect ans: "+incorr);
        System.out.println("Number of unattempted ques: "+unatt);
    }
}
