import java.time.LocalDate;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static  void main(String[] args) {
        //Person number 1
        CarrotSell person1 = new CarrotSell();
        person1.setName("Štěpán Mažňák");
        person1.setBirthDate(LocalDate.of(1984, 10, 28));
        person1.setContractAmount(13);
        person1.setTotalSell(7.5);
        person1.setSeniorSeller(false);

        //Person number 1
        CarrotSell person2 = new CarrotSell();
        person2.setName("Jaroslav Foglar");
        person2.setBirthDate(LocalDate.of(1974, 12, 24));
        person2.setContractAmount(15);
        person2.setTotalSell(9.3);
        person2.setSeniorSeller(true);

        System.out.println("Jmeno prodejce: " + person1.getName() + " datum narozeni: " + person1.getBirthDate() + " je to seniorni prodejce: " + person1.isSeniorSeller() +".");
        System.out.println("Jmeno prodejce: " + person2.getName() + " datum narozeni: " + person2.getBirthDate() + " je to seniorni prodejce: " + person2.isSeniorSeller() +".");

    }
}