package data;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

/*Crea un programa que utilice el paquete java.nio.file para sobre un fichero de texto que creas escriba una cadena de texto.
Y a continuación agregue datos (caracteres) al final del fichero.*/
public class Main {
    public static void main(String[] args) {
        Path ruta = Paths.get("C:\\Users\\alber\\Documents\\IntelIJ Projects\\Actividad6AAD\\res\\ejemplo.txt");

        String pepe = "Texto para meter en el archivo \n";
        String pepe2 = "esto es para los chars finales adafabfaf";
        try {
            /*Tenemos un problema aquí, y es que no puedo hacer 2 writ/writeString debido a que sobreescribe el contenido
            * del archivo, por lo que solo se vera la segunda parte*/
            Files.writeString(ruta,pepe);
            /*Puesto que esto por defecto sobreescribe el archivo (a no ser que haya otra cosa que no sepa yo)
            * hay 2 alternativas, se puede usar una libreria de enums que he encontrado que te cambia la operacion estandar
            * de apertura de archivos, que usa el packete de nio file, para que cuando se haga esta operación se haga un append
            * y se junte el texto sin sobreescribir el anterior, o bien usar otra cosa que no sea el Files.write*/

            /*Otro problema aparte, write no permite chars como tal. O bien escribes linea con writeString o te tienes que convertir
            * la cadena de chars o lo que tengas a bytes, y que lo escriba con el write*/
            Files.write(ruta,pepe2.getBytes(),StandardOpenOption.APPEND);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}