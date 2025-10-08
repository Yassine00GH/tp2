package Date_ex3;
public class Date
{
    private int jour;
    private int mois;
    private int annee;
    public Date(int jour,int mois,int annee)
    {
        this.jour=jour;
        this.mois=mois;
        this.annee=annee;
    }
    public Date(int annee) {
        this.jour=1;     
        this.mois=1; 
        this.annee=annee;
    }
    public int getJour()
    {
        return jour;
    }
    public void setJour(int jour)
    {
        this.jour=jour;
    }
    public int getMois()
    {
        return mois;
    }
    public void setMois(int mois)
    {
        this.mois=mois;
    }
    public int getAnnee()
    {
        return annee;
    }

    public void setAnnee(int annee) {
        this.annee = annee;
    }
    public String toString()
    {
        return jour + "/" + mois + "/" + annee;
    }
    private boolean estBissextile(int annee)
    {
    	if( ( (annee % 4 == 0) && ( annee % 100 != 0 ) ) || ( annee %400 == 0) )return true;
    	else return false;
    }
    private int joursDansMois(int mois, int annee)
    {
        	switch (mois)
        {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                return 31;
            case 4: case 6: case 9: case 11:
                return 30;
            case 2:
                if (estBissextile(annee)) return 29;
                else return 28;
            default:
                return 30;
        }
    }
    public void ajouterUnJour() {
        jour++;
        if (jour > joursDansMois(mois, annee)) {
            jour = 1;
            mois++;
            if (mois > 12) {
                mois = 1;
                annee++;
            }
        }
    }
    public void ajouterPlusieursJours(int n) {
        for (int i=0;i<n;i++) {
            ajouterUnJour();
        }
    }
    public void ajouterUnMois()
    {
        mois++;
        if (mois > 12) 
        {
            mois=1;
            annee++;
        }
        int maxJours = joursDansMois(mois,annee);
        if (jour > maxJours) {
            jour=maxJours;
        }
    }
    public void ajouterUnAn(){annee++;}
}