package Date_ex3;
import java.util.Scanner;
	public class Test_Date{
		public static void main(String[] args)
		{
		Scanner sc=new Scanner(System.in);
		Date d1=new Date(28,2,2024);
		Date d2=new Date(31,12,2025);
		Date d3=new Date(2025);
		d3.setJour(26);
		d3.setMois(6);
		
		System.out.println("Date 1 :"+d1);
		System.out.println("Date 2 :"+d2);
		System.out.println("Date 3 :"+d3);
		
		if(d1.getJour()==d2.getJour()&&d1.getMois()==d2.getMois()&&d1.getAnnee()==d2.getAnnee()){
		System.out.println("d1 et d2 sont identiques");}
		else{System.out.println("d1 et d2 sont différents");}
		int choix;
		
		do{
		System.out.println("1 Ajouter un jour");
		System.out.println("2 Ajouter plusieurs jours");
		System.out.println("3 Ajouter un mois");
		System.out.println("4 Ajouter une année");
		System.out.println("0 Quitter");
		System.out.print("Votre choix : ");
		choix=sc.nextInt();
		switch(choix)
	{
		case 1:
		d1.ajouterUnJour();
		System.out.println("Nouvelle date d1 :"+d1);
		break;
		
		case 2:
		System.out.print("Entrez le nombre de jours à ajouter : ");
		int n=sc.nextInt();
		d1.ajouterPlusieursJours(n);
		System.out.println("Nouvelle date d1 :"+d1);
		break;
		
		case 3:
		d1.ajouterUnMois();
		System.out.println("Nouvelle date d1 :"+d1);
		break;
		
		case 4:
		d1.ajouterUnAn();
		System.out.println("Nouvelle date d1 :"+d1);
		break;
		
		case 0:
		System.out.println("Fin du programme");
		break;
		
		default:
		System.out.println("Choix invalide !!!!!!!");
	}
		}while(choix!=0);
		sc.close();
	}
}