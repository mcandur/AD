
import java.io.File;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;


public class CorreccionGestor {
    
        Document doc;
    
    public Document abrirXMLDOM(File fichero){
        Document resultado = null;        
        this.doc = null;
        
        try{
        DocumentBuilderFactory factory= DocumentBuilderFactory.newInstance();
        factory.setIgnoringComments(true);
        factory.setIgnoringElementContentWhitespace(true);
        
        DocumentBuilder builder = factory.newDocumentBuilder();
        resultado = builder.parse(fichero);
        resultado.getDocumentElement().normalize();
        
          this.doc= resultado; 
        
        }catch(Exception e){
            System.out.println(e.getMessage());
            this.doc=null;
        }
        
        return resultado;
    }
    
    public List<String> listarIdsYTitulos(){
        List<String> result = new ArrayList<>();
        
        //Acceder al elemento proyecto
        NodeList proyectos = doc.getElementsByTagName("proyecto");
        for (int i = 0; i < proyectos.getLength(); i++) {
            Element p = (Element) proyectos.item(i);
            String id = p.getAttribute("id");
            String titulo = "";
            NodeList tnl = p.getElementsByTagName("titulo");
            if(tnl.getLength()>0){
                titulo = tnl.item(0).getTextContent().trim();
            }
            result.add(id + " - " + titulo);
        }     
        return result;
    }
    
    public String cuentaProyectosYCompruebaEntregados(){
        NodeList proyectos = doc.getElementsByTagName("proyecto");
        int total = proyectos.getLength();
        int entregadosTrue=0;
        int entregadosFalse=0;
        for (int i = 0; i < proyectos.getLength(); i++) {
            Element p = (Element) proyectos.item(i);
            String entregado = p.getAttribute("entregado");
            
            if(entregado!=null){
                if(entregado.equalsIgnoreCase("true")){
                    entregadosTrue++;
                }else if(entregado.equalsIgnoreCase("false")){
                    entregadosFalse++;
                }else{
                    //en caso de que no ponga ni true ni false
                    entregadosFalse++;
                }
            }else{
                //caso nulo
                entregadosFalse++;
            }
        }
        return "Tota: "+ total+", entregados a true: " + entregadosTrue+", y entregados a false: "+ entregadosFalse;
    }
    
    public List<String> nombreYEmailDe(String idProyecto){
        List<String> result = new ArrayList<>();
        NodeList proyectos = doc.getElementsByTagName("proyecto");
        for (int i = 0; i < proyectos.getLength(); i++) {
            Element p = (Element) proyectos.item(i);
            if(idProyecto.equals(p.getAttribute("id"))){
                NodeList alumnos = p.getElementsByTagName("alumno");
                if(alumnos.getLength()>0){
                    Element alumno = (Element) alumnos.item(0);
                    String nombre = "";
                    String email = "";
                    NodeList nn = alumno.getElementsByTagName("nombre");
                    nombre = nn.item(0).getTextContent().trim();
                    NodeList ne = alumno.getElementsByTagName("email");
                    email = ne.item(0).getTextContent().trim();
                    result.add(nombre);
                    result.add(email);
                }
            }
        }
        return result;
    }
    
    public List<String> listarArchivosDe(String idProyecto){
        List<String> listaDeArchivos = new ArrayList<>();
        NodeList proyectos = doc.getElementsByTagName("proyecto");
        for (int i = 0; i < proyectos.getLength(); i++) {
            Element p = (Element) proyectos.item(i);
            if(idProyecto.equals(p.getAttribute("id"))){
                NodeList archivos = p.getElementsByTagName("archivo");
                for (int j = 0; j < archivos.getLength(); j++) {
                    listaDeArchivos.add(archivos.item(j).getTextContent().trim());
                }
            }
        }
        return listaDeArchivos;
    }

