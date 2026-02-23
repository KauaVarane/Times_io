/*
............................................
.             MENU PRINCIPAL               .
............................................               
.    1-Leitura dos Times                   .
.    2-Mostre os 3 primeiros colocados     . 
.    3-Média de gols no campeonato         .
.    4-Grava 12 Classificados              .
.    9-FIM                                 .
............................................
 */
package Times_io;
import java.io.IOException;
import javax.swing.JOptionPane;
public class ClassePrincipal
{
    public static void main (String arg [ ]) throws IOException  
  {
    Campeonato[ ] campeonato = new Campeonato[100];		
    ClasseMetodos m = new ClasseMetodos(); 
    int opc=0;
    while (opc!=9)
    {
        opc = Integer.parseInt(JOptionPane.showInputDialog("1 - Leitura dos Times \n 2 - Mostre os 3 primeiros colocados  \n 3 - Média de gols no campeonatos \n 4 - Grava 12 Classificados  \n  9 - FIM  "));
        switch (opc) 
        {
                case 1  : campeonato = m.LERTIMES(campeonato);
                break;
                case 2 : m.OS3PRIMEIROSCOLOCADOS(campeonato);
                break;
                case 3  : campeonato = m.MEDIAGOLS(campeonato);
                break;
                case 4 : m.OS12CLASSIFICADOS(campeonato);
                break;
                case 9 : JOptionPane.showMessageDialog(null,"FINALIZADO");
                break;
                default: JOptionPane.showMessageDialog(null,"OPÇÃO INVÁLIDA");
        } 
    }  
  }  
}  
