package com.example.whackamole;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Leaderboard {
    public static class Entry implements Comparable<Entry> {
        public String name;
        public int score;
        public Entry(String name, int score) { this.name = name; this.score = score; }
        public int compareTo(Entry o) { return Integer.compare(o.score, this.score); }
    }

    private static final List<Entry> entries = new ArrayList<>();

    public static void add(String name, int score) {
        entries.add(new Entry(name, score));
        Collections.sort(entries);
    }

    public static List<Entry> getEntries() { return entries; }
}
