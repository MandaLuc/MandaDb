package base;
import java.util.*;
import java.sql.*;
public class Relation{
    String table_name;
    Attribut[] attribut;
    Vector donnes;
    public String getTable_name(){return table_name;}
    public void setTable_name(String table_name)throws Exception{
  this.table_name=table_name;
    }

    public Attribut[] getAttribut(){return attribut;}
    public void setAttribut(Attribut[] attribut)throws Exception{
  this.attribut=attribut;
    }

      public Vector getDonnes(){return donnes;}
    public void setDonnes(Vector donnes)throws Exception{
  this.donnes=donnes;
    }
    public Relation (String table_name,Attribut[] attribut,Vector donnes) throws Exception{
        this.setTable_name(table_name);
        this.setAttribut(attribut);
        this.setDonnes(donnes);
    }

      public int getLength() {
        int max = 0;
        Attribut[] attributs = this.getAttribut();
        Vector donnees = this.getDonnes();
        for (int i = 0; i < attributs.length; i++) {
            if (attributs[i]. getColumn_name().length() > max) {
                max = attributs[i]. getColumn_name().length();
            }
        }
        for (int i = 0; i < donnees.size(); i++) {
            Vector donne = (Vector) (donnees.get(i));
            for (int a = 0; a < donne.size(); a++) {
                String d = (String) (donne.get(a));
                if (d.length() > max) {
                    max = d.length();
                }
            }
        }
        return max;
    }

    public String getMax(String d, int max) {
        String rep="";
        for(int i=0;i<(max+3)-d.length();i++) {
            rep+=" ";
        }
        return rep;
    }

    public void printer() throws Exception {
        String rep = "";
        if (this == null) {
            throw new Exception("tsy misy ilay tableau");
        }
        int max = this.getLength();
        Attribut[] attributs = this.getAttribut();
        int line = 0;
        for (int q = 0; q < attributs.length; q++) {
            rep+=attributs[q]. getColumn_name() +this.getMax(attributs[q]. getColumn_name(), max) + "|";
        }
        rep=rep+"\n";
        for (int k=0;k<(max)*(attributs.length+1) ;k++ ) {
            rep+="*";
        }
        rep=rep+"|"+"\n";
        Vector donnes = this.getDonnes();
        for (int i = 0; i < donnes.size(); i++) {
            Vector d = (Vector) (donnes.get(i));
            for (int j = 0; j < d.size(); j++) {
                String s = (String) (d.get(j));
                rep+=s+this.getMax(s, max) + "|";
            }
            rep+="\n";
        }
    
        System.out.println(rep);
         System.out.println(attributs.length);
    }


    public Relation getTableByColum(String[] nomColonne)throws  Exception {
        Relation vraieTable = null;
        Attribut[] attributs = this.getAttribut();
        Attribut[] vraiAttr = new Attribut[nomColonne.length];
        Vector donnees = this.getDonnes();
        Vector vraiDonnees = new Vector<>();
        int[] indice = new int[nomColonne.length];
        for (int i = 0; i < attributs.length; i++) {
            String attrName = attributs[i].getColumn_name();
            for (int j = 0; j < nomColonne.length; j++) {
                if (attrName.equals(nomColonne[j])) {
                    indice[j] = i;
                }
            }
        }
        for (int i = 0; i < vraiAttr.length; i++) {
            vraiAttr[i] = attributs[indice[i]];
        }
        for (int a = 0; a < donnees.size(); a++) {
            Vector d = (Vector) donnees.get(a);
            Vector v = new Vector<>();
            for (int i = 0; i < indice.length; i++) {
                v.add(d.get(indice[i]));
            }
            vraiDonnees.add(v);
        }
        vraieTable = new Relation("vraiTable", vraiAttr, vraiDonnees);
        return vraieTable;
    }

    public Relation getTableParLigne(String[] nomColonne, Vector indice) throws Exception {
        Relation r = getTableByColum(nomColonne);
        Attribut[] attrs = r.getAttribut();
        Vector donnees = r.getDonnes();
        Vector vraiDonnees = new Vector<>();
        for (int a = 0; a < indice.size(); a++) {
            Vector d = (Vector) donnees.get(Integer.parseInt(indice.get(a).toString()));
            vraiDonnees.add(d);
        }
        Set<Vector> uniqueVectorsSet = new HashSet(vraiDonnees);
        Vector<Vector> uniqueVectors = new Vector<>(uniqueVectorsSet);
        Relation vraieTable = new Relation("vraiTable", attrs, uniqueVectors);
        return vraieTable;
    }

  
}

