public class Cool {
    private String presName;
   private String partnersName;
   private int yearsInOffice;
   private boolean hasAura;
   
   public Cool (String name, String partner, int years, boolean aura){
     this.presName = name;
     this.partnersName = partner;
     this.yearsInOffice = years;
     this.hasAura = aura;
     }
     public Cool(){
     presName = "Mr.Krokower";
     partnersName = "Milo Okun";
     yearsInOffice = 8;
     hasAura = true;
     }
     public Cool (String name){
     this.presName = name;
     }
     
     public String getpresName(){
     return presName;
     }
     public String toString() {
     return "President: " + presName;
}
public static void main(String[] args){
}
    }