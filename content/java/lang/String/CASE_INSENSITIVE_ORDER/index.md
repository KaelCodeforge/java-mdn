---
title: CASE_INSENSITIVE_ORDER
compat: java.lang.String#CASE_INSENSITIVE_ORDER
---

# CASE_INSENSITIVE_ORDER

```java
public static final Comparator<String> CASE_INSENSITIVE_ORDER
```

## 描述

`String` 的 **`CASE_INSENSITIVE_ORDER`** 字段是一个**不区分大小写**的 `Comparator<String>`，比较规则等价于 {{Jref java.lang.String#compareToIgnoreCase}}。

**字段值：全 JVM 唯一的那个比较器**

字段的值是一个 `Comparator<String>` 实例，JVM 里只有这一个，可以直接传给排序和有序集合。它无状态，所以线程安全；读取字段不抛异常、也不新建对象。

**`compare(a, b)` 的返回值：只保证符号**

`compare(a, b)` 等价于 `a.compareToIgnoreCase(b)`：逐字符把两边都转成大写（`Character.toUpperCase`）再比码点，因此 `"apple"` 和 `"APPLE"` 比较结果是 `0`。返回值只表达三者的顺序关系——前面为负数、相等为 `0`、后面为正数，**具体数值没有约定**（实现上返回的是码点差值，不要依赖这个值），所以只能判 `> 0` / `== 0` / `< 0`，不能当距离或下标用。

它不考虑 locale，也不忽略重音：`compare("a", "á")` 不是 `0`，要按语言习惯排序用 `java.text.Collator`，见下。

最重要的性质是**与 `equals` 不一致**（inconsistent with equals）：两个字符串 `compare` 为 `0`，`equals` 却可能是 `false`。后果很具体：

- 排序、分组、忽略大小写的去重：正确且高效。
- 当 `TreeMap` / `TreeSet` 的比较器：`"apple"` 和 `"APPLE"` 会被当成**同一个键**，后写入的值覆盖前一个。这通常不是想要的，用之前先想清楚。
- 判断两个字符串是否「相等」：仍然用 {{Jref java.lang.String#equalsIgnoreCase}}，别用 `compare(...) == 0` 代替。

常见用法：`Arrays.sort(words, String.CASE_INSENSITIVE_ORDER)`、`Collections.sort(list, ...)`、`stream.sorted(String.CASE_INSENSITIVE_ORDER)`、`new TreeMap<>(String.CASE_INSENSITIVE_ORDER)`。`Arrays.sort(Object[])` 是稳定排序，`compare` 为 `0` 的元素保留输入顺序。它**不处理 `null`**：`compare(null, "a")` 抛 `NullPointerException`，要让 `null` 排在前面得包一层 `Comparator.nullsFirst(...)`。

和 `Collator` 的取舍：

| | `CASE_INSENSITIVE_ORDER` | `Collator` |
|---|---|---|
| 判定依据 | 逐字符大写后比码点 | 语言相关的排序规则（重音、变音、连字） |
| locale | 无关，行为固定 | 由实例的 locale 决定 |
| 强度可调 | 不能 | `setStrength`：`PRIMARY` 时 `"a"` 与 `"á"` 相等 |
| 速度 | 快，适合大集合 | 慢一些，适合面向用户的排序 |

## 示例

**数组排序**

<!-- doctest java/lang/String/Constructors.java#sort-ignore-case -->
```java
String[] words = { "banana", "Apple", "cherry", "apple" };
java.util.Arrays.sort(words, String.CASE_INSENSITIVE_ORDER);
System.out.println(java.util.Arrays.toString(words));
// => [Apple, apple, banana, cherry]
System.out.println("compare(apple, APPLE) = " + String.CASE_INSENSITIVE_ORDER.compare("apple", "APPLE"));
// => compare(apple, APPLE) = 0
```
<!-- /doctest -->

**用作 TreeMap 的比较器**

<!-- doctest java/lang/String/Constructors.java#tree-map -->
```java
java.util.TreeMap<String, Integer> map = new java.util.TreeMap<>(String.CASE_INSENSITIVE_ORDER);
map.put("apple", 1);
map.put("APPLE", 2);
map.put("Banana", 3);
System.out.println("size = " + map.size());
// => size = 2
System.out.println("内容 = " + map);
// => 内容 = {apple=2, Banana=3}
```
<!-- /doctest -->

**与 Collator 的差别**

`Collator` 调到 `PRIMARY` 会把 `a` 和 `á` 视为相等，`CASE_INSENSITIVE_ORDER` 不会：

<!-- doctest java/lang/String/Constructors.java#collator-vs-ci -->
```java
java.text.Collator collator = java.text.Collator.getInstance(java.util.Locale.ENGLISH);
collator.setStrength(java.text.Collator.PRIMARY);
System.out.println("Collator(PRIMARY) compare(a, á)        = " + collator.compare("a", "\u00E1") + "（视为相等）");
// => Collator(PRIMARY) compare(a, á)        = 0（视为相等）
System.out.println("CASE_INSENSITIVE_ORDER compare(a, á)   = "
        + Integer.signum(String.CASE_INSENSITIVE_ORDER.compare("a", "\u00E1"))
        + "（只保证符号：a 排在前）");
// => CASE_INSENSITIVE_ORDER compare(a, á)   = -1（只保证符号：a 排在前）
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#CASE_INSENSITIVE_ORDER}}

## 参见

- {{Jref java.lang.String#compareToIgnoreCase}} —— 字段背后的比较语义
- {{Jref java.lang.String#equalsIgnoreCase}} —— 判等用这个，不用比较器
- {{Jref java.lang.String#compareTo}} —— 区分大小写的比较
