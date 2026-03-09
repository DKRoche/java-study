package com.itheima.algorithm.search;

//分块查找  块内无序，块间有序
//                          先查块号再遍历这块
public class test3 {
    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 8,
                18, 15, 12, 19,
                31, 21, 26, 29,
                61, 87, 35, 45};

        Block b1 = new Block(8, 0, 3);
        Block b2 = new Block(19, 4, 7);
        Block b3 = new Block(29, 8, 11);
        Block b4 = new Block(45, 12, 15);

        //定义数组用来管理三个块的对象
        Block[] blockArr = {b1, b2, b3, b4};

        //要查找的数据
        int number = 26;

        //调用方法，传递索引表，数组，要查找的元素
        int index = getIndex(blockArr, arr, number);
        System.out.println(index);
    }


    //利用分块查找，获得number的索引
    private static int getIndex(Block[] blockArr, int[] arr, int number){
        int indexBlock = findIndexBlock(blockArr, number);
        if (indexBlock == -1){
            return -1;
        }

        //得到要找的块的起始索引和结束索引
        int startIndex = blockArr[indexBlock].getStartIndex();
        int endIndex = blockArr[indexBlock].getEndIndex();

        for (int i = startIndex; i <= endIndex; i++) {
            if (arr[i] == number)
                return i;
        }
        return -1;
    }


    //查找number在哪个block对象中
    private static int findIndexBlock(Block[] blockArr, int number){
        for (int i = 0; i < blockArr.length; i++) {
            if (number <= blockArr[i].getMax()){
                return i;
            }
        }

        return -1;
    }
}


class Block{
    private int max;
    private int startIndex;
    private int endIndex;

    public Block() {
    }

    public Block(int max, int startIndex, int endIndex) {
        this.max = max;
        this.startIndex = startIndex;
        this.endIndex = endIndex;
    }

    /**
     * 获取
     * @return max
     */
    public int getMax() {
        return max;
    }

    /**
     * 设置
     * @param max
     */
    public void setMax(int max) {
        this.max = max;
    }

    /**
     * 获取
     * @return startIndex
     */
    public int getStartIndex() {
        return startIndex;
    }

    /**
     * 设置
     * @param startIndex
     */
    public void setStartIndex(int startIndex) {
        this.startIndex = startIndex;
    }

    /**
     * 获取
     * @return endIndex
     */
    public int getEndIndex() {
        return endIndex;
    }

    /**
     * 设置
     * @param endIndex
     */
    public void setEndIndex(int endIndex) {
        this.endIndex = endIndex;
    }

    public String toString() {
        return "Block{max = " + max + ", startIndex = " + startIndex + ", endIndex = " + endIndex + "}";
    }
}
