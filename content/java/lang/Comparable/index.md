---
title: Comparable
compat: java.lang.Comparable
---

# Comparable

`Comparable<T>` 是「自然顺序」的契约：类实现 `compareTo`，它就能被 `Arrays.sort`、`Collections.sort`、`TreeSet`、`TreeMap`、`PriorityQueue` 直接排序和比较，**调用处不用传任何比较器**。

## 描述

`Comparable` 只有一个方法，用法也就三步。真正容易踩的坑不在语法，而在返回值语义和 `equals` 的一致性——这页把这两件事说透。

### 三步就能用

1. 类声明里写 `implements Comparable<自己>`
2. 实现 `public int compareTo(自己 other)`
3. 返回**负数 / 零 / 正数**，分别表示「排在前面 / 顺序相同 / 排在后面」

最小可用模板：

```java
public class Version implements Comparable<Version> {
    final int major, minor;

    @Override
    public int compareTo(Version other) {
        int c = Integer.compare(this.major, other.major);
        return c != 0 ? c : Integer.compare(this.minor, other.minor);
    }
}
```

`Integer.compare`、`Long.compare`、`Double.compare`、`String.compareTo` 都是现成的「比一个字段」的工具，多字段就按优先级依次比、前一个分出胜负就返回：

<!-- doctest java/lang/Comparable/ComparableBasics.java#declare -->
```java
class Version implements Comparable<Version> {
    final int major;
    final int minor;

    Version(int major, int minor) {
        this.major = major;
        this.minor = minor;
    }

    @Override
    public int compareTo(Version other) {
        int c = Integer.compare(this.major, other.major);
        return c != 0 ? c : Integer.compare(this.minor, other.minor);
    }

    @Override
    public String toString() {
        return major + "." + minor;
    }
}
Version v110 = new Version(1, 10);
Version v12 = new Version(1, 2);
System.out.println("1.10.compareTo(1.2) = " + v110.compareTo(v12) + "（正数，说明 1.10 更大）");
// => 1.10.compareTo(1.2) = 1（正数，说明 1.10 更大）
System.out.println("1.2.compareTo(1.10) = " + v12.compareTo(v110) + "（负数）");
// => 1.2.compareTo(1.10) = -1（负数）
System.out.println("相等时 = " + new Version(1, 2).compareTo(new Version(1, 2)));
// => 相等时 = 0

// ---- 返回值只保证符号，不保证是 -1 / 0 / 1 ----
```
<!-- /doctest -->

### 返回值只看符号，不是 -1 / 0 / 1

契约只要求「负数 / 零 / 正数」，**具体数值不作约定**。`String.compareTo` 返回的是码点差（可能是 ±5、±25），`Integer.compare` 恰好返回 ±1——两者都合法。所以：

- 判断大小要写 `a.compareTo(b) < 0`，不要写 `== -1`
- 想统一成符号用 `Integer.signum(a.compareTo(b))`

<!-- doctest java/lang/Comparable/ComparableBasics.java#three-way -->
```java
System.out.println("看符号：" + Integer.signum(v110.compareTo(v12))
        + " / " + Integer.signum(v12.compareTo(v110))
        + " / " + Integer.signum(v12.compareTo(new Version(1, 2))));
// => 看符号：1 / -1 / 0
System.out.println("\"z\".compareTo(\"a\") = " + "z".compareTo("a") + "（不是 1，是码点差 25）");
// => "z".compareTo("a") = 25（不是 1，是码点差 25）

// ---- 数组排序 ----
```
<!-- /doctest -->

### 哪些 API 会自动用它

凡是「有序」的容器和算法，都要求元素类型实现 `Comparable`，否则编译不过或运行时抛 `ClassCastException`：

| 用法 | 要求 |
|---|---|
| `Arrays.sort(T[])` | `T` 实现 `Comparable` |
| `Collections.sort(List<T>)` | 同上 |
| `new TreeSet<>()` / `new TreeMap<>()` | 元素 / key 实现 `Comparable`（或构造时传 `Comparator`） |
| `new PriorityQueue<>()` | 元素实现 `Comparable`（或传 `Comparator`） |
| `Collections.max/min` | 元素实现 `Comparable` |

