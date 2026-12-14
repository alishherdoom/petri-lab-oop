public class Main {
    public static void main(String[] args) {
        Microbe invalid = new Microbe("", "E.coli", 500, -3);
        System.out.println("Invalid input -> " + invalid);

        PetriDish dish = new PetriDish("Dish A", 12);
        dish.add(new Microbe("Alisher", "E.coli", 70, 1.0));
        dish.add(new Microbe("Aimax", "E.coli", 75, 1.5));
        dish.add(new Microbe("Jester", "B.subtilis", 25, 8.0));
        dish.add(new Microbe("Lolly", "E.coli", 60, 0.5));
        dish.add(new Microbe("Barsic", "B.subtilis", 65, 2.0));
        dish.add(invalid);

        dish.printReport();

        for (int t = 1; t <= 8; t++) {
            if (t <= 2) {
                dish.feedAll(20);
            }
            dish.tick();
            dish.printReport();
            dish.removeDead();
        }

        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}
