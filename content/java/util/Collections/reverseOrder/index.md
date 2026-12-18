---
title: reverseOrder()
compat: java.util.Collections#reverseOrder
---

# reverseOrder()

```java
public static Comparator<T> reverseOrder()
public static Comparator<T> reverseOrder(java.util.Comparator<T> comparator)
```

## 描述

`Collections.reverseOrder` 返回一个比较器：

- `reverseOrder()`：返回**自然顺序的逆序**比较器，对实现 `Comparable` 接口的对象集合，按对象自身 `compareTo` 方法定义的顺序反向比较。
- `reverseOrder(Comparator)`：返回指定比较器顺序的逆序比较器；若传入 `null`，等价于无参重载。

由此可以用一个简洁的写法把 `Comparable` 对象组成的集合或数组按逆序排序：

例如 `a` 是字符串数组时，调用 `Arrays.sort(a, Collections.reverseOrder())` 会按逆字典序（字母表倒序）排序。

返回的比较器可序列化；带参重载要求传入的比较器本身也可序列化（或为 `null`）时，返回的比较器才同样可序列化。

## 参数

<dl class="api-list">
<dt><code>comparator</code></dt>
<dd>其顺序要被返回的比较器反转的比较器；可以是 <code>null</code>，此时按自然顺序的逆序比较。</dd>
</dl>

## 返回值

返回 `Comparator<T>`：无参重载返回施加自然顺序逆序的比较器；带参重载返回施加 `comparator` 顺序逆序的比较器，`comparator` 为 `null` 时等同于无参重载。

## 示例

**自然顺序的逆序**

<!-- doctest java/util/Collections/CollectionsJob012Examples.java#reverseOrder-natural -->
```java
{
    List<String> words = new ArrayList<String>(Arrays.asList("banana", "apple", "cherry"));
    Collections.sort(words, Collections.reverseOrder());
    System.out.println("sorted -> " + words);
// => sorted -> [cherry, banana, apple]
    Integer[] numbers = {3, 1, 2};
    Arrays.sort(numbers, Collections.<Integer>reverseOrder());
    System.out.println("array -> " + Arrays.toString(numbers));
// => array -> [3, 2, 1]
}
```
<!-- /doctest -->

**反转指定比较器**

<!-- doctest java/util/Collections/CollectionsJob012Examples.java#reverseOrder-comparator -->
```java
{
    Comparator<String> byLength = new Comparator<String>() {
        public int compare(String a, String b) {
            return a.length() - b.length();
        }
    };
    List<String> words = new ArrayList<String>(Arrays.asList("pear", "fig", "banana"));
    Collections.sort(words, Collections.reverseOrder(byLength));
    System.out.println("reverse by length -> " + words);
// => reverse by length -> [banana, pear, fig]
    List<String> letters = new ArrayList<String>(Arrays.asList("b", "a", "c"));
    Collections.sort(letters, Collections.reverseOrder((Comparator<String>) null));
    System.out.println("null comparator -> " + letters);
// => null comparator -> [c, b, a]
    Collections.sort(letters, Collections.reverseOrder(Collections.<String>reverseOrder()));
    System.out.println("double reversed -> " + letters);
// => double reversed -> [a, b, c]
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#reverseOrder, java.util.Collections#reverseOrder-Comparator}}

## 参见

- {{Jref java.util.Collections#reverse}}：直接就地反转列表
- {{Jref java.util.Collections#sort}}：按比较器排序列表
- {{Jref java.util.Collections#max}} / {{Jref java.util.Collections#min}}：按顺序找极值
- [`Collections`](../index.md)
