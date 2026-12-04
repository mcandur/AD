
import java.io.File;
import java.time.LocalDate;
import java.time.Month;
import java.util.List;

public class CorreccionMain {
    public static void main(String[] args) {
        try{
            File xmlFile = new File("proyectosAndroid.xml");
            
            CorreccionGestor gestor = new CorreccionGestor();
            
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
        }catch(Exception e){
            System.out.println(e.getMessage());    
        }
    }
}
