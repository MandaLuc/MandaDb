package base;
import java.util.Scanner;
import java.util.regex.Pattern;

import java.util.regex.Matcher;
import java.util.Vector;
import java.io.*;
import java.sql.Date;
import java.util.Set;
import java.util.HashSet;
public class Fanoratra{
	//verify the command to enter
public  int verifyPatternTable(String sentence) throws Exception
{	String [] pattern=new String[4];
	pattern[0]="anamboary fafana \\w+ \\((\\w+ \\w+,)*\\w+ \\w+\\)";
	pattern[1]="ampidiro ao@ \\w+ \\((((\\d{4}-\\d{2}-\\d{2})|(-?\\d+(\\.\\d+)?)|('\\w+')|('\\w+(\\s+\\w+)+?'))(\\,)?)+\\)";
	pattern[2]="alaivo (((\\w+(\\,)?)+)|(\\*)) ao@ \\w+( where ((\\w+(\\=|\\>|\\<|\\>=|\\<=)((\\d+(\\.\\d+)?)|('\\d{4}-\\d{2}-\\d{2}\\'))|(\\w+(\\=)(('\\w+((\\s+\\w+)+)?\\'))))(( and )|( or ))?)+)?";
	pattern[3]="atambaro (((\\w+(\\,)?)+))";
	for (int i=0;i<pattern.length ;i++ )
	{	String patterne=pattern[i];
		Pattern regex=Pattern.compile(patterne);
		Matcher matcher=regex.matcher(sentence);
	if (matcher.matches()) {return i;}	
	}	
	return -1;
}

//excecuting the database (creating table/inserting value/selecting value)
public  void exception(String sentence) throws Exception
{ 	if (verifyPatternTable(sentence) == 0){
	Vector<String> extractWords=extractWords(sentence);
	String name_table=getname_table(extractWords);
	int count_value_type=count_value_type(extractWords);
	Attribut[] getAttribut=getAttribut(sentence,name_table,count_value_type);
	manamboatra_table(sentence,name_table,count_value_type,getAttribut);
	//System.out.println(count_value_type);
	
}
	else if (verifyPatternTable(sentence) == 1){Vector<String> extractWords=extractWords(sentence);
	String name_table=getname_table(extractWords);
	insertion(sentence,name_table);
}
	else if (verifyPatternTable(sentence) == 2)	{Vector<String> extractWords=extractWords(sentence);
   	String[] a=sentence.split(" ");
    Relation table = getRelation(a[3]);
    String[] nomColonne = selectColonne(sentence);
    String cond = getCondition(sentence);
    Vector indice = getCondByOr(a[3], cond);
    Relation tabLine = table.getTableParLigne(nomColonne, indice);
    Relation tableCol = tabLine.getTableByColum(nomColonne);
    tableCol.printer();
}	
else if (verifyPatternTable(sentence) == 3){
    String[] a=sentence.split(" ");
    System.out.println(a[0]+" "+a[1]);
    String[] col=a[1].split(","); 
    Relation r1=getRelation(col[0]);
    Relation r2=getRelation(col[1]);
    r1.printer();
    r2.printer();
    Relation cRelation=jointure(r1,r2);
   	Relation join =join(cRelation);

  	cRelation.printer();
}

else if(verifyPatternTable(sentence) == -1 && !sentence.toLowerCase().equals("exit") && !sentence.toLowerCase().equals("") ){System.out.println("an error in your sql command");}	
}
//extract the words that is put in the command
public  Vector<String> extractWords(String sentence) throws Exception
{	Pattern pattern=Pattern.compile("(\\d+-\\d+-\\d+)|(-?\\d+(\\.\\d+)?)|(\\w+)|('\\w+(\\s+\\w+)+?\\')|('\\w+')");
Matcher matcher=pattern.matcher(sentence);
Vector<String> v=new Vector<String>();
while(matcher.find())
{v.add(matcher.group());}
matcher.reset();
return v;
}

//get the name of the table
public  String getname_table(Vector<String> sentence) throws Exception
{return (String)sentence.get(2);}

//get the column and the type of command
public  Attribut[] getAttribut(String sentence,String tableName,int count) throws Exception
{ 	Attribut[] attribut=new Attribut[count/2];
String s=sentence.replaceAll("anamboary fafana "+tableName+" ","");
s=s.replaceAll("[()]","");
String[] a=s.split(",");
for (int i=0;i<a.length ;i++ ) {
	String[] z=a[i].split(" ");
	attribut[i]=new Attribut(z[1],z[0]);
}

return attribut;	
}
//counting the the value and the type of the command
public  int count_value_type(Vector<String> sentence) throws Exception
{	int count=0;
int isa=0;
for (int i=3; i < sentence.size(); i++ ) 
{count++;}
return count;	
}
//initialize the existing type for the table
public  String [] existing_type() throws Exception
{
String[] type=new String[3];
type[0]="String";
type[1]="Double";
type[2]="Date";
return type;
}

//compare the type in the table to the existing type before inserting into file nameOfTable.base
public  int comparaisonOftype(Attribut[] attribut) throws Exception
{   String [] existing_type=existing_type();
int count=0;
for (int i=0;i<attribut.length ;i++ ) {	for (int j=0;j<existing_type.length ;j++ ) {if (attribut[i].getType().equals(existing_type[j])) 	{count++;}}}
return count;
}
//create table with the right type for each column
public  void manamboatra_table(String sentence,String tableName,int count,Attribut[] attribut) throws Exception{	
try{
	attribut=getAttribut(sentence,tableName,count);
  	File f=new File("D:\\ITU\\S3\\Mr Tsinjo\\MandaDb(1)\\"+tableName+".base");
  
		int c=comparaisonOftype(attribut); 
		if (c == attribut.length) 
		{	BufferedWriter createfile=new BufferedWriter(new FileWriter("D:\\ITU\\S3\\Mr Tsinjo\\MandaDb(1)\\"+tableName+".base"));
			String col="";
			String type="";
			for (int i=0;i<attribut.length ;i++ ) 
			{ col+=attribut[i].getColumn_name()+",";}
			for (int i=0;i<attribut.length ;i++ ) 
			{ type+=attribut[i].getType()+",";}
			createfile.write(col);
			createfile.write("\n");
			createfile.write(type);
			createfile.write("\n");
			createfile.flush();
			createfile.close();
			System.out.println("voaforona ny fafana "+tableName);	
		}
		else{System.out.println("type Unknown");}
		System.out.println("c="+c);
		System.out.println("attribut="+attribut.length);
	
	
}catch (Exception e){
	e.getMessage();
}
}


