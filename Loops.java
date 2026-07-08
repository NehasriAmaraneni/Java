public class Loops {
    public static void main(String[]args){
        System.out.println("**** For Loop ****");
        for(int i = 0; i <= 10; i++){
            System.out.println("The Loops values are:"+ i);
        }
        System.out.println("While-loop example:");
        int j=1;
        while(j <= 5){
            System.out.println("While loop value:" + j);
            j++;

        }
        System.out.println("D0-WHILE Loop Example:");
        int n = 2;
        do{
            System.out.println("loop value:" + n);
            n++;
             }while(n<=10);
             System.out.println("*** Using break ***");
        for(int i=1;i<=10;i++){
            if(i == 5){
                break;
            }
            System.out.println("The values are:" + i);
        }
        System.out.println("*** Using Continue ***");
        for(int i = 0; i<=12; i++){
            if(i == 6){
                continue;
            }
            System.out.println("The values are:" + i);
        }
             
    }

    
}
