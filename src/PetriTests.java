public class PetriTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name);
        }
    }

    public static void main(String[] args) {
        Microbe m1 = new Microbe("Bob", "E.coli", 90, 1.5);
        check("normal constructor fields",
                m1.getName().equals("Bob") && m1.getSpecies().equals("E.coli")
                        && m1.getEnergy() == 90 && m1.getSize() == 1.5
                        && m1.getGeneration() == 1 && m1.isAlive());

        Microbe m2 = new Microbe("Neo", "B.subtilis");
        check("two-arg constructor defaults",
                m2.getEnergy() == 50 && m2.getSize() == 1.0
                        && m2.getGeneration() == 1 && m2.isAlive());

        check("metabolism rounds up", m1.metabolism() == 5 && m2.metabolism() == 3);

        Microbe daughter = m1.divide();
        check("divide splits odd/even energy and increments generation",
                daughter != null && m1.getEnergy() == 45
                        && daughter.getEnergy() == 45 && daughter.getGeneration() == 2
                        && daughter.getName().equals("Bob-g2")
                        && daughter.getSpecies().equals("E.coli"));

        Microbe invalid = new Microbe("   ", null, 500, -3.0);
        check("invalid constructor inputs fall back to defaults",
                invalid.getName().equals("microbe") && invalid.getSpecies().equals("unknown")
                        && invalid.getEnergy() == 50 && invalid.getSize() == 1.0);

        check("setName rejects null and blank",
                !invalid.setName(null) && !invalid.setName("  ")
                        && invalid.getName().equals("microbe"));

        check("setSize rejects out of range and NaN",
                !invalid.setSize(0.4) && !invalid.setSize(10.1)
                        && !invalid.setSize(Double.NaN) && invalid.getSize() == 1.0);

        check("setSize accepts boundary 0.5 and 10.0",
                invalid.setSize(0.5) && invalid.getSize() == 0.5
                        && invalid.setSize(10.0) && invalid.getSize() == 10.0);

        Microbe zeroEnergy = new Microbe("Zero", "E.coli", 0, 1.0);
        check("energy 0 stays alive until first live()", zeroEnergy.isAlive());
        zeroEnergy.live();
        check("live() kills energy 0 microbe and rejects eat when dead",
                !zeroEnergy.isAlive() && zeroEnergy.getEnergy() == 0 && !zeroEnergy.eat(20));

        Microbe feeder = new Microbe("Feeder", "E.coli", 90, 1.0);
        check("eat caps at 100 without overflow",
                feeder.eat(Integer.MAX_VALUE) && feeder.getEnergy() == 100
                        && !feeder.eat(0) && !feeder.eat(-10));

        Microbe b80 = new Microbe("Div80", "E.coli", 80, 1.0);
        Microbe b79 = new Microbe("Div79", "E.coli", 79, 1.0);
        check("canDivide boundary at 80 vs 79", b80.canDivide() && !b79.canDivide());

        PetriDish badDish = new PetriDish("", 0);
        check("invalid dish label and capacity defaults",
                badDish.getLabel().equals("dish") && badDish.getCapacity() == 10
                        && !badDish.add(null) && badDish.get(0) == null);

        PetriDish dish = new PetriDish("Lab", 2);
        Microbe parent = new Microbe("Parent", "E.coli", 85, 1.0);
        Microbe weak = new Microbe("Weak", "E.coli", 2, 1.0);
        dish.add(parent);
        dish.add(weak);
        int added = dish.tick();
        check("full dish loses daughter while parent keeps half energy",
                added == 0 && dish.getCount() == 2 && parent.getEnergy() == 41
                        && !weak.isAlive() && dish.getTickNumber() == 1);

        int removed = dish.removeDead();
        check("removeDead shifts living left and clears tail",
                removed == 1 && dish.getCount() == 1 && dish.get(0) == parent
                        && dish.get(1) == null && dish.strongest() == parent
                        && dish.averageEnergy() == 41.0);

        System.out.println("Passed: " + passed + ", Failed: " + failed);
    }
}
