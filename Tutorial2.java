package Tutorial2;

import java.util.ArrayList;
import java.util.Scanner;

public class Tutorial2 {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> a = new ArrayList<>();

        while (true) {
            System.out.print("Enter number :");
            String input = sc.nextLine();

            if(input.isEmpty()){
                break;
            }

            int num = Integer.parseInt(input);
            a.add(num);
        }

        boolean swapped;

        for(int i = 0;i<a.size()-1;i++){
            swapped = false;
            for(int j = 0;j<a.size()-i-1;j++){
                if(a.get(j)>a.get(j+1)){
                    int temp = a.get(j);
                    a.set(j,a.get(j+1));
                    a.set(j+1,temp);

                    swapped = true;
                }
            }

            if(!swapped){
                break;
            }
        }

        System.out.println("Sorted array is: "+a);
        sc.close();
    }
}
