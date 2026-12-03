package Decorator;

interface Pizza {
    String getDescription();
    double getCost();
}

    
// concrete component
class MargheritaPizza implements Pizza {
    @Override
    public String getDescription(){
        return "Margherita Pizaa";
    }

    @Override 
    public double getCost(){
        return 200.0;
    }
}

// decorator abstract class
abstract class PizzaDecorator implements Pizza {
    protected Pizza pizza; // Has-A relationship
    
    public PizzaDecorator(Pizza pizza){
        this.pizza = pizza;
    }
}

// concrete decorators
class ExtraCheese extends PizzaDecorator {
    public ExtraCheese(Pizza pizza){
        super(pizza);
    }

    @Override 
    public String getDescription(){
        return pizza.getDescription() + ", Extra Cheese";
    }

    @Override 
    public double getCost(){
        return pizza.getCost() + 40.0;
    }
}

public class Main {
    public static void main(String[] args) {
        Pizza pizza = new ExtraCheese(new MargheritaPizza());
        System.out.println(pizza.getCost());
    }
}
