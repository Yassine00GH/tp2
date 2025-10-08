package Test_Point_ex2;

public class TestPoint {
    private String nom; 
    private int abscisse; 
    private int ordonnee;
    public TestPoint(String nom,int abscisse,int ordonnee)
    {
        this.nom=nom;
        this.abscisse = abscisse;
        this.ordonnee = ordonnee;
    }
    
    public TestPoint(String nom, int abscisse) 
    {
        this.nom=nom;
        this.abscisse=abscisse;
        
    }

    public TestPoint(String nom)
    {
        this.nom=nom;
    }

    public TestPoint(int abscisse, int ordonnee)
    {
    	this.abscisse=abscisse;
    	this.ordonnee=ordonnee;
    }
   
    public String toString() 
    {
    	return (nom+"("+abscisse+","+ordonnee+")");
    }
    public void Affiche()
    {
        System.out.println(toString());
    }
    
    public void TranslHoriz(int a) 
    {
        this.abscisse=this.abscisse+a;
    }
    
    public void TranslVert(int a) 
    {
        this.ordonnee=this.ordonnee+a;
    }

    public void Translation(int a, int b) 
    {
        this.abscisse= this.abscisse+a;
        this.ordonnee= this.ordonnee+b;
    }

    public boolean Coincide(TestPoint p)
    {
        if ((this.abscisse==p.abscisse) && (this.ordonnee==p.ordonnee)){return true;}
        else {return false;}
    }

    public String getNom()
    {
        return nom;
    }

    public int getAbscisse()
    {
        return abscisse;
    }

    public int getOrdonnee() 
    {
        return ordonnee;
    }

    public void setNom(String ch) 
    {
        this.nom = ch;
    }

    public void setAbscisse(int a) 
    {
        this.abscisse = a;
    }

    public void setOrdonnee(int a)
    {
        this.ordonnee = a;
    }
}

