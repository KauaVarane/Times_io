    /*
     */
    package Times_io;
    import java.io.*;
    import javax.swing.*;
    import java.util.Random;
    public class ClasseMetodos 
    {
        public Campeonato [ ] LERTIMES (Campeonato[] campeonato)throws IOException
        {
            int i; 
            String fileName = "Campeonato.txt";
            BufferedReader LerTimes = new BufferedReader(new FileReader(fileName));
            for (i = 0; i < 100; i++) 
            {
                campeonato[i] = new Campeonato();
            }
            for (i = 0; i < 100; i++) 
            {
                campeonato[i].NomeEquipe = LerTimes.readLine();	
                campeonato[i].PontosConquistados = Integer.parseInt(LerTimes.readLine());
                campeonato[i].GolsMarcados = Integer.parseInt(LerTimes.readLine());
                campeonato[i].GolsSofridos = Integer.parseInt(LerTimes.readLine());
            }
            System.out.println("LEITURA FEITA COM SUCESSO");
            LerTimes.close();
            return campeonato;
        } 

        public void OS3PRIMEIROSCOLOCADOS (Campeonato[] campeonato)throws IOException
        {
            int i,cont,ir =  0;
            Campeonato aux;
            String primeiro,segundo,terceiro;
            int saldogols[ ] = new int[3];
            String fileName = "Campeonato.txt";
            BufferedReader MelhoresColocados = new BufferedReader(new FileReader(fileName));
            for (i = 0; i < 100; i++) 
            {
                campeonato[i] = new Campeonato();
            }
            for (i = 0; i < 100; i++) 
            {
                campeonato[i].NomeEquipe = MelhoresColocados.readLine();	
                campeonato[i].PontosConquistados = Integer.parseInt(MelhoresColocados.readLine());
                campeonato[i].GolsMarcados = Integer.parseInt(MelhoresColocados.readLine());
                campeonato[i].GolsSofridos = Integer.parseInt(MelhoresColocados.readLine());
            }
            for ( cont=0; cont< 1000 ; cont ++)
            {
                for (i = 0; i < 99; i++) 
                {
                    if ( campeonato[i].PontosConquistados < campeonato[i+1].PontosConquistados)
                    {
                        aux = ( campeonato[i] );
                        campeonato[i] = ( campeonato[i+1]);
                        campeonato[i+1] = ( aux );        
                    }
                }
            }
            for ( i = 0 ; i<3;i++)
            {
                saldogols[i] = ( campeonato[i].GolsMarcados - campeonato[i].GolsSofridos );
            }
            for ( i = 0 ; i<3;i++)
            {
                if (campeonato[i].PontosConquistados == campeonato[i+1].PontosConquistados )
                {
                    if ( saldogols[i] < saldogols[i+1])
                    {
                        aux = ( campeonato[i] );
                        campeonato[i] = ( campeonato[i+1]);
                        campeonato[i+1] = ( aux ); 
                        ir = ( saldogols[i]);
                        saldogols[i] = ( saldogols[i+1] );
                        saldogols[i+1]= ( ir );
                    }
                    else if ( saldogols[i] == saldogols[i+1])
                    {
                        if ( campeonato[i].GolsMarcados < campeonato[i+1].GolsMarcados)
                        {
                            aux = ( campeonato[i] );
                            campeonato[i] = ( campeonato[i+1]);
                            campeonato[i+1] = ( aux ); 

                        }
                    }
                    else if(campeonato[i].GolsMarcados == campeonato[i+1].GolsMarcados)
                    {
                        if ( campeonato[i].GolsSofridos > campeonato[i+1].GolsSofridos)
                        {
                            aux = ( campeonato[i] );
                            campeonato[i] = ( campeonato[i+1]);
                            campeonato[i+1] = ( aux );        
                        }
                    }

                }
            }
            for(i = 0; i<3; i++)
            {
              System.out.println("COLOCAÇÃO :"+(i+1)+
                      "|NOME DA EQUIPE: "+campeonato[i].NomeEquipe +
                      "| PONTOS CONQUISTADOS :"+campeonato[i].PontosConquistados+
                      "| A QUANTIDADE DE GOLS MARCADOS:"+campeonato[i].GolsMarcados+
                      "| A QUANTIDADE DE GOLS SOFRIDOS:"+campeonato[i].GolsSofridos+
                      "| SALDO DE GOLS:"+saldogols[i]);  
            }
            MelhoresColocados.close();
        }
        public Campeonato [ ] MEDIAGOLS (Campeonato[] campeonato)throws IOException
        {
            int i, soma = 0;
            int todosgols[ ] = new int[100];
            double media = 0.0;
            String fileName = "Campeonato.txt";
            BufferedReader MediaGols = new BufferedReader(new FileReader(fileName));
            for (i = 0; i < 100; i++) 
            {
                campeonato[i] = new Campeonato();
            }
            for (i = 0; i < 100; i++) 
            {
                campeonato[i].NomeEquipe = MediaGols.readLine();	
                campeonato[i].PontosConquistados = Integer.parseInt(MediaGols.readLine());
                campeonato[i].GolsMarcados = Integer.parseInt(MediaGols.readLine());
                campeonato[i].GolsSofridos = Integer.parseInt(MediaGols.readLine());

                todosgols[i] = (campeonato[i].GolsMarcados);
            }

            soma = ( fserie(todosgols, 0) );
            media = ( soma / 100 ); 
            MediaGols.close();
            System.out.println("MÉDIA DE GOLS MARCADOS: " + media);
            return campeonato;
        }
        public static int fserie (int num[], int i)
        {
            if ( i == 99 ) 
            {
                return num[i];
            }
            else
                return ( num[i] + fserie(num ,1+i));
        }
        public void OS12CLASSIFICADOS (Campeonato[] campeonato)throws IOException
        {
            int i,cont,ir =  0;
            Campeonato aux;
            int saldogols[ ] = new int[12];
            String fileName = "DozeClassificados.txt";
            
            for ( cont=0; cont< 1000 ; cont ++)
            {
                for (i = 0; i < 99; i++) 
                {
                    if ( campeonato[i].PontosConquistados < campeonato[i+1].PontosConquistados)
                    {
                        aux = ( campeonato[i] );
                        campeonato[i] = ( campeonato[i+1] );
                        campeonato[i+1] = ( aux );        
                    }
                }
            }
            for ( i = 0 ; i<12;i++)
            {
                saldogols[i] = ( campeonato[i].GolsMarcados - campeonato[i].GolsSofridos );
            }
            for ( i = 0 ; i<11;i++)
            {
                if (campeonato[i].PontosConquistados == campeonato[i+1].PontosConquistados )
                {
                    if ( saldogols[i] < saldogols[i+1])
                    {
                        aux = ( campeonato[i]);
                        campeonato[i] = ( campeonato[i+1] );
                        campeonato[i+1]= ( aux );
                        ir = ( saldogols[i]);
                        saldogols[i] = ( saldogols[i+1] );
                        saldogols[i+1]= ( ir );    
                    }
                    else if ( saldogols[i] == saldogols[i+1])
                    {
                        if ( campeonato[i].GolsMarcados < campeonato[i+1].GolsMarcados)
                        {
                            aux = ( campeonato[i] );
                            campeonato[i] = ( campeonato[i+1] );
                            campeonato[i+1]= ( aux );        
                        }
                    }
                    else if(campeonato[i].GolsMarcados == campeonato[i+1].GolsMarcados)
                    {
                        if ( campeonato[i].GolsSofridos > campeonato[i+1].GolsSofridos)
                        {
                            aux = ( campeonato[i] );
                            campeonato[i] = ( campeonato[i+1]);
                            campeonato[i+1] = ( aux );        
                        }
                    }

                }
            }
            BufferedWriter GRAVARTIMES = new BufferedWriter(new FileWriter(fileName));
            {
                for (i = 0; i < 12; i++)
                {
                    GRAVARTIMES.write(campeonato[i].NomeEquipe);
                    GRAVARTIMES.newLine();
                    GRAVARTIMES.write(Integer.toString(campeonato[i].PontosConquistados));
                    GRAVARTIMES.newLine();
                    GRAVARTIMES.write(Integer.toString(campeonato[i].GolsMarcados));
                    GRAVARTIMES.newLine();
                    GRAVARTIMES.write(Integer.toString(campeonato[i].GolsSofridos));
                    GRAVARTIMES.newLine();
                }
            GRAVARTIMES.close(); 
            }   
            for(i = 0; i<12; i++)
            {
              System.out.println("COLOCAÇÃO :"+(i+1)+
                "|NOME DA EQUIPE: "+campeonato[i].NomeEquipe +
                "| PONTOS CONQUISTADOS :"+campeonato[i].PontosConquistados+
                "| A QUANTIDADE DE GOLS MARCADOS:"+campeonato[i].GolsMarcados+
                "| A QUANTIDADE DE GOLS SOFRIDOS:"+campeonato[i].GolsSofridos+
                "| SALDO DE GOLS:"+saldogols[i]);  
            }
        }
    }
