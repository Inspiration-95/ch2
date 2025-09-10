public class b{
    public static void main(String[] args){
        int hr=12;
        int min=55;
        int sec = 35;
        int endhr=13;
        int endmin=4;
        int endsec=40;
        double totaltime = 24*60*60;
        double timepass = (hr*60+min)*60+sec;
        double endtime= (endhr*60+endmin)*60+endsec;
        System.out.println("pass:"+timepass+"s");
        System.out.println("remain:"+(totaltime-timepass)+"s");
        System.out.println(timepass/totaltime*100+"%");
        System.out.println("time work:" + (endtime-timepass) +"s");
    }
}