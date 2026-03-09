package com.jigsaw.ui;

import javax.swing.*;

public class LoginJFrame extends JFrame {
    public LoginJFrame() {      //空参构造
        this.setSize(488, 430);
        this.setTitle("拼图登入界面");
        this.setAlwaysOnTop(true);       //设置界面置顶
        this.setLocationRelativeTo(null);//设置界面居中
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        this.setVisible(true);
    }
}
