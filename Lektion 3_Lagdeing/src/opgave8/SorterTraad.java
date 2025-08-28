package opgave8;

import java.util.List;

public class SorterTraad implements Runnable {
    private List<Integer> list;
    private int low;
    private int high;
    private FletteSortering sorter;

    public SorterTraad(List<Integer> list, int low, int high) {
        this.list = list;
        this.low = low;
        this.high = high;
        this.sorter = new FletteSortering();
    }

    @Override
    public void run() {
        sorter.mergesort(list, low, high);
    }
}
