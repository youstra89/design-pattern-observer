public class HouseObserverImpl implements Observer {
    @Override
    public void update(int temp, int humidity, int pressure) {
        System.out.println("==================== House ========================");
        if(temp > 30){
            System.out.println("It's hot, open the AC");
        }else {
            System.out.println("It's cool, close the AC");
        }

        if(humidity > 50){
            System.out.println("It's humid, open the AC and close the windows");
        }else {
            System.out.println("It's dry, close the AC and open the windows");
        }
        System.out.println("==================== House ========================");
    }
}
