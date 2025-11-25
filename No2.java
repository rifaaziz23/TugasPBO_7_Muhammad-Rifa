package TugasPBO_7_Muhammad_Rifa;

class KelilingPersegiPanjang {
    
    public int hitungKeliling(int p, int l){
        return 2 * (p*l);
    }
}

public class No2 {
    public static void main(String[] args) {
        KelilingPersegiPanjang klpp = new KelilingPersegiPanjang();
        
        System.out.println("Keliling Persegi Panjang : " + klpp.hitungKeliling(10,5));
        
    }
}
