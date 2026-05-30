package blockchain;

import blockchain.block.Block;
import blockchain.participant.Mint;
import blockchain.participant.Participant;
import blockchain.transaction.Transaction;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Blockchain
{
    public List<Transaction> transactions = Collections.synchronizedList(new ArrayList<>());
    public List<Transaction> pendingTransactions = Collections.synchronizedList(new ArrayList<>());
    public ArrayList<Participant> participants = new ArrayList<>();
    public ArrayList<Block> chain = new ArrayList<>();
    public int difficulty = 0;

    public static final int REWARD_AMOUNT = 100;


    public Blockchain()
    {
        participants.add(new Mint(this));
    }

    public void handleNewBlock(Block block)
    {
        if (!isNewBlockValid(block))
            throw new RuntimeException("Block invalid! Generation terminated.");

        chain.add(block);
        adjustDifficulty(block);

        doReward(block);
        signTransactions(block);

        System.out.println(block);
    }

    public void adjustDifficulty(Block block)
    {
        if (block.timeSpent < 0.002) System.out.printf("N was increased to %d%n%n", ++ difficulty);
        else if (block.timeSpent > 2) System.out.printf("N was decreased to %d%n%n", -- difficulty);
        else System.out.printf("N stays the same%n%n");
    }


    public void doReward(Block block)
    {
        doTransaction(getParticipant("mint"), getParticipant(block.foundBy), REWARD_AMOUNT);
    }


    public void doTransaction(Participant participantFrom, Participant participantTo, int amount)
    {
        Transaction transaction = new Transaction(participantFrom, participantTo, amount);
        pendingTransactions.add(transaction);
    }


    public void signTransactions(Block block)
    {
        for (Transaction transaction : pendingTransactions)
        {
            transaction.sign(block.hash);
            transactions.add(transaction);
            block.data.add(transaction.toString());
        }
        pendingTransactions.clear();
    }

    public Participant getParticipant(String id)
    {
        for(Participant participant : participants)
            if(id.equals(participant.getId()))
                return participant;

        return null;
    }

    public Block getLastBlock()
    {
        return !chain.isEmpty()
            ? chain.get(chain.size() - 1)
            : null;
    }

    public boolean areBlocksValid(Block current, Block previous)
    {
        return current.isValid() && current.isPrevHashValid(previous.hash);
    }

    public boolean isNewBlockValid(Block block)
    {
        if (chain.isEmpty())
            return block.isValid();

        return areBlocksValid(block, getLastBlock());
    }

    public boolean isBlockValid(Block block)
    {
        int i = chain.indexOf(block);

        if (i < 0) return false;
        if (i == 0) return block.isValid();

        return areBlocksValid(block, chain.get(i - 1));
    }

    public boolean isChainValid()
    {
        for (int i = 1; i < chain.size(); i++)
            if (!areBlocksValid(chain.get(i), chain.get(i - 1)))
                return false;

        return true;
    }

}
