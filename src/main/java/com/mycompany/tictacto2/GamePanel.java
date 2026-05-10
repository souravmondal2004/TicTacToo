/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tictacto2;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.UIManager;

/**
 *
 * @author soura
 */
public class GamePanel implements ActionListener
        
{
     JFrame jf;
    JButton jb1,jb2,jb3,jb4,jb5,jb6,jb7,jb8,jb9;
    int count=0;
    boolean first_turn=true;
    String str="",titel_str="";
    Boolean win=false;
    Color color1;
    String player1, player2;
    String player;
    GamePanel(String player1,String player2){
        try{
            UIManager.setLookAndFeel("com.sun.java.swing.plaf.windows.WindowsLookAndFeel");
        }
        catch(Exception e){
            System.out.println(e);
        }
        this.player1=player1;
        this.player2=player2;
        
        
        
    }
    void openGamePanel(){
//        System.out.println(player1);
//        System.out.println(player2);
        jf=new JFrame();
        jf.setTitle(player1+" (X) turns");
        jf.setSize(500,500);
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        GridLayout gd=new GridLayout(3,3);
        jf.setLayout(gd);
        
         jb1=new JButton();
         jb1.addActionListener(this);
         jf.add(jb1);
         
          jb2=new JButton();
          jb2.addActionListener(this);
          
         jf.add(jb2);
         
          jb3=new JButton();
          jb3.addActionListener(this);
         jf.add(jb3);
         jb4=new JButton();
         jb4.addActionListener(this);
         jf.add(jb4);
          jb5=new JButton();
          jb5.addActionListener(this);
         jf.add(jb5);
          jb6=new JButton();
          jb6.addActionListener(this);
         jf.add(jb6);
          jb7=new JButton();
          jb7.addActionListener(this);
         jf.add(jb7);
          jb8=new JButton();
          jb8.addActionListener(this);
         jf.add(jb8);
          jb9=new JButton();
          jb9.addActionListener(this);
         jf.add(jb9);
        
        jf.setVisible(true);
    }

   

