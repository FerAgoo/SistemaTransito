package sistematransito;
import javax.swing.JOptionPane;

public class Classe_Metodos
{
    public Estatisticas[] FCADASTRAESTATISTICA(Estatisticas[] Estatistica)
    {
        for (int i = 0; i<10; i++)
        {
            Estatistica[i].CodigoCidade = Integer.parseInt(JOptionPane.showInputDialog("Insira o código da cidade"));
            Estatistica[i].NomeCidade = JOptionPane.showInputDialog("Insira o Nome da cidade");
            Estatistica[i].QtdAcidentes = Integer.parseInt(JOptionPane.showInputDialog("Insira a quantidade de acidentes da cidade"));
            
            
        }
            return Estatistica;
    }
    
    public void PQTDACIDENTES(Estatisticas[] Estatistica)
    {
        for (int i = 0; i<10; i++)
        {
            if (Estatistica[i].QtdAcidentes > 100 && Estatistica[i].QtdAcidentes < 500)
            {
                System.out.println("A cidade "+Estatistica[i].NomeCidade+", de codigo: "
                        +Estatistica[i].CodigoCidade+", possui: "+Estatistica[i].QtdAcidentes+" Acidentes.");
            }
        }
    }
    
    public void PMAIORMENOR(Estatisticas[] Estatistica)
    {
        int i = 0;
        int maior = 0;
        int menor = Estatistica[i].QtdAcidentes;
        
        for (i = 0; i <10; i++)
        {
            if (Estatistica[i].QtdAcidentes > maior)
            {
                maior = Estatistica[i].QtdAcidentes;
            }
            else if (Estatistica[i].QtdAcidentes < menor)
            {
               menor = Estatistica[i].QtdAcidentes;  
            }
        }
        System.out.println("O maior numero de acidentes foi: "+maior);
        System.out.println("O menor numero de acidentes foi: "+menor);
    }
    
    public void Pacima(Estatisticas[] Estatistica)
    {
        double media = 0;
        for (int i = 0; i<10; i++)
        {
            media = media + Estatistica[i].QtdAcidentes;
        }
        media = media / 10;
        for (int i = 0; i<10; i++)
        {
            if (Estatistica[i].QtdAcidentes > media)
            {
                System.out.println("A cidade "+Estatistica[i].NomeCidade+", de codigo: "
                        +Estatistica[i].CodigoCidade+", possui: "+Estatistica[i].QtdAcidentes+" acidentes, e está acima da media");
            }
        }
        
    }
}