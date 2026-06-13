package base;
import java.util.*;
import java.sql.*;
import java.lang.reflect.*;
public class Attribut{
    String column_name;
    String type;
 

    public String getColumn_name(){return column_name;}
    public void setColumn_name(String column_name)throws Exception{
  this.column_name=column_name;
    }

     public String getType(){return type;}
    public void setType(String type)throws Exception{
 this.type=type;
    }

    public Attribut (String column_name,String type) throws Exception
    {  
        this.setColumn_name(column_name);
        this.setType(type);
    }
   

}
