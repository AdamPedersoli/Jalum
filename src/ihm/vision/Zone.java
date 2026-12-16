package src.ihm.vision;

import javax.swing.JLabel;

public class Zone
{
    private final JLabel   points;
    private final Runnable action;

    public Zone(JLabel points, Runnable action)
    {
        this.points = points;
        this.action = action;
    }


    public JLabel getPoints()
    {
        return this.points;
    }


    public void executer()
    {
        this.action.run();
    }
}
