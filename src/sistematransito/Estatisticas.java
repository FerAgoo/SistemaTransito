package sistematransito;

class Estatisticas
{
    //Declarando Variaveis
    int CodigoCidade;
    String NomeCidade;
    int QtdAcidentes;
    
    //Método Construtor
    Estatisticas()
    {
        this(0 ,"",0);
    }
    
    //Metodo Procedimento
    Estatisticas(int CodCidade, String NmCidade, int QtAcidentes)
    {
      CodigoCidade = CodCidade;
      NomeCidade = NmCidade;
      QtdAcidentes = QtAcidentes;
    }
    
    
}
