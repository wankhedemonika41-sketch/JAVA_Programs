package Assignment2;
import java.util.Scanner;
public class MultiDiamentionQ4{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the  rows and cloumn of matrixA : ");
        int r1 = sc.nextInt();
        int c1 = sc.nextInt();
        int [][] A = new int[r1][c1];
        System.out.println("Enter the elements of matrixA : ");
        for (int i =0; i<r1; i++){
            for (int j=0; j<c1; j++){
                A[i][j]=sc.nextInt();
            }
        }

        System.out.println("ENter the rows and columns of matrixB : ");
        int r2 = sc.nextInt();
        int c2 = sc.nextInt();
        int [][] B= new int[r2][c2];
        System.out.println("Enter the elements of matrixB : ");
        for (int i=0; i<r2; i++){
            for (int j=0; j<c2; j++){
                B[i][j]= sc.nextInt();
            }
        }
        int choice;
        do{
            System.out.println(" 1.Addition ");
            System.out.println("2.Multiplication");
            System.out.println("3.Tanspose");
            System.out.println("4.Exit");
            choice = sc.nextInt();
            switch(choice){
                case 1:
                    if(r1==r2 && c1==c2){
                        System.out.println("Addition ");
                        for (int i=0; i<r1; i++){
                            for (int j=0; j<c1; j++){
                                System.out.println(A[i][j] + B[i][j] + " ");
                            System.out.println();
                            }
                        }

                    }else{
                        System.out.println("Addition is not Possible ");
                    }
                    break;
                case 2:
                    if(c1==r2){
                        System.out.println("Multiplication");
                        for (int i=0; i<r1;i++){
                            for(int j=0; j<c2; j++){
                                int sum=0;
                                for (int k=0; k<c1;k++){
                                    sum += A[i][k]*B[k][j];
                                    System.out.println(sum + " ");
                                }

                            }
                        }
                    }else{
                        System.out.println("Multiplication is not possible ");

                    } break;
                
                case 3:
                    System.out.println("Transpose of matrixA: ");
                    for (int i=0; i<c1; i++){
                        for (int j=0; j<r1; j++){
                            System.out.println(A[j][i]+" ");
                        System.out.println();
                        }
                    }
                    System.out.println("Transpose of matrixB: ");
                    for (int i=0; i<c2; i++){
                        for (int j=0; j<r2; j++){
                            System.out.println(B[j][i]+" ");
                        System.out.println();
                        }
                    } break;
                case 4:
                    System.out.println("Exiting "); break;
                default:System.out.println("Invalid choice");

            }

        }  while(choice!=4);
        sc.close();
    }

}
