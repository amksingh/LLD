package domain;

public class Vechile {

    private  String numberPlate;
    private  VechileType vechileType;

    public Vechile(String numberPlate, VechileType vechileType) {
        this.numberPlate = numberPlate;
        this.vechileType = vechileType;
    }

    public String getNumberPlate() {
        return numberPlate;
    }

    public VechileType getVechileType() {
        return vechileType;
    }
}
