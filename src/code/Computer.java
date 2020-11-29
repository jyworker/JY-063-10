package code;

import java.awt.*;

public class Computer {

    static int[] nowclick = new int[2];       //存储点击的棋子所在行列
    static int xx = 0;
    static int yy = 0;

    //随意移动黑棋
    public static int[] computerRandom(int[][] chessMap, int x, int y) {
        boolean flagX = true;        //每次调用都会先从当前棋子坐标开始向下遍历
        boolean flagY = true;
        boolean find = false;       //是否找到棋子
//        System.out.println("调用随意移动黑棋");
        //寻找可以移动的棋子
        for (int zx = 0; zx < 4; zx++) {
            if (flagX) {
                zx = x - 1;
                flagX = false;
                continue;
            }
            for (int zy = 0; zy < 4; zy++) {
                if (flagY) {
                    zy = y - 1;
                    flagY = false;
                    continue;
                }
                if (chessMap[zx][zy] == 1) {
                    nowclick[0] = zx;
                    nowclick[1] = zy;
                    find = true;
                    break;
                }
            }
            if (find) break;        //如果找到棋子，就退出循环
        }

        //记录本次选中的棋子坐标
        int xxx = nowclick[0];
        int yyy = nowclick[1];
//        System.out.println("要移动的棋子为：" + xx + "  " + yy);


        //上方有空位
        if (xxx - 1 >= 0) {
            if (chessMap[xxx - 1][yyy] == 5) {
//                System.out.println("上方有空位");
                chessMap[xxx - 1][yyy] = 1;
                chessMap[nowclick[0]][nowclick[1]] = 5;
                nowclick[0] = xxx - 1;
                nowclick[1] = yyy;
                return nowclick;
            }
        }

        //下方有空位
        if (xxx + 1 <= 3) {
            if (chessMap[xxx + 1][yyy] == 5) {
//                System.out.println("下方有空位");
                chessMap[xxx + 1][yyy] = 1;
                chessMap[nowclick[0]][nowclick[1]] = 5;
                nowclick[0] = xxx + 1;
                nowclick[1] = yyy;
                return nowclick;
            }
        }

        //左方有空位
        if (yyy - 1 >= 0) {
            if (chessMap[xxx][yyy - 1] == 5) {
//                System.out.println("左方有空位");
                chessMap[xxx][yyy - 1] = 1;
                chessMap[nowclick[0]][nowclick[1]] = 5;
                nowclick[0] = xxx;
                nowclick[1] = yyy - 1;
                return nowclick;
            }
        }

        //右方有空位
        if (yyy + 1 <= 3) {
            if (chessMap[xxx][yyy + 1] == 5) {
//                System.out.println("右方有空位");
                chessMap[xxx][yyy + 1] = 1;
                chessMap[nowclick[0]][nowclick[1]] = 5;
                nowclick[0] = xxx;
                nowclick[1] = yyy + 1;
                return nowclick;
            }
        }

        //上下左右都没有空位
//        System.out.println("上下左右都没有空位");
        computerRandom(chessMap, nowclick[0], nowclick[1]++);       //再次查找下棋点
        return nowclick;
    }

    //获取白棋坐标
    private static int[] selectedChess(int[][] chessMap) {
        Boolean flagX = true;        //每次调用都会先从当前棋子坐标开始向下遍历
        Boolean flagY = true;
//        System.out.println("调用获取白棋坐标" + xx + "  " + yy);
        int[] chessXY = {-1, -1};     //存放白棋子坐标，默认为-1，-1.代表没有找到
        for (int x = 0; x < 4; x++) {
            if (flagX) {
                x = xx - 1;
                flagX = false;
                continue;
            }
            for (int y = 0; y < 4; y++) {
                if (flagY) {
                    y = yy - 1;
                    flagY = false;
                    continue;
                }
//                System.out.println("遍历的坐标" + x + "  " + y);
                if (chessMap[x][y] == 2) {
                    chessXY[0] = x;
                    chessXY[1] = y;
                    return chessXY;
                }
            }
        }
        return chessXY;
    }

