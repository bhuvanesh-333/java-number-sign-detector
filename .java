package myjava;
import java.util.Scanner;
public class Bhuvi {
public static void main(String[] args) {
 Scanner b=new Scanner(System.in);
 
 System.out.print("a=");
 int number = b.nextInt();
 
 if(number<0) {
	 System.out.println("it is negative value");
 }
 else if(number==0) {
	 System.out.println("it is zero ");
 }
 else {
	 System.out.println("it is positive number ");
 }
}}
