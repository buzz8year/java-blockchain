package blockchain;

import blockchain.block.BlockGenerator;

import java.util.concurrent.ExecutionException;

public class Main
{
    public static void main(String[] args) throws InterruptedException, ExecutionException
    {
        Blockchain blockchain = new Blockchain();
        new BlockGenerator(blockchain).generate(15);
    }

}

