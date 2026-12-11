---
title: Comparable
compat: java.lang.Comparable
---

# Comparable

`Comparable<T>` 给实现它的每个类的对象**强加一个全序（total ordering）**。这个顺序称为该类的**自然顺序（natural ordering）**，`compareTo` 方法称为它的**自然比较方法（natural comparison method）**。

## 描述

### 它带来什么

实现了这个接口的对象组成的 List（和数组），可以被 `Collections.sort`（和 `Arrays.sort`）自动排序。这样的对象也可以直接用作**有序映射（sorted map）的 key**、**有序集合（sorted set）的元素**，不需要另外指定 `Comparator`。

排序：

<!-- doctest java/lang/Comparable/ComparableBasics.java#sort-array -->
```java
Version[] arr = {new Version(1, 10), new Version(1, 2), new Version(2, 0), new Version(0, 9)};
Arrays.sort(arr);
System.out.println("Arrays.sort 之后：" + Arrays.toString(arr));
// => Arrays.sort 之后：[0.9, 1.2, 1.10, 2.0]
```
<!-- /doctest -->

有序集合、有序映射：

<!-- doctest java/lang/Comparable/ComparableBasics.java#tree-set -->
```java
Set<Version> set = new TreeSet<>(Arrays.asList(new Version(1, 2), new Version(1, 2), new Version(1, 10)));
System.out.println("传入 3 个（两个相等），TreeSet 里剩 " + set.size() + " 个：" + set);
// => 传入 3 个（两个相等），TreeSet 里剩 2 个：[1.2, 1.10]
```
<!-- /doctest -->

### 「与 equals 一致」是什么意思

类 `C` 的自然顺序**与 equals 一致（consistent with equals）**，当且仅当：对 `C` 的任意两个对象 `e1`、`e2`，`e1.compareTo(e2) == 0` 与 `e1.equals(e2)` 的布尔值相同。

注意 `null` 不是任何类的实例：`e.compareTo(null)` **应当抛 `NullPointerException`**，尽管 `e.equals(null)` 返回 `false`。两者并不矛盾——一个是"比较不了"，一个是"不相等"。

<!-- doctest java/lang/Comparable/ComparableBasics.java#null-npe -->
```java
try {
    v12.compareTo(null);
    System.out.println("没抛异常");
// => compareTo(null) 抛 NullPointerException
} catch (NullPointerException e) {
    System.out.println("compareTo(null) 抛 NullPointerException");
}
```
<!-- /doctest -->

### 为什么「强烈建议」一致

官方原文是**强烈建议**（但并非要求）自然顺序与 equals 一致。原因是：没有显式比较器的有序集合（和有序映射），一旦碰上自然顺序与 equals 不一致的元素，行为会变得**「怪异」**。具体来说，这样的有序集合（或有序映射）**违反了以 `equals` 定义的 set（或 map）通用契约**。

举个例子：把一个有序集合（没有显式比较器）里加入两个 key `a` 和 `b`，满足 `!a.equals(b) && a.compareTo(b) == 0`。第二次 `add` 操作会返回 `false`，集合大小也不会增加——因为在有序集合看来，两者是**等价的**：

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
```
<!-- /doctest -->

如果确实需要这样一个与 equals 不一致的自然顺序，按官方建议，应该在类的文档里明确说明这一事实，推荐的措辞是：

> Note: this class has a natural ordering that is inconsistent with equals.

### 唯一被点名的例外：BigDecimal

几乎所有实现 `Comparable` 的 Java 核心类，自然顺序都与 equals 一致。一个例外是 `java.math.BigDecimal`：它的自然顺序把**数值相等但精度不同**的对象（例如 `4.0` 和 `4.00`）视为相等：

<!-- doctest java/lang/Comparable/ComparableBasics.java#bigdecimal -->
```java
BigDecimal four = new BigDecimal("4.0");
BigDecimal fourZeros = new BigDecimal("4.00");
System.out.println("4.0.compareTo(4.00) = " + four.compareTo(fourZeros) + "，但 equals = " + four.equals(fourZeros));
// => 4.0.compareTo(4.00) = 0，但 equals = false
Set<BigDecimal> decimals = new TreeSet<>();
decimals.add(four);
decimals.add(fourZeros);
System.out.println("TreeSet 里剩 " + decimals.size() + " 个（自然顺序认为相等）");
// => TreeSet 里剩 1 个（自然顺序认为相等）
System.out.println("HashSet 里 " + new HashSet<>(Arrays.asList(four, fourZeros)).size() + " 个（equals 认为不等）");
// => HashSet 里 2 个（equals 认为不等）
```
<!-- /doctest -->

### 数学定义

给喜欢数学的读者：定义类 `C` 上自然顺序的**关系**是

```
{(x, y) | x.compareTo(y) <= 0}
```

这个全序的**商集**是

```
{(x, y) | x.compareTo(y) == 0}
```

由 `compareTo` 的契约可以直接推出：这个商集是 `C` 上的一个**等价关系**，自然顺序是 `C` 上的一个**全序**。当我们说某类的自然顺序「与 equals 一致」，意思就是：这个商集恰好等于该类 `equals(Object)` 方法定义的等价关系 `{(x, y) | x.equals(y)}`。

### 怎么写：三步

上面是 `Comparable` 的契约。落到 Java 代码上只有三步：

1. 类声明里写 `implements Comparable<自己>`（泛型参数写自己）
2. 实现 `public int compareTo(自己 other)`
3. 返回**负数 / 零 / 正数**，分别表示本对象**小于 / 等于 / 大于**参数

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

多字段就按优先级依次比，前一个分出胜负就返回。`Integer.compare`、`Long.compare`、`Double.compare`、`String.compareTo` 都是现成的「比一个字段」的工具：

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
```
<!-- /doctest -->

