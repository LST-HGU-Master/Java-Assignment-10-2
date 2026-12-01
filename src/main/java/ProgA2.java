public class ProgA2 {
    public static void main(String[] args) {
        Hero hr = new Hero("ソウタ", 100);
        Cleric clr = new Cleric("ミナ", 30, 4);
        Slime slm = new Slime('B');
        hr.attack(slm);
        clr.attack(slm);
        slm.attack(hr);
        slm.attack(clr);
        slm.run();
        clr.run();
    }
}