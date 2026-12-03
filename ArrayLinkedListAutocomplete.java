import java.util.HashMap;
import java.util.TreeMap;

public class ArrayLinkedListAutocomplete {
    
    private static class Node {
        String word;
        int frequency;
        Node next;

        Node(String word) {
            this.word = word;
            this.next = null;
            this.frequency = 1;
        }
    }

    private final Node[] buckets;

    /**
     * CONSTRUCTOR
     */
    public ArrayLinkedListAutocomplete(){
        this.buckets = new Node[26];
    }


    /**
     * GETTING buckets
     * @return HashMap<String, Integer> words
     */
    public Node[] getWords(){
        return this.buckets;
    }


    
    /**
     * addWord
     * adds a word to the linked list and gives a frequency of 1 if it is not already in the linked list
     * If the word already exist in the linked list, the frequency increases by 1
     * @param word word that gets added to the linked list
     */
    public void addWord(String word){

        int ascii = (int)(word.charAt(0))-97;
        /*System.out.println(" ");
        System.out.println("test----"+word);
        System.out.println("ASCII   "+ascii);*/

        if(buckets[ascii]!=null && containsWord(word)){
            //increase frequency
            Node last = buckets[ascii];
            while (!last.word.equals(word)){
                last = last.next;
            }
            last.frequency++;
        }
        else{
            Node last = buckets[ascii];
            if (buckets[ascii] == null) {
                buckets[ascii]=new Node(word);
            }

            else{
                while (last.next != null){
                    last = last.next;
                }
                last.next = new Node(word);
                /*System.out.println(last.word);
                System.out.println("WORDS: "+word);
                System.out.println(" ");*/
            }
            
        }
        //buckets[ascii]=new Node(word);
        //System.out.println(buckets[ascii].word);

        //print buckets
        /*for(int x=0; x<buckets.length; x++){
            System.out.println("Values at x="+x+" : ");
            Node last = buckets[x];
            while (last != null){
                System.out.println(last.word+"  Freq. = "+last.frequency);
                last = last.next;
            }
            
        }*/
        
        
    }//end addWork(String)


    /**
     * Return the frequency of a valid word, or 0 if it is absent.
     * @param word word that is getting its frequency checked
     * @return the frequency of the word, or 0 is non-existent in the linked list
     */
    public int getFrequency(String word){
        int ascii = (int)(word.charAt(0))-97;
        Node last = buckets[ascii];
            while (last!=null){
                if(last.word.equals(word))return last.frequency;
                last = last.next;
            }
            return 0;
    }//end getFrequency(String)


    /**
     * Return whether the valid word is stored.
     * @param word checking to see if the word is storeed in the linked list
     * @return true is the word exists in the linked list, else false
     */
    public boolean containsWord(String word){
        int ascii = (int)(word.charAt(0))-97;
        Node last = buckets[ascii];
            while (last!=null && last.next!=null){
                if(last.word.equals(word)) return true;
                last = last.next;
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

        //print buckets
        /*for(int x=0; x<buckets.length; x++){
            System.out.println("Values at x="+x+" : ");
            Node last = buckets[x];
            while (last != null){
                System.out.println(last.word+"  Freq. = "+last.frequency);
                last = last.next;
            }
            
        }*/

        //adds words that start with the prefix to a temp hashmap
        if(prefix.equals(""))prefix="a";
        int ascii = (int)(prefix.charAt(0))-97;
        Node last = buckets[ascii];
            while (last!=null){
                temp.put(last.word, last.frequency);
                last = last.next;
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
        
        int ascii = (int)(word.charAt(0))-97;
        Node last = buckets[ascii];
        while (last!=null && last.next!=null){
                if(last.word.equals(word)){
                    last.frequency++;
                    return true;
                }
                last = last.next;
            }
        return true;
    }//end selectWord(String)


    /**
     * Return the number of distinct words, not the sum of their frequencies.
     * @return the size of the linked list
     */
    public int size(){
        int size=0;
        for(int x=0; x<buckets.length;x++){
            //count values within each linked list (do not add value if buckets[x]==null)
            if(buckets[x]!=null){
                int counter = 0;
                Node last = buckets[x];
                while (last!=null){
                        counter++;
                        last = last.next;
                    }
                size+=counter;
            }
        }
        return size;
    }//end size()
}