    //横纵线路判断
    private static int[] rowColJudge(int[][] chessMap) {
//        System.out.println("调用横纵线路判断");
//        System.out.println("开始调用获取白棋坐标");
        int[] chessXY = selectedChess(chessMap);        //获取白棋坐标
//        System.out.println("获取白棋坐标为：" + chessXY[0] + " " + chessXY[1]);
        int[] rowCol = new int[3];        //存储可用白棋坐标和可用的横纵值，1代表横，2代表纵，3代表都不行
        int result = 0;     //记录横纵线路的棋子数

        //所有白棋均遍历完成
        if (chessXY[0] == -1) {
            return rowCol;
        }

        //横线路
//        System.out.println("开始判断横线路是否可用");
        result = 0;
        for (int y = 0; y < 4; y++) {
            result += chessMap[chessXY[0]][y];
        }
        if (result == 13) {
            rowCol[0] = chessXY[0];
            rowCol[1] = chessXY[1];
            rowCol[2] = 1;

            //更新当前判断的白棋子坐标
            xx = chessXY[0];
            yy = chessXY[1] + 1;
            return rowCol;
        }

        //纵线路
//        System.out.println("开始判断纵线路是否可用");
        result = 0;
        for (int x = 0; x < 4; x++) {
            result += chessMap[x][chessXY[1]];
        }
        if (result == 13) {
            rowCol[0] = chessXY[0];
            rowCol[1] = chessXY[1];
            rowCol[2] = 2;

            //更新当前判断的白棋子坐标
            xx = chessXY[0];
            yy = chessXY[1] + 1;
            return rowCol;
        }

        //当前白棋子不能被吃子，重新选取下个白棋
//        System.out.println("当前白棋子不能被吃子，重新选取下个白棋");
        xx = chessXY[0];
        yy = chessXY[1] + 1;     //从当前白棋开始向后找下一个白棋
        rowCol = rowColJudge(chessMap);

//        System.out.println("所有白棋横纵线路都不行");
        if (rowCol[2] == 0) {
            rowCol[2] = 3;      //所有白棋横纵线路都不行
        }
        return rowCol;
    }

