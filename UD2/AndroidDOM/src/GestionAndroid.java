
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;


public class GestionAndroid {
    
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
    
    public boolean aumentarNota(String idProyecto, double aumento){
        NodeList proyectos = doc.getElementsByTagName("proyecto");
            for (int i = 0; i < proyectos.getLength(); i++) {
                Element p = (Element) proyectos.item(i);
                if(idProyecto.equals(p.getAttribute("id"))){
                    String notaStr = p.getAttribute("nota");
                    
                    if(notaStr.isEmpty()){
                        notaStr="0.0";
                    }
                    
                    double nota = Double.parseDouble(notaStr);
                    
                    
                    if(nota+aumento<=10){
                        nota = nota + aumento;
                        notaStr = String.valueOf(nota);
                        p.setAttribute("nota", notaStr);
                        return true;
                    }
                }
            }
        
        return false;
    }

    public boolean annadirProyecto(String id, boolean entregado, String lenguaje, String nota, String nombreAlumno, String emailAlumno, String grupo, String titulo, String descripcion, String fechaEntrega, List<String> componentes, List<String> archivos){
        boolean resultado = false;
        try{
            Element nodoProyecto = doc.createElement("proyecto");
        
            nodoProyecto.setAttribute("id", id);
        
            if(entregado){
                nodoProyecto.setAttribute("entregado", "true");
            }else{
                nodoProyecto.setAttribute("entregado", "false");
            }
        
            nodoProyecto.setAttribute("lenguaje", lenguaje);
        
            nodoProyecto.setAttribute("nota", nota);
            
            Element alumno = doc.createElement("alumno");
            Element nombre = doc.createElement("nombre");
            nombre.setTextContent(nombreAlumno);
            
            Element email = doc.createElement("email");
            email.setTextContent(emailAlumno);
            
            Element grupoAlumno = doc.createElement("grupo");
            grupoAlumno.setTextContent(grupo);
            
            alumno.appendChild(nombre);
            alumno.appendChild(email);
            alumno.appendChild(grupoAlumno);
            nodoProyecto.appendChild(alumno);
            
            Element tituloProyecto = doc.createElement("titulo");
            tituloProyecto.setTextContent(titulo);
            nodoProyecto.appendChild(tituloProyecto);

            Element descProyecto = doc.createElement("descripcion");
            descProyecto.setTextContent(descripcion);
            nodoProyecto.appendChild(descProyecto);
            
            Element fechaProyecto = doc.createElement("fechaEntrega");
            fechaProyecto.setTextContent(fechaEntrega);
            nodoProyecto.appendChild(fechaProyecto);
            
            Element componentesElemento = doc.createElement("componentes");
            for (int i = 0; i < componentes.size(); i++) {
                Element comp = doc.createElement("componente");
                
            }
        
            Node nodoProyectos = this.doc.getDocumentElement();
        
            nodoProyectos.appendChild(nodoProyecto);
            
            resultado = true;

        }catch(DOMException e){
            System.out.println(e.getMessage());
        }

        return resultado;
    }
    
    public boolean annadirArchivo(String archivo, String id){
        NodeList proyectos = doc.getElementsByTagName("proyecto");
        
        for (int i = 0; i < proyectos.getLength(); i++) {
            Element p = (Element) proyectos.item(i);
            String idActual = p.getAttribute("id");
            if(idActual==id){
                Node nodoarchivo = this.doc.createElement("archivo");
                Node textoArchivo = this.doc.createTextNode(archivo);
                //Node archivos = p.get
                
            }
        }
        return true;
    }
    
    //agregar a meta archivo suponiendo q este elemento si existe anque este vacío
    public boolean anadirArchivoAProyecto(String idProyecto, String rutaArchivo){
        boolean res = false;
        
        NodeList proyectos = doc.getElementsByTagName("proyecto");
        for (int i = 0; i <proyectos.getLength(); i++) {
            Element p = (Element) proyectos.item(i);
            if(idProyecto.equals(p.getAttribute("id"))){
                //buscamos meta:archivos
                Element archivosElement = (Element)p.getElementsByTagName("meta:archivos").item(0);
                
                //ahora vamos a crear <archivo>
                Element nuevoArchivo = doc.createElement("archivo");
                nuevoArchivo.setTextContent(rutaArchivo);
                archivosElement.appendChild(nuevoArchivo);
                
                res = true;
            }
            
        }
        return res;
    }
    
    public boolean generarCSV(File destino){
        boolean res = false;
        
        try{
            FileWriter fw = new FileWriter(destino, false); // false -> sobreescribe
            
            //vamos a escribir la primera línea de cabecera (las columnas)
            fw.write("id,titulo,alumno,entregado,nota,fechaEntrega,lenguaje\n");

            //obtener todos los <proyectos>
            NodeList proyectos = doc.getElementsByTagName("proyecto");
            //ahora recorremos cada proyecto y extraemos lo que necesitamos
            for (int i = 0; i < proyectos.getLength(); i++) {
                Element p = (Element)proyectos.item(i);
                
                //extraemos los atributos
                String id = p.getAttribute("id");
                String entregado = p.getAttribute("entregado");
                String nota = p.getAttribute("nota"); // si no tiene nota devuelve un string vacío
                String lenguaje = p.getAttribute("lenguaje");
                
                //extraemos los elementos hijos
                String titulo =  p.getElementsByTagName("titulo").item(0).getTextContent().trim();
                String fechaEntrega =  p.getElementsByTagName("fechaEntrega").item(0).getTextContent().trim();
                
                //extraemos el nombre del alumno para la columna alumno
                String alumno = p.getElementsByTagName("nombre").item(0).getTextContent().trim();
                
                //empezamos a crear la fila del csv, separando comas y con un salto de linea
                String linea = id + "," + titulo + "," + alumno + "," + entregado + "," + nota + "," + fechaEntrega + "," + lenguaje + ".\n";
                
                //escribimos la fila en el fichero csv
                fw.write(linea);
                                 
            }
            //si todo ha ido bien salimos del for y la salida = true
            res = true;
            
        }catch(IOException e){
            System.out.println(e.getMessage());
        }
        
        return res;
    }
    
    //ejercicio 14
    public boolean guardarDocumento(File destino){
        boolean res = false;
        
        try{
            
            TransformerFactory tf = TransformerFactory.newInstance();
            Transformer transformer = tf.newTransformer();
            

            
            transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
            transformer.setOutputProperty(OutputKeys.METHOD, "xml");
            transformer.setOutputProperty("{http://xml.apache.org/xslt}", "2");
            
            DOMSource domSource = new DOMSource(this.doc);
            StreamResult result = new StreamResult(destino);
            
            transformer.transform(domSource, result); //origen del xml y la salida
            
            res = true;
            
        }catch(TransformerException e){
            System.out.println(e.getMessage());
        }
        
        return res;
    }
}
