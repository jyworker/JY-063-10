package code;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class Button extends JButton {

    /**图片路径*/
    String path = System.getProperty("user.dir") + File.separator + "src" + File.separator + "resource" + File.separator;

    public Button(int x,int y,int width,int height,String buttonUpf,String buttonDownf) {

        //设置按钮位置
        setBounds(x, y, width, height);

        //按钮图片
        //添加图标
        ImageIcon buttonUp = new ImageIcon(path + "image/" + buttonUpf);
        //对图标进行缩放
        Image buttons = buttonUp.getImage().getScaledInstance(width, height, Image.SCALE_DEFAULT);
        //重新赋值图标
        buttonUp = new ImageIcon(buttons);

        //按钮按下的图片
        //添加点击图标
        ImageIcon buttonDown = new ImageIcon(path + "image/" + buttonDownf);
        //对图标进行缩放
        Image buttonDowns = buttonDown.getImage().getScaledInstance(width, height, Image.SCALE_DEFAULT);
        //重新赋值图标
        buttonDown = new ImageIcon(buttonDowns);

        //设置图片
        setIcon(buttonUp);
        //为按钮添加点击图片
        setRolloverIcon(buttonDown);
    }
}
