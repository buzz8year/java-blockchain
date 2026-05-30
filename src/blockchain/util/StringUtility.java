package blockchain.util;

import blockchain.Blockchain;
import blockchain.block.Block;
import blockchain.transaction.Transaction;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

public class StringUtility
{
    public static String applySha256(String input)
    {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(input.getBytes(StandardCharsets.UTF_8));
            return buildHex(hash);
        }
        catch(Exception e) {
            throw new RuntimeException(e);
        }
    }


    public static String buildHex(byte[] hash)
    {
        StringBuilder result = new StringBuilder();

        for (byte element : hash)
        {
            String hex = Integer.toHexString(0xff & element);
            if (hex.length() == 1) result.append('0');
            result.append(hex);
        }
        return result.toString();
    }


    public static String getZeroString(int difficulty)
    {
        return new String(new char[difficulty]).replace('\0', '0');
    }


    public static String getTransactionString(Transaction t)
    {
        return t.participantFrom.getId() + " sent " + t.amount + " VC to " + t.participantTo.getId();
    }


    public static String getBlockString(Block b)
    {
        String start = String.format("Block: %n");
        String found = String.format("Created by %s%n", b.foundBy);
        String rewrd = String.format("%s gets %d VC%n", b.foundBy, Blockchain.REWARD_AMOUNT);
        String blkID = String.format("Id: %d%n", b.id);
        String stamp = String.format("Timestamp: %d%n", b.timeStamp);
        String magic = String.format("Magic number: %d%n", b.magicNonce);
        String cHash = String.format("Hash of the block: %n%s%n", b.hash);
        String pHash = String.format("Hash of the previous block: %n%s%n", b.previousHash);
        String spent = String.format("Block was generating for %s seconds", b.timeSpent);
        String datum = String.format("Block data: %n%s%n", b.data.isEmpty()
                ? "No transactions" : String.join("\n", b.data));

        return String.join("", start, found, rewrd, blkID, stamp, magic, pHash, cHash, datum, spent);
    }

}