    public double notaMedia(){
        double resultado;
        NodeList proyectos = doc.getElementsByTagName("proyecto");
        double sum =0.0;
        double count = 0;
        
        for (int i = 0; i < proyectos.getLength(); i++) {
            Element p = (Element) proyectos.item(i);
            String notaStr = p.getAttribute("nota");
            if( !notaStr.isEmpty()){ // probar también con empty
               double nota = Double.parseDouble(notaStr);
                sum = sum + nota;
                count = count+1; 
            }  
        }
        return sum/count;
    }
    
    public List<String> proyectosConMasDeUn8(){
        List<String> salida = new ArrayList<>();
        NodeList proyectos = doc.getElementsByTagName("proyecto");
        
        for (int i = 0; i < proyectos.getLength(); i++) {
            Element p = (Element) proyectos.item(i);
            String notaStr = p.getAttribute("nota");
            if(!notaStr.isEmpty()){
                double nota = Double.parseDouble(notaStr);
                if(nota>=8.0){ 
                    String titulo = "";
                    NodeList titulos = p.getElementsByTagName("titulo");
                    titulo = titulos.item(0).getTextContent().trim();
                    salida.add(p.getAttribute("id") + " - " + titulo + " - " + nota);
                }
            }

        }
        return salida;
    }
    
    public List<String> filtradoKotlin(){
        List<String> salida = new ArrayList<>();
        NodeList proyectos = doc.getElementsByTagName("proyecto");
        
        for (int i = 0; i < proyectos.getLength(); i++) {
            Element p = (Element) proyectos.item(i);
            String lenguaje = p.getAttribute("lenguaje");
            if("Kotlin".equalsIgnoreCase(lenguaje)){
                String titulo = "";
                NodeList titulos = p.getElementsByTagName("titulo");
                if(titulos.getLength()>0){
                    titulo = titulos.item(0).getTextContent().trim();
                    salida.add(p.getAttribute("id") + " - " + titulo);   
                }
            }
        }
        return salida;
    }
    
    public List<String> entregadoDespuesDe(LocalDate fechaEntrega){
        List<String> salida = new ArrayList<>();
        NodeList proyectos = doc.getElementsByTagName("proyecto");
        for (int i = 0; i < proyectos.getLength(); i++) {
            Element p = (Element) proyectos.item(i);
            String entregado = p.getAttribute("entregado");
            boolean esEntregado = false;
            
            if(entregado.equalsIgnoreCase("true")){
                esEntregado = true;
            }
            
            if(esEntregado){
                NodeList listaFechas = p.getElementsByTagName("fechaEntrega");
                String fechaEntregaStr = listaFechas.item(0).getTextContent().trim();
                LocalDate fechaEntregaConvertida = LocalDate.parse(fechaEntregaStr);
                if(fechaEntregaConvertida.isAfter(fechaEntrega)){
                    String titulo="";
                    NodeList titulos = p.getElementsByTagName("titulo");
                    titulo = titulos.item(0).getTextContent().trim();
                    salida.add(p.getAttribute("id") + " - " + titulo + " - "+fechaEntregaStr);
                }
                
            }
        }
        return salida;
    }
    
    public List<String> titulosQueContienenSharedPreferences(){
        List<String> salida = new ArrayList<>();
        NodeList proyectos = doc.getElementsByTagName("proyecto");
        for (int i = 0; i < proyectos.getLength(); i++) {
            Element p = (Element) proyectos.item(i);
            NodeList componentes = p.getElementsByTagName("componente");
            boolean usaShared = false;
            for (int j = 0; j < componentes.getLength(); j++) {
                String textoComponente = componentes.item(j).getTextContent();
                if(textoComponente.contains("SharedPreferences")){
                    usaShared = true;
                }
            }
            if(usaShared){
                NodeList titulos = p.getElementsByTagName("titulo");
                String titulo = titulos.item(0).getTextContent().trim();
                salida.add(p.getAttribute("id") + " - " + titulo);
            }     
        }
        return salida;
    }
    
}
