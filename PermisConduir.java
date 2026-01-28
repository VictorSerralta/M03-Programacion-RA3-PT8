package Problema2;

public class PermisConduir {

    private String nom;
    private String tipusPermis;
    private int punts;

    public String getNom(){
        return nom;
    }

    public String getTipusPermis(){
        return tipusPermis;
    }

    public int getPunts(){
        return punts;
    }

    public void setNom(String nom){
        this.nom = nom;
    }

    public void setTipusPermis(String tipusPermis){
        this.tipusPermis = tipusPermis;
    }

    public void setPunts(int nousPunts){
        punts = nousPunts;
    }

    public void imprimirPermis() {
        System.out.println("\nNom: "+ nom+ "\nTipus de permis: " + tipusPermis + "\nPunts: " + punts);
    }
    public void restarPunts(int treurePunts) {
        punts = punts - treurePunts;
    }
}
