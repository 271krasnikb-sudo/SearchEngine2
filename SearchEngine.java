import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/** STUDENT WORK: build and query an inverted index using Maps and Sets. */
public class SearchEngine {
    // Maps a word to the document filenames that contain that word.
    private final Map<String, Set<String>> index = new HashMap<>();

    // Maps a document filename to its unique words; useful for removing/replacing documents.
    // A document with no searchable words still belongs in this map.
    private final Map<String, Set<String>> documentWords = new HashMap<>();

    /**
     * TODO 1 (5 pts): Add or REPLACE one document in the inverted index.
     * - Use TextTokenizer.uniqueWords(text) (tokenization is provided).
     * - Record the document's terms in documentWords.
     * - For each unique term, store filename i
     * n index.get(term).
     * - When replacing an existing filename, first remove its OLD terms.
     * - Empty documents still count as indexed documents.
     */
    public void indexDocument(String filename, String text) 
    {
        Set<String> oldWords = documentWords.get(filename);
        if(oldWords != null)
        {
            for(String word : oldWords)
            {
                Set<String> filenames = index.get(word);
                filenames.remove(filename);
                if(filenames.isEmpty())
                {
                    index.remove(word);
                }
            }
        }
        Set<String> newWords = TextTokenizer.uniqueWords(text);
        documentWords.put(filename,newWords);
        for(String word : newWords)
        {
            Set<String> filenames = index.get(word);
            if(filenames == null)
            {
                filenames = new HashSet<>();
            }
            index.put(word, filenames);
            filenames.add(filename);
        }
        

       
        
    }

    /**
     * TODO 2 (2 pts): Return filenames containing ONE search word.
     * Normalization must match indexing: TextTokenizer.uniqueWords(query).
     * If the query has zero terms or MORE THAN ONE distinct term, return empty.
     * Never return an internal mutable Set directly; make a defensive copy.
     */
    public Set<String> searchWord(String query) 
    {
        Set<String> normal = TextTokenizer.uniqueWords(query);
        if(normal.size() != 1)
        {
            return new TreeSet<>();
        }
        String word = normal.iterator().next();
        Set<String> filenames = index.get(word);
        if(filenames == null)
        {
            return new TreeSet<>();
        }
        return new TreeSet<>(filenames);



    }

    /**
     * TODO 3 (3 pts): Return documents containing EVERY distinct query word.
     * This is set INTERSECTION (AND). No searchable words -> empty result.
     * Do not modify any Set held inside index.
     */
    public Set<String> searchAllWords(String query) {
        Set<String> normal = TextTokenizer.uniqueWords(query);
        if (normal.isEmpty()) {
            return new TreeSet<>();
        }

        Set<String> result = null;
        for (String word : normal) {
            Set<String> filenames = index.get(word);
            if (filenames == null) {
                return new TreeSet<>();
            }
            if (result == null) {
                result = new TreeSet<>(filenames);
            } else {
                //method from oracle
                result.retainAll(filenames);
            }
        }
        return result;
    }

    /**
     * TODO 4 (2 pts): Return documents containing AT LEAST ONE query word.
     * This is set UNION (OR). No searchable words -> empty result.
     */
    public Set<String> searchAnyWords(String query) {
       Set<String> normal = TextTokenizer.uniqueWords(query);
        if (normal.isEmpty()) {
            return new TreeSet<>();
        }

        Set<String> result = new TreeSet<>();
        for (String word : normal) {
            Set<String> filenames = index.get(word);
            if (filenames != null) {
                //method from oracle
                result.addAll(filenames);
            }
        }
        return result;
    }

    /**
     * TODO 5 (3 pts): Remove a document from both maps.
     * Return false if filename was never indexed. Otherwise, remove it from
     * each word's posting set; delete empty word entries from index; return true.
     * This must also work for documents with no searchable words.
     */
    public boolean removeDocument(String filename) {
        Set<String> words = documentWords.remove(filename);
        if(words == null){
        return false;
        }
        for(String word : words){
            Set<String> filenames = index.get(word);
            filenames.remove(filename);
            if(filenames.isEmpty())
            {
                index.remove(word);
            }
        }
        return true;
    } 
    //EXTENSION 3: searching with booleans(EX: Tree AND Dog AND Cat and NOT Cow)
    public Set<String> searchWithNot(String query)
    {
        String contain = "";
        String remove = "";
        boolean not = false;
        for(String part : query.split(" +"))
        {
            if(part.equals("NOT"))
            {
                not = true;
            }
            else if(not)
            {
                remove += part + " ";
            }
            else if(!part.equals("AND"))
            {
                contain += part + " ";
            }
            
        }
        Set<String> start = searchAllWords(contain);
        Set<String> getRid = searchAnyWords(remove);
        start.removeAll(getRid);
        return start;
    }
    


    // PROVIDED: Accessors for the console menu and for checking your results.
    public int documentCount() { return documentWords.size(); }
    public int vocabularySize() { return index.size(); }
    public Set<String> documentNames() { return new TreeSet<>(documentWords.keySet()); }
}
