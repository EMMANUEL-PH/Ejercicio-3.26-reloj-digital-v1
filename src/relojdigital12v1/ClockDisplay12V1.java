package relojdigital12v1;

/**
 * Version 1 de RelojDisplay
 * Emmanuel Ponce Humildad
 */
public class ClockDisplay12V1 
{

    private NumberDisplay hours;   
    private NumberDisplay minutes;
    private boolean isPM;          
    private String displayString;

    public ClockDisplay12V1() 
    {
        hours = new NumberDisplay(12); 
        minutes = new NumberDisplay(60);
        isPM = false; // empieza en am
        updateDisplay();
    }

    public ClockDisplay12V1(int hour, int minute, boolean pm) 
    {
        hours = new NumberDisplay(12);
        minutes = new NumberDisplay(60);
        setTime(hour, minute, pm);
    }

    public void timeTick() 
    {
        minutes.increment();
        if (minutes.getValue() == 0) 
        {      
            hours.increment();              
            if (hours.getValue() == 0) 
            {    
                isPM = !isPM;               
            }
        }
        updateDisplay();
    }

    public void setTime(int hour, int minute, boolean pm) 
    {
        int internalHour = hour % 12;
        hours.setValue(internalHour);
        minutes.setValue(minute);
        isPM = pm;
        updateDisplay();
    }

    public String getTime() 
    {
        return displayString;
    }

    private void updateDisplay() 
    {
        int h = hours.getValue(); // 0..11
        int displayHour = (h == 0) ? 12 : h;

        String hourStr = (displayHour < 10 ? "0" : "") + displayHour;
        String sufijo = isPM ? "pm" : "am";

        displayString = hourStr + ":" + minutes.getDisplayValue() + sufijo;
    }
}