### 返回值只看符号

官方用 `sgn(expression)` 表示数学上的**符号函数**：`expression` 为负、零、正时分别返回 `-1`、`0`、`1`。契约只要求 `compareTo` 返回值的**符号**正确，**具体数值不作约定**——`String.compareTo` 返回的是码点差，可能是 ±25；`Integer.compare` 恰好返回 ±1。两者都合法，所以判大小要写 `a.compareTo(b) < 0`，不要写 `== -1`：

<!-- doctest java/lang/Comparable/ComparableBasics.java#three-way -->
```java
System.out.println("看符号：" + Integer.signum(v110.compareTo(v12))
        + " / " + Integer.signum(v12.compareTo(v110))
        + " / " + Integer.signum(v12.compareTo(new Version(1, 2))));
// => 看符号：1 / -1 / 0
System.out.println("\"z\".compareTo(\"a\") = " + "z".compareTo("a") + "（不是 1，是码点差 25）");
// => "z".compareTo("a") = 25（不是 1，是码点差 25）
```
<!-- /doctest -->

### 一个类只能有一个自然顺序

`Comparable` 是**类自带的唯一顺序**，一个类只能 `implements Comparable<X>` 一次。要另一种顺序（倒序、按别的字段排），就外挂 `Comparator`，不用改类：

<!-- doctest java/lang/Comparable/ComparableBasics.java#comparator-override -->
```java
List<Version> mixed = new ArrayList<>(Arrays.asList(new Version(1, 2), new Version(2, 0), new Version(1, 10)));
Collections.sort(mixed, Comparator.reverseOrder());
System.out.println("倒序：" + mixed);
// => 倒序：[2.0, 1.10, 1.2]
Collections.sort(mixed, (x, y) -> Integer.compare(x.minor, y.minor));
System.out.println("只按 minor 排：" + mixed);
// => 只按 minor 排：[2.0, 1.2, 1.10]
```
<!-- /doctest -->

{{Members java.lang.Comparable}}

## 实例方法 {#group-methods}

### compareTo() {#compareTo}

比较本对象与指定对象的大小顺序。当本对象**小于**、**等于**、**大于**指定对象时，分别返回**负整数**、**零**、**正整数**。

```java
int compareTo(T o)
```

**参数**：`o` —— 要比较的对象。

**返回值**：负整数、零或正整数，分别表示本对象小于、等于、大于 `o`。只有符号有约定，数值大小不作约定。

**异常**

- `NullPointerException` —— 指定对象为 `null`
- `ClassCastException` —— 指定对象的类型使两者无法比较

<!-- doctest java/lang/Comparable/ComparableBasics.java#class-cast -->
```java
Set<Object> mixedTypes = new TreeSet<>();
mixedTypes.add("a");
try {
    mixedTypes.add(1);
    System.out.println("没抛异常");
// => String 与 Integer 不能比：第二次 add 抛 ClassCastException
} catch (ClassCastException e) {
    System.out.println("String 与 Integer 不能比：第二次 add 抛 ClassCastException");
}
```
<!-- /doctest -->

**实现者必须保证**（官方原文的三条，`sgn` 是符号函数）：

1. 对任意 `x`、`y`，`sgn(x.compareTo(y)) == -sgn(y.compareTo(x))`。这蕴含：`x.compareTo(y)` 抛异常，当且仅当 `y.compareTo(x)` 抛异常。
2. 关系可传递：`(x.compareTo(y) > 0 && y.compareTo(z) > 0)` 蕴含 `x.compareTo(z) > 0`。
3. 对任意 `z`，`x.compareTo(y) == 0` 蕴含 `sgn(x.compareTo(z)) == sgn(y.compareTo(z))`。

**强烈建议**（但并非严格要求）：`(x.compareTo(y) == 0) == (x.equals(y))`。任何实现了 `Comparable` 却违反这一条件的类，都应当明确说明这一事实。

直接调用它看返回值：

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

**参见**：`java.util.Comparator` —— 外挂的比较器，一个类可以有多个，不改类就能换顺序（本站的 `java.util` 包还没开）

## 版本兼容性

接口本身从 **JDK 1.2** 就有，但当时是非泛型的 `compareTo(Object)`；**JDK 5** 起泛型化为 `Comparable<T>`，`compareTo` 的签名也随之变成 `compareTo(T)`。老代码里能看到的 `compareTo(Object)` 实现，都是泛型化之前的写法：

{{Compat java.lang.Comparable}}

{{MemberCompat java.lang.Comparable}}

## 参见

- `java.util.Comparator` —— 外挂比较器：可以有很多个，`Comparable` 只能有一个自然顺序
- [Integer#compare()](../Integer/index.md#compare) —— 实现 `compareTo` 时最常用的工具，比较两个 `int` 且不溢出
- [Object#equals()](../Object/index.md#equals) —— 与 `compareTo` 保持一致的对象就是它
- [`java.lang`](../index.md) —— 本包全部类型
