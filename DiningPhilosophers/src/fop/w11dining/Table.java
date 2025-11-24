package fop.w11dining;

public class Table {

    private int forks; 

    public Table(int forks) {
        this.forks = forks;
    }

  
    public synchronized boolean forkAvailable() {
        return forks > 0;
    }

   
    public synchronized int getForks() {
        return forks;
    }

    public synchronized void takeFork() {
        forks--;
    }

    public synchronized void returnFork() {
        forks++;
        notifyAll(); 
    }
}