package org.tucn.pt;

import org.tucn.pt.Business.SimulationManager;
import org.tucn.pt.GUI.SimulationFrame;

public class Main
{
    public static void main(String[] args)
    {
        SimulationFrame frame = new SimulationFrame();

        frame.getStartButton().addActionListener(e -> {
            SimulationManager sim = new SimulationManager(frame);
            Thread t = new Thread(sim);
            t.start();
        });
    }
}
