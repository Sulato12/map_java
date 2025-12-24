/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package geometrie;


public class Coordonnees {
    public final double coordx;
    public final double coordy;
    private final boolean euclidien;
    public Coordonnees(double x, double y, boolean euc){
        this.coordx = x;
        this.coordy = y;
        this.euclidien = euc;
    }
    /**
     * @author Aurélien Claudin
     * @param autrePoint : Coordonnees
     * @return double
     * renvoie la distance entre la coordonnee et un autre point
    */
    public double distance(Coordonnees autrePoint){
        if (euclidien){
            return Math.sqrt((autrePoint.coordx - this.coordx)*(autrePoint.coordx - this.coordx)+(autrePoint.coordy-this.coordy)*(autrePoint.coordy-this.coordy));
        }
        else{
            return 6378 * Math.acos(Math.sin(getRadianX())*Math.sin(autrePoint.getRadianX())+Math.cos(getRadianX())*Math.cos(autrePoint.getRadianX())*Math.cos(getRadianY()-autrePoint.getRadianY()));
        }
    }
    
    /**
     * @author Aurelien Claudin
     * @return double
     * renvoie le radianX de la coordonnee
    */
    public double getRadianX(){
        return coordx*Math.PI/180.0;
    }
    
    /**
     * @author Aurelien Claudin
     * @return double
     * renvoie le radianY de la coordonnee
    */
    public double getRadianY(){
        return coordy*Math.PI/180.0;
    }

    /**
     * @author Aurelien Claudin
     * @return boolean
     * indique si la coordonnee est euclidienne
    */
    public boolean estEuclidien(){
        return euclidien;
    }

    /**
     * @author Aurelien Claudin
     * @return String
     * renvoie l'affichage de la coordonnee
    */
    @Override
    public String toString(){
        return "Classe Coordonnees, coordx : "+coordx+", coordy : "+coordy+", euclidien : "+euclidien;
    }
    
    /**
     * @author Aurelien Claudin
     * @return int
     * renvoie le hash de la coordonnee
    */
    @Override
    public int hashCode() {
        int hash = 3;
        hash = 53 * hash + (int) (Double.doubleToLongBits(this.coordx) ^ (Double.doubleToLongBits(this.coordx) >>> 32));
        hash = 53 * hash + (int) (Double.doubleToLongBits(this.coordy) ^ (Double.doubleToLongBits(this.coordy) >>> 32));
        hash = 53 * hash + (this.euclidien ? 1 : 0);
        return hash;
    } 
    
    /**
     * @author Aurélien Claudin
     * @param o : Object
     * @return boolean
     * indique si deux coordonnee sont egal
     */
    @Override
    public boolean equals(Object o){
        if (!(o instanceof Coordonnees)){
            return false;
        }
        Coordonnees c = (Coordonnees)o;
        return this.coordx == c.coordx && this.coordy == c.coordy && this.euclidien == c.euclidien;
    }
}
