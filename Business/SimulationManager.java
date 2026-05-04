package org.tucn.pt.Business;

import org.tucn.pt.GUI.SimulationFrame;
import org.tucn.pt.Model.Client;
import org.tucn.pt.Model.SelectionPolicy;
import org.tucn.pt.Model.Server;

import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class SimulationManager implements Runnable
{
    private int timeLimit;
    private int maxServiceTime;
    private int minServiceTime;
    private int maxArrivalTime;
    private int minArrivalTime;
    private int numberOfServers;
    private int numberOfClients;
    private SelectionPolicy selectionPolicy;

    private Scheduler scheduler;
    private List<Client> generatedClients;
    private SimulationFrame frame;
    private FileWriter writer;

    private float totalServiceTime=0;
    private float totalWaitingTime=0;
    private int peakHour=0;
    private int maxClients=0;

    public SimulationManager(SimulationFrame frame)
    {
        this.frame=frame;
        this.numberOfClients=frame.getNrClients();
        this.numberOfServers=frame.getNrQueues();
        this.timeLimit=frame.getSimTime();
        this.minArrivalTime=frame.getMinArrival();
        this.maxArrivalTime=frame.getMaxArrival();
        this.minServiceTime=frame.getMinService();
        this.maxServiceTime=frame.getMaxService();
        this.selectionPolicy=frame.getSelectionPolicy();

        scheduler=new Scheduler(numberOfServers,numberOfClients);
        scheduler.changeStrategy(selectionPolicy);
        generateNRandomClients();

        try
        {
            writer=new FileWriter("log.txt");
        }
        catch(IOException e)
        {
            e.printStackTrace();
        }
    }
    private void generateNRandomClients()
    {
        generatedClients=new ArrayList<>();
        Random rand=new Random();

        for(int i=0;i<numberOfClients;i++)
        {
            int arrival=rand.nextInt(maxArrivalTime-minArrivalTime+1)+minArrivalTime;
            int service=rand.nextInt(maxServiceTime-minServiceTime+1)+minServiceTime;

            generatedClients.add(new Client(i+1,arrival,service));
        }

        generatedClients.sort(Comparator.comparing(Client::gettArrival));
    }
    @Override
    public void run()
    {
        int currentTime=0;
        int servedClients=0;

        while(currentTime<=timeLimit)
        {
            try
            {
                StringBuilder sb=new StringBuilder();
                sb.append("Time ").append(currentTime).append("\n");

                List<Client> toRemove=new ArrayList<>();

                for(Client c:generatedClients)
                {
                    if(c.gettArrival()<=currentTime)
                    {
                        int waitTime=0;
                        if(selectionPolicy==SelectionPolicy.SHORTEST_TIME)
                        {
                            waitTime=scheduler.getServers().stream().mapToInt(Server::getWaitingTime).min().orElse(0);
                        }
                        else
                        {
                            Server best=scheduler.getServers().get(0);
                            for(Server s:scheduler.getServers())
                            {
                                if(s.getClients().size()<best.getClients().size())
                                {
                                    best=s;
                                }
                            }
                            waitTime=best.getWaitingTime();
                        }

                        totalWaitingTime+=waitTime;
                        totalServiceTime+=c.gettService();
                        scheduler.dispatchClient(c);
                        servedClients++;
                        toRemove.add(c);
                    }
                }

                generatedClients.removeAll(toRemove);

                sb.append("Waiting clients: ");
                for(Client c:generatedClients)
                {
                    sb.append(c.toString()).append(" ");
                }
                sb.append("\n");

                int totalNow=0;
                int i=1;

                for(Server s:scheduler.getServers())
                {
                    sb.append("Queue ").append(i).append(": ");

                    if(s.getClients().isEmpty())
                    {
                        sb.append("closed");
                    }
                    else
                    {
                        for(Client c:s.getClients())
                        {
                            sb.append(c.toString()).append(" ");
                        }
                    }

                    sb.append("\n");
                    totalNow+=s.getClients().size();
                    i++;
                }

                if(totalNow>maxClients)
                {
                    maxClients=totalNow;
                    peakHour=currentTime;
                }

                frame.updateText(sb.toString());
                writer.write(sb.toString()+"\n");

                Thread.sleep(1000);
                currentTime++;
            }
            catch(Exception e)
            {
                e.printStackTrace();
            }
        }

        try
        {
            float avgWaiting=(servedClients==0)?0:totalWaitingTime/servedClients;
            float avgService=(servedClients==0)?0:totalServiceTime/servedClients;

            writer.write("Average waiting time: "+avgWaiting+"\n");
            writer.write("Average service time: "+avgService+"\n");
            writer.write("Peak hour: "+peakHour+"\n");

            frame.updateText(frame.getText()
                    +"\nAverage waiting time: "+avgWaiting
                    +"\nAverage service time: "+avgService
                    +"\nPeak hour: "+peakHour);

            writer.close();
        }
        catch(IOException e)
        {
            e.printStackTrace();
        }
    }
}