import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.Random;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.Vector;

public class CollectionsJob012Examples {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("emptyNavigableMap-basic");
        {
            NavigableMap<String, Integer> map = Collections.emptyNavigableMap();
            System.out.println("isEmpty -> " + map.isEmpty() + ", size -> " + map.size());
            System.out.println("get -> " + map.get("a"));
            try {
                map.put("a", 1);
            } catch (UnsupportedOperationException e) {
                System.out.println("put -> " + e.getClass().getSimpleName());
            }
            try {
                map.firstEntry();
            } catch (NoSuchElementException e) {
                System.out.println("firstEntry -> " + e.getClass().getSimpleName());
            }
        }

        section("emptyNavigableSet-basic");
        {
            NavigableSet<String> set = Collections.emptyNavigableSet();
            System.out.println("isEmpty -> " + set.isEmpty() + ", size -> " + set.size());
            System.out.println("contains -> " + set.contains("a"));
            try {
                set.add("a");
            } catch (UnsupportedOperationException e) {
                System.out.println("add -> " + e.getClass().getSimpleName());
            }
            try {
                set.first();
            } catch (NoSuchElementException e) {
                System.out.println("first -> " + e.getClass().getSimpleName());
            }
        }

        section("emptySet-basic");
        {
            Set<String> set = Collections.emptySet();
            System.out.println("isEmpty -> " + set.isEmpty() + ", size -> " + set.size());
            System.out.println("contains -> " + set.contains("a"));
            try {
                set.add("a");
            } catch (UnsupportedOperationException e) {
                System.out.println("add -> " + e.getClass().getSimpleName());
            }
        }

        section("emptySortedMap-basic");
        {
            SortedMap<String, Integer> map = Collections.emptySortedMap();
            System.out.println("isEmpty -> " + map.isEmpty() + ", size -> " + map.size());
            System.out.println("get -> " + map.get("a"));
            try {
                map.put("a", 1);
            } catch (UnsupportedOperationException e) {
                System.out.println("put -> " + e.getClass().getSimpleName());
            }
            try {
                map.firstKey();
            } catch (NoSuchElementException e) {
                System.out.println("firstKey -> " + e.getClass().getSimpleName());
            }
        }

        section("emptySortedSet-basic");
        {
            SortedSet<String> set = Collections.emptySortedSet();
            System.out.println("isEmpty -> " + set.isEmpty() + ", size -> " + set.size());
            System.out.println("contains -> " + set.contains("a"));
            try {
                set.add("a");
            } catch (UnsupportedOperationException e) {
                System.out.println("add -> " + e.getClass().getSimpleName());
            }
            try {
                set.first();
            } catch (NoSuchElementException e) {
                System.out.println("first -> " + e.getClass().getSimpleName());
            }
        }

        section("enumeration-basic");
        {
            List<String> list = Arrays.asList("a", "b", "c");
            Enumeration<String> e = Collections.enumeration(list);
            while (e.hasMoreElements()) {
                System.out.println("next -> " + e.nextElement());
            }
            Enumeration<String> empty = Collections.enumeration(new ArrayList<String>());
            System.out.println("empty.hasMoreElements -> " + empty.hasMoreElements());
        }

        section("fill-basic");
        {
            List<String> list = new ArrayList<String>(Arrays.asList("a", "b", "c"));
            Collections.fill(list, "x");
            System.out.println("filled -> " + list);
            List<String> sub = new ArrayList<String>(Arrays.asList("a", "b", "c", "d"));
            Collections.fill(sub.subList(1, 3), "y");
            System.out.println("sublist filled -> " + sub);
        }

        section("fill-unmodifiable");
        {
            List<String> fixed = Collections.unmodifiableList(new ArrayList<String>(Arrays.asList("a", "b")));
            try {
                Collections.fill(fixed, "x");
            } catch (UnsupportedOperationException e) {
                System.out.println("fill -> " + e.getClass().getSimpleName());
            }
        }

        section("frequency-basic");
        {
            List<String> list = Arrays.asList("a", "b", "a", null, "a", null);
            System.out.println("frequency(a) -> " + Collections.frequency(list, "a"));
            System.out.println("frequency(null) -> " + Collections.frequency(list, null));
            System.out.println("frequency(z) -> " + Collections.frequency(list, "z"));
        }

        section("frequency-null-collection");
        {
            try {
                Collections.frequency(null, "a");
            } catch (NullPointerException e) {
                System.out.println("frequency -> " + e.getClass().getSimpleName());
            }
        }

        section("indexOfSubList-basic");
        {
            List<String> source = Arrays.asList("a", "b", "c", "b", "c", "d");
            List<String> target = Arrays.asList("b", "c");
            System.out.println("first -> " + Collections.indexOfSubList(source, target));
            System.out.println("missing -> " + Collections.indexOfSubList(source, Arrays.asList("c", "b")));
            System.out.println("target longer -> " + Collections.indexOfSubList(source, Arrays.asList("a", "b", "c", "b", "c", "d", "e")));
            System.out.println("empty target -> " + Collections.indexOfSubList(source, Collections.<String>emptyList()));
        }

