package file;

import java.util.Scanner;

public class index {
    public static void main(String[] args) {
 // .1 // System.out.print("Enter the length to desigen a Butterfly: " + " ");
        // Scanner sc = new Scanner(System.in);
        // int n = sc.nextInt();
        // int first = 0;
        // if (first < n) {
        // for (first = 0; first < n; first++) {
        // System.out.print("*");
        // for (int second = 0; second < first; second++) {
        // System.out.print("*");
        // }
        // for (int space = first; space < n - 1; space++) {
        // System.out.print(" ");
        // }
        // for (int third = 0; third <= first; third++) {
        // System.out.print("*");
        // }

        // System.out.println("\n");
        // }
        // for (int secFirst = n; secFirst > 0 ; secFirst--) {
        // System.out.print("*");
        // for (int secSecond = secFirst-1; secSecond > 0; secSecond--) {
        // System.out.print("*");
        // }
        // for(int secSpace=secFirst; secSpace <n; secSpace++){
        // System.out.print(" ");
        // }
        // for (int secThird = secFirst; secThird > 0; secThird--) {
        // System.out.print("*");
        // }
        // System.out.println("\n");
        // }} else {
        // System.out.println("this is not working!");
        // }

// .2 // System.out.println("the second pattern!");
        // System.out.print("Enter the value:"+" ");
        // Scanner sc= new Scanner(System.in);
        // int n= sc.nextInt();
        // int first=0;
        // if(first < n){
        // for(first=0; first<n; first++){
        // for(int space = first; space<n-1; space++){
        // System.out.print("s");
        // }
        // for(int second=0; second<n; second++){
        // System.out.print(" ");
        // }
        // System.out.println("\n");
        // }
        // } else {
        // System.out.println("this is not working!");
        // }

// 3. // System.out.println("the third patterns!");
        // int n = 5;
        // for (int first = 0; first < n; first++) {
        // for(int space=first; space<n; space++ ){
        // System.out.print(" ");
        // }
        // for(int second= first+1; second>0; second--){
        // System.out.print(first+1);
        // if(first>0){
        // System.out.print(" ");
        // }
        // }
        // System.out.println("\n");
        // } else{
        // System.out.println("this is not working!");
        // }

// 4. // System.out.println("this the fourth pattern!");
        // int n = 5;
        // for (int first = 0; first < n; first++) {
        // for (int space = first; space < n; space++) {
        // System.out.print(" ");
        // }
        // for (int second = first+1; second > 0; second--) {
        // System.out.print(second);
        // }
        // for (int third = 1; third < first+1; third++) {
        // System.out.print(third+1);
        // }
        // System.out.println("\n");
        // }

        // System.out.println("this the five pattern!");
// 5. DIAMOND PATTERN
        // System.out.print("Enter number of rows for Diamond: ");
        // n = sc.nextInt();
        //
        // for (int i = 1; i <= n; i++) {
        // for (int s = 1; s <= n - i; s++) System.out.print(" ");
        // for (int star = 1; star <= (2 * i - 1); star++) System.out.print("*");
        // System.out.println();
        // }
        //
        // for (int i = n - 1; i >= 1; i--) {
        // for (int s = 1; s <= n - i; s++) System.out.print(" ");
        // for (int star = 1; star <= (2 * i - 1); star++) System.out.print("*");
        // System.out.println();
        // }

// 6. // System.out.print("Enter rows for Hollow Diamond: ");
        // n = sc.nextInt();
        //
        // for (int i = 1; i <= n; i++) {
        // for (int s = 1; s <= n - i; s++) System.out.print(" ");
        // System.out.print("*");
        // if (i > 1) {
        // for (int s = 1; s <= 2 * i - 3; s++) System.out.print(" ");
        // System.out.print("*");
        // }
        // System.out.println();
        // }
        //
        // for (int i = n - 1; i >= 1; i--) {
        // for (int s = 1; s <= n - i; s++) System.out.print(" ");
        // System.out.print("*");
        // if (i > 1) {
        // for (int s = 1; s <= 2 * i - 3; s++) System.out.print(" ");
        // System.out.print("*");
        // }
        // System.out.println();
        // }

// 7. // System.out.print("Enter rows for Number Diamond: ");
        // n = sc.nextInt();
        //
        // for (int i = 1; i <= n; i++) {
        // for (int s = 1; s <= n - i; s++) System.out.print(" ");
        // for (int j = 1; j <= i; j++) System.out.print(j);
        // for (int j = i - 1; j >= 1; j--) System.out.print(j);
        // System.out.println();
        // }
        //
        // for (int i = n - 1; i >= 1; i--) {
        // for (int s = 1; s <= n - i; s++) System.out.print(" ");
        // for (int j = 1; j <= i; j++) System.out.print(j);
        // for (int j = i - 1; j >= 1; j--) System.out.print(j);
        // System.out.println();
        // }

// 8. // System.out.print("Enter rows for Pascal Triangle: ");
        // n = sc.nextInt();
        //
        // for (int i = 0; i < n; i++) {
        // for (int s = 1; s <= n - i; s++) System.out.print(" ");
        // int number = 1;
        // for (int j = 0; j <= i; j++) {
        // System.out.print(number + " ");
        // number = number * (i - j) / (j + 1);
        // }
        // System.out.println();
        // }

// 9. // System.out.print("Enter rows for Hourglass: ");
        // n = sc.nextInt();
        //
        // for (int i = n; i >= 1; i--) {
        // for (int s = 1; s <= n - i; s++) System.out.print(" ");
        // for (int j = 1; j <= i; j++) System.out.print("* ");
        // System.out.println();
        // }
        //
        // for (int i = 1; i <= n; i++) {
        // for (int s = 1; s <= n - i; s++) System.out.print(" ");
        // for (int j = 1; j <= i; j++) System.out.print("* ");
        // System.out.println();
        // }

// 10. // System.out.print("Enter rows for Sandglass: ");
        // n = sc.nextInt();
        //
        // for (int i = n; i >= 1; i--) {
        // for (int s = 1; s < n - i + 1; s++) System.out.print(" ");
        // for (int j = 1; j <= i; j++) System.out.print("* ");
        // System.out.println();
        // }
        //
        // for (int i = 2; i <= n; i++) {
        // for (int s = 1; s < n - i + 1; s++) System.out.print(" ");
        // for (int j = 1; j <= i; j++) System.out.print("* ");
        // System.out.println();
        // }
    }

}
