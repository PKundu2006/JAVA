//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    Holiday hday = new Holiday();
    hday.celebrate();
    Christmas csmas = new Christmas();
    csmas.celebrate();
//    csmas = (Christmas) hday;
//    csmas.celebrate();

    //
        Speaker guest;
        guest = new Philosoper();
        guest.speak();
        guest = new Dog();
        guest.speak();

    }
}