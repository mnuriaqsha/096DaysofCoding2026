import java.util.Scanner;
public class Day96{
static int luasPersegi(int sisi){

return sisi * sisi;  
    }  
      
    public static void main(String[]args){  
        Scanner hi = new Scanner (System.in);  
          
        System.out.print("Masukkan panjang persegi: ");  
        int sisi = hi.nextInt();  
          
        System.out.println("\nRumus:  "+ sisi +" * "+ sisi +" = "+ luasPersegi(sisi));  
          
        System.out.println("\nHasil luas persegi adalah: "+ luasPersegi(sisi));  
          
    }  
}
