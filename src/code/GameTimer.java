package code;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GameTimer {

    public static final int MODE_UNLIMITED = 0;
    public static final int MODE_TOTAL_TIME = 1;
    public static final int MODE_PER_MOVE = 2;

    public static final int TOTAL_TIME_SECONDS = 10 * 60;
    public static final int PER_MOVE_SECONDS = 30;

    private int mode;
    private int blackRemaining;
    private int whiteRemaining;
    private int perMoveRemaining;
    private boolean currentPlayerIsBlack;
    private Timer timer;
    private TimeoutListener timeoutListener;

    public GameTimer(int mode) {
        this.mode = mode;
        this.blackRemaining = TOTAL_TIME_SECONDS;
        this.whiteRemaining = TOTAL_TIME_SECONDS;
        this.perMoveRemaining = PER_MOVE_SECONDS;

        timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tick();
            }
        });
    }

    public void setTimeoutListener(TimeoutListener listener) {
        this.timeoutListener = listener;
    }

    public void start(boolean isBlackTurn) {
        this.currentPlayerIsBlack = isBlackTurn;
        if (mode != MODE_UNLIMITED) {
            if (mode == MODE_PER_MOVE) {
                perMoveRemaining = PER_MOVE_SECONDS;
            }
            timer.start();
        }
    }

    public void stop() {
        timer.stop();
    }

    public void switchTurn(boolean isBlackTurn) {
        stop();
        this.currentPlayerIsBlack = isBlackTurn;
        if (mode != MODE_UNLIMITED) {
            if (mode == MODE_PER_MOVE) {
                perMoveRemaining = PER_MOVE_SECONDS;
            }
            timer.start();
        }
    }

    private void tick() {
        if (mode == MODE_TOTAL_TIME) {
            if (currentPlayerIsBlack) {
                blackRemaining--;
                if (blackRemaining <= 0) {
                    handleTimeout();
                }
            } else {
                whiteRemaining--;
                if (whiteRemaining <= 0) {
                    handleTimeout();
                }
            }
        } else if (mode == MODE_PER_MOVE) {
            perMoveRemaining--;
            if (perMoveRemaining <= 0) {
                handleTimeout();
            }
        }
    }

    private void handleTimeout() {
        stop();
        if (timeoutListener != null) {
            timeoutListener.onTimeout(currentPlayerIsBlack);
        }
    }

    public int getMode() {
        return mode;
    }

    public int getBlackRemaining() {
        return blackRemaining;
    }

    public int getWhiteRemaining() {
        return whiteRemaining;
    }

    public int getPerMoveRemaining() {
        return perMoveRemaining;
    }

    public boolean isRunning() {
        return timer.isRunning();
    }

    public static String formatTime(int seconds) {
        if (seconds < 0) {
            seconds = 0;
        }
        int mins = seconds / 60;
        int secs = seconds % 60;
        return String.format("%02d:%02d", mins, secs);
    }

    public interface TimeoutListener {
        void onTimeout(boolean blackTimedOut);
    }
}
