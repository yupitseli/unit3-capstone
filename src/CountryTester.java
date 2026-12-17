public class CountryTester {
   public static void main(String[] args){
      Cool president1 = new Cool ("Owen Anderson", "Nell Shepard", 67, false);
      Cool president2 = new Cool ("Henry Ramirez", "Leah Policar", 2, true);
      
      Country defaultCountry = new Country();
      Country fullCountry = new Country("Jewland", 670, 41, 0, "Wait, is that true?", false, 0, 1, president1);
        Country partialCountry = new Country("Gingerland", 10, 2, president2);

        System.out.println(Country.getNumCountries() + " Countries");
        System.out.println(defaultCountry);
        System.out.println(fullCountry);
        System.out.println(partialCountry);
        
        }
        }