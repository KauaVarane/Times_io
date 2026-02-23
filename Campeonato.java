/*
 .          ContasCorrentes                                                                                                .
...........................................................................................................................
. NomeEquipe | PontosConquistados | GolsMarcados | GolsSofridos     .
..........................................................................................................................
   String          int                    int          int

 */
package Times_io;
class Campeonato 
{
    String NomeEquipe;
    int PontosConquistados;
    int GolsMarcados;
    int GolsSofridos; 
    Campeonato()
    {
        this("",0,0,0);
    }
    Campeonato(String nomeequipe,int pontosconquistados,int golsmarcados,int golsSofridos )
    {
    NomeEquipe = ( nomeequipe );
    PontosConquistados = ( pontosconquistados );
    GolsMarcados = ( golsmarcados );
    GolsSofridos = ( golsSofridos );
    }
}
