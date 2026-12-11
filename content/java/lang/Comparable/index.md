---
title: Comparable
compat: java.lang.Comparable
---

# Comparable

**`Comparable<T>`** 接口由类实现，用来为该类的对象定义一个全序，称为这个类的**自然顺序**，实现的方法 `compareTo` 称为**自然比较方法**。实现了这个接口的对象组成的列表（和数组）可以被 `Collections.sort`（和 `Arrays.sort`）自动排序，也可以直接用作有序映射的键、有序集合的元素，不需要另外指定 `Comparator`。

自然顺序应当与 `equals` 一致，否则没有显式比较器的有序集合会违反 `Set` 的通用契约。这个要求是建议而非强制，JDK 自身就有例外（`BigDecimal`）。

接口自 JDK 1.2 起提供。JDK 5 起泛型化，`compareTo` 的参数类型从 `Object` 变为 `T`。

## 语法

```java
public interface Comparable<T>
```

### 类型参数

- `T` —— 本对象可以与之比较的对象的类型。实现时填实现类自己，例如 `class Version implements Comparable<Version>`。

## 描述

`Comparable` 只有一个方法 `compareTo`，它在「小于 / 等于 / 大于」三种情况下分别返回负整数、零、正整数。调用方据此决定顺序：

| `compareTo` 返回值 | 含义 | 排序结果 |
| --- | --- | --- |
| 负整数 | 本对象小于参数 | 排在参数之前 |
| 零 | 两者顺序相同 | 位置相邻；在有序集合中视为重复 |
| 正整数 | 本对象大于参数 | 排在参数之后 |

只有返回值的**符号**有约定，具体数值不作约定。`String.compareTo` 返回首字符的码点差（可能是 25，也可能是 -5），`Integer.compare` 恰好返回 -1 / 0 / 1，两者都符合契约。判断大小应写 `a.compareTo(b) < 0`，不能写 `== -1`。

### 与 equals 的一致性

类 `C` 的自然顺序**与 equals 一致**，当且仅当对 `C` 的任意两个对象 `e1`、`e2`，`e1.compareTo(e2) == 0` 与 `e1.equals(e2)` 的布尔值相同。

`null` 不是任何类的实例。`e.compareTo(null)` 应当抛 `NullPointerException`，而 `e.equals(null)` 返回 `false`——前者表示无法比较，后者表示不相等。

::: tip 注意
建议（但并非要求）自然顺序与 `equals` 一致。原因是没有显式比较器的有序集合和有序映射以 `compareTo` 判断重复，一旦两者不一致，它们就违反了以 `equals` 定义的 `Set`（或 `Map`）契约：向这样的有序集合加入满足 `!a.equals(b) && a.compareTo(b) == 0` 的两个对象，第二次 `add` 返回 `false`，集合大小不增加。
:::

如果确实需要与 `equals` 不一致的自然顺序，应在类的文档中说明，推荐措辞是：

```text
Note: this class has a natural ordering that is inconsistent with equals.
```

几乎所有实现 `Comparable` 的 Java 核心类，自然顺序都与 `equals` 一致。一个例外是 `java.math.BigDecimal`：它的自然顺序把数值相等但精度不同的对象（`4.0` 和 `4.00`）视为相等，而 `equals` 认为不相等。

### 数学定义

类 `C` 上自然顺序的关系是 `{(x, y) | x.compareTo(y) <= 0}`，这个全序的商集是 `{(x, y) | x.compareTo(y) == 0}`。由 `compareTo` 的契约可推出：商集是 `C` 上的等价关系，自然顺序是 `C` 上的全序。「自然顺序与 equals 一致」的意思是，这个商集恰好等于 `equals(Object)` 定义的等价关系 `{(x, y) | x.equals(y)}`。

### 实现约束

[`compareTo`](compareTo/) 有三条必须保证的性质（反对称、传递、与第三个元素无关），见成员小节。一个类只能有一个自然顺序；需要其他顺序时使用 `java.util.Comparator`，不必修改类。

{{Members java.lang.Comparable}}

## 示例

### 实现自然顺序

类声明中写 `implements Comparable<自己>`，实现 `compareTo`，按字段优先级依次比较，前一个字段分出胜负即返回。`Integer.compare`、`Long.compare`、`Double.compare`、`String.compareTo` 可用于比较单个字段：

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

多字段依次比较时，前一个字段相等才继续比较下一个，全部相等才返回 `0`。调用方只应看返回值的符号：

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

### 排序与有序集合

数组和列表的排序方法要求元素类型实现 `Comparable`：

<!-- doctest java/lang/Comparable/ComparableBasics.java#sort-array -->
```java
Version[] arr = {new Version(1, 10), new Version(1, 2), new Version(2, 0), new Version(0, 9)};
Arrays.sort(arr);
System.out.println("Arrays.sort 之后：" + Arrays.toString(arr));
// => Arrays.sort 之后：[0.9, 1.2, 1.10, 2.0]
```
<!-- /doctest -->

有序集合和有序映射在没有显式比较器时，要求元素（或键）实现 `Comparable`。它们以 `compareTo` 判定重复，返回 `0` 即视为同一元素：

<!-- doctest java/lang/Comparable/ComparableBasics.java#tree-set -->
```java
Set<Version> set = new TreeSet<>(Arrays.asList(new Version(1, 2), new Version(1, 2), new Version(1, 10)));
System.out.println("传入 3 个（两个相等），TreeSet 里剩 " + set.size() + " 个：" + set);
// => 传入 3 个（两个相等），TreeSet 里剩 2 个：[1.2, 1.10]
```
<!-- /doctest -->

键不是 `Comparable` 时，第二次 `put` 比较时抛 `ClassCastException`：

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
```
<!-- /doctest -->

### 与 equals 不一致时的行为

下面的类只按名称比较，未重写 `equals`。两个同名对象 `equals` 为 `false`，而 `compareTo` 为 `0`，因此 `TreeSet` 只保留一个，`HashSet` 保留两个：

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

### BigDecimal 的例外

`BigDecimal` 的自然顺序与 `equals` 不一致，这是 JDK 文档中点名的例子：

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

### 用 Comparator 换顺序

自然顺序是类自带的唯一顺序。需要倒序或按其他字段排序时，向 `Collections.sort` 传 `Comparator`，不修改类：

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

### 类型不匹配与 null

`compareTo` 对 `null` 和不可比较的类型分别抛 `NullPointerException` 和 `ClassCastException`：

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

## 版本兼容性

接口自 **JDK 1.2** 起提供，当时是非泛型的 `compareTo(Object)`。**JDK 5** 起泛型化为 `Comparable<T>`，`compareTo` 的签名随之变为 `compareTo(T)`。老代码中的 `compareTo(Object)` 实现是泛型化之前的写法：

{{Compat java.lang.Comparable}}

{{MemberCompat java.lang.Comparable}}

## 参见

- `java.util.Comparator` —— 外挂比较器，一个类可以关联多个
- [Integer#compare()](../Integer/index.md#compare) —— 比较两个 `int`，不溢出
- [Object#equals()](../Object/index.md#equals) —— 与自然顺序保持一致的对象
- [`java.lang`](../index.md) —— 本包全部类型
