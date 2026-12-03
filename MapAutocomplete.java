import java.util.HashMap;
import java.util.TreeMap;

public class MapAutocomplete{
    
    private HashMap<String, Integer> words;

    /**
     * CONSTRUCTOR
     */
    public MapAutocomplete(){
        words = new HashMap<String, Integer>();
    }

    /**
     * GETTING words
     * @return HashMap<String, Integer> words
     */
    public HashMap<String, Integer> getWords(){
        return this.words;
    }


    /**
     * adds a word to the hash map and gives a frequency of 1 if it is not already in the hash map
     * If the word already exist in the hash map, the frequency increases by 1
     * @param word word that gets added to the hash map
     */
    public void addWord(String word){
        if(!containsWord(word)){
            getWords().put(word, 1);
        }
        else{words.replace(word, getFrequency(word)+1);}
    }//end addWork(String)


    /**
     * Return the frequency of a valid word, or 0 if it is absent.
     * @param word word that is getting its frequency checked
     * @return the frequency of the word, or 0 is non-existent in the hash map
     */
    public int getFrequency(String word){
        if(containsWord(word))return getWords().get(word);
        return 0;
    }//end getFrequency(String)


    /**
     * Return whether the valid word is stored.
     * @param word checking to see if the word is storeed in the hash map
     * @return true is the word exists in the hash map, else false
     */
    public boolean containsWord(String word){
        for (String i : words.keySet()){
            if(i.equals(word)){
                return true;
            }
        }
        return false;
    }//end containsWord(String)



    
    /**
     * Return up to limit matches, ranked by frequency and then 
     * alphabetically. Return an empty list when no words match.
     * @param prefix prefix to match words to
     * @param limit max num of matches to return
     * @return list of matched words, unless number of total matched is 0, then return an empty list
     */
    public String autocomplete(String prefix, int limit){

        //System.out.println("WORDS: "+this.words);

        String retVal = "";
        HashMap<String, Integer> temp = new HashMap<>();
        int max = 0;
        String maxVal = "";

        //adds words that start with the prefix to a temp hashmap
        for (String i : words.keySet()){
            if(i.substring(0,prefix.length()).equals(prefix)){
                temp.put(i, getFrequency(i));
            }
        }
        //System.out.println("TEMP: "+temp);

        //from geeks for geeks (just lines 90-94)
        // TreeMap to store values of HashMap
        TreeMap<String, Integer> sorted = new TreeMap<>();

        // Copy all data from hashMap into TreeMap
        sorted.putAll(temp);

        //adds the values with the highest frequency to reVal to be returned
            for(String i : sorted.keySet()){
                if(limit>0){
                    retVal = retVal+""+i+" ("+getFrequency(i)+") ";
                    limit--;
                }
            }
        

        if(retVal.equals(""))return "Empty List";
        return retVal;

    }//end autocomplete(String, int)


    /**
     * If the word exists, increment its frequency and return true. If absent, 
     * return false without inserting it.
     * @param word word getting it's frequency increased by 1
     * @return return false if the word does not exist, else return true
     */
    public boolean selectWord(String word){
        if(!containsWord(word)) return false;
        for (String i : words.keySet()){
            if(i.equals(word)){
                words.replace(word, getFrequency(word)+1);
            }
        }
        return true;
    }//end SelectWord(String)


    /**
     * Return the number of distinct words, not the sum of their frequencies.
     * @return the size of the hash map
     */
    public int size(){
        return getWords().size();
    }//end size()

}
