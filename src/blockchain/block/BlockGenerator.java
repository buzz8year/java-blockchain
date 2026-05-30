package blockchain.block;

import blockchain.Blockchain;
import blockchain.participant.Miner;

import java.util.Set;
import java.util.HashSet;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class BlockGenerator
{
    private final Blockchain blockchain;
    private final int poolSize = Runtime.getRuntime().availableProcessors();

    public BlockGenerator(Blockchain blockchain)
    {
        this.blockchain = blockchain;
    }

    public void generate(int blockAmount) throws InterruptedException, ExecutionException
    {
        for (int i = 0; i < blockAmount; i++)
        {
            Block block = executeMining();
            blockchain.handleNewBlock(block);
        }
    }

    private Block executeMining() throws ExecutionException, InterruptedException
    {
        ExecutorService executor = Executors.newFixedThreadPool(poolSize);
        Set<Callable<Block>> miners = new HashSet<>();

        for (int k = 0; k < poolSize; k++)
            miners.add(new Miner(blockchain, "miner" + k));

        Block block = executor.invokeAny(miners);
        executor.shutdown();

        return block;
    }

}