    //横纵线路吃子判断
    private static int[] rowColEat(int[][] chessMap, int[] rowCol) {
//        System.out.println("调用横纵线路吃子判断");
        int[] nowClick = {-1, -1};        //存放电脑移动的棋子坐标

        //白棋在右侧
        if (rowCol[1] - 2 >= 0) {

            //5512  5125情况
            if (chessMap[rowCol[0]][rowCol[1] - 1] == 1) {      //代表白棋挨着黑棋
//                System.out.println("5512  5125情况");
                if (rowCol[0] - 1 >= 0) {     //代表有上一行
                    if (chessMap[rowCol[0] - 1][rowCol[1] - 2] == 1) {       //代表白棋上一行有黑棋可以吃子
                        chessMap[rowCol[0]][rowCol[1] - 2] = 1;
                        chessMap[rowCol[0] - 1][rowCol[1] - 2] = 5;     //下棋

                        nowClick[0] = rowCol[0];
                        nowClick[1] = rowCol[1] - 2;        //更新移动棋子的坐标
                        return nowClick;
                    }
                }
                if (rowCol[0] + 1 < 4) {      //代表有下一行
                    if (chessMap[rowCol[0] + 1][rowCol[1] - 2] == 1) {       //代表白棋下一行有黑棋可以吃子
                        chessMap[rowCol[0]][rowCol[1] - 2] = 1;
                        chessMap[rowCol[0] + 1][rowCol[1] - 2] = 5;     //下棋

                        nowClick[0] = rowCol[0];
                        nowClick[1] = rowCol[1] - 2;        //更新移动棋子的坐标
                        return nowClick;
                    }
                }
            }

            //5152  1525情况
            if (chessMap[rowCol[0]][rowCol[1] - 1] == 5 && chessMap[rowCol[0]][rowCol[1] - 2] == 1) {       //代表白棋左边依次是空位、黑棋
//                System.out.println("5152  1525情况");
                if (rowCol[0] - 1 >= 0) {     //代表有上一行
                    if (chessMap[rowCol[0] - 1][rowCol[1] - 1] == 1) {       //代表白棋上一行有黑棋可以吃子
                        chessMap[rowCol[0]][rowCol[1] - 1] = 1;
                        chessMap[rowCol[0] - 1][rowCol[1] - 1] = 5;     //下棋

                        nowClick[0] = rowCol[0];
                        nowClick[1] = rowCol[1] - 1;        //更新移动棋子的坐标
                        return nowClick;
                    }
                }
                if (rowCol[0] + 1 < 4) {      //代表有下一行
                    if (chessMap[rowCol[0] + 1][rowCol[1] - 1] == 1) {       //代表白棋下一行有黑棋可以吃子
                        chessMap[rowCol[0]][rowCol[1] - 1] = 1;
                        chessMap[rowCol[0] + 1][rowCol[1] - 1] = 5;     //下棋

                        nowClick[0] = rowCol[0];
                        nowClick[1] = rowCol[1] - 1;        //更新移动棋子的坐标
                        return nowClick;
                    }
                }
            }
        }

        //白棋在左侧
        if (rowCol[1] + 2 < 4) {

            //2155  5215情况
            if (chessMap[rowCol[0]][rowCol[1] + 1] == 1) {      //代表白棋挨着黑棋
//                System.out.println("2155  5215情况");
                if (rowCol[0] - 1 >= 0) {     //代表有上一行
                    if (chessMap[rowCol[0] - 1][rowCol[1] + 2] == 1) {       //代表白棋上一行有黑棋可以吃子
                        chessMap[rowCol[0]][rowCol[1] + 2] = 1;
                        chessMap[rowCol[0] - 1][rowCol[1] + 2] = 5;     //下棋

                        nowClick[0] = rowCol[0];
                        nowClick[1] = rowCol[1] + 2;        //更新移动棋子的坐标
                        return nowClick;
                    }
                }
                if (rowCol[0] + 1 < 4) {      //代表有下一行
                    if (chessMap[rowCol[0] + 1][rowCol[1] + 2] == 1) {       //代表白棋下一行有黑棋可以吃子
                        chessMap[rowCol[0]][rowCol[1] + 2] = 1;
                        chessMap[rowCol[0] + 1][rowCol[1] + 2] = 5;     //下棋

                        nowClick[0] = rowCol[0];
                        nowClick[1] = rowCol[1] + 2;        //更新移动棋子的坐标
                        return nowClick;
                    }
                }
            }

            //2515  5251情况
            if (chessMap[rowCol[0]][rowCol[1] + 1] == 5 && chessMap[rowCol[0]][rowCol[1] + 2] == 1) {       //代表白棋右边依次是空位、黑棋
//                System.out.println("2515  5251情况");
                if (rowCol[0] - 1 >= 0) {     //代表有上一行
                    if (chessMap[rowCol[0] - 1][rowCol[1] + 1] == 1) {       //代表白棋上一行有黑棋可以吃子
                        chessMap[rowCol[0]][rowCol[1] + 1] = 1;
                        chessMap[rowCol[0] - 1][rowCol[1] + 1] = 5;     //下棋

                        nowClick[0] = rowCol[0];
                        nowClick[1] = rowCol[1] + 1;        //更新移动棋子的坐标
                        return nowClick;
                    }
                }
                if (rowCol[0] + 1 < 4) {      //代表有下一行
                    if (chessMap[rowCol[0] + 1][rowCol[1] + 1] == 1) {       //代表白棋下一行有黑棋可以吃子
                        chessMap[rowCol[0]][rowCol[1] + 1] = 1;
                        chessMap[rowCol[0] + 1][rowCol[1] + 1] = 5;     //下棋

                        nowClick[0] = rowCol[0];
                        nowClick[1] = rowCol[1] + 1;        //更新移动棋子的坐标
                        return nowClick;
                    }
                }
            }
        }

        //白棋在上方
        if (rowCol[0] + 2 < 4) {
            //列2155  5215情况
            if (chessMap[rowCol[0] + 1][rowCol[1]] == 1) {      //代表白棋挨着黑棋
//                System.out.println("列2155  5215情况");
                if (rowCol[1] - 1 >= 0) {     //代表有左列
                    if (chessMap[rowCol[0] + 2][rowCol[1] - 1] == 1) {       //代表白棋左侧有黑棋可以吃子
                        chessMap[rowCol[0] + 2][rowCol[1]] = 1;
                        chessMap[rowCol[0] + 2][rowCol[1] - 1] = 5;     //下棋

                        nowClick[0] = rowCol[0] + 2;
                        nowClick[1] = rowCol[1];        //更新移动棋子的坐标
                        return nowClick;
                    }
                }
                if (rowCol[1] + 1 < 4) {      //代表有右列
                    if (chessMap[rowCol[0] + 2][rowCol[1] + 1] == 1) {       //代表白棋右侧有黑棋可以吃子
                        chessMap[rowCol[0] + 2][rowCol[1]] = 1;
                        chessMap[rowCol[0] + 2][rowCol[1] + 1] = 5;     //下棋

                        nowClick[0] = rowCol[0] + 2;
                        nowClick[1] = rowCol[1];        //更新移动棋子的坐标
                        return nowClick;
                    }
                }
            }

            //列2515  5251情况
            if (chessMap[rowCol[0] + 1][rowCol[1]] == 5 && chessMap[rowCol[0] + 2][rowCol[1]] == 1) {       //代表白棋下边依次是空位、黑棋
//                System.out.println("列2515  5251情况");
                if (rowCol[1] - 1 >= 0) {     //代表有左列
                    if (chessMap[rowCol[0] + 1][rowCol[1] - 1] == 1) {       //代表白棋左侧有黑棋可以吃子
                        chessMap[rowCol[0] + 1][rowCol[1]] = 1;
                        chessMap[rowCol[0] + 1][rowCol[1] - 1] = 5;     //下棋

                        nowClick[0] = rowCol[0] + 1;
                        nowClick[1] = rowCol[1];        //更新移动棋子的坐标
                        return nowClick;
                    }
                }
                if (rowCol[1] + 1 < 4) {      //代表有右列
                    if (chessMap[rowCol[0] + 1][rowCol[1] + 1] == 1) {       //代表白棋右侧有黑棋可以吃子
                        chessMap[rowCol[0] + 1][rowCol[1]] = 1;
                        chessMap[rowCol[0] + 1][rowCol[1] + 1] = 5;     //下棋

                        nowClick[0] = rowCol[0] + 1;
                        nowClick[1] = rowCol[1];        //更新移动棋子的坐标
                        return nowClick;
                    }
                }
            }
        }

        //白棋在下方
        if (rowCol[0] - 2 >= 0) {
            //列5125 5512情况
            if (chessMap[rowCol[0] - 1][rowCol[1]] == 1 && chessMap[rowCol[0] - 2][rowCol[1]] == 5) {      //代表白棋上边依次是黑棋、空位
//                System.out.println("列5125 5512情况");
                if (rowCol[1] - 1 >= 0) {     //代表有左列
                    if (chessMap[rowCol[0] - 2][rowCol[1] - 1] == 1) {       //代表白棋左侧有黑棋可以吃子
                        chessMap[rowCol[0] - 2][rowCol[1]] = 1;
                        chessMap[rowCol[0] - 2][rowCol[1] - 1] = 5;     //下棋

                        nowClick[0] = rowCol[0] - 2;
                        nowClick[1] = rowCol[1];        //更新移动棋子的坐标
                        return nowClick;
                    }
                }
                if (rowCol[1] + 1 < 4) {      //代表有右列
                    if (chessMap[rowCol[0] - 2][rowCol[1] + 1] == 1) {       //代表白棋右侧有黑棋可以吃子
                        chessMap[rowCol[0] - 2][rowCol[1]] = 1;
                        chessMap[rowCol[0] - 2][rowCol[1] + 1] = 5;     //下棋

                        nowClick[0] = rowCol[0] - 2;
                        nowClick[1] = rowCol[1];        //更新移动棋子的坐标
                        return nowClick;
                    }
                }
            }

            //列1525 5152情况
            if (chessMap[rowCol[0] - 1][rowCol[1]] == 5 && chessMap[rowCol[0] - 2][rowCol[1]] == 1) {       //代表白棋上边依次是空位、黑棋
//                System.out.println("列1525 5152情况");
                if (rowCol[1] - 1 >= 0) {     //代表有左列
                    if (chessMap[rowCol[0] - 1][rowCol[1] - 1] == 1) {       //代表白棋左侧有黑棋可以吃子
                        chessMap[rowCol[0] - 1][rowCol[1]] = 1;
                        chessMap[rowCol[0] - 1][rowCol[1] - 1] = 5;     //下棋

                        nowClick[0] = rowCol[0] - 1;
                        nowClick[1] = rowCol[1];        //更新移动棋子的坐标
                        return nowClick;
                    }
                }
                if (rowCol[1] + 1 < 4) {      //代表有右列
                    if (chessMap[rowCol[0] - 1][rowCol[1] + 1] == 1) {       //代表白棋右侧有黑棋可以吃子
                        chessMap[rowCol[0] - 1][rowCol[1]] = 1;
                        chessMap[rowCol[0] - 1][rowCol[1] + 1] = 5;     //下棋

                        nowClick[0] = rowCol[0] - 1;
                        nowClick[1] = rowCol[1];        //更新移动棋子的坐标
                        return nowClick;
                    }
                }
            }
        }
//        System.out.println("不能吃子");
        return nowClick;        //不能吃子
    }

