public class AirCondition {
    private boolean isOn = false;
    private int temperature = 24;

    public boolean turnOn() {
        return isOn = true;
    }
    public boolean trueoff(){
        return isOn = false;
    }
    public int increaseTemperature() {
        if (temperature < 30) {
            return temperature = temperature + 1;
        }
        return 0;
    }
    public int decreaseTemperature(){
        if(temperature > 16){
            return temperature = temperature - 1;
        }
        return 0;
    }

}