        section("lastIndexOfSubList-basic");
        {
            List<String> source = Arrays.asList("a", "b", "c", "b", "c", "d");
            List<String> target = Arrays.asList("b", "c");
            System.out.println("last -> " + Collections.lastIndexOfSubList(source, target));
            System.out.println("missing -> " + Collections.lastIndexOfSubList(source, Arrays.asList("c", "b")));
            System.out.println("target longer -> " + Collections.lastIndexOfSubList(source, Arrays.asList("a", "b", "c", "b", "c", "d", "e")));
            System.out.println("empty target -> " + Collections.lastIndexOfSubList(source, Collections.<String>emptyList()));
        }

        section("list-basic");
        {
            Vector<String> vector = new Vector<String>(Arrays.asList("a", "b", "c"));
            ArrayList<String> list = Collections.list(vector.elements());
            System.out.println("list -> " + list + ", class -> " + list.getClass().getSimpleName());
            ArrayList<String> empty = Collections.list(Collections.<String>emptyEnumeration());
            System.out.println("empty -> " + empty);
        }

        section("max-natural");
        {
            List<Integer> numbers = Arrays.asList(3, 1, 4, 1, 5);
            System.out.println("max -> " + Collections.max(numbers));
            try {
                Collections.max(Collections.<Integer>emptyList());
            } catch (NoSuchElementException e) {
                System.out.println("max(empty) -> " + e.getClass().getSimpleName());
            }
        }

        section("max-comparator");
        {
            List<String> words = Arrays.asList("pear", "fig", "banana");
            Comparator<String> byLength = new Comparator<String>() {
                public int compare(String a, String b) {
                    return a.length() - b.length();
                }
            };
            System.out.println("max by length -> " + Collections.max(words, byLength));
            System.out.println("null comparator -> " + Collections.max(Arrays.asList("b", "c", "a"), null));
        }

        section("min-natural");
        {
            List<Integer> numbers = Arrays.asList(3, 1, 4, 1, 5);
            System.out.println("min -> " + Collections.min(numbers));
            try {
                Collections.min(Collections.<Integer>emptyList());
            } catch (NoSuchElementException e) {
                System.out.println("min(empty) -> " + e.getClass().getSimpleName());
            }
        }

        section("min-comparator");
        {
            List<String> words = Arrays.asList("pear", "fig", "banana");
            Comparator<String> byLength = new Comparator<String>() {
                public int compare(String a, String b) {
                    return a.length() - b.length();
                }
            };
            System.out.println("min by length -> " + Collections.min(words, byLength));
            System.out.println("null comparator -> " + Collections.min(Arrays.asList("b", "c", "a"), null));
        }

        section("nCopies-basic");
        {
            List<String> copies = Collections.nCopies(3, "x");
            System.out.println("copies -> " + copies + ", size -> " + copies.size());
            System.out.println("get(1) -> " + copies.get(1));
            List<String> grown = new ArrayList<String>(Arrays.asList("start"));
            grown.addAll(Collections.nCopies(2, "y"));
            System.out.println("grown -> " + grown);
            System.out.println("n=0 -> " + Collections.nCopies(0, "x"));
            try {
                copies.add("z");
            } catch (UnsupportedOperationException e) {
                System.out.println("add -> " + e.getClass().getSimpleName());
            }
            try {
                Collections.nCopies(-1, "x");
            } catch (IllegalArgumentException e) {
                System.out.println("n=-1 -> " + e.getClass().getSimpleName());
            }
        }

        section("newSetFromMap-basic");
        {
            Map<String, Boolean> backing = new LinkedHashMap<String, Boolean>();
            Set<String> set = Collections.newSetFromMap(backing);
            System.out.println("add a -> " + set.add("a"));
            System.out.println("add a again -> " + set.add("a"));
            set.add("b");
            System.out.println("set -> " + set + ", size -> " + set.size());
            System.out.println("backing map -> " + backing);
            System.out.println("remove a -> " + set.remove("a") + ", contains a -> " + set.contains("a"));
        }

        section("newSetFromMap-nonempty");
        {
            Map<String, Boolean> backing = new HashMap<String, Boolean>();
            backing.put("x", Boolean.TRUE);
            try {
                Collections.newSetFromMap(backing);
            } catch (IllegalArgumentException e) {
                System.out.println("non-empty map -> " + e.getClass().getSimpleName());
            }
        }

        section("replaceAll-basic");
        {
            List<String> list = new ArrayList<String>(Arrays.asList("a", "b", "a", "c"));
            boolean changed = Collections.replaceAll(list, "a", "x");
            System.out.println("changed -> " + changed + ", list -> " + list);
            System.out.println("no match -> " + Collections.replaceAll(list, "z", "y"));
            List<String> withNull = new ArrayList<String>(Arrays.asList("a", null, "a"));
            System.out.println("null replaced -> " + Collections.replaceAll(withNull, null, "n") + ", list -> " + withNull);
        }

