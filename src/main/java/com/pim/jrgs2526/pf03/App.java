package com.pim.jrgs2526.pf03;

/**
            Repositorio clonado Manuel Viozquez Camra 2ºDAM 2627
 -*/
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
    }

    public static final String MENSAJE_ERROR = "Error al calcular nota";

    public int calcularNota(int nota) {
        if (nota >= 0 && nota <= 4)
            return -1;
        if (nota >= 5 && nota <= 10)
            return 1;
        throw new IllegalArgumentException(MENSAJE_ERROR);
    }
}
