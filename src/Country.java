public class Country {
private static int NumCountries = 0;

private String countryName;
private int numCitizens;
private int numTouristAttractions;
private double countryValue;
private String countryMotto;
private int warsWon;
private int warsLost;
private boolean isLiberal;
private Cool president;

public Country() {
countryName = "CatboyNation";
numCitizens = 300;
numTouristAttractions = 67;
countryValue = 4.32;
String countryMotto = "Me When He's A Catboy";
isLiberal = true;
warsWon = 0;
warsLost = 15;
president = new Cool("Connor Bembry", "Jackson Noel", 2, false);
NumCountries++;
}
public Country(String countryName, int numCitizens, int touristAttractions, double countryValue, String countryMotto, boolean isLiberal, int warsWon, int warsLost, Cool president) {
this.countryName = countryName;
this.numCitizens = numCitizens;
this.numTouristAttractions = numTouristAttractions;
this.countryValue = countryValue;
this.countryMotto = countryMotto;
this.isLiberal = isLiberal;
this.warsWon = warsWon;
this.warsLost = warsLost;
this.president = president;
NumCountries++;
}
public Country(String countryName, int warsWon, int warsLost, Cool president){
this.countryName = countryName;
this.warsWon = warsWon;
this.warsLost = warsLost;
this.president = president;
NumCountries++;
}
public String toString() {
return "Country: " + countryName + " | Wars Won: " + warsWon + " | Wars Lost: " + warsLost +  " |  " + president;
}
public static void main(String[] args){
}
  public static int getNumCountries(){
         return NumCountries;
      }
       
      public void setNumCountries(int Countries){
      this.NumCountries = Countries;
      }

      public String getCountryName(){
         return countryName;
      }
       
      public void setCountryName(String name){
      this.countryName = name;
      }
      public int getNumCitizens(){
         return numCitizens;
      }
       
      public void setNumCitizens(int citizens){
      this.numCitizens = citizens;      
     }
     
      public int getNumTouristAttractions(){
         return numTouristAttractions;
      }
       
      public void setNumTouristAttractions(int attractions){
      this.numTouristAttractions = attractions;
      }
     
       public double getCountryValue(){
         return countryValue;
      }
       
      public void setCountryValue(double value){
      this.countryValue = value;
      }

      public String getCountryMotto(){
         return countryMotto;
      }
       
      public void setCountryMotto(String motto){
      this.countryMotto = motto;
      }
     
      public int getWarsWon(){
         return warsWon;
      }
       
      public void setWarsWon(int won){
      this.warsWon = won;
      }
     
      public int getWarsLost(){
         return warsLost;
      }
       
      public void setWarsLost(int lost){
      this.warsLost = lost;
      }
   
      public boolean getIsLiberal(){
         return isLiberal;
      }
       
      public void setIsLiberal(boolean liberal){
      this.isLiberal = liberal;
      }
     
      public Cool getPresident(){
         return president;
      }
       
      public void setPresident(Cool president){
      this.president = president;
      }
      
}
