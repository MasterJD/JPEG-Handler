//CLASE QUE CAMBIA LA IMAGEN A RGB

import java.io.*;
import java.lang.Math.*;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;


public class JPEGImageHandlerColors extends ImageHandler {

//---------SET DE VARIABLES PARA LAS TONALIDADES R, G, B y S-----------
	protected String r; 
	protected String g; 
	protected String b; 
	protected String s;
	protected String cr;

	protected int red_to_sepia;
	protected int green_to_sepia;
	protected int blue_to_sepia;

	protected int red;
	protected int green;
	protected int blue;

	protected int red_operation;
	protected int green_operation;
	protected int blue_operation;

	protected byte[] byte_a; 
	protected byte[] byte_b; 
	protected byte[] byte_c; 
	protected byte[] byte_s;
	static byte[] header = new byte[54];



//----------------------ASIGNA NOMBRE A LA NUEVA IMAGEN-------------------------
	public JPEGImageHandlerColors(String rgb){
		super(rgb);
		this.r = "Red-" + rgb;
		this.g = "Green-" + rgb;
		this.b = "Blue-" + rgb;
		this.s = "Sepia-" + rgb;
		this.cr = "converted-" + rgb.substring(0, rgb.length()-5) + ".bmp";

	}
//-----------------------------------FILE READER--------------------------------	
		public void readFile() throws Exception {

		try{
//----------------------------------INPUT ROJO----------------------------------
		JPEGtoBMPImage new_red_bmp = new JPEGtoBMPImage(this.handledFileName);
		new_red_bmp.readFile();
		new_red_bmp.generateFiles();

		FileInputStream i_r = new FileInputStream(this.cr);
		byte_a = new byte[i_r.available()]; 
		i_r.read(byte_a);
		i_r.close();

//---------------------------------INPUT VERDE----------------------------------
		JPEGtoBMPImage new_green_bmp = new JPEGtoBMPImage(this.handledFileName);
		new_green_bmp.readFile();
		new_green_bmp.generateFiles();

		FileInputStream i_g = new FileInputStream(this.cr);
		byte_b = new byte[i_g.available()]; 
		i_g.read(byte_b);
		i_g.close(); 

//----------------------------------INPUT AZUL----------------------------------
		JPEGtoBMPImage new_blue_bmp = new JPEGtoBMPImage(this.handledFileName);
		new_blue_bmp.readFile();
		new_blue_bmp.generateFiles();

		FileInputStream i_b = new FileInputStream(this.cr);
		byte_c = new byte[i_b.available()];  
		i_b.read(byte_c);
		i_b.close(); 

//---------------------------------INPUT SEPIA----------------------------------
		JPEGtoBMPImage new_sepia_bmp = new JPEGtoBMPImage(this.handledFileName);
		new_sepia_bmp.readFile();
		new_sepia_bmp.generateFiles();

		FileInputStream i_s = new FileInputStream(this.cr);
		byte_s = new byte[i_s.available()];
		i_s.read(byte_s);
		i_s.close();

		}
		catch(IOException e){
			System.out.println("\nArchivo no encontrado / Archivo no leido\n" + e.getMessage());
		}
	}
	public void generateFiles() throws Exception {

//----------------RED, GREEN, BLUE & SEPIA COLOR CONVERSION--------------
	int counter = 1;
	int i = 54;

	while((i < byte_a.length)||(i < byte_b.length)||(i < byte_c.length)){
		if (counter == 4){
			counter = 1;
		}
		if (counter != 3){
			byte_a[i] = (byte) 0;
		}
		if (counter != 1){
			byte_c[i] = (byte) 0;
		}
		if (counter != 2){
			byte_b[i] = (byte) 0;
		}
	i++;
	counter++;
	}
	/*FileOutputStream sepia_out = new FileOutputStream(s);
	//sepia_out.write(header);
	for(int x = 0; x < byte_s.length; x++){
		red = byte_s[x+2];
		green = byte_s[x+1];
		blue = byte_s[x+0];

		byte_s[x+2] = (byte) Math.min(255, (int)((.393 * red) + (.769 * green) + (.189 * blue))); //re;
		byte_s[x+1] = (byte) Math.min(255, (int)((.349 * red) + (.686 * green) + (.168 * blue)));
		byte_s[x+0] = (byte) Math.min(255, (int)((.272 * red) + (.534 * green) + (.131 * blue)));

        if (byte_s[x+2] > 255){
     		byte_s[x+2] = (byte)255;
        }
       	if (byte_s[x+1] > 255){
    		byte_s[x+1] = (byte)255;
    	}                    
     	if (byte_s[x+0] > 255){
    		byte_s[x+0] = (byte)255;
  		}
  				sepia_out.write(byte_s);

	}*/

//---------------------------OUTPUT ROJO-------------------------------
		File file_red = new File(r);
		FileOutputStream red_out = new FileOutputStream(r);
		red_out.write(byte_a);
		red_out.close();
		System.out.println("Copia creada exitosamente!: " + r);

		BMPtoJPEGImage new_red_jpeg = new BMPtoJPEGImage(r);
		new_red_jpeg.readFile();
		new_red_jpeg.generateFiles();		
		file_red.delete();
		
//---------------------------OUTPUT VERDE-------------------------------
		File file_green = new File(g);
		FileOutputStream green_out = new FileOutputStream(g);
		green_out.write(byte_b);
		green_out.close();
		System.out.println("Copia creada exitosamente!: " + g);

		BMPtoJPEGImage new_green_jpeg = new BMPtoJPEGImage(g);
		new_green_jpeg.readFile();
		new_green_jpeg.generateFiles();
		file_green.delete();

//---------------------------OUTPUT AZUL-------------------------------
		File file_blue = new File(b);
		FileOutputStream blue_out = new FileOutputStream(b);
		blue_out.write(byte_c);
		blue_out.close();
		System.out.println("Copia creada exitosamente!: " + b);

		BMPtoJPEGImage new_blue_jpeg = new BMPtoJPEGImage(b);
		new_blue_jpeg.readFile();
		new_blue_jpeg.generateFiles();
		file_blue.delete();


//---------------------------OUTPUT SEPIA-------------------------------
		/*File file_sepia = new File(s);
		sepia_out.close();
		System.out.println("Copia creada exitosamente!: " + s);
		BMPtoJPEGImage new_sepia_jpeg = new BMPtoJPEGImage(s);
		new_sepia_jpeg.readFile();
		new_sepia_jpeg.generateFiles();
		file_sepia.delete();*/
 

//--------------------------TEMP FILE DELETE----------------------------
		File temp_bmp_del = new File(cr);
		temp_bmp_del.delete();
	}	
}