排序：

<!-- doctest java/lang/Comparable/ComparableBasics.java#sort-array -->
```java
Version[] arr = {new Version(1, 10), new Version(1, 2), new Version(2, 0), new Version(0, 9)};
Arrays.sort(arr);
System.out.println("Arrays.sort 之后：" + Arrays.toString(arr));
// => Arrays.sort 之后：[0.9, 1.2, 1.10, 2.0]

// ---- 集合排序 ----
```
<!-- /doctest -->

`TreeSet` / `TreeMap` 更严格：**它用 `compareTo` 判断"是否重复"**，返回 `0` 就当作同一个元素/同一个 key，跟 `equals` 无关：

<!-- doctest java/lang/Comparable/ComparableBasics.java#tree-set -->
```java
Set<Version> set = new TreeSet<>(Arrays.asList(new Version(1, 2), new Version(1, 2), new Version(1, 10)));
System.out.println("传入 3 个（两个相等），TreeSet 里剩 " + set.size() + " 个：" + set);
// => 传入 3 个（两个相等），TreeSet 里剩 2 个：[1.2, 1.10]

// ---- compareTo 与 equals 不一致的后果 ----
```
<!-- /doctest -->

`TreeMap` 的 key 必须是 `Comparable`，否则第二次 `put` 比较时抛 `ClassCastException`：

<!-- doctest java/lang/Comparable/ComparableBasics.java#tree-map-key -->
```java
Map<Object, String> map = new TreeMap<>();
map.put("a", "first");
try {
    map.put(new Object(), "second");
    System.out.println("没抛异常");
// => 非 Comparable 的 key：第二次 put 时抛 ClassCastException
} catch (ClassCastException e) {
    System.out.println("非 Comparable 的 key：第二次 put 时抛 ClassCastException");
}

// ---- 传 null 的约定 ----
```
<!-- /doctest -->

### 与 equals 必须一致（强烈建议）

javadoc 的原话是「强烈建议（strongly recommended）」：`compareTo` 返回 `0` 时 `equals` 应返回 `true`。不一致的后果是**有序集合和哈希集合行为不同**——同一个对象集，`TreeSet` 里 1 个、`HashSet` 里 2 个：

<!-- doctest java/lang/Comparable/ComparableBasics.java#equals-mismatch -->
```java
class ByName implements Comparable<ByName> {
    final String name;

    ByName(String name) {
        this.name = name;
    }

    @Override
    public int compareTo(ByName o) {
        return name.compareTo(o.name);
    }

    @Override
    public String toString() {
        return name;
    }
}
ByName a1 = new ByName("amy");
ByName a2 = new ByName("amy");
Set<ByName> treeSet = new TreeSet<>();
treeSet.add(a1);
treeSet.add(a2);
System.out.println("equals 认为相等：" + a1.equals(a2) + "，而 TreeSet 里只剩 " + treeSet.size() + " 个");
// => equals 认为相等：false，而 TreeSet 里只剩 1 个
System.out.println("同一个对象放进 HashSet：" + new HashSet<>(Arrays.asList(a1, a2)).size() + " 个（HashSet 看 hashCode/equals）");
// => 同一个对象放进 HashSet：2 个（HashSet 看 hashCode/equals）

// ---- 不想改类？用 Comparator 换顺序 ----
```
<!-- /doctest -->

反过来，如果你只想按某个字段排序、又不想改变"相等"的含义，**别实现 `Comparable`，用 `Comparator`**。

### 一个类只能有一个自然顺序

`Comparable` 是「类自带的唯一顺序」，`.java` 文件里只能写一次 `implements Comparable<X>`。要另一种顺序（倒序、按别的字段）就外挂 `Comparator`，不用改类：

