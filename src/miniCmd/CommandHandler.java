package miniCmd;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;

import miniCmd.FileManager;

public class CommandHandler {
	
     private static	ArrayList<String> History = new ArrayList<>();
     private static HashMap<String,String>alias =new HashMap<>();
     private static String currentDirectory = System.getProperty("user.dir");
	
public  static void execute(String comment) throws FileNotFoundException, IOException {
		
		if(comment==null || comment.trim().isEmpty())
			return;
		
		String []Comment =comment.trim().split(" "); 
		String cmd = Comment[0].toLowerCase();
		History.add(cmd);
		
		  if(alias.containsKey(cmd)) {
	            cmd = alias.get(cmd);
	        }
		  
		switch(cmd) {
		
		case "echo":
			  print(Comment);
			break;
			
		case "alias":
			
			if(Comment.length < 3) {
                System.out.println("Usage: alias h help");
                break;
            }
			
			 alias.put(Comment[1], Comment[2]);

		   System.out.println(Comment[1]+" -> "+ Comment[2]);

		    break;
		    
		case "aliases":
			
			if(alias.isEmpty()) {
				 System.out.println("No aliases found");
	                break;
			}
			
			for(String key : alias.keySet()) {
				
				System.out.println(key+" -> "+alias.get(key));
			}
			
			break;
		case"rename":		
			  
			
			FileManager.reNameFile(Comment[1],Comment[2]);
			break;
			
		case "copy":
			 FileManager.copyFile(Comment[1], Comment[2]);
			 break;
		case "move":
			FileManager.moveFile(Comment[1], Comment[2]);
			break;
		case "find":
			FileManager.findFilePath(Comment[1]);
			break;
			
		case "pwd":
			     System.out.println(currentDirectory);
			     break;
		case "cd":
			    
			  if(comment.length()<2) {
				  System.out.println("Usage: cd folder");
		        break;
			  }
			  File folder = new File(currentDirectory,Comment[1]);
			  
			  if(folder.exists() && folder.isDirectory()) {
				  
				  currentDirectory = folder.getAbsolutePath();
				  System.out.println("Current Directory: "+ currentDirectory);
			  }else {
				  System.out.println("Directory not found");
			  }
			  break;
		case "cd.":
			  
			if(Comment[1].equals("..")) {
				
				File  foler = new File(currentDirectory);
				
				String parent = foler.getParent();
				
				
				if(parent==null) {
					parent = currentDirectory;
				}
				System.out.println(parent);
			}
			break;
		case "mkdir":
			
			    File  dir = new File(currentDirectory,Comment[1]);
			    
			    if(dir.mkdir()) {
			    	System.out.println("Folder is created ..");
			    }
			    break;
		case "info":
			
			     FileManager.fileInfo(Comment[1]);
			     break;
		case "tree":

		    File root = new File(currentDirectory);

		    System.out.println(root.getName());

		    FileManager.tree(currentDirectory,"");

		    break;		     
			
			
		case "add":
			    int a = Integer.parseInt(Comment[1]);
			    int b = Integer.parseInt(Comment[2]);
			   System.out.println(CommandHandler.add(a, b));
			   break;
		case "sub":
			  
			try {
				int a1 = Integer.parseInt(Comment[1]);
				  int b1 = Integer.parseInt(Comment[2]);
				   if(a1 != 0 && b1 !=0)
				  System.out.println(CommandHandler.sub(a1, b1));
				  
			}catch(Exception e) {
				System.out.println(e);
			}
		
			 break;
		case "help":
			      help();
			      break;
			 
		case "time": 
			      time();
			      break;
		case "date":	      
			      date();
			      break;
		case "create":
			      FileManager.createFile(Comment[1]);
			       break;
		case "read":
			      FileManager.readFile(Comment[1]);
			       break;
		case "write":
			      FileManager.writeFile(Comment);
			       break;
		case "delete":
			       FileManager.deleteFile(Comment[1]);
			       break;
			       
		case "list":
			      FileManager.list_of_Files();
			       break;
			       
		case "history":
			        
			      System.out.println(History);
			      break;
			       
	     case "exit":
			      System.out.println("Close CMD....");
			      return;
	    default:
	    	System.out.println("Unknow Comment");
		}
		
	}
	
	

private static void print(String [] c) {
		
for(int i=1; i<c.length;i++) {
	System.out.print(c[i]+" ");
}
		System.out.println();
}
	
private static int add(int a , int b) {
		
		return a+b;
	}

private static int sub(int a, int b) {
		return a-b;
	}

private static void time() {
		System.out.println(LocalTime.now());
	}

private static void date() {
		System.out.println(LocalDate.now());
	}

	
private static String getDirectory() {
		
		return System.getProperty("user.dir");
	}
	
private static void help() {
		 System.out.println("Available Commands:");
	        System.out.println("help");
	        System.out.println("date");
	        System.out.println("time");
	        System.out.println("echo");
	        System.out.println("add");
	        System.out.println("sub");
	        System.out.println("create");
	        System.out.println("read");
	        System.out.println("write");
	        System.out.println("delete");
	        System.out.println("list");
	        System.out.println("history");
	        System.out.println("alias");
	        System.out.println("aliases");
	        System.out.println("pwd");
	        System.out.println("rename");
	        System.out.println("copy");
	        System.out.println("mkdir");
	        System.out.println("move");
	        System.out.println("tree");
	        System.out.println("info");
	        System.out.println("cd");
	        System.out.println("cd. ..");
	        System.out.println("exit");
		
	}

}
