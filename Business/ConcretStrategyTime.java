package org.tucn.pt.Business;

import org.tucn.pt.Model.Client;
import org.tucn.pt.Model.Server;

import java.util.List;

public class ConcretStrategyTime implements Strategy
{
    @Override
    public void addClient(List<Server> servers, Client client)
    {
        Server bestServer=null;
        int min=Integer.MAX_VALUE;
        for(Server s:servers)
        {
            if(s.getWaitingTime()<min)
            {
                min=s.getWaitingTime();
                bestServer=s;
            }
        }
        if(bestServer !=null)
        {
            bestServer.addClient(client);
        }
    }
}
