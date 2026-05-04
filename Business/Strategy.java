package org.tucn.pt.Business;

import org.tucn.pt.Model.Client;
import org.tucn.pt.Model.Server;

import java.util.List;

public interface Strategy
{
    void addClient(List<Server> servers, Client client);
}
