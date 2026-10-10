package dem;

public class Delivery {
	private String DeliveryID;
	private String CustomerName;
	private String WaterType;
	private int NumGal;
	private double PricePer;
	public Delivery(String deliveryID, String customerName, String waterType, int numGal, double pricePer) {
		super();
		DeliveryID = deliveryID;
		CustomerName = customerName;
		WaterType = waterType;
		NumGal = numGal;
		PricePer = pricePer;
	}
	public String getDeliveryID() {
		return DeliveryID;
	}
	public void setDeliveryID(String deliveryID) {
		DeliveryID = deliveryID;
	}
	public String getCustomerName() {
		return CustomerName;
	}
	public void setCustomerName(String customerName) {
		CustomerName = customerName;
	}
	public String getWaterType() {
		return WaterType;
	}
	public void setWaterType(String waterType) {
		WaterType = waterType;
	}
	public int getNumGal() {
		return NumGal;
	}
	public void setNumGal(int numGal) {
		NumGal = numGal;
	}
	public double getPricePer() {
		return PricePer;
	}
	public void setPricePer(double pricePer) {
		PricePer = pricePer;
	}
}
