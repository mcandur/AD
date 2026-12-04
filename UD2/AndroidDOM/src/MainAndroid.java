
import java.io.File;
import java.time.LocalDate;
import java.time.Month;
import java.util.List;

public class MainAndroid {
    public static void main(String[] args) {
        try{
            File xmlFile = new File("proyectosAndroid.xml");
            
            GestionAndroid gestor = new GestionAndroid();
            
            gestor.abrirXMLDOM(xmlFile);
            
            //1.listar ids y titulos
            System.out.println("Ejercicio 1. ids y titulos ---------------------");
            List<String> idsYtitulos = gestor.listarIdsYTitulos();
            
            for(String s: idsYtitulos){
                System.out.println(s);
            }
            
            //2. contar y mostrar entregados
            System.out.println("Ejercicios 2. entregados --------------------");
            String cuenta = gestor.cuentaProyectosYCompruebaEntregados();
            System.out.println(cuenta);
            
            //3. nombre y email
            System.out.println("Ejercicio 3. Nombre y email -------------------");
            List<String> nombreEmail = gestor.nombreYEmailDe("P002");
            System.out.println("Nombre: " + nombreEmail.get(0));
            System.out.println("Email: " + nombreEmail.get(1));
            
            //4. Listar archivos de P001
            System.out.println("Ejercicio 4. Listar archivos --------------");
            List<String> archivos = gestor.listarArchivosDe("P001");
            for (String a: archivos) {
                System.out.println(a);
            }
            
            //5. Nota media
            System.out.println("Ejercicio 5. Nota media --------------");
            double media = gestor.notaMedia();
            System.out.println(media);
            
            //6 Proyectos con más de un 8
               System.out.println("Ejercicio 6. Proyectos con más de un 8 --------------");
               List<String> lista8 = gestor.proyectosConMasDeUn8();
               for(String s: lista8){
                   System.out.println(s);
               }

            //7. Proyectos kotlin
               System.out.println("Ejercicio 7. Proyectos Kotlin --------------");
               List<String> kotlin = gestor.filtradoKotlin();
               for(String k: kotlin){
                   System.out.println(k);
               }
               
            //8. Entregados después de
            System.out.println("Ejercicio 8. Entregados después de --------------");
            LocalDate fecha = LocalDate.of(2025, 10, 24);
            List<String> entregadosDespues = gestor.entregadoDespuesDe(fecha);
            for(String s: entregadosDespues){
                System.out.println(s);
            }
            
            //9. Contiene SharedPreferences
            System.out.println("Ejercicio 9. Contiene SharedPreferences --------------");
            List<String> shared = gestor.titulosQueContienenSharedPreferences();
            for(String s: shared){
                System.out.println(s);
            }
            
            //10. Aumentar la nota a un proyecto
            System.out.println("Ejercicio 10. Aumentar nota de proyecto --------------");
            if(gestor.aumentarNota("P004", 0.5)){
                System.out.println("El proyecto P004 ha subido medio punto");
            }else{
                System.out.println("El proyecto P004 no puede subir más");
            } 
            
            if(gestor.aumentarNota("P005", 3)){
                System.out.println("El proyecto P005 ha subido 3 puntos");
            }else{
                System.out.println("El proyecto P005 no puede subir 3 puntos");
            } 
            
            
            //11.Añade un nuevo proyecto al DOM
            System.out.println("Ejercicio 11. Añade un nuevo proyecto al DOM --------------");
            
//            if(gestor.anadirProyecto("P006", "true", "Java", "9.0")){
//                System.out.println("P006 ha sido añadido");
//            }else{
//                System.out.println("No se pudo añadir un proyecto");
//            }
            
            //12.Método que añada un nuevo archivo a un proyecto. Pruébalo con el de Javier Torres
            System.out.println("Ejercicio 12. Método que añada un nuevo archivo a un proyecto --------------");
            
            //14. guardar en el archivo nuevo
            File xmlActualizado = new File("proyectosAndroidNuevo.xml");
            gestor.guardarDocumento(xmlActualizado);
            
            //13. generar csv
            File archivoCSV = new File("proyectos.csv");
            gestor.generarCSV(archivoCSV);
            
            
        }catch(Exception e){
            System.out.println(e.getMessage());    
        }
    }
}
