package com.jigsaw.ui;

import javax.swing.*;

public class GameJFrame extends JFrame {
    public GameJFrame(){
        initJFrame();//初始化界面

        initJMenuBar();//初始化菜单

        initImage();//初始化图片

        this.setVisible(true);//将界面显示出来
    }

    private void initImage() {
        //创建一个图片ImageIcon的对象
        ImageIcon icon1 = new ImageIcon("E:\\新建文件夹 (3)\\编程类\\java\\project1\\untitled1\\src\\com\\jigsaw\\ui\\girl1\\图片1.png");
        //创建一个JLabel的对象（管理容器）
        JLabel jLabel1 = new JLabel(icon1);
        //指定图片位置
        jLabel1.setBounds(0,0,216,216);
        this.getContentPane().add(jLabel1);//将jLabel放在隐藏的默认容器中

        ImageIcon icon2 = new ImageIcon("E:\\新建文件夹 (3)\\编程类\\java\\project1\\untitled1\\src\\com\\jigsaw\\ui\\girl1\\图片2.png");
        JLabel jLabel2 = new JLabel(icon2);
        jLabel2.setBounds(216,0,216,216);
        this.getContentPane().add(jLabel2);

        ImageIcon icon3 = new ImageIcon("E:\\新建文件夹 (3)\\编程类\\java\\project1\\untitled1\\src\\com\\jigsaw\\ui\\girl1\\图片3.png");
        JLabel jLabel3 = new JLabel(icon3);
        jLabel3.setBounds(432,0,216,216);
        this.getContentPane().add(jLabel3);

        ImageIcon icon4 = new ImageIcon("E:\\新建文件夹 (3)\\编程类\\java\\project1\\untitled1\\src\\com\\jigsaw\\ui\\girl1\\图片4.png");
        JLabel jLabel4 = new JLabel(icon4);
        jLabel4.setBounds(0,216,216,216);
        this.getContentPane().add(jLabel4);

        ImageIcon icon5 = new ImageIcon("E:\\新建文件夹 (3)\\编程类\\java\\project1\\untitled1\\src\\com\\jigsaw\\ui\\girl1\\图片5.png");
        JLabel jLabel5 = new JLabel(icon5);
        jLabel5.setBounds(216,216,216,216);
        this.getContentPane().add(jLabel5);

        ImageIcon icon6 = new ImageIcon("E:\\新建文件夹 (3)\\编程类\\java\\project1\\untitled1\\src\\com\\jigsaw\\ui\\girl1\\图片6.png");
        JLabel jLabel6 = new JLabel(icon6);
        jLabel6.setBounds(432,216,216,216);
        this.getContentPane().add(jLabel6);

        ImageIcon icon7 = new ImageIcon("E:\\新建文件夹 (3)\\编程类\\java\\project1\\untitled1\\src\\com\\jigsaw\\ui\\girl1\\图片7.png");
        JLabel jLabel7 = new JLabel(icon7);
        jLabel7.setBounds(0,432,216,216);
        this.getContentPane().add(jLabel7);

        ImageIcon icon8 = new ImageIcon("E:\\新建文件夹 (3)\\编程类\\java\\project1\\untitled1\\src\\com\\jigsaw\\ui\\girl1\\图片8.png");
        JLabel jLabel8 = new JLabel(icon8);
        jLabel8.setBounds(216,432,216,216);
        this.getContentPane().add(jLabel8);

        ImageIcon icon9 = new ImageIcon("E:\\新建文件夹 (3)\\编程类\\java\\project1\\untitled1\\src\\com\\jigsaw\\ui\\girl1\\图片9.png");
        JLabel jLabel9 = new JLabel(icon9);
        jLabel9.setBounds(432,432,216,216);
        this.getContentPane().add(jLabel9);
    }

    private void initJMenuBar() {
        JMenuBar jMenuBar = new JMenuBar();

        //创建菜单对象，两个选项
        JMenu functionJMenu = new JMenu("功能");
        JMenu aboutJMenu = new JMenu("关于我们");

        //创建选项下面的条目对象
        JMenuItem replayItem = new JMenuItem("重新游戏");
        JMenuItem reLoginItem = new JMenuItem("重新登入");
        JMenuItem closeItem = new JMenuItem("关闭游戏");
        JMenuItem accountItem = new JMenuItem("公众号");

        //将条目对象添加到选项中
        functionJMenu.add(replayItem);
        functionJMenu.add(reLoginItem);
        functionJMenu.add(closeItem);
        aboutJMenu.add(accountItem);

        //将选项添加到菜单中
        jMenuBar.add(functionJMenu);
        jMenuBar.add(aboutJMenu);

        //给整个界面设置菜单
        this.setJMenuBar(jMenuBar);
    }

    private void initJFrame() {
        this.setSize(603,680);
        this.setTitle("拼图单机版 v1.0");
        this.setAlwaysOnTop(true);       //设置界面置顶
        this.setLocationRelativeTo(null);//设置界面居中
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);//0表示关闭不作处理，1表示默认只关闭该界面，
        //2表示只有关闭最后一个界面才停止虚拟机，3表示只要关闭就停止虚拟机
        this.setLayout(null);//取消默认的居中放置，使其按照xy轴形式放置组件
    }
}
