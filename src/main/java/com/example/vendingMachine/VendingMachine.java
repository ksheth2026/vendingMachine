package com.example.vendingMachine;

/**
 * @author kushalsheth
 * @since 03/01/26
 */
public class VendingMachine {
    private int coins;

    public void setCount(int count) {
        this.count = count;
    }

    public void setCoins(int coins) {
        this.coins = coins;
    }

    private int count;

    public void setCurrentState(VendingMachineState currentState) {
        this.currentState = currentState;
    }

    private VendingMachineState currentState;
    private final NoCoinState noCoinState;
    private final HasCoinState hasCoinState;

    public SelectItemState getSelectItemState() {
        return selectItemState;
    }

    public HasCoinState getHasCoinState() {
        return hasCoinState;
    }

    public NoCoinState getNoCoinState() {
        return noCoinState;
    }

    public VendingMachineState getCurrentState() {
        return currentState;
    }

    public int getCount() {
        return count;
    }

    public int getCoins() {
        return coins;
    }

    private final SelectItemState selectItemState;

    public VendingMachine(int coins, int count) {
        this.coins = coins;
        this.count = count;
        noCoinState = new NoCoinState();
        hasCoinState = new HasCoinState();
        selectItemState = new SelectItemState();
        currentState = noCoinState;
    }

}