    @Override
    public void actionPerformed(ActionEvent e) {
        count=count+1;
        
        if(first_turn==true){
            str="X";
            titel_str="O";
            color1=Color.ORANGE;
            jf.setTitle(player2+" ("+titel_str+") turns");
            
            first_turn=false;
            
        }
        else{
           str="O";
           titel_str="X";
            color1=Color.blue;
            jf.setTitle(player1+" ("+titel_str+") turns"); 
            first_turn=true;
        }
        if(e.getSource()==jb1){
            jb1.setText(str);
            jb1.setEnabled(false);
            jb1.setBackground(color1);
            Font f=new Font("Arial", 1, 70);
            jb1.setFont(f);
        }
        if(e.getSource()==jb2){
            jb2.setText(str);
            jb2.setEnabled(false);
            jb2.setBackground(color1);
            Font f=new Font("Arial", 1, 70);
            jb2.setFont(f);
        }
         if(e.getSource()==jb3){
            jb3.setText(str);
            jb3.setEnabled(false);
            jb3.setBackground(color1);
            Font f=new Font("Arial", 1, 70);
            jb3.setFont(f);
        }
          if(e.getSource()==jb4){
            jb4.setText(str);
            jb4.setEnabled(false);
            jb4.setBackground(color1);
            Font f=new Font("Arial", 1, 70);
            jb4.setFont(f);
        }
           if(e.getSource()==jb5){
            jb5.setText(str);
            jb5.setEnabled(false);
            jb5.setBackground(color1);
            Font f=new Font("Arial", 1, 70);
            jb5.setFont(f);
        }
            if(e.getSource()==jb6){
            jb6.setText(str);
            jb6.setEnabled(false);
            jb6.setBackground(color1);
            Font f=new Font("Arial", 1, 70);
            jb6.setFont(f);
        }
             if(e.getSource()==jb7){
            jb7.setText(str);
            jb7.setEnabled(false);
            jb7.setBackground(color1);
            Font f=new Font("Arial", 1, 70);
            jb7.setFont(f);
        }
              if(e.getSource()==jb8){
            jb8.setText(str);
            jb8.setEnabled(false);
            jb8.setBackground(color1);
            Font f=new Font("Arial", 1, 70);
            jb8.setFont(f);
        }
               if(e.getSource()==jb9){
            jb9.setText(str);
            jb9.setEnabled(false);
            jb9.setBackground(color1);
            Font f=new Font("Arial", 1, 70);
            jb9.setFont(f);
        }
         winningPossibility(); 
         whoWins();
//        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    void winningPossibility(){
        
        if(jb1.getText()==jb2.getText() && jb2.getText()==jb3.getText() && jb1.getText()!=""){
//            JOptionPane.showMessageDialog(jf,str+" wins");
         win=true;
        }
        else if(jb4.getText()==jb5.getText() && jb5.getText()==jb6.getText() && jb5.getText()!=""){
//            JOptionPane.showMessageDialog(jf,str+" wins");
              win=true;
        }
        else if(jb7.getText()==jb8.getText() && jb8.getText()==jb9.getText() && jb9.getText()!=""){
//            JOptionPane.showMessageDialog(jf,str+" wins");
                win=true;
        }
        else if(jb4.getText()==jb1.getText() && jb4.getText()==jb7.getText() && jb7.getText()!=""){
//            JOptionPane.showMessageDialog(jf,str+" wins");
          win=true;
        }
        else if(jb2.getText()==jb8.getText() && jb8.getText()==jb5.getText() && jb5.getText()!=""){
//            JOptionPane.showMessageDialog(jf,str+" wins");
          win=true;
        }
        else if(jb3.getText()==jb9.getText() && jb9.getText()==jb6.getText() && jb6.getText()!=""){
//            JOptionPane.showMessageDialog(jf,str+" wins");
          win=true;
        }
        else if(jb1.getText()==jb5.getText() && jb5.getText()==jb9.getText() && jb5.getText()!=""){
//            JOptionPane.showMessageDialog(jf,str+" wins");
         win=true;
        }
        else if(jb3.getText()==jb5.getText() && jb5.getText()==jb7.getText() && jb5.getText()!=""){
//            JOptionPane.showMessageDialog(jf,str+" wins");
          win=true;
        }
        
        else{
            win=false;
        }
        
    }
    void whoWins(){
        if(win==true){
            
            if(str.equals("X")){
                player=player1;
            }
            else{
                player=player2;
            }
            String win_Title=player+" (" + str+ ") wins";
            jf.setTitle(win_Title);
            JOptionPane.showMessageDialog(jf,win_Title);
            restartGame();
        }
        else if(win==false && count==9){
            JOptionPane.showMessageDialog(jf," Match draw");
            restartGame();
        }
    }
    void restartGame(){
       int i=  JOptionPane.showConfirmDialog(jf,"Do you want restart the game?");
//       System.out.println("i"+i);
       if(i==0){
//           yes
           

        
           jb1.setText("");
           jb2.setText("");
           jb3.setText("");
           jb4.setText("");
           jb5.setText("");
           jb6.setText("");
           jb7.setText("");
           jb8.setText("");
           jb9.setText("");
           
           btnSetEnabling(true);
           count=0;
           jf.setTitle(player+" ("+str+") turn");
           jb1.setBackground(null);
           jb2.setBackground(null);
           jb3.setBackground(null);
           jb4.setBackground(null);
           jb5.setBackground(null);
           jb6.setBackground(null);
           jb7.setBackground(null);
           jb8.setBackground(null);
           jb9.setBackground(null);
           if(player.equals(player1)){
               first_turn=true;
           }
           else{
               first_turn=false;
           }
       }
       else if(i==1){
//           no
           System.exit(0);
       }
       else {
//           close
           btnSetEnabling(false);
       }
      
       
    }
     void btnSetEnabling(boolean b){
         jb1.setEnabled(b);
           jb2.setEnabled(b);
           jb3.setEnabled(b);
           jb4.setEnabled(b);
           jb5.setEnabled(b);
           jb6.setEnabled(b);
           jb7.setEnabled(b);
           jb8.setEnabled(b);
           jb9.setEnabled(b);
    }
}
