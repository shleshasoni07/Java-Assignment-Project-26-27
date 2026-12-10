abstract class Employee implements Payable{
    private int employeeId;
    private String name;
    private String department;

    public Employee(int employeeId, String name, String department)throws PayrollException{
        setEmployeeId(employeeId);
        setName(name);
        setDepartment(department);
    }

    public int getEmployeeId(){
        return employeeId;
    }

    public String getName(){
        return name;
    }

    public String getDepartment(){
        return department;
    }

    public abstract double calculatePay();
    
    public void setEmployeeId(int employeeId)throws PayrollException{
        if(employeeId <= 0){
            throw new PayrollException("Employee ID must be positive.");
        }
        this.employeeId = employeeId;
    }

    public void setName(String name) throws PayrollException{
        if(name == null || name.isBlank()){
            throw new PayrollException("Name must not be empty");
        }
        this.name = name;
    }

    public void setDepartment(String department)throws PayrollException{
        if(department == null || department.isBlank()){
            throw new PayrollException("Department must not be empty");
        }
        this.department = department;
    }
}