package Observer;

import java.util.ArrayList;
import java.util.List;

public class ObserverImpl2 implements Observer {
    private List<Integer> history = new ArrayList<Integer>();
    @Override
    public void update(Observable observable) {
        if (observable instanceof ObservableImpl obs) {
            history.add(obs.getState());
            double sum = 0;
            for (int i = 0; i < history.size(); i++) {
                sum += history.get(i);
            }
            System.out.println("********Observable Impl 2********");
            System.out.println("Average state: " + sum / history.size());
        }
    }
}