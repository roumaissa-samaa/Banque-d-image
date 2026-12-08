package fr.urn.mastersime.model;
import java.io.Serializable;
//Modèle une image (nom + chemin)
public class Image implements Serializable {
    private static final long serialVersionUID = 1L;


    private String name;
    private String path;
    public Image() { }
    public Image(String name, String path) {
        this.name = name;
        this.path = path;
    }


    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPath() { return path; }
    public void setPath(String path) { this.path = path; }
}