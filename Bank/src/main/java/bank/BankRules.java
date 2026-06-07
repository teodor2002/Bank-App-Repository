package bank;

public class BankRules {
    private float minOperationAmount;
    private float maxOperationAmount;

    // Constructor
    public BankRules(float minOperationAmount, float maxOperationAmount) {
        this.minOperationAmount = minOperationAmount;
        this.maxOperationAmount = maxOperationAmount;
    }

    // Getters
    public float getMinOperationAmount() {
        return minOperationAmount;
    }

    public float getMaxOperationAmount() {
        return maxOperationAmount;
    }

    // Setters
    public void setMinOperationAmount(float minOperationAmount) {
        this.minOperationAmount = minOperationAmount;
    }

    public void setMaxOperationAmount(float maxOperationAmount) {
        this.maxOperationAmount = maxOperationAmount;
    }
}
