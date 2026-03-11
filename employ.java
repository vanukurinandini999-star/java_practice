class employ{
   private int salary;

   public void setsalary(int salary){
     if(salary>0){
        this.salary = salary;
     }
     else{
        System.out.println("invalid salary:");
     }
   }

   public int getsalary(){
       return salary;
   }

   public static void main(String[] args){
      employ e = new employ();
      e.setsalary(2000);
      System.out.println("Salary is:"+e.getsalary());
   }
}


  