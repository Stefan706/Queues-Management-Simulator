package org.tucn.pt.Business;

import org.tucn.pt.Model.Client;
import org.tucn.pt.Model.SelectionPolicy;
import org.tucn.pt.Model.Server;

import java.util.ArrayList;
import java.util.List;

public class Scheduler
{
    private List<Server> servers=new ArrayList();
    private int maxNoServers;
    private int maxTasksPerServer;
    private Strategy strategy;
    public Scheduler(int maxNoServers,int maxTasksPerServer)
    {
        this.maxNoServers=maxNoServers;
        this.maxTasksPerServer=maxTasksPerServer;
        for(int i=0;i<maxNoServers;i++)
        {
            Server s=new Server();
            servers.add(s);
            Thread t=new Thread(s);
            t.start();
        }
    }
    public void changeStrategy(SelectionPolicy policy)
    {
        if(policy==SelectionPolicy.SHORTEST_QUEUE)
        {
            strategy=new ConcreteStrategyQueue();
        }
        if(policy ==SelectionPolicy.SHORTEST_TIME)
        {
            strategy=new ConcretStrategyTime();
        }
    }
    public void dispatchClient(Client client)
    {
        if(strategy!=null)
        {
            strategy.addClient(servers,client);
        }
    }
    public List<Server> getServers()
    {
        return servers;
    }
}
