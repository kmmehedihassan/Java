package CarDriver;

public class Driver {
    private String name;
    private String dob; 
    private int licenseExpiryYear;
    private boolean needsGlasses;

    public Driver(String name, String dob, int licenseExpiryYear, boolean needsGlasses) {
        this.name = name;
        this.dob = dob;
        this.licenseExpiryYear = licenseExpiryYear;
        this.needsGlasses = needsGlasses;
    }


    public String getName() { 
        return name; 
    }
    public String getDob() {
        return dob; 
    }
    public int getLicenseExpiryYear() {
        return licenseExpiryYear; 
    }
    public boolean getNeedsGlasses() {
        return needsGlasses; 
    }

    public void updateLicenseExpiryYear(int newExpiryYear) {
        if (newExpiryYear > this.licenseExpiryYear) {
            this.licenseExpiryYear = newExpiryYear;
        } else {
            System.out.println("Update rejected for " + name + 
                ": new expiry year " + newExpiryYear + " is not later than current expiry year " + this.licenseExpiryYear);
        }
    }

    @Override
    public String toString() {
        return String.format("Driver[Name=%s, DOB=%s, LicenseExpiryYear=%d, NeedsGlasses=%s]", 
                name, dob, licenseExpiryYear, needsGlasses ? "Yes" : "No");
    }
}
