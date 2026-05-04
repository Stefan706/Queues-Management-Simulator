package org.tucn.pt.Model;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

public class Server implements Runnable
{
    private BlockingQueue<Client> clients;
    private AtomicInteger waitingTime;
    public Server()
    {
        clients=new LinkedBlockingQueue<>();
        waitingTime=new AtomicInteger(0);
    }
    public void addClient(Client client)
    {
        if(client !=null)
        {
            clients.add(client);
            waitingTime.addAndGet((int)client.gettService());
        }
    }
    @Override
    public void run()
    {
        while(true)
        {
            try
            {
                Client c = clients.peek();
                if(c != null)
                {
                    Thread.sleep(1000);

                    c.settService(c.gettService() - 1);
                    waitingTime.decrementAndGet();

                    if(c.gettService() <= 0)
                    {
                        clients.poll(); // FIX (nu take)
                    }
                }
            }
            catch (InterruptedException e)
            {
                e.printStackTrace();
            }
        }
    }
    public int getWaitingTime()
    {
        return waitingTime.get();
    }
    public BlockingQueue<Client> getClients()
    {
        return clients;
    }
}
