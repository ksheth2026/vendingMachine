package com.example.vendingMachine;

/**
 * @author kushalsheth
 * @since 03/01/26
 */
public class HasCoinState implements VendingMachineState {
    @Override
    public void insertCoin(VendingMachine vendingMachine, int coin) {

    }

    @Override
    public void selectItem(VendingMachine vendingMachine) {
        vendingMachine.setCurrentState(vendingMachine.getSelectItemState());
    }

    @Override
    public void dispense(VendingMachine vendingMachine) {
        System.out.println("Cannot dispense in HasCoinState");
    }
}
