import java.io.*;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;

	public class JPEGImageCopy extends ImageHandler {
	
	protected String copyname;

	/*	Builds and returns a BmpHandlerCopy object which handles the file 
	* 	represented by the given name
	*	@param imagename Name of the original file being handled by this object
	**/
	public JPEGImageCopy(String imagename) {
		super(imagename);
		this.copyname = "copia-" + imagename;
	}


	public void readFile() throws Exception {
		try{
		JPEGtoBMPImage jpeg_bmp_copy = new JPEGtoBMPImage(this.handledFileName);
		jpeg_bmp_copy.readFile();
		jpeg_bmp_copy.generateFiles();
		}
		catch(IOException e){
			System.out.println("Archivo no encontrado / Archivo no leido" + e.getMessage());
		}
	}
	public void generateFiles() throws Exception {
		try{
		BmpHandlerCopy bmp_jpeg_copy = new BmpHandlerCopy(this.handledFileName);
		bmp_jpeg_copy.readFile();
		bmp_jpeg_copy.generateFiles();
		}
		catch(IOException e){
			System.out.println("Archivo no encontrado / Archivo no leido" + e.getMessage());
		}
	}
}
