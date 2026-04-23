package events.strategy;

public class Context {
  
  private Strategy strategy;


  public void executeStrategy(){
    strategy.execute();
  }

  public void setStrategy(Strategy strategy){
    this.strategy = strategy;
  }


}
