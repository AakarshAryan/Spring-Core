package jsp.sprincore.reference_variable;

public class Car {
	private Engine engine;
	 void start() {
		engine.run();
		System.out.println("Car is Starting.....");
		System.out.println("Engine address:"+engine);
	}
	public Engine getEngine() {
		return engine;
	}
	public void setEngine(Engine engine) {
		this.engine = engine;
	}
}
