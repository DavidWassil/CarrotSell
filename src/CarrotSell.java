import java.time.LocalDate;

public class CarrotSell {
    //Class attributes
    private String name;
    // LocalDate startOfProject = LocalDate.of(2024, 09, 24);
    private LocalDate birthDate;
    private int contractAmount;
    private double totalSell;
    private boolean seniorSeller;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public int getContractAmount() {
        return contractAmount;
    }

    public void setContractAmount(int contractAmount) {
        this.contractAmount = contractAmount;
    }

    public double getTotalSell() {
        return totalSell;
    }

    public void setTotalSell(double totalSell) {
        this.totalSell = totalSell;
    }

    // tohle je get metoda, ach jo
    public boolean isSeniorSeller() {
        return seniorSeller;
    }

    public void setSeniorSeller(boolean seniorSeller) {
        this.seniorSeller = seniorSeller;
    }
}
