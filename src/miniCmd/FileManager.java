package miniCmd;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import miniCmd.FileManager;

public class FileManager {
	private static String currentDirectory = System.getProperty("user.dir");
	 static void createFile(String file) {
		
		try {
			
			File f = new File(file);
			
			if(f.createNewFile()) {
				System.out.println("File is SuccessFully created");
			}else {
				System.out.println("File already Exists..");
			}
			
		}catch(Exception e) {
			System.out.println(e);
		}
	}
	
	 static void writeFile(String file []) {
		
		try {
			BufferedWriter bw = new BufferedWriter(new FileWriter(file[1]));
			
			for(int i= 2; i<file.length; i++) {
				bw.write(file[i]);
			}
			bw.close();
			System.out.println("Successfully writed");
		}catch(Exception e) {
			System.out.println(e);
		}
	}
	
	 static  void readFile(String file) throws FileNotFoundException, IOException {
		try (BufferedReader in = new BufferedReader(new FileReader(file))) {
	        String line;
	        while ((line = in.readLine()) != null) {
	            System.out.println(line+" ");
	        }
	        in.close();
	    } catch (Exception e) {
	        System.out.println("Error reading file: " + e.getMessage());
	    }
		}
	
       static void deleteFile(String file) {
		
		try {
			File f = new File(file);
			if(f.exists()) {
				if(f.delete()) {
					System.out.println("File successfully deleted");
				}
				
			}else {
				System.out.println("FIle not found");
			}
			
			
		}catch(Exception e) {
			
		}
	}
	
	 static void list_of_Files() {
		try {
			File f = new File(".");
			
			File[] files = f.listFiles();
			
			for(File f1 : files) {
				System.out.println(f1);
			}
		}catch(Exception e) {
			System.out.println(e);
		}
	}
	 
	 static void reNameFile(String oldFolder, String NewFolder) {
		 
		 File old = new File(currentDirectory,oldFolder);
		 File new1 =new File(currentDirectory,NewFolder);
		 
		    if( old.renameTo(new1)) {
		    	System.out.println("Rename sucess fully change");
		    }
	 }
	 
	 static void copyFile(String oldFile, String newFile ) throws IOException {
		 
		 Files.copy(
			        Path.of(oldFile),
			        Path.of(newFile)
			    );
	 }
	 
	 static void moveFile(String oldFile, String newFile ) throws IOException {
		 
		 Files.move(
			        Path.of(oldFile),
			        Path.of(newFile)
			    );
	 }
	 
	 static void findFilePath(String file) {
		 
		 File  f = new File(file);
		 System.out.println(f.getAbsolutePath());
		 
	 }
	 
	 static void fileInfo(String file) {
		 
		 File f = new File (file);
		 
		 System.out.println("name : "+f.getName());
		 System.out.println("size :"+f.getTotalSpace());
		 System.out.println("Readability: "+f.canRead());
		 System.out.println("Writability : "+f.canWrite());
	 }
	 

   public static void tree(String path, String indent) {

    File folder = new File(path);

    File[] files = folder.listFiles();

    if(files == null)
        return;

    for(File file : files) {

        System.out.println(
            indent + "├── " + file.getName()
        );

        if(file.isDirectory()) {

            tree(
                file.getAbsolutePath(),
                indent + "│   "
            );
        }
    }
}

}
