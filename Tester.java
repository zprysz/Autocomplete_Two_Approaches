
public class Tester {
    public static void main(String[] args) {

        int allTestsPassCounter = 0;

        MapAutocomplete mapAuto = new MapAutocomplete();

        System.out.println("Array Linked Lists Autocompleter *******************************");

        //ADD apple, app, application, app, apple, app, banana, band, banana, bat
        mapAuto.addWord("apple");
        mapAuto.addWord("app");
        mapAuto.addWord("application");
        mapAuto.addWord("app");
        mapAuto.addWord("apple");
        mapAuto.addWord("app");
        mapAuto.addWord("banana");
        mapAuto.addWord("band");
        mapAuto.addWord("banana");
        mapAuto.addWord("bat");

        System.out.println("TEST 1 ------------- Autocomplete Method");
        System.out.println("");

        int test1PassCount = 0;

        System.out.println("Method: autocomplete(\"ap\", 3);");
        System.out.println("Expected: app (3) apple (2) application (1)");
        System.out.println("Result: "+mapAuto.autocomplete("ap", 3)); // Expected Output : app (3), apple (2), application (1)
        if(mapAuto.autocomplete("ap", 3).equals("app (3) apple (2) application (1) "))test1PassCount++;
        
        System.out.println("");

        System.out.println("Method: autocomplete(\"ba\", 2);");
        System.out.println("Expected: banana (2) band (1)");
        System.out.println("Result: "+mapAuto.autocomplete("ba", 2)); // Expected Output : banana (2), band (1)
        if(mapAuto.autocomplete("ba", 2).equals("banana (2) band (1) "))test1PassCount++;

        System.out.println("");

        System.out.println("Method: autocomplete(\"zzz\", 5);");
        System.out.println("Expected: Empty List");
        System.out.println("Result: "+mapAuto.autocomplete("zzz", 5)); // Expected Output : Empty list
        if(mapAuto.autocomplete("zzz", 5).equals("Empty List"))test1PassCount++;

        System.out.println("");

        System.out.println("Method: autocomplete(\"\", 2);");
        System.out.println("Expected: app (3) apple (2)");
        System.out.println("Result: "+mapAuto.autocomplete("", 2)); // Expected Output : app (3), apple (2)
        if(mapAuto.autocomplete("", 2).equals("app (3) apple (2) "))test1PassCount++;
        
        System.out.println("");

        if(test1PassCount==4){
            System.out.println("TEST 1 PASSED");
            allTestsPassCounter++;
        }
        else System.out.println("TEST 1 FAILED");
        System.out.println("");
        System.out.println("");


        System.out.println("TEST 2 ------------- Get Frequency Method");
        System.out.println("");

        System.out.println("Method: getFrequency(\"app\");");
        System.out.println("Expected: 3");
        System.out.println("Result: "+mapAuto.getFrequency("app")); // Expected Output : 3

        System.out.println("");


        if(mapAuto.getFrequency("app")==3){
            System.out.println("TEST 2 PASSED");
            allTestsPassCounter++;
        }
        else System.out.println("TEST 2 FAILED");
        System.out.println("");
        System.out.println("");

        System.out.println("TEST 3 ------------- Select Word Method");
        System.out.println("");

        int test3PassCounter = 0;

        System.out.println("Method: selectWord(\"apple\");");
        System.out.println("Expected: True");
        System.out.println("Result: "+mapAuto.selectWord("apple")); // Expected Output : true; apple becomes 3; app still precedes apple on a tie
        if(mapAuto.selectWord("apple"))test3PassCounter++;

        System.out.println("");

        System.out.println("Method: selectWord(\"apricot\");");
        System.out.println("Expected: False");
        System.out.println("Result: "+mapAuto.selectWord("apricot")); // Expected Output : false; size remains 6
        if(!mapAuto.selectWord("apricot"))test3PassCounter++;

        System.out.println("");

        if(test3PassCounter==2){
            System.out.println("TEST 3 PASSED");
            allTestsPassCounter++;
        }
        else System.out.println("TEST 3 FAILED");
        System.out.println("");
        System.out.println("");


        System.out.println("");





        ArrayLinkedListAutocomplete listAuto = new ArrayLinkedListAutocomplete();


        System.out.println("Array Linked Lists Autocompleter *******************************");

        //ADD apple, app, application, app, apple, app, banana, band, banana, bat
        listAuto.addWord("apple");
        listAuto.addWord("app");
        listAuto.addWord("application");
        listAuto.addWord("app");
        listAuto.addWord("apple");
        listAuto.addWord("app");
        listAuto.addWord("banana");
        listAuto.addWord("band");
        listAuto.addWord("banana");
        listAuto.addWord("bat");


        System.out.println("TEST 1 ------------- Autocomplete Method");
        test1PassCount = 0;

        System.out.println("");

        System.out.println("Method: autocomplete(\"ap\", 3);");
        System.out.println("Expected: app (3) apple (2) application (1)");
        System.out.println("Result: "+listAuto.autocomplete("ap", 3)); // Expected Output : app (3), apple (2), application (1)
        if(listAuto.autocomplete("ap", 3).equals("app (3) apple (2) application (1) "))test1PassCount++;
        
        System.out.println("");

        System.out.println("Method: autocomplete(\"ba\", 2);");
        System.out.println("Expected: banana (2) band (1)");
        System.out.println("Result: "+listAuto.autocomplete("ba", 2)); // Expected Output : banana (2), band (1)
        if(listAuto.autocomplete("ba", 2).equals("banana (2) band (1) "))test1PassCount++;

        System.out.println("");

        System.out.println("Method: autocomplete(\"zzz\", 5);");
        System.out.println("Expected: Empty List");
        System.out.println("Result: "+listAuto.autocomplete("zzz", 5)); // Expected Output : Empty list
        if(listAuto.autocomplete("zzz", 5).equals("Empty List"))test1PassCount++;

        System.out.println("");
        
        System.out.println("Method: autocomplete(\"\", 2);");
        System.out.println("Expected: app (3) apple (2)");
        System.out.println("Result: "+listAuto.autocomplete("", 2)); // Expected Output : app (3), apple (2)
        if(listAuto.autocomplete("", 2).equals("app (3) apple (2) "))test1PassCount++;
        
        System.out.println("");

        if(test1PassCount==4){
            System.out.println("TEST 1 PASSED"); 
            allTestsPassCounter++;
        }
        else System.out.println("TEST 1 FAILED");
        System.out.println("");
        System.out.println("");



        System.out.println("TEST 2 ------------- Get Frequency Method");
        System.out.println("");

        System.out.println("Method: getFrequency(\"app\");");
        System.out.println("Expected: 3");
        System.out.println("Result: "+listAuto.getFrequency("app")); // Expected Output : 3

        System.out.println("");

        if(listAuto.getFrequency("app")==3){
            System.out.println("TEST 2 PASSED");
            allTestsPassCounter++;
        }
        else System.out.println("TEST 2 FAILED");
        System.out.println("");
        System.out.println("");

        System.out.println("TEST 3 ------------- Select Word Method");
        System.out.println("");

        test3PassCounter = 0;

        System.out.println("Method: selectWord(\"apple\");");
        System.out.println("Expected: True");
        System.out.println("Result: "+listAuto.selectWord("apple")); // Expected Output : true; apple becomes 3; app still precedes apple on a tie
        if(listAuto.selectWord("apple"))test3PassCounter++;

        System.out.println("");

        System.out.println("Method: selectWord(\"apricot\");");
        System.out.println("Expected: False");
        System.out.println("Result: "+listAuto.selectWord("apricot")); // Expected Output : false; size remains 6
        if(!listAuto.selectWord("apricot"))test3PassCounter++;

        System.out.println("");

        if(test3PassCounter==2){
            System.out.println("TEST 3 PASSED");
            allTestsPassCounter++;
        }
        else System.out.println("TEST 3 FAILED");
        System.out.println("");

        System.out.println("");




        //count total number of passed tests
        System.out.println(allTestsPassCounter+"/6 TESTS PASSED");
    }
}