	//count the values to insert in the file or database
public  int resaka_insert(String sentence)throws Exception
{ 
	Vector<String> v=extractWords(sentence);
	int count_value_type=count_value_type(v);
	return count_value_type;
}
//count column so it match the number of value
public  int  manisa(String table_name) throws Exception
{	BufferedReader read=new BufferedReader(new FileReader("D:\\ITU\\S3\\Mr Tsinjo\\MandaDb(1)\\"+table_name+".base"));
	String line="";
	Vector<String> v=new Vector();
	while ((line=read.readLine()) != null)
	{v.add(line);}
	String[] word=v.get(0).split("[\\s\\(\\),]+");
	return word.length;	
}
//Get the value of value to insert in the table or file
public  String[] get_value_to_insert(Vector<String> sentence) throws Exception
{ 	String [] value=new String[sentence.size()-3];
	int c=0;
	for (int i=3;i<sentence.size() ;i++ )
	{value[c]=sentence.get(i);	c++;}
	return value;
}
	//get the longest String value to ajust the table
public  int longestString(Relation r)
{	Vector donnes_ligne=r.getDonnes();
	Attribut[] a=r.getAttribut();
	int max=a[0].getColumn_name().length();
	for (int j=1;j<a.length ;j++ ) 
	{	
		if(max<a[j].getColumn_name().length()){
		max=a[j].getColumn_name().length();
	}
}
for (int i=0;i<donnes_ligne.size() ;i++ ) {
	Vector donnes=(Vector)donnes_ligne.get(i);
	for (int k=0;k<donnes.size() ;k++ ) {
		String d=(String)donnes.get(k);
		if (max < d.length()) {
			max=d.length();
		}
	}
}
return max;
}
//ajust the table when selecting	
public  String ajustTable(String value,Relation r)
{	int  max=longestString(r)+2;
	String spacing="";
	for (int i=0;i<max-value.length() ;i++ ) 
	{spacing+=" ";}
	return spacing;		
}

// verify a type 
public  boolean verify_type(String type,String value) throws Exception
{	try{
		if (type.equals("Double")) {  Double d=Double.parseDouble(value);}
		else if (type.equals("String")){String s=(String)value;}
		else if(type.equals("Date")){Date d=Date.valueOf(value);	}	
		return false;
		} catch(Exception e)
		{return  true;}		
}
//verify the value so it can match the type in the table or file
public  int verify_type(String table_name,String [] value) throws Exception
{	int count=0;
	int c=0;
	Vector<String> v=new Vector();
	BufferedReader b=new BufferedReader(new FileReader("D:\\ITU\\S3\\Mr Tsinjo\\MandaDb(1)\\"+table_name+".base"));
	String line="";
	while ((line=b.readLine()) != null)
	{v.add(line);}
	String [] column=v.get(1).split("[\\s\\(\\),]+");
	String [] theType=new String[column.length];
	for (int j=0;j<theType.length ;j++ ) {
		if(!verify_type(column[j],value[j])){c++;}
	}
	return c;		
}
/*************************************************************************************************************************************************************************/
public Relation getRelation (String tableName) throws Exception{
BufferedReader b=new BufferedReader(new FileReader("D:\\ITU\\S3\\Mr Tsinjo\\MandaDb(1)\\"+tableName+".base"));
Relation r=null;
Vector<String> v=new Vector();
String line="";
while ((line=b.readLine()) != null)
{v.add(line);}
String [] col=v.get(0).split(",");
String [] type=v.get(1).split(",");
Attribut[] a=new Attribut[col.length];
for (int i=0;i<type.length ;i++ ) {

	a[i]=new Attribut(col[i],type[i]);
}
Vector donnes_ligne=new Vector();
for (int j=2;j<v.size() ;j++ ) {
	Vector donnes=new Vector();
	String [] value=v.get(j).split(",");
	for (int k=0;k<value.length ;k++ ) {
		donnes.add(value[k]);
	}
	donnes_ligne.add(donnes);
}
r=new Relation(tableName,a,donnes_ligne);
return r;
}
public boolean isInAttribut(String col, String nomTable) throws Exception {
Relation r = getRelation(nomTable);
Attribut[] attributs = r.getAttribut();
for (int i = 0; i < attributs.length; i++) {
    if (attributs[i].getColumn_name().equals(col)) {
        return true;
    }
}
return false;
}
public Attribut getAttributByName(String name, String nomTable) throws Exception {
    Relation r = getRelation(nomTable);
    Attribut[] attributs = r.getAttribut();
    Attribut att = null;
    for (int i = 0; i < attributs.length; i++) {
        if (attributs[i].getColumn_name().equals(name)) {
            att = attributs[i];
        }
    }
    return att;
}
public String[] getConditionByOr(String cnd) throws Exception {
    String[] unionCond = cnd.split(" or ");
    return unionCond;
}
public String getCondition(String sql) throws Exception {
    String sqlCondition = "";
    String[] d = sql.split(" ");
    sqlCondition = sql.replaceAll(d[0] + " ", "");
    if (d[1].equals("*")) {
        sqlCondition = sqlCondition.replaceAll("[" + d[1] + "]" + " ", "");
    } else {
        sqlCondition = sqlCondition.replaceAll(d[1] + " ", "");
    }
    sqlCondition = sqlCondition.replaceAll(d[2] + " ", "");
    sqlCondition = sqlCondition.replaceAll(d[3] + " ", "");
    if (d.length > 4) {
        sqlCondition = sqlCondition.replaceAll(d[4] + " ", "");
    } else {
        sqlCondition = "";
    }
    return sqlCondition;
}

public String getSeparateur(String cond) {
    String[] rep = new String[2];
    String separateur = "";
    if ((rep = cond.split(">=")).length == 2) {
        separateur = ">=";
    } else if ((rep = cond.split("<=")).length == 2) {
        separateur = "<=";
    } else if ((rep = cond.split(">")).length == 2) {
        separateur = ">";
    } else if ((rep = cond.split("<")).length == 2) {
        separateur = "<";
    } else if ((rep = cond.split("=")).length == 2) {
        separateur = "=";
    }
    return separateur;
}


public String[] getConditionByAnd(String cond) throws Exception {
String[] conds = cond.split(" and ");
return conds;
}
public int getIndAtt(String nom, String table) throws Exception {
int ind = -1;
Relation r = getRelation(table);
Attribut[] att = r.getAttribut();
for (int i = 0; i < att.length; i++) {
    if (att[i].getColumn_name().equals(nom)) {
        ind = i;
    }
}
return ind;
}
public boolean verifyAfterEgal(String nomTable, String cond, String value) throws Exception {
String separateur = getSeparateur(cond);
String[] values = cond.split(separateur);
Attribut attribut = getAttributByName(values[0], nomTable);
if ((attribut.getType()).equals("Date")) {
    value = value.replaceAll("['']", "");
    values[1] = values[1].replaceAll("['']", "");
    Date d = Date.valueOf(value);
    Date d1 = Date.valueOf(values[1]);
    if (d.after(d1) || d.equals(d1)) {
        return true;
    }
    return false;
} else if ((attribut.getType()).equals("Double")) {
    value = value.replaceAll("['']", "");
    values[1] = values[1].replaceAll("['']", "");
    double d = Double.parseDouble(value);
    double d1 = Double.parseDouble(values[1]);
    if (d >= d1) {
        return true;
    }
    return false;
}
return false;
}

public boolean verifyBeforeEgal(String nomTable, String cond, String value) throws Exception {
String separateur = getSeparateur(cond);
String[] values = cond.split(separateur);
Attribut attribut = getAttributByName(values[0], nomTable);
if ((attribut.getType()).equals("Date")) {
    value = value.replaceAll("['']", "");
    values[1] = values[1].replaceAll("['']", "");
    Date d = Date.valueOf(value);
    Date d1 = Date.valueOf(values[1]);
    if (d.before(d1) || d.equals(d1)) {
        return true;
    }
    return false;
} else if ((attribut.getType()).equals("Double")) {
    value = value.replaceAll("['']", "");
    values[1] = values[1].replaceAll("['']", "");
    double d = Double.parseDouble(value);
    double d1 = Double.parseDouble(values[1]);
    if (d <= d1) {
        return true;
    }
    return false;
}
return false;
}

public boolean verifyBefore(String nomTable, String cond, String value) throws Exception {
String separateur = getSeparateur(cond);
String[] values = cond.split(separateur);
Attribut attribut = getAttributByName(values[0], nomTable);
        if ((attribut.getType()).equals("Date")) {
            value = value.replaceAll("['']", "");
            values[1] = values[1].replaceAll("['']", "");
            Date d = Date.valueOf(value);
            Date d1 = Date.valueOf(values[1]);
            if (d.before(d1)) {
                return true;
            }
            return false;
        } else if ((attribut.getType()).equals("Double")) {
            value = value.replaceAll("['']", "");
            values[1] = values[1].replaceAll("['']", "");
            double d = Double.parseDouble(value);
            double d1 = Double.parseDouble(values[1]);
            if (d < d1) {
                return true;
            }
            return false;
        }
        return false;   
}

public boolean verifyAfter(String nomTable, String cond, String value) throws Exception {
String separateur = getSeparateur(cond);
String[] values = cond.split(separateur);
Attribut attribut = getAttributByName(values[0], nomTable);  
 if ((attribut.getType()).equals("Date")) {
        value = value.replaceAll("['']", "");
        values[1] = values[1].replaceAll("['']", "");
        Date d = Date.valueOf(value);
        Date d1 = Date.valueOf(values[1]);
        if (d.after(d1)) {
            return true;
        }
        return false;
    } else if ((attribut.getType()).equals("Double")) {
        value = value.replaceAll("['']", "");
        values[1] = values[1].replaceAll("['']", "");
        double d = Double.parseDouble(value);
        double d1 = Double.parseDouble(values[1]);
        if (d > d1) {
            return true;
        }
        return false;
    }
    return false;
}

public boolean verifyEgal(String nomTable, String cond, String value) throws Exception {
    String separateur = getSeparateur(cond);
    String[] values = cond.split(separateur);
    Attribut attribut = getAttributByName(values[0], nomTable);
    if ((attribut.getType()).equals("Date")) {
        value = value.replaceAll("['']", "");
        values[1] = values[1].replaceAll("['']", "");
        Date d = Date.valueOf(value);
        Date d1 = Date.valueOf(values[1]);
        if (d.equals(d1)) {
            return true;
        }
        return false;
    } else if (attribut.getType().equals("Double")) {
        value = value.replaceAll("['']", "");
        values[1] = values[1].replaceAll("['']", "");
        double d = Double.parseDouble(value);
        double d1 = Double.parseDouble(values[1]);
        if (d == d1) {
            return true;
        }
        return false;
    } else if (attribut.getType().equals("String")) {
        value = value.replaceAll("['']", "");
        values[1] = values[1].replaceAll("['']", "");
        if (value.equals(values[1])) {
            return true;
        }
        return false;
    }
    return false;
}
public boolean isVerifyCondition(String nomTable, String cond, String value) throws Exception {
    String separateur = getSeparateur(cond);
    String[] values = cond.split(separateur);
    int ind = getIndAtt(values[0], nomTable);
    String rep = "";
    if (ind >= 0 && !cond.equals("")) {
        if (separateur.equals(">=")) {
            if (verifyAfterEgal(nomTable, cond, value)) {
                return true;
            }
        } else if (separateur.equals("<=")) {
            if (verifyBeforeEgal(nomTable, cond, value)) {
                return true;
            }
        } else if (separateur.equals(">")) {
            if (verifyAfter(nomTable, cond, value)) {
                return true;
            }
        } else if (separateur.equals("<")) {
            if (verifyBefore(nomTable, cond, value)) {
                return true;
            }
        } else {
            if (verifyEgal(nomTable, cond, value)) {
                return true;
            }
        }
    } 

return false;
}

public Vector getIndice(String nomTable, String cond) throws Exception {
Vector vals = new Vector();
Relation r = getRelation(nomTable);
Attribut[] attributs = r.getAttribut();
String separateur = getSeparateur(cond);
String[] valeurs = cond.split(separateur);
int ind = getIndAtt(valeurs[0], nomTable);
Vector donnees = r.getDonnes();
if (cond.equals("") || cond.length() == 0 || cond == null) {
    for (int i = 0; i < donnees.size(); i++) {
        vals.add(i);
    }
} else {
    String separation = getSeparateur(cond);
    String[] values = cond.split(separation);
    int indexAtt = getIndAtt(values[0], nomTable);
    if (!isInAttribut(values[0], nomTable) || indexAtt < 0) {
        throw new Exception("tsy misy ny andalana " + values[0]);
    } else {
        for (int i = 0; i < donnees.size(); i++) {
            Vector d = (Vector) donnees.get(i);
            if (isVerifyCondition(nomTable, cond, d.get(ind).toString())) {
                vals.add(i);
            }
        }
    }
}
return vals;
}
public Vector intersection(Vector e1, Vector e2) throws Exception {
Vector rep = new Vector();
for (int i = 0; i < e1.size(); i++) {
    for (int a = 0; a < e2.size(); a++) {
        if (e1.get(i) == e2.get(a)) {
            rep.add(e1.get(i));
        }
    }
}
return rep;
}

public boolean notIn(int indice, Vector liste) {
    for (int i = 0; i < liste.size(); i++) {
        if (Integer.parseInt(liste.get(i).toString()) == indice) {
            return false;
        }
    }
    return true;
}

public Vector union(Vector e1, Vector e2) throws Exception {
    Vector rep = new Vector();
    rep = e1;
    for (int a = 0; a < e2.size(); a++) {
        if (notIn(Integer.parseInt(e2.get(a).toString()), rep)) {
            rep.add(e2.get(a));
        }
    }
    return rep;
}
public Vector<Vector> getCondByAnd(String nomTable, String condition) throws Exception {
Vector<Vector> rep = new Vector<Vector>();
String[] conditions = getConditionByAnd(condition);
for (int i = 0; i < conditions.length; i++) {
    Vector v = getIndice(nomTable, conditions[i]);
    rep.add(v);
}

return rep;
}

public Vector getIntersects(Vector<Vector> v) throws Exception {
Vector rep = new Vector<>();
if (v.size() == 1) {
    rep = v.get(0);
} else if (v.size() == 2) {
    rep = intersection(v.get(0), v.get(1));
} else {
    Vector intercect = intersection(v.get(0), v.get(1));
    for (int i = 2; i < v.size(); i++) {
        intercect = intersection(intercect, v.get(i));
    }
    rep = intercect;
}
return rep;
}

public Vector getUnion(Vector<Vector> v) throws Exception {
Vector rep = new Vector<>();
if (v.size() == 1) {
    rep = v.get(0);
} else if (v.size() == 2) {
    rep = union(v.get(0), v.get(1));
} else {
    Vector union = union(v.get(0), v.get(1));
    for (int i = 2; i < v.size(); i++) {
        union = union(union, v.get(i));
    }
    rep = union;
}
return rep;
}

public Vector getCondByOr(String nomTable, String condition) throws Exception {
Vector<Vector> rep = new Vector<Vector>();
String[] conditions = getConditionByOr(condition);
for (int i = 0; i < conditions.length; i++) {
    Vector<Vector> vals = getCondByAnd(nomTable, conditions[i]);
    Vector indice = getIntersects(vals);
    rep.add(indice);
}
return getUnion(rep);
}

public Relation produitCartesien(Relation r1,Relation r2) throws Exception{
	Relation r=null;
	Attribut[] a=new Attribut[r1.getAttribut().length+r2.getAttribut().length];
	Attribut [] a1=r1.getAttribut();Attribut [] a2=r2.getAttribut();
    int c=0;
	for(int i=0;i<r1.getAttribut().length;i++){
		a[c]=a1[i];
        c++;
	}
	for (int j=0;j<r2.getAttribut().length ;j++ ) {
		a[c]=a2[j];
        c++;
	}
	Vector newDonne=new Vector<>();
	for (int k=0;k<r1.getDonnes().size() ;k++ ) {
		for (int l=0;l<r2.getDonnes().size() ;l++ ) {
            Vector donne=new Vector();
			Vector table1=(Vector)r1.getDonnes().get(k);
			Vector table2=(Vector)r2.getDonnes().get(l);
			donne.addAll(table1);
			donne.addAll(table2);
			newDonne.add(donne);

		}
	}
	r=new Relation("Produit cartesien",a,newDonne);
	return r;

}
public Vector<String> getSameColumn(Relation r1,Relation r2){
    Attribut [] a1=r1.getAttribut();Attribut [] a2=r2.getAttribut();
    Vector v=new Vector();
    for(int i=0;i<a1.length ;i++){
        for (int j = 0; j < a2.length; j++) {
            if (a1[i].getColumn_name().equals(a2[j].getColumn_name())) {
                v.add(a1[i].getColumn_name());
            }
        }
    }
    return v;
}

public Vector<Integer> getID(Relation cartesien,String colName){
    Attribut [] a=cartesien.getAttribut();
    Vector<Integer> vIndice=new Vector<Integer>();
    for (int i = 0; i < a.length; i++) {
        if(a[i].getColumn_name().equals(colName)){
            vIndice.add(i);
        }
    }
    return vIndice;
}
public Vector<Vector> getValue(Relation cartesien,String colName){
    Vector<Integer> vID=getID(cartesien,colName);
    Vector ligne=cartesien.getDonnes();
    Vector parligne=new Vector(); 
    for (int i = 0; i < vID.size(); i++) {
        Vector donnes=new Vector();
        for (int j = 0; j < cartesien.getDonnes().size(); j++) {  
        	Vector toAdd=(Vector)ligne.get(j);
            donnes.add(toAdd.get((int)vID.get(i)));
        } 
        parligne.add(donnes); 
    }
    return parligne;
}

public Vector getIndiceMitovy(Relation cartesien,String colName){
	Vector<Vector> value=getValue(cartesien,colName);
	Vector idLigne=new Vector<Integer>();
	int count=0; 
	for (int i=0;i<value.get(0).size() ;i++ ) {
	 	for (int j=1;j<value.size() ;j++ ) {
	 			if (value.get(0).get(i).equals(value.get(j).get(i))){
	 				count++;
	 			}
	 	}
	 	if (count == value.size()-1) {
			idLigne.add(i);
			count=0;	 		
	 	}
	}
	return idLigne; 
}
public Vector<Vector> getIndicesLignes(Relation r1,Relation r2) throws Exception{
    Vector<String> column=getSameColumn(r1, r2);
    Vector<Vector> indices=new Vector<Vector>();

    Vector indice=new  Vector();
    Relation cartesiene=produitCartesien(r1, r2);
    for (int index = 0; index < column.size(); index++) {
        indice=getIndiceMitovy(cartesiene,column.get(index));
        System.out.println(column.get(index));
        indices.add(indice);
    }
    return indices;
}
public Vector getAllIndices(Relation r1,Relation r2) throws Exception{    
 Vector<Vector> idLigne=getIndicesLignes(r1, r2);
Vector ligne=getIntersects(idLigne);
return ligne;
}    

public Relation jointure(Relation r1, Relation r2) throws Exception {
   Relation cartesien=produitCartesien(r1, r2);
   Vector<Vector> donnees=cartesien.getDonnes();
   Vector indice=getAllIndices(r1,r2);
    Vector vraiDonnees = new Vector<>();
    for (int a = 0; a < indice.size(); a++) {
        Vector d = (Vector) donnees.get(Integer.parseInt(indice.get(a).toString()));
        vraiDonnees.add(d);
    }
    Set<Vector> uniqueVectorsSet = new HashSet(vraiDonnees);
    Vector<Vector> uniqueVectors = new Vector<>(uniqueVectorsSet);
    Relation jointure = new Relation("Jointure Naturelle", cartesien.getAttribut(), uniqueVectors);
    return jointure;
}
public Vector getCol(Relation jointure){
	Vector attributs=new Vector();
	for (int i=0;i<jointure.getAttribut().length ;i++ ) {
			attributs.add(jointure.getAttribut()[i]);
	}
	Set<Vector> uniqueVectorsSet=new HashSet(attributs);
	Vector a=new Vector(uniqueVectorsSet);
	return a;
}
public Attribut[] attributs(Relation jointure){
	Vector col=getCol(jointure);
	Attribut[] attributs=new Attribut[col.size()];
	for (int i=0;i<attributs.length ;i++ ) {
		attributs[i]=(Attribut)col.get(i);
		System.out.println(attributs[i].getColumn_name());
	}
	return attributs;
}
public Vector<Integer> id(Relation jointure){
	Vector<Integer> indiceCol=new Vector<Integer>();
	Attribut[] attributs=jointure.getAttribut();
	for (int i=0;i<attributs.length ;i++ ) {
		for (int j=i+1;j<attributs.length ;j++ ) {
			if (attributs[i].getColumn_name().equals(attributs[j].getColumn_name())) {
				indiceCol.add(j);
				System.out.println(j);
			}
		}
	}
return indiceCol;
}
public Relation join(Relation jointure) throws Exception {
    Vector<Integer> id = id(jointure);
    Vector<Vector> data = jointure.getDonnes();
    Vector<Vector> newData = new Vector<>();

    for (int i = 0; i < data.size(); i++) {
    	for (int j=0;j<id.size() ;j++ ) {
    		data.get(i).remove(data.get(i).get(id.get(j)));
    	}
 	}
    Relation r = new Relation("join", jointure.getAttribut(), data);
    return r;
}

/*public  Relation jointures(Vector<Relation> rels)throws Exception {
    Relation jointure = new Relation("Jointure Naturelle",rels.get(0).getAttribut(), rels.get(0).getDonnes());
    if(rels.size()==1){
        jointure=rels.get(0);
    }else if(rels.size()==2){
        jointure=jointure(rels.get(0), rels.get(1));
    }else{
        Relation j =jointure(rels.get(0), rels.get(1));
        for (int i = 2; i < rels.size(); i++) {
            j=jointure(j,rels.get(i));
            System.out.println("jointure");
        }
        jointure=j;
    }
    return jointure;
}*/
/*public Relation getNaturalJoin(Vector<Relation> rels) throws Exception {
Relation jointure = jointures(rels);
Vector vraiDonnees=jointure.getDonnes();
Set<Vector> uniqueVectorsSet = new HashSet(vraiDonnees);
Vector<Vector> uniqueVectors = new Vector<>(uniqueVectorsSet);
jointure.setDonnes(uniqueVectors);
return jointure;

}*/
/********************************************************************************************************************************************************************************************************/
public String[] selectColonne(String sentence) throws Exception{
 String [] a=sentence.split(" ");
 String[] v=a[1].split(",");
 return  v;
}
//insert the value into the existing table
public  void insertion(String sentence,String table_name) throws Exception{	try{
int manisa=manisa(table_name);
int resaka_insert=resaka_insert(sentence);
if(resaka_insert == manisa)
{   Vector<String> phrase=extractWords(sentence);
	String[] value=get_value_to_insert(phrase);
	int v=verify_type(table_name,value);
	System.out.println("manisa"+manisa);
	System.out.println("resaka_insert"+resaka_insert);
	if(v == value.length){ 
		BufferedWriter b=new BufferedWriter(new FileWriter("D:\\ITU\\S3\\Mr Tsinjo\\MandaDb(1)\\"+table_name+".base",true));
		String file="";
		for (int i=0;i<value.length-1 ;i++ )
		{file+=value[i]+",";}
		file+=value[value.length-1];
		b.write(file);
		b.write("\n");
		b.flush();
		System.out.println("tafiditra ny zavatra izay nampidirinao");
	}		
	else{System.out.println("verify your type");}
}
else{System.out.println("the number of column dont match the number of value");

}
}catch (Exception e){System.out.println("tsy misy io fafana io");}
}
	
}
