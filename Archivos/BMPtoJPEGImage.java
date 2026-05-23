import java.io.*;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;

	public class BMPtoJPEGImage extends ImageHandler {

	protected String copyname;
	File file = new File(this.handledFileName);
    BufferedImage bi;

	/**
	*	Builds and returns a BmpHandlerCopy object which handles the file 
	* 	represented by the given name
	*	@param imagename Name of the original file being handled by this object
	**/
	public BMPtoJPEGImage(String imagename) {
		super(imagename);
		this.copyname = "converted-" + imagename.substring(0, imagename.length() - 5);
	}

	public void readFile() throws Exception {
		try{
		bi = ImageIO.read(file);
 		System.out.println("Imagen leida: " + file);
 		}
 		catch(IOException e){
 			System.out.println("Archivo no encontrado / Archivo no leido" + e.getMessage());

 		}
	}

	public void generateFiles() throws Exception {
		try{
     	ImageIO.write(bi, "jpeg", new File(copyname + ".jpeg"));
		System.out.println("Imagen generada: " + copyname + ".jpeg");
		}
		catch(IOException e){
			System.out.println("Archivo no encontrado / Archivo no leido" + e.getMessage());
		}
	}
}