    //棋子吃子预判
    public static int[] computerPlayer(int[][] chessMap) {
//        System.out.println("调用人机吃子预判");

        int[] nowClick = {-1, -1};       //存放移动的棋子坐标
        //判断哪个白棋的哪条线路可用
        int[] rowCol = new int[3];
//        System.out.println("开始调用横纵线路判断");
        rowCol = rowColJudge(chessMap);

        switch (rowCol[2]) {

            //横线路可用
            case 1: {
//                System.out.println("横线路可用，调用横纵线路吃子判断");
                nowClick = rowColEat(chessMap, rowCol);
                if (nowClick[0] != -1) {
                    return nowClick;
                }
            }

            //纵线路可用
            case 2: {
//                System.out.println("纵线路可用，调用横纵线路吃子判断");
                nowClick = rowColEat(chessMap, rowCol);
                if (nowClick[0] != -1) {
                    return nowClick;
                }
            }
        }

        //所有白棋子可用的横纵线路都不能被吃子
        if (rowCol[2] == 0) {
//            System.out.println("所有白棋的横纵线路都不可用，调用随意移动黑棋");
            nowClick = computerRandom(chessMap, 0, 0);
        } else {
//            System.out.println("对下一个白棋子进行判断");
            nowClick = computerPlayer(chessMap);        //对下一个白棋子进行判断
        }

        return nowClick;
    }
}
