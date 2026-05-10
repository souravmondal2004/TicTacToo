/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tictacto2;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

/**
 *
 * @author soura
 */
public class UserPanel implements ActionListener
{
    JFrame jf;
    JLabel jl1,jl2;
    JTextField jt1,jt2;
    JButton jb;
    UserPanel(){
        jf=new JFrame();
        jf.setSize(600,500);
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jf.setLayout(null);
        
        jl1=new JLabel("Enter player 1(X) : ");
        jl1.setBounds(50, 50, 120, 30);
        jf.add(jl1);
        
        jt1=new JTextField();
        jt1.setBounds(200, 50, 250, 40);
        jf.add(jt1);
         jl2=new JLabel("Enter player 2(0): ");
        jl2.setBounds(50, 100, 120, 30);
        jf.add(jl2);
        
        jt2=new JTextField();
        jt2.setBounds(200, 100, 250, 40);
        jf.add(jt2);
        
        jb=new JButton("Start Game");
        jb.setBounds(200,280,150,50 );
        jb.addActionListener(this);
        jf.add(jb);
        
        jf.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==jb){
            String player1=jt1.getText();
            String player2=jt2.getText();
            GamePanel gp=new GamePanel(player1,player2);
            gp.openGamePanel();
            jf.setVisible(false);
        }
//        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
