package domain;

public class Vechile {

    private String numberPlate;
    private VechileType vechileType;

    public Vechile(String numberPlate, VechileType vechileType) {
        this.numberPlate = numberPlate;
        this.vechileType = vechileType;
    }

    public String getNumberPlate() {
        return numberPlate;
    }

    public void setNumberPlate(String numberPlate) {
        this.numberPlate = numberPlate;
    }

    public VechileType getVechileType() {
        return vechileType;
    }

    public void setVechileType(VechileType vechileType) {
        this.vechileType = vechileType;
    }
}
