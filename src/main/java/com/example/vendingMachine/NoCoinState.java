package com.example.vendingMachine;

/**
 * @author kushalsheth
 * @since 03/01/26
 */
public class NoCoinState implements VendingMachineState {
    @Override
    public void insertCoin(VendingMachine vendingMachine, int coin) {
        System.out.println("inserting coin");
        vendingMachine.setCoins(vendingMachine.getCoins() + coin);
        vendingMachine.setCurrentState(vendingMachine.getHasCoinState());
    }

    @Override
    public void selectItem(VendingMachine vendingMachine) {
        System.out.println("Cannot select item in NoCoinState");
    }

    @Override
    public void dispense(VendingMachine vendingMachine) {
        System.out.println("Cannot dispense item in NoCoinState");
    }
}
