import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Test3 {


    public static void main(String[] args) {


        //Problem Statement :
        //Arrange the words in increasing order of number of characters in words.
        //Whenever there are multiple words with same number of characters, then they should be alphabetically sorted.
        //All words are small case. There will be no numbers. Words will be separated by space.
        //input: laptop mobile and desktop are not exempt
        //output: and are not exempt laptop mobile desktop
        String inputStr = "laptop mobile and desktop are not exempt";
        List<String> inputList = Arrays.asList(inputStr.split(" "));

        Map<Integer, List<String>> groupedMap = inputList.stream().collect(Collectors.groupingBy(String::length, Collectors.toList()));

        List<String> sortedList = groupedMap.values().stream().flatMap(l -> l.stream().sorted()).toList();
        System.out.println(sortedList);
    }
}
