package sistematransito;
import javax.swing.JOptionPane;

class Menu_Estatisticas
{
    public static void main(String [] args)
    {
        Estatisticas[] Estatistica = new Estatisticas[10];
        
        Classe_Metodos m = new Classe_Metodos();
        
       for (int i = 0; i < 10; i++)
       {
           Estatistica[i] = new Estatisticas();
       }   
           int opc = 0;
           
           while(opc !=9)
           {
               opc = Integer.parseInt(JOptionPane.showInputDialog("Menu Estatistica\nEstatisticas Acidentes 2020\n1 - Cadastro Estatistica\n2 - Consulta por quantidade de acidentes\n3 - Consulta por estatísticas de acidentes\n4 - Acidentes acima da média das 10 cidades\n9 - Finaliza "));
               
               switch(opc)
               {
                   case 1: Estatistica = m.FCADASTRAESTATISTICA(Estatistica);
                           break;
                   
                   case 2: m.PQTDACIDENTES(Estatistica);
                           break;
                           
                   case 3: m.PMAIORMENOR(Estatistica);
                           break;
                           
                   case 4: m.Pacima(Estatistica);
                           break;
                           
                   case 9: JOptionPane.showMessageDialog(null,"Programa finalizado"); 
                           break;
                           
                   default: JOptionPane.showMessageDialog(null,"Opção Inválida");
               
               
               }   
           }
       }
    }
    
