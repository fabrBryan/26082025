public class Bond {
     public String name; 
    public double balance; //saldo 
    public double rate; //bunga
    public int term; //jangka waktu 
    public int monthsRemaining; //sisa bulan

    public void setTermAndRate(int t){
        if (t>=0 && t<12)
        rate = 0.005;
        else if(t>=12 && t<24)
        rate = 0.010;
        else if (t>=24 && t<36)
        rate = 0.015;
        else if (t>=36 && t<48)
        rate = 0.020; 
        else if (t>=48 && t<=60)
        rate = 0.025;
        else{
            System.out.println("Termin tidak sesuai");
            t = 2;
        }
        term = t;
        monthsRemaining = t;
    }
    public void earnInterest(){
        if(monthsRemaining > 0){
            balance += balance * rate / 12;
            monthsRemaining--; 
            System.out.println("Saldo: $" +balance);
            System.out.println("Bunga: "+rate);
            System.out.println("sisa bulan: "+monthsRemaining);
        }
        else{
            System.out.println("Telah Jatuh Tempo");
            
        }
    }
}
