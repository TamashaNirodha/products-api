package uk.ac.westminster.products_api;

// Tut04-Activity 1
public class DigitalProduct extends Product implements Discountable{

    private String downloadURl;
    private double fileSizeMB;
    private double discountedPrice;

    public DigitalProduct (Long id, String name, double price, String downloadURl,double fileSizeMB) {
        super(id, name, price);
        this.downloadURl = downloadURl;
        this.fileSizeMB = fileSizeMB;

    }

    // Download URL
    public String getDownloadURL(){
        return downloadURl;
    }
    public void setDownloadURL(String downloadURL){
        this.downloadURl = downloadURL;
    }

    // File Size in MB
    public double getFileSizeMB(){
        return fileSizeMB;
    }
    public void setFileSizeMB(double fileSizeMB){
        this.fileSizeMB = fileSizeMB;
    }

    @Override
    public String getSummary() {
        return "Digital: " + getName()
                + " | Download: " + downloadURl;
    }

    @Override
    public double applyDiscount(double rate) {
        // Reject discount rates outside the allowed 0% to 20% range
        if (rate < 0 || rate > 0.20) {
            throw new IllegalArgumentException("Discount must be between 0 and 20%");
        }

        // Calculate and store the discounted price, then return it
        this.discountedPrice = getPrice() * (1 - rate);
        return this.discountedPrice;
    }

    @Override
    public double getDiscountedPrice() {
        return discountedPrice;
    }
}
