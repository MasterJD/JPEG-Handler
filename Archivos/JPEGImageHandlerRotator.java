import java.io.*;

public class JPEGImageHandlerRotator extends ImageHandler{

    protected byte[] picture_bytes;  
    protected byte[] header = new byte[54];
    protected byte[] r_value = new byte[307200];
   	protected byte[] g_value = new byte[307200];
   	protected byte[] b_value = new byte[307200];
   	protected byte[] r_rotated = new byte[307200];
   	protected byte[] g_rotated = new byte[307200];
   	protected byte[] b_rotated = new byte[307200];
    protected String vertical;
    protected String horizontal;
    protected String cr;
    

    public JPEGImageHandlerRotator (String imagename) {
        super(imagename);

        this.vertical = "Vrotation-" + imagename;
        this.horizontal = "Hrotation-" + imagename;
		this.cr = "converted-" + imagename.substring(0, imagename.length()-5) + ".bmp";

    }
   
    public void readFile() throws Exception {
    try{
        try{
   		int pic_size = 0;
        int pixel_number = 0;
		JPEGtoBMPImage new_rotated_bmp = new JPEGtoBMPImage(this.handledFileName);
		new_rotated_bmp.readFile();
		new_rotated_bmp.generateFiles();

        FileInputStream new_rotated = new FileInputStream(this.cr);
        picture_bytes = new byte[new_rotated.available()];
        new_rotated.read(header);
        new_rotated.read(picture_bytes);

        pic_size = picture_bytes.length;
        System.out.println("File size: " + pic_size);

        for(int i = 54; i < pic_size; i+=3){
        	r_value[pixel_number] = picture_bytes[i + 2];
        	g_value[pixel_number] = picture_bytes[i + 1];
            b_value[pixel_number] = picture_bytes[i];
            pixel_number++;
        }
     
        new_rotated.close();
        System.out.println("Imagen leida: " + this.handledFileName);
        }
        catch(IOException e){
        	System.out.println("\nArchivo no encontrado / Archivo no leido\n" + e.getMessage());
        }
        }
        catch(ArrayIndexOutOfBoundsException e){
        	System.out.println("\nWrong file size, 900kb needed to generate de files\n" + e.getMessage());
        }
    }

    public void generateFiles() throws Exception {
    	try{
        FileOutputStream horizontal_rotation = new FileOutputStream(horizontal);
        horizontal_rotation.write(header);
        int new_size = 0;
        int plus_size = 0;
        int x_axis = 640;
        int y_axis = 480;

        for(int i = 0; i < y_axis; i++){
        	for(int x = plus_size + x_axis - 1; x > plus_size - 1; x--){
        		horizontal_rotation.write(b_value[x]);
        		horizontal_rotation.write(g_value[x]);
        		horizontal_rotation.write(r_value[x]);

        		b_rotated[new_size] = b_value[x];
        	    g_rotated[new_size] = g_value[x];
        		r_rotated[new_size] = r_value[x];
        		new_size++;
        	}
        	plus_size = plus_size + x_axis;
        }
    	horizontal_rotation.close();
    	System.out.println("Imagen generada: " + horizontal);

    	FileOutputStream vertical_rotation = new FileOutputStream(vertical);
        vertical_rotation.write(header);
        for(int portrait = 307200-1; portrait > 0-1; portrait--){
        	vertical_rotation.write(b_rotated[portrait]);
        	vertical_rotation.write(g_rotated[portrait]);
        	vertical_rotation.write(r_rotated[portrait]);        
        }
        	vertical_rotation.close();
        	System.out.println("Imagen generada: " + vertical);
        }
        catch(ArrayIndexOutOfBoundsException e){
        	System.out.println("\nWrong file size, 900kb needed to generate de files\n" + e.getMessage());
        }
    }
}

