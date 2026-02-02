package customer_service_management_system;

public class Customer {

	private int customerId;
	private String customerName;
	private String issueType;

	public Customer(int customerId, String customerName, String issueType) {
		this.customerId = customerId;
		this.customerName = customerName;
		this.issueType = issueType;
	}

	public int getCustomerId() {
		return customerId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public String getIssueType() {
		return issueType;
	}

	@Override
	public String toString() {
		return "Customer [customerId=" + customerId + ", customerName=" + customerName + ", issueType=" + issueType
				+ "]";
	}

	
	
}
