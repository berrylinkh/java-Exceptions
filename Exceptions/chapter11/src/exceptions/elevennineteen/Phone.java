package exceptions.elevennineteen;

public class Phone {
    private String name;
    private String serialNumber;

    public Phone(String name, String serialNumber)
            throws ValidationException {

        this.name = name;
        this.serialNumber = serialNumber;

        validate();
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    private void validate() throws ValidationException {
        try{
            if (name == null || name.isEmpty()) {
                throw new ValidationException("Name  cannot be empty or null");
            }
            if (serialNumber == null || serialNumber.isEmpty()) {
                throw new ValidationException("Serial number cannot be empty or null");
            }
            if(serialNumber.length() != 16){
                throw new ValidationException("Serial number must be 16 digits");
            }
        } catch (NullPointerException e) {
            System.out.println(e.getMessage());
        }
    }
}
