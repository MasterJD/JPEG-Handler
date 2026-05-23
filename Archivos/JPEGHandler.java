/* CC2 - 2018 - PJ1 */
import java.io.*;

public class JPEGHandler {

	public static void runHandler(ImageHandler imgh) throws Exception {
		/** NO CAMBIE ESTE CODIGO **/
		System.out.println("--------------------------------------");
		System.out.println(imgh.getClass().getTypeName().toUpperCase() + ": ");
		System.out.println("\nLeyendo imagen : " + imgh.getFileName());
		imgh.readFile();
		System.out.println("Proceso de lectura de imagen terminado!");
		System.out.println("\nGenerando imagenes : ");
		imgh.generateFiles();
		System.out.println("Proceso de generacion de archivos terminado!");
		System.out.println("\n--------------------------------------");
		/** --------------------- **/
	}


	public static void main(String[] args) throws Exception {
		String runoption = args[0];
		String filename = args[0];

		switch(runoption) {

			case "-tobmp":{
				filename = args[1];
				JPEGtoBMPImage tobmp_2 = new JPEGtoBMPImage(filename);
				tobmp_2.readFile();
				tobmp_2.generateFiles();
				break;
			}
			case "-tojpeg":{
				filename = args[1];
				BMPtoJPEGImage tobmp_1 = new BMPtoJPEGImage(filename);
				tobmp_1.readFile();
				tobmp_1.generateFiles();	
				break;
			}
			case "-copy": {
				filename = args[1];
				JPEGImageCopy tojpeg = new JPEGImageCopy(filename);
				tojpeg.readFile();
				tojpeg.generateFiles();
				break;
			}
			case "-colors":{
				filename = args[1];
				JPEGImageHandlerColors colors = new JPEGImageHandlerColors(filename);
				colors.readFile();
				colors.generateFiles();
				break;
			}
			case "-rotate":{
				filename = args[1];
				JPEGImageHandlerRotator rotate = new JPEGImageHandlerRotator(filename);
				rotate.readFile();
				rotate.generateFiles();
				break;
			}	
			case "-all":{
				filename = args[1];
				JPEGtoBMPImage tobmp = new JPEGtoBMPImage(filename);
				tobmp.readFile();
				tobmp.generateFiles();	
				
				BMPtoJPEGImage tobmp_1 = new BMPtoJPEGImage(filename);
				tobmp_1.readFile();
				tobmp_1.generateFiles();
				
				JPEGImageHandlerColors colors = new JPEGImageHandlerColors(filename);
				colors.readFile();
				colors.generateFiles();

				JPEGImageHandlerRotator rotate = new JPEGImageHandlerRotator(filename);
				rotate.readFile();
				rotate.generateFiles();			
				break;
			}
			case "-help":{
				System.out.println("\nBienvenido a la ayuda sobre comandos de ejecucion");
				System.out.println("\nEjecute 'java JPEGHandler -tobmp imagen.jpeg' en la consola para generar una copia BMP de la imagen ");
				System.out.println("\nEjecute 'java JPEGHandler -tojpeg imagen.jpeg' en la consola para generar una copia JPEG de la imagen ");
				System.out.println("\nEjecute 'java JPEGHandler -copy imagen.jpeg' en la consola para generar una copia JPEG de la imagen ");
				System.out.println("\nEjecute 'java JPEGHandler -colors imagen.jpeg' en la consola para generar colores RGBS");
				System.out.println("\nEjecute 'java JPEGHandler -rotate imagen.jpeg' en la consola para generar las imagenes rotadas");
				System.out.println("\nEjecute 'java JPEGHandler -all imagen.jpeg' en la consola para cargar todas las instrucciones");
				break;
			}						
			default: {
				System.out.println("Opcion de ejecucion invalida");
			}
		}
	}
}