package blockchain.transaction;

import blockchain.participant.Participant;
import blockchain.util.StringUtility;

import java.util.Date;

public class Transaction
{
    public Participant participantFrom;
    public Participant participantTo;
    public int amount;
    String id;

    long timeStamp = new Date().getTime();
    private String signHash;

    public Transaction(Participant participantFrom, Participant participantTo, int amount)
    {
        this.id = StringUtility.applySha256(participantFrom.getId() + participantTo.getId() + amount + timeStamp);
        this.participantFrom = participantFrom;
        this.participantTo = participantTo;
        this.amount = amount;
    }

    public void sign(String signHash)
    {
        this.signHash = signHash;
    }

    public String toString()
    {
        return StringUtility.getTransactionString(this);
    }
}
