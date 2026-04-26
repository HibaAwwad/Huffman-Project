package com.example.algo2project;

public class CharTree implements Comparable<CharTree> { //Store characters and their frequencies

    char c;  //character save in tree
    int freq; //Stores the frequency/weight of the character (for leaves),For internal nodes, stores the sum of children's frequencies
   // left and right child nodes
    CharTree left;
    CharTree right;

    public CharTree(char c, int freq, CharTree left, CharTree right) {

        this.c = c;
        this.freq = freq;
        this.left = left;
        this.right = right;

    }

    public CharTree(char c, int freq) {

        this.c = c;
        this.freq = freq;

    }

    public CharTree(char c) {

        this.c = c;

    }

    public boolean isLeaf() {
        //true if the node has no children (both left and right are null)
        // false if the node has at least one child (either left or right is not null)

        return (left == null && right == null);
    }

    // compare the freqs of diff chars ;
    @Override
    public int compareTo(CharTree x) {
        //A positive number if the current node's frequency is greater than node x
        // Zero if the frequencies are equal
        //A negative number if the current node's frequency is less than node x
        return (this.freq - x.freq);
    }

    public char getC() {
        return c;
    }

    public void setC(char c) {
        this.c = c;
    }

    public int getFreq() {
        return freq;
    }

    public void setFreq(int freq) {
        this.freq = freq;
    }

    public CharTree getLeft() {
        return left;
    }

    public void setLeft(CharTree left) {
        this.left = left;
    }

    public CharTree getRight() {
        return right;
    }

    public void setRight(CharTree right) {
        this.right = right;
    }

}