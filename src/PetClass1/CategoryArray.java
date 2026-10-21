package PetClass1;

public class CategoryArray{
        private String[] categories = {"Dog Grooming", "Cat Boarding", "Veterinary Care", "Vaccination", "Training"};

        public void displayCategories(){
            System.out.println("\n--- Predefined Service Categories (Arrays) --");
            for (int i = 0; i < categories.length; i++){
                System.out.println((i + 1)+". " + categories[i]);
            }
        }

}
