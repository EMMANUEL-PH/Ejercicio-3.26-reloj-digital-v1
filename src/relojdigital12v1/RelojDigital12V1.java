package relojdigital12v1;

/**
 * version 1 de RelojDisplay
 * fecha de entrega: 27/11/2025
 * Emmanuel Ponce Humildad
 */
public class RelojDigital12V1 
{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        ClockDisplay12V1 reloj = new ClockDisplay12V1(11, 58, false);

        System.out.println("Hora de inicio: " + reloj.getTime());

        reloj.timeTick();
        System.out.println(reloj.getTime());

        reloj.timeTick();
        System.out.println(reloj.getTime());

        reloj.timeTick();
        System.out.println(reloj.getTime());
    }
}