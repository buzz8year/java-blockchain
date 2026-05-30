package blockchain.participant;

import blockchain.Blockchain;

public class Mint implements Participant
{
    Blockchain blockchain;
    int coinBalance = 1000000;
    String id = "mint";

    public Mint(Blockchain blockchain)
    {
        this.blockchain = blockchain;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public int getBalance() {
        return coinBalance;
    }
}
