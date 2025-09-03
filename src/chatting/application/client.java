package chatting.application;

import java.net.Socket;
import java.util.*;
import java.net.*;
import java.io.*;

import java.awt.*;
import java.awt.event.*;
import java.text.*;


import javax.swing.*;
import javax.swing.border.*;
import javax.swing.BorderFactory.*;

public class client implements ActionListener {

    JTextField Text;
    static JPanel Msg;
    static Box Vertical = Box.createVerticalBox();

    static JFrame f= new JFrame();

    static DataOutputStream dout;

    public client() {
        f.setLayout(null);

        // Header panel
        JPanel header = new JPanel();
        header.setBackground(new Color(173,216,230)); // Light blue color
        header.setBounds(0,0,450, 70);
        header.setLayout(null);
        f.add(header);

        // Load and scale icon
        ImageIcon icon = new ImageIcon("d:/JAVA Task/Task 3/Chat Application/src/icons/3.png");
        Image scaledImage = icon.getImage().getScaledInstance(25, 25, Image.SCALE_DEFAULT); // Use 25, 25 (integers) for width and height
        ImageIcon scaledIcon = new ImageIcon(scaledImage);

        JLabel iconLabel = new JLabel(scaledIcon);
        iconLabel.setBounds(5,20,25,25); // Add padding
        header.add(iconLabel);

        iconLabel.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent ae) {
                System.exit(0);
            }
        });

        /*////////////////////////////////////////////////////////////*/

        ImageIcon icon_1 = new ImageIcon("D:/JAVA Task/Task 3/Chat Application/src/icons/579-5794945_circle-profile-hd-png-download.png");
        Image scaledImage_1 = icon_1.getImage().getScaledInstance(50, 50, Image.SCALE_DEFAULT); // Use 25, 25 (integers) for width and height
        ImageIcon scaledIcon_1 = new ImageIcon(scaledImage_1);

        JLabel iconLabel_1 = new JLabel(scaledIcon_1);
        iconLabel_1.setBounds(40,10,50,50); // Add padding
        header.add(iconLabel_1);

        /*///////////////////////////////////////////////////////////*/

        ImageIcon icon_2 = new ImageIcon("D:/JAVA Task/Task 3/Chat Application/src/icons/video.png");
        Image scaledImage_2 = icon_2.getImage().getScaledInstance(30, 30, Image.SCALE_DEFAULT); // Use 25, 25 (integers) for width and height
        ImageIcon scaledIcon_2 = new ImageIcon(scaledImage_2);

        JLabel iconVideo_2 = new JLabel(scaledIcon_2);
        iconVideo_2.setBounds(300,20,30,30); // Add padding
        header.add(iconVideo_2);

        /*///////////////////////////////////////////////////////////*/

        ImageIcon icon_3 = new ImageIcon("D:/JAVA Task/Task 3/Chat Application/src/icons/phone.png");
        Image scaledImage_3 = icon_3.getImage().getScaledInstance(35, 30, Image.SCALE_DEFAULT); // Use 25, 25 (integers) for width and height
        ImageIcon scaledIcon_3 = new ImageIcon(scaledImage_3);

        JLabel iconPhone_3 = new JLabel(scaledIcon_3);
        iconPhone_3.setBounds(360,20,35,30); // Add padding
        header.add(iconPhone_3);

        /*///////////////////////////////////////////////////////////*/

        ImageIcon icon_4 = new ImageIcon("D:/JAVA Task/Task 3/Chat Application/src/icons/3icon.png");
        Image scaledImage_4 = icon_4.getImage().getScaledInstance(10, 25, Image.SCALE_DEFAULT); // Use 25, 25 (integers) for width and height
        ImageIcon scaledIcon_4 = new ImageIcon(scaledImage_4);

        JLabel iconMorevert_4 = new JLabel(scaledIcon_4);
        iconMorevert_4.setBounds(420,20,10,25); // Add padding
        header.add(iconMorevert_4);

        /*///////////////////////////////////////////////////////////*/

        JLabel Name = new JLabel ("Samuel");
        Name.setBounds(110,15,100,18);
        Name.setForeground(Color.DARK_GRAY);
        Name.setFont(new Font("SAN_SERIF", Font.BOLD,18));
        header.add(Name);

        /*///////////////////////////////////////////////////////////*/

        JLabel Status = new JLabel ("Active Now");
        Status.setBounds(110,35,100,18);
        Status.setForeground(Color.DARK_GRAY);
        Status.setFont(new Font("SAN_SERIF", Font.BOLD,12));
        header.add(Status);

        /*///////////////////////////////////////////////////////////*/

        Msg = new JPanel();
        Msg.setLayout(new BoxLayout(Msg, BoxLayout.Y_AXIS));  //Vertical messages
        Msg.setBackground(Color.WHITE);
        Msg.setBounds(5,75,440,450);
        Msg.add(Vertical, BorderLayout.PAGE_START);
        f.add(Msg);

        // Input text field
        Text = new JTextField();
        Text.setBounds(5,540,300,40);
        Text.setFont(new Font("SAN_SARIF",Font.PLAIN, 16));
        f.add(Text);

        // Send button
        JButton send = new JButton("Send");
        send.setBounds(320,540,120,40);
        send.setBackground(new Color(173,216,230));
        send.setForeground(Color.DARK_GRAY);
        send.addActionListener(this);
        send.setFont(new Font("SAN_SARIF",Font.PLAIN, 16));
        f.add(send);

        // Set content panel border
        f.setSize(450, 600);
        f.getContentPane().setBackground(Color.WHITE);
        f.setLocation(800,50);
        f.setUndecorated(true);
        f.setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        try{
            String Out = Text.getText();
            JPanel Msg_chat = formatlLabel(Out);

            Msg.setLayout(new BorderLayout());

            JPanel Msg_right = new JPanel(new BorderLayout());
            Msg_right.add(Msg_chat , BorderLayout.LINE_END);
            Vertical.add(Msg_right);
            Vertical.add(Box.createVerticalStrut(12));

            Msg.add(Vertical, BorderLayout.PAGE_START);

            dout.writeUTF(Out);

            f.repaint();
            f.invalidate();
            f.validate();
            Text.setText("");
        } catch (Exception e){
            e.printStackTrace();
        }
    }

    public static JPanel formatlLabel(String out) {
        JPanel Chat_Panel = new JPanel();
        Chat_Panel.setLayout(new BoxLayout(Chat_Panel, BoxLayout.Y_AXIS));


        JLabel Output = new JLabel("<html><p style=\"width: 150px\">" + out + "</p></html>?");
        Output.setFont(new Font("Tahoma", Font.PLAIN, 13));
        Output.setBackground(new Color(173,216,230));
        Output.setOpaque(true);
        Output.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 25));

        Chat_Panel.add(Output);
        Calendar cal = Calendar.getInstance();
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm");

        JLabel time = new JLabel();
        time.setText(sdf.format(cal.getTime()));

        Chat_Panel.add(time);

        return Chat_Panel;
    }



    public static void main(String[] args) {
        new client();

        try{
            Socket s = new Socket("127.0.0.1", 60001);
            DataInputStream din = new DataInputStream(s.getInputStream());
            dout = new DataOutputStream(s.getOutputStream());
            while(true){
                Msg.setLayout(new BorderLayout());
                String msg_s = din.readUTF();
                JPanel panel = formatlLabel(msg_s);

                JPanel left = new JPanel(new BorderLayout());
                left.add(panel, BorderLayout.LINE_START);
                Vertical.add(left);

                Vertical.add(Box.createVerticalStrut(15));
                Msg.add(Vertical, BorderLayout.PAGE_START);
                f.validate();
            }
        }catch(Exception e){

        }
    }
}
