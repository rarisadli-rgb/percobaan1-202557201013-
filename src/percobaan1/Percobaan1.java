/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package percobaan1;
import javax.swing.JOptionPane;
/**
 *
 * @author LENOVO
 */
public class Percobaan1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int data[][] = {{4, 6, 4, 2, 8, 4, 2, 10},
                       {4, 6, 4, 2, 8, 4, 2, 10}
        };
        
        System.out.println(" ;");
        for (int a = 0; a < data.length; a++) {
            for (int b = 0; b < data[a].length; b++) {
                System.out.print(data[a][b] + "");
            }
            System.out.print(" ");
        }
        
        int total = 0;
        int jumlahData = 0;
        
        for (int a = 0; a < data.length; a++) {
            for (int b = 0; b < data[a].length; b++) {
                jumlahData++;
            }
        }
        
        double rata = (double) total / jumlahData;
        System.out.println("\nRata-rata = " + rata);
        
        int cari = Integer.parseInt(
        JOptionPane.showInputDialog("Masukkan nilai yang dicari:")
        );
        
        boolean ketemu = false;
        
        for (int a = 0; a < data.length; a++){
            for (int b = 0; b < data[a].length; b++) {
                if (data[a][b] == cari){
                    
                    int nilaiBaru = Integer.parseInt(
                    JOptionPane.showInputDialog("Masukkan nilai baru:")
                    );
                    
                    data[a][b] = nilaiBaru;
                    ketemu = true;
                }
        }
        
    }
    
    if (!ketemu){
        System.out.println("Nilai tidak ditemukan!");
    }
    
    System.out.println("\nArray setelah diubah:");
    for (int a = 0; a < data.length; a++) {
        for (int b = 0; b < data[a].length; b++) {
            System.out.print(data[a][b] + " ");
            
        }
        System.out.println();
    }
    
    int jumlahGanjil = 0;
    
    for (int a = 0; a < data.length; a++) {
        for (int b = 0; b < data[a].length; b++) {
            if (b % 2 == 1) {
                jumlahGanjil += data[a][b];
            }
        }
    }
    System.out.println("\nJumlah elemen pada kolom ganjil = " + jumlahGanjil);
    }
}
    

