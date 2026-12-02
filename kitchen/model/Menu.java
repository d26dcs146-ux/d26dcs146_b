package kitchen.model;

public final class Menu {
    private Menu() {
        //private Utility class: objects can not be created!
    }
    public static int price(String item) throws ItemUnavailableException {
        switch (item) {
            case "Pizza":
                return 300;
            case "Pasta":
                return 250;
            case "Soup":
                return 150;
            //other menu if needed
            default:
                throw new ItemUnavailableException(item);
                
        }
    }

}
