package Arrays;
import java.util.Arrays;
import java.util.Scanner;


public class arrayCreation {
  public static void main(String[] args) {
  Scanner sc=new Scanner (System.in);
  System.out.print("enter the size : ");
  int size=sc.nextInt();
  System.out.print("enetr "+size+" elements : ");
  // int element=sc.nextInt();
  int[] array=new int[size];
  for (int i = 0; i < size; i++) {
    array[i]=sc.nextInt();
  }
  System.out.println(Arrays.toString(array));
  }}
//     int[][] arr=new int[3][4];
//     for(int i=0;i<arr.length;i++){
//       for(int j=0;j<arr[i].length;j++){
//      arr[i][j]=(int)(Math.random()*10);
//     }
    
//   }
//   for(int i=0;i<arr.length;i++){
//     for(int j=0;j<arr[i].length;j++){
//     System.out.print( arr[i][j]+" ");
//   }
//   System.out.println( " ");
// }}}
//     int[][] arr = { { 1, 2, 3, 4 },
//         { 1, 2, 3, 4 },
//         { 1, 2, 3, 4 } };
//     for(int i=0;i<arr.length;i++){
//       for(int j=0;j<arr[i].length;j++){
//       System.out.print( arr[i][j]+" ");
//     }
//     System.out.println( " ");
//   }

// for(int[] row:arr){
//   for(int element:row){
//     System.out.print(element+" ");
//   }
//   System.out.println();
// }}}

  /*modifyanarray(arr);//
 // arr[3]=1111;
  // for(Integer i:arr){
  for (int i = 0; i <= arr.length; i++) {
  System.out.print(arr[i] + " ");
  }
  }
  
 static void modifyanarray(int[] b) {
  b[3] = 1112;
  }
  }
  int[] ar=new int[10];
 
//jagged array//
int[][] ar=new int[3][];
ar[0]=new  int[2];
ar[1]=new  int[4];
ar[2]=new  int[5];}}*/
