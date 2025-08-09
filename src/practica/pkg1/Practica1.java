/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica.pkg1;

/**
 *
 * @author DELL
 */
public class Practica1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int x = 0;
        Alumno y = new Alumno();
        //imprimir valores iniciales al reearse objeto y
        System.out.println(y.getMatricula() );
        System.out.println(y.getNombre() );
        System.out.println(y.getApellidoPaterno() );
        System.out.println(y.getCarrera() );
        System.out.println(y.getEdad() );
        
        //asignacion de valores a los atributos de objeto y
        y.setMatricula("ashtj");
        y.setNombre("Perla");
        y.setApellidoPaterno("Magos");
        y.setCarrera("Sistemas computacionales");
        y.setEdad(23);
        
        System.out.println(y.getMatricula() );
        System.out.println(y.getNombre() );
        System.out.println(y.getApellidoPaterno() );
        System.out.println(y.getCarrera() );
        System.out.println(y.getEdad() );
        
        Alumno z = new Alumno("123asdfg","Ana");
        //asignacion de valores a los atributos de objeto z
        System.out.println(z.getMatricula() );
        System.out.println(z.getNombre() );
        System.out.println(z.getApellidoPaterno() );
        System.out.println(z.getCarrera() );
        System.out.println(z.getEdad() );
        
        Alumno a = new Alumno("23","Magos");
          //asignacion de valores a los atributos de objeto a
        System.out.println(a.getMatricula() );
        System.out.println(a.getNombre() );
        System.out.println(a.getApellidoPaterno() );
        System.out.println(a.getCarrera() );
        System.out.println(a.getEdad() );
        
        Alumno b = new Alumno("10105991Per","Sistemas Computacionales");
        //asignacion de valores a los atributos de objeto b
        System.out.println(b.getMatricula() );
        System.out.println(b.getNombre() );
        System.out.println(b.getApellidoPaterno() );
        System.out.println(b.getCarrera() );
        System.out.println(b.getEdad() );
        
         
    }
    
}