<!-- doctest java/lang/Comparable/ComparableBasics.java#comparator-override -->
```java
List<Version> mixed = new ArrayList<>(Arrays.asList(new Version(1, 2), new Version(2, 0), new Version(1, 10)));
Collections.sort(mixed, Comparator.reverseOrder());
System.out.println("倒序：" + mixed);
// => 倒序：[2.0, 1.10, 1.2]
Collections.sort(mixed, (x, y) -> Integer.compare(x.minor, y.minor));
System.out.println("只按 minor 排：" + mixed);
// => 只按 minor 排：[2.0, 1.2, 1.10]

// ---- TreeMap 的 key 必须是 Comparable（或者给 TreeMap 传 Comparator）----
```
<!-- /doctest -->

这也是「排序规则属于使用方」时的正确做法：`Comparable` 定义**这个类型客观上怎么排**，`Comparator` 定义**这一次我想怎么排**。

### 两条约定：泛型写自己、null 抛 NPE

- 泛型参数写自己（`Comparable<Version>`）。写原始类型 `implements Comparable` 会得到 `compareTo(Object)`，类型检查全丢、每次都要强转——JDK 1.2 当初就是这个样子，JDK 5 才泛型化。
- `compareTo(null)` 按约定应抛 `NullPointerException`。想容忍 null 就在方法开头自己判，别指望调用方：

<!-- doctest java/lang/Comparable/ComparableBasics.java#null-npe -->
```java
try {
    v12.compareTo(null);
    System.out.println("没抛异常");
// => compareTo(null) 抛 NullPointerException
} catch (NullPointerException e) {
    System.out.println("compareTo(null) 抛 NullPointerException");
}

// ---- 直接调用 compareTo 看返回值 ----
```
<!-- /doctest -->

{{Members java.lang.Comparable}}

## 实例方法 {#group-methods}

### compareTo() {#compareTo}

按自然顺序比较本对象与 `other`。`Arrays.sort`、`TreeSet` 等所有依赖自然顺序的 API，最终都只是在反复调用它。

```java
int compareTo(T o)
```

**参数**：`o` —— 要比较的对象，与实现类的类型相同；按约定不能为 `null`。

**返回值**：`int`，**只有符号有意义**——负数表示本对象排在 `o` 前面、`0` 表示两者顺序相同（在有序集合里就是"重复"）、正数表示排在后面。三个性质必须成立：`sgn(a.compareTo(b)) == -sgn(b.compareTo(a))`、可传递性（`a<b` 且 `b<c` 则 `a<c`）、与 `equals` 一致（`compareTo` 为 `0` 时 `equals` 为 `true`）。

<!-- doctest java/lang/Comparable/ComparableBasics.java#compareto -->
```java
System.out.println("\"apple\".compareTo(\"fig\") = " + "apple".compareTo("fig") + "（码点差，负数表示在前）");
// => "apple".compareTo("fig") = -5（码点差，负数表示在前）
System.out.println("\"fig\".compareTo(\"apple\") = " + "fig".compareTo("apple"));
// => "fig".compareTo("apple") = 5
String[] words = {"pear", "apple", "fig"};
Arrays.sort(words);
System.out.println("Arrays.sort 就是反复调它：" + Arrays.toString(words));
// => Arrays.sort 就是反复调它：[apple, fig, pear]
```
<!-- /doctest -->

**参见**：`java.util.Comparator` —— 外挂的比较器，不改类就能换顺序（本站的 `java.util` 包还没开）

## 版本兼容性

接口本身从 **JDK 1.2** 就有，但当时是非泛型的 `compareTo(Object)`；**JDK 5** 起泛型化为 `Comparable<T>`，`compareTo` 的签名也随之变成 `compareTo(T)`。所以老代码里能看到的 `compareTo(Object)` 实现，都是泛型化之前的写法：

{{Compat java.lang.Comparable}}

{{MemberCompat java.lang.Comparable}}

## 参见

- `java.util.Comparator` —— 外挂比较器：一个类可以有多个，`Comparable` 只能有一个自然顺序
- [Integer#compare()](../Integer/index.md#compare) / [Object#equals()](../Object/index.md#equals) —— 实现 `compareTo` 时最常用的两个工具
- [`java.lang`](../index.md) —— 本包全部类型
