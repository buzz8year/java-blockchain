package blockchain.block;

import blockchain.util.StringUtility;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Block implements Serializable
{
    public int id = 1;
    public int difficulty;
    public int magicNonce;
    public String foundBy;
    public double timeSpent = 0;
    public long timeStamp = new Date().getTime();
    public List<String> data = new ArrayList<>();
    public String previousHash = "0";
    public String hash;

    public Block() {}

    public Block(Block previousBlock, int difficulty)
    {
        this.difficulty = difficulty;
        handlePrevious(previousBlock);
        findHash();
    }

    public void handlePrevious(Block previousBlock)
    {
        if (previousBlock == null) return;
        previousHash = previousBlock.hash;
        id += previousBlock.id;
    }

    public void setFoundBy(String name)
    {
        foundBy = name;
    }

    public void setTimeSpent()
    {
        timeSpent = (double) (new Date().getTime() - timeStamp) / 1000;
    }

    private int setMagicNonce()
    {
        return (int) (Math.random() * 1000000000);
    }

    public void findHash()
    {
        magicNonce = setMagicNonce();
        hash = calculateHash();
    }

    public String calculateHash()
    {
        return StringUtility.applySha256(id + magicNonce + timeStamp + previousHash);
    }

    public boolean isValid()
    {
        return isHashValid() && isZerosValid();
    }

    public boolean isZerosValid()
    {
        String target = StringUtility.getZeroString(difficulty);
        return hash.substring(0, difficulty).equals(target);
    }

    public boolean isHashValid()
    {
        return hash.equals(calculateHash());
    }

    public boolean isPrevHashValid(String prevHash)
    {
        return previousHash.equals("0") || previousHash.equals(prevHash);
    }

    public String toString()
    {
        return StringUtility.getBlockString(this);
    }

    public String getResultString()
    {
        return this.toString();
    }

    public void handleResult()
    {
        System.out.println(this);
    }


}
