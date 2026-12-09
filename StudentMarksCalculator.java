import java.util.*;
class StudentMarksCalculator{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Name:");
        String name=sc.nextLine();
        System.out.println("Welcome "+name);
        int a[]=new int[5];
        for(int i =0;i<5;i++){
            System.out.println("Marks:"+(i+1)+":");
            a[i]=sc.nextInt();
                while (a[i] < 0 || a[i] > 100) {
        System.out.println("Invalid marks! Enter marks between 0 and 100.");
        System.out.print("Enter marks again: ");
        a[i] = sc.nextInt();
                }
        }
        int total=0;
        for(int i =0;i<5;i++){
            total=total+a[i];
        }
        double average =total/5.0;
        System.out.println("Total:"+total);
        System.out.println("average:"+average);
        boolean Pass=true;
        for(int i=0;i<5;i++){
            if(a[i]<35){
                Pass=false;
                break;
            }
        }
        if(Pass==true){
            System.out.println("Result:pass");
        }else{
            System.out.println("Result:Fail");
        }
        String grade;
        if(Pass==false){
            grade="F";
        }else if(average>=90){
            grade="O";
        }else if(average>=80){
            grade="A";
        }else if(average>=70){
            grade="B";
        }else if(average>60){
            grade="C";
        }else if(average>=50){
            grade="D";
        }else{
            grade="E";
        }
        System.out.println("Grade:"+grade);
    }
}