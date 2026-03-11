package org.skypro.skyshop;


public class SearchEngine {
    private Searchable[] elements;
    private int count = 0;

    public SearchEngine(int capacity) {
        this.elements = new Searchable[capacity];
    }

    public void add(Searchable element) {
        if (count < elements.length) {
            elements[count++] = element;
        }
    }

    public Searchable[] search(String query) {
        Searchable[] results = new Searchable[5];
        int found = 0;

        for (int i = 0; i < count; i++) {
            if (elements[i] != null &&
                    elements[i].getSearchTerm().toLowerCase().contains(query.toLowerCase())) {
                results[found++] = elements[i];
                if (found == 5) break;
            }
        }
        return results;
    }

    public Searchable findBest(String search) throws BestResultNotFound {
        Searchable best = null;
        int maxCount = -1;

        for (int i = 0; i < count; i++) {  // ✅ count правильно
            if (elements[i] != null) {
                int occ = countOccurrences(elements[i].getSearchTerm(), search);
                if (occ > maxCount) {
                    maxCount = occ;
                    best = elements[i];
                }
            }
        }

        if (best == null) {
            throw new BestResultNotFound("Объект '" + search + "' не найден");
        }
        return best;
    }

    private int countOccurrences(String text, String substring) {
        if (substring == null || substring.isBlank()) return 0;
        int occurrences = 0;
        int index = 0;

        while ((index = text.indexOf(substring, index)) != -1) {
            occurrences++;
            index += substring.length();
        }
        return occurrences;
    }
}