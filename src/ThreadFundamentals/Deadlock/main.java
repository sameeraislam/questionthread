package ThreadFundamentals.Deadlock;

class Pen{
    public synchronized void writewithpaper (Paper paper ){
        System.out.println("needs paper");
        paper.finishWriting();
    }

    public synchronized void finishWriting(){
        System.out.println("using pen");
    }
}
class Paper {
    public synchronized void writewithAndPaper(Pen pen){
        System.out.println("using pen");
        pen.finishWriting();
    }
    public synchronized void finishWriting(){
        System.out.println("using pen");
    }

}
class task1 implements Runnable {
    private  Pen pen ;
    private Paper paper ;

    public task1() {
    }

    @Override
    public void run() {
        pen.writewithpaper(paper);
    }

    public task1(Pen pen, Paper paper) {
        this.pen = pen;
        this.paper = paper;

    }
}
class task2 implements Runnable {
    private  Pen pen ;
    private Paper paper ;

    public task2() {
    }

    @Override
    public void run() {
        paper.writewithAndPaper(pen);
    }

    public task2(Pen pen, Paper paper) {
        this.pen = pen;
        this.paper = paper;

    }
}

public class main {
public static void main(String[] args) {


    Pen p = new Pen();
    Paper z = new Paper();

    Thread t1 = new Thread(new task1(p, z), " Thread -1");
    Thread t2 = new Thread(new task2(p, z), " Thread -2");

    t1.start();
    t2.start();
}

}
