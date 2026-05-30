package blockchain.participant;

import blockchain.block.Block;
import blockchain.Blockchain;

import java.util.concurrent.Callable;

public class Miner implements Callable<Block>, Participant
{
    final Blockchain blockchain;
    int coinBalance = 100;
    String id;

    public Miner(Blockchain blockchain, String id)
    {
        this.id = id;
        this.blockchain = blockchain;
        this.blockchain.participants.add(this);
    }

    @Override
    public Block call()
    {
        Block newBlock = new Block(blockchain.getLastBlock(), blockchain.difficulty);
        return mine(newBlock);
    }

    public Block mine(Block block)
    {
        while(!block.isZerosValid())
            block.findHash();

        block.setFoundBy(id);
        block.setTimeSpent();

        return block;
    }

    private void sendCoinsTo(Participant participantTo, int amount)
    {
        if (amount <= coinBalance)
            blockchain.doTransaction(this, participantTo, amount);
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
