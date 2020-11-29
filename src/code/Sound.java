package code;

import java.io.FileNotFoundException;
import java.io.UnsupportedEncodingException;

public class Sound {
    private static void play(String fileName, boolean loopStart){
        try {
            MusicPlayer player = new MusicPlayer(fileName,loopStart);       //创建播放器
            player.play();      //开始播放
        }catch (FileNotFoundException e){
            e.printStackTrace();
        }catch (UnsupportedEncodingException e){
            e.printStackTrace();
        }
    }

    //吃子音效
    static public void eat(){
        play("eat.wav",false);
    }

    //按钮音效
    static public void buttonDown(){
        play("buttondown.wav",false);
    }

    //下棋音效
    static public void chessDown(){
        play("chessdown.wav",false);
    }
}
