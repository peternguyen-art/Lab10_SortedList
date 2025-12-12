import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class SortedList {
    private final List<String> data;

    public SortedList() {
        this.data = new ArrayList<>();
    }

    public int size() {
        return data.size();
    }

    public String get(int index) {
        return data.get(index);
    }

    public int binarySearchForInsertion(String target){
        int low = 0;
        int high = data.size()-1;

        while(low <= high){
            int mid = (low+high)/2;
            if (Objects.equals(target, data.get(mid))){
                System.out.println(target + " found at " + get(mid));
                return mid;
            }
            else if(target.compareTo(data.get(mid)) < 0){
                low = mid+1;
            }else{
                high = mid-1;
            }
        }
        return low;
    }

    public void add(String newElement){
        if(newElement == null){return;}

        int insertionIndex = binarySearchForInsertion(newElement);
        data.add(insertionIndex, newElement);
    }

    public String search(String target){
        int index = binarySearchForInsertion(target);

        if(index < data.size() && data.get(index).equals(target)){
            return String.format("%s found at %d", target, index);
        }else{
            return String.format("%s not found", target);
        }
    }
}
