package org.tucn.pt.GUI;

import org.tucn.pt.Model.SelectionPolicy;

import javax.swing.*;

public class SimulationFrame extends JFrame
{
    private JTextField nrClients;
    private JTextField nrQueues;
    private JTextField simTime;
    private JTextField minArrival;
    private JTextField maxArrival;
    private JTextField minService;
    private JTextField maxService;
    private JComboBox<SelectionPolicy> policyCombo;
    private JButton startButton;
    private JTextArea textArea;

    public SimulationFrame()
    {
        setTitle("Queue Simulation");
        setSize(700,550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel l1=new JLabel("Clients:");
        l1.setBounds(20,20,100,25);
        add(l1);

        nrClients=new JTextField();
        nrClients.setBounds(120,20,100,25);
        add(nrClients);

        JLabel l2=new JLabel("Queues:");
        l2.setBounds(20,60,100,25);
        add(l2);

        nrQueues=new JTextField();
        nrQueues.setBounds(120,60,100,25);
        add(nrQueues);

        JLabel l3=new JLabel("Sim Time:");
        l3.setBounds(20,100,100,25);
        add(l3);

        simTime=new JTextField();
        simTime.setBounds(120,100,100,25);
        add(simTime);

        JLabel l4=new JLabel("Arrival Min:");
        l4.setBounds(250,20,100,25);
        add(l4);

        minArrival=new JTextField();
        minArrival.setBounds(350,20,100,25);
        add(minArrival);

        JLabel l5=new JLabel("Arrival Max:");
        l5.setBounds(250,60,100,25);
        add(l5);

        maxArrival=new JTextField();
        maxArrival.setBounds(350,60,100,25);
        add(maxArrival);

        JLabel l6=new JLabel("Service Min:");
        l6.setBounds(250,100,100,25);
        add(l6);

        minService=new JTextField();
        minService.setBounds(350,100,100,25);
        add(minService);

        JLabel l7=new JLabel("Service Max:");
        l7.setBounds(250,140,100,25);
        add(l7);

        maxService=new JTextField();
        maxService.setBounds(350,140,100,25);
        add(maxService);

        JLabel l8=new JLabel("Policy:");
        l8.setBounds(250,180,100,25);
        add(l8);

        policyCombo=new JComboBox<>(SelectionPolicy.values());
        policyCombo.setBounds(350,180,150,25);
        add(policyCombo);

        startButton=new JButton("Start Simulation");
        startButton.setBounds(500,40,150,40);
        add(startButton);

        textArea=new JTextArea();
        textArea.setEditable(false);
        JScrollPane scroll=new JScrollPane(textArea);
        scroll.setBounds(20,230,640,240);
        add(scroll);

        setVisible(true);
    }
    public void updateText(String text)
    {
        textArea.setText(text);
    }
    public String getText()
    {
        return textArea.getText();
    }
    public JButton getStartButton()
    {
        return startButton;
    }
    public int getNrClients()
    {
        return Integer.parseInt(nrClients.getText());
    }
    public int getNrQueues()
    {
        return Integer.parseInt(nrQueues.getText());
    }
    public int getSimTime()
    {
        return Integer.parseInt(simTime.getText());
    }
    public int getMinArrival()
    {
        return Integer.parseInt(minArrival.getText());
    }
    public int getMaxArrival()
    {
        return Integer.parseInt(maxArrival.getText());
    }
    public int getMinService()
    {
        return Integer.parseInt(minService.getText());
    }
    public int getMaxService()
    {
        return Integer.parseInt(maxService.getText());
    }
    public SelectionPolicy getSelectionPolicy()
    {
        return (SelectionPolicy)policyCombo.getSelectedItem();
    }
}