package base;
import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.Matcher;
import java.util.Vector;
import java.io.*;
import java.sql.Date;
public class Execution{
	public static void main(String[] args)
	{	boolean exit=false;
		Fanoratra f=new Fanoratra();
		while(!exit)
		{	try{
			Scanner scanner=new Scanner(System.in);
			System.out.print("MandaDB =>");
			String inputSentence=scanner.nextLine();
			f.exception(inputSentence);
			if(inputSentence.toLowerCase().equals("exit"))
			{exit=true;	System.out.println("Veloma");}
			}catch (Exception e)
			{
				System.out.println(e.getMessage());
			}
		} 
		/*try{
			Fanoratra f=new Fanoratra();
		String phrase="anamboary fafana manda (String a,String b)";
		Vector<String> v=f.extractWords(phrase);
		int i=f.count_value_type(v);
		Attribut [] attribut=f.getAttribut(phrase,"manda",i);
			for (int j=0;j<attribut.length ;j++ ) 
			{
				System.out.println(attribut[j].getType());
				System.out.println(attribut[j].getColumn_name());
			}
		}catch(Exception e){
			System.out.println(e.getMessage());
		}*/
	}
}