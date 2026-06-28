package br.com.chronos.media;

public class Media {
    public String resultadoMedia(double n1, double n2)  {
        double media = (n1 + n2) / 2;
        if (n1 <5){
            return "Reprovado";


        }
        return "Aprovado";

    }

}