        section("replaceAll-unmodifiable");
        {
            List<String> fixed = Collections.unmodifiableList(new ArrayList<String>(Arrays.asList("a", "b")));
            try {
                Collections.replaceAll(fixed, "a", "x");
            } catch (UnsupportedOperationException e) {
                System.out.println("replaceAll -> " + e.getClass().getSimpleName());
            }
        }

        section("reverse-basic");
        {
            List<Integer> list = new ArrayList<Integer>(Arrays.asList(1, 2, 3, 4));
            Collections.reverse(list);
            System.out.println("reversed -> " + list);
            List<Integer> odd = new ArrayList<Integer>(Arrays.asList(1, 2, 3));
            Collections.reverse(odd);
            System.out.println("odd reversed -> " + odd);
        }

        section("reverse-unmodifiable");
        {
            List<String> fixed = Collections.unmodifiableList(new ArrayList<String>(Arrays.asList("a", "b")));
            try {
                Collections.reverse(fixed);
            } catch (UnsupportedOperationException e) {
                System.out.println("reverse -> " + e.getClass().getSimpleName());
            }
        }

        section("reverseOrder-natural");
        {
            List<String> words = new ArrayList<String>(Arrays.asList("banana", "apple", "cherry"));
            Collections.sort(words, Collections.reverseOrder());
            System.out.println("sorted -> " + words);
            Integer[] numbers = {3, 1, 2};
            Arrays.sort(numbers, Collections.<Integer>reverseOrder());
            System.out.println("array -> " + Arrays.toString(numbers));
        }

        section("reverseOrder-comparator");
        {
            Comparator<String> byLength = new Comparator<String>() {
                public int compare(String a, String b) {
                    return a.length() - b.length();
                }
            };
            List<String> words = new ArrayList<String>(Arrays.asList("pear", "fig", "banana"));
            Collections.sort(words, Collections.reverseOrder(byLength));
            System.out.println("reverse by length -> " + words);
            List<String> letters = new ArrayList<String>(Arrays.asList("b", "a", "c"));
            Collections.sort(letters, Collections.reverseOrder((Comparator<String>) null));
            System.out.println("null comparator -> " + letters);
            Collections.sort(letters, Collections.reverseOrder(Collections.<String>reverseOrder()));
            System.out.println("double reversed -> " + letters);
        }

        section("rotate-basic");
        {
            List<String> list = new ArrayList<String>(Arrays.asList("t", "a", "n", "k", "s"));
            Collections.rotate(list, 1);
            System.out.println("rotate 1 -> " + list);
            Collections.rotate(list, 4);
            System.out.println("rotate 4 -> " + list);
            Collections.rotate(list, 0);
            System.out.println("rotate 0 -> " + list);
        }

        section("rotate-sublist");
        {
            List<String> list = new ArrayList<String>(Arrays.asList("a", "b", "c", "d", "e"));
            Collections.rotate(list.subList(1, 4), -1);
            System.out.println("moved b -> " + list);
            List<String> unmodifiable = Collections.unmodifiableList(list);
            try {
                Collections.rotate(unmodifiable, 1);
            } catch (UnsupportedOperationException e) {
                System.out.println("unmodifiable -> " + e.getClass().getSimpleName());
            }
        }

        section("shuffle-basic");
        {
            List<Integer> list = new ArrayList<Integer>(Arrays.asList(1, 2, 3, 4, 5));
            Collections.shuffle(list, new Random(42));
            System.out.println("shuffled -> " + list + ", size -> " + list.size());
            List<Integer> sorted = new ArrayList<Integer>(list);
            Collections.sort(sorted);
            System.out.println("same elements -> " + sorted);
        }

        section("shuffle-unmodifiable");
        {
            List<String> fixed = Collections.unmodifiableList(new ArrayList<String>(Arrays.asList("a", "b")));
            try {
                Collections.shuffle(fixed, new Random(1));
            } catch (UnsupportedOperationException e) {
                System.out.println("shuffle -> " + e.getClass().getSimpleName());
            }
        }

        section("singleton-basic");
        {
            Set<String> set = Collections.singleton("only");
            System.out.println("set -> " + set + ", size -> " + set.size());
            System.out.println("contains only -> " + set.contains("only") + ", contains other -> " + set.contains("other"));
            try {
                set.add("another");
            } catch (UnsupportedOperationException e) {
                System.out.println("add -> " + e.getClass().getSimpleName());
            }
        }

        section("singletonList-basic");
        {
            List<String> list = Collections.singletonList("only");
            System.out.println("list -> " + list + ", get(0) -> " + list.get(0));
            try {
                list.add("another");
            } catch (UnsupportedOperationException e) {
                System.out.println("add -> " + e.getClass().getSimpleName());
            }
            List<String> withNull = Collections.singletonList(null);
            System.out.println("null element -> size " + withNull.size() + ", get(0) " + withNull.get(0));
        }
    }
}
