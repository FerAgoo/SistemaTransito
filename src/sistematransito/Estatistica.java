package sistematransito;

class Estatistica
{
    //Declarando Variaveis
    int CodigoCidade;
    String NomeCidade;
    int QtdAcidentes;
    
    //Método Construtor
    Estatistica()
    {
        this(0 ,"",0);
    }
    
    //Metodo Procedimento
    Estatistica(int CodCidade, String NmCidade, int QtAcidentes)
    {
      CodigoCidade = CodCidade;
      NomeCidade = NmCidade;
      QtdAcidentes = QtAcidentes;
    }
    
    
}
