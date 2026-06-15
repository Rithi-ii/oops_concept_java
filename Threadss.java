class Spotify extends Thread{
    public void run(){
        for (int i=0;i<2;i++){
            System.out.println("song");
            System.out.println("duration");
            System.out.println("lyrics");
            System.out.println("iteration "+i);
        }
    }
}
public class Threadss {
    public static void main(String[] args) {
        Spotify s1=new Spotify();
        Spotify s2=new Spotify();
        Spotify s3=new Spotify();
        s1.start();
        s2.start();
        s3.start();

    }
    
}
