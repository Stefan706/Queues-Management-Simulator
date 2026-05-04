package org.tucn.pt.Model;

public class Client
{
    protected int clientId;
    protected float tArrival;
    protected float tService;
    public Client(int clientId, float tArrival, float tService)
    {
        this.clientId=clientId;
        this.tArrival=tArrival;
        this.tService=tService;
    }

    public int getClientId() {
        return clientId;
    }

    public float gettArrival() {
        return tArrival;
    }

    public float gettService() {
        return tService;
    }

    public void settService(float tService) {
        this.tService = tService;
    }
    @Override
    public String toString()
    {
        return "(" + clientId + ", " + tArrival+", "+tService+")";
    }
}
