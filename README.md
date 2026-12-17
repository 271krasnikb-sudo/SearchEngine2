# Mini Search Engine - Semester Project

**Student(s): Simon Mann, Ben Krasnik  
**Partner contributions:** 
Simon Mann: Completed ToDo Methods 1 and 2 
Ben Krasnik: Completed toDO Methods 3, 4, and 5. 
BOTH: We both met on Wednesday to finish the meaningful extension, finish the readMe Section, and add comments to code. 

## Project overview
[Briefly explain the inverted index and why you used Map + Set.]
The program is a mini version of a search engine built with an inverted index. The inverted index uses the words as keys, and the filenames as values. This makes it easy to look up which files have certain words in them. We used a hashmap to create the inverted index with the words as the keys, and the set of filenames that contain the word as the values. We used a Set for the filenames because each file should only be listed once even though the words(keys) can appear multiple times. This also allowed us to use methods that we learned from oracle such as retainAll, addAll, and removeAll.
## Running the program
From the folder containing the .java files:

```sh
javac *.java
java SearchMain
```

Optional document folder: `java SearchMain path/to/folder` (expects `.txt` files).

## Core functionality
Index Document: if a document is already in the inverted index, it looks up it's old terms and removes the document from each of those terms sets of filenames. It then deletes any terms with no documents left. Then, it adds the new filename to each term's set in the index, and creates a new set for any word that isn't there yet. 


Single word lookup- If the query has more than one word, it will return am empty set result. Otherwise it will return a set of the filenames that contain the parameter word called.

searchAllWords - Starts by getting a copy of the filenames for the first word. Then it gets the other words filenames and modifies the set with the retainAll method call of the intersection of the sets of filenames.

Any/Or: Starts by getting a copy of the filenames for the first word. Then it gets the other words filenames and modifies the set with the addAll method call of the union of both sets of filenames.

Removal: removes the filename from the document of words Map. If the filename wasn't there, it returns false. Otherwise it removes the filename from each word's set of filenames, and then deletes any word whose filenames are now empty, and returns true.
## Extension (required)
SearchWithNot() - the method iterates the query split by spaces and then sorts each word in it into a string of words to be added, and ones to be removed. It then calls searchAllWords for all of the desired words and calls searchAnyWords for the words that we do not want. Then is uses removeAll to get rid of all filenames that contain the non-desired words from the set of filenames with the desired words. It only works if you use all capitals for the booleans in order to distinguish the boolean call from a call with the word and from a filename.

## Testing
/*
(Test, method, result/value)
("SECURITY!", searchWord, [02_network_security.txt, 09_cyber_incident.txt])
("dinosaur", searchWord, [])
("network security", searchAllWords, [02_network_security.txt, 09_cyber_incident.txt])
("security dinosaur", searchAllWords, [])
("security dinosaur", searchAnyWords, [02_network_security.txt, 09_cyber_incident.txt])
("security AND NOT firewall", searchWithNot, [09_cyber_incident.txt])
("11_empty.txt", removeDocument, true)
("maze" after re-indexing 10_game_design.txt as "Chess is a board game.", searchWord, [04_robotics_club.txt])
("02_network_security.txt", removeDocument, true)
("security" after removing 02_network_security.txt, searchWord, [09_cyber_incident.txt])
*/

## Sources
[List every permitted outside resource with enough information to locate it.]
[Do not use AI-generated code or previously completed projects.]
Oracle Set(Java Platform Se 8): RetainAll, addAll, removeAll method. 
Located in ToDo methods and extension method, cited in actual code.
