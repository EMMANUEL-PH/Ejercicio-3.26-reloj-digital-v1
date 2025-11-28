package relojdigital12v1;

/**
 * version 1 de RelojDisplay12H
 * Emmanuel Ponce Humildad
 */
public class NumberDisplay {

    private int limit;
    private int value;

    /**
     * 
     * @param rollOverLimit
     */
    public NumberDisplay(int rollOverLimit) 
    {
        limit = rollOverLimit;
        value = 0;
    }

    /**
     * Devuelve el valor actual.
     * @return 
     */
    public int getValue() 
    {
        return value;
    }

    /**
     * .
     * @return 
     */
    public String getDisplayValue() 
    {
        if (value < 10) {
            return "0" + value;
        } else {
            return "" + value;
        }
    }
    
    /**
     * 
     * @param replacementValue
     */
    public void setValue(int replacementValue) 
    {
        if ((replacementValue >= 0) && (replacementValue < limit)) 
        {
            value = replacementValue;
        }
    }

    /**
     * Incrementa el valor de visualización en 1, volviendo a cero si
     * se alcanza el límite.
     */
    public void increment() 
    {
        value = (value + 1) % limit;
    }
}