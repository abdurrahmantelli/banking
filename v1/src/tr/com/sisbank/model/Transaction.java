package tr.com.sisbank.model;

import java.util.Date;

public class Transaction extends BaseModel {
	
	private int senderAccountNo;
	private int receiverAccountNo;
	private int amount;
	private Date transactionDate;
	
	private BankAccount account;
	

	public int getSenderAccountNo() {
		return senderAccountNo;
	}

	public void setSenderAccountNo(int senderAccountNo) {
		this.senderAccountNo = senderAccountNo;
	}

	public int getReceiverAccountNo() {
		return receiverAccountNo;
	}

	public void setReceiverAccountNo(int receiverAccountNo) {
		this.receiverAccountNo = receiverAccountNo;
	}

	public int getAmount() {
		return amount;
	}

	public void setAmount(int amount) {
		this.amount = amount;
	}

	public Date getTransactionDate() {
		return transactionDate;
	}

	public void setTransactionDate(Date transactionDate) {
		this.transactionDate = transactionDate;
	}

	public BankAccount getAccount() {
		return account;
	}

	public void setAccount(BankAccount account) {
		this.account = account;
	}	

}
