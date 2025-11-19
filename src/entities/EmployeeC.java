package entities;

    public class EmployeeC {
        public String name;
        public double grossSalary;  // salario bruto
        public double tax;

        public double netSalary(){return grossSalary - tax; }

        public void increaseSalary(double percentage){grossSalary = grossSalary * (1 + percentage / 100);}

        public String toString(){
            return name
                    + ", $"
                    + String.format("%.2f", netSalary());
        }


}
