---
title: join()
compat: java.lang.String#join
---

# join()

```java
public static String join(CharSequence delimiter, CharSequence... elements)
public static String join(CharSequence delimiter, Iterable<? extends CharSequence> elements)
```

## 描述

`String` 的 **`join()`** 用一个分隔符把若干元素连成一串，是静态方法。两个重载只差元素从哪来：可变参数，还是 `Iterable`（`List`、`Set`、队列）。

它解决的是「拼接时最后一个元素后面不要多一个分隔符」这个老问题，替掉手写 `StringBuilder` 加 `if (first)` 的模板代码。

**分隔符只插在元素之间**

首尾不会出现分隔符。只给分隔符、一个元素都不给时返回 `""`；只有一个元素时结果就是那个元素的内容（但是新对象，`join("-", s) == s` 为 `false`）。

空串是**元素**，不是「没有元素」，所以会产生连续分隔符：`join("-", "a", "", "b")` → `a--b`。

**null 元素变成字符串 `"null"`**

不会被跳过，也不会丢分隔符：`join(",", "a", null, "b")` → `a,null,b`。想跳过 null 得先过滤（流式处理用 `filter(Objects::nonNull)`）。

分隔符本身和元素集合都不能为 `null`，两者都抛 `NullPointerException`；空集合不抛，返回 `""`。

**元素顺序由容器决定**

数组按下标、`List` 按插入顺序、`TreeSet` 按比较器，`HashSet` 的顺序**不保证**。要稳定输出用 `LinkedHashSet`、`TreeSet` 或 `List`，别依赖 `HashSet` 的迭代顺序。

**只收 CharSequence，不收基本类型**

元素类型必须是 `CharSequence`（`String`、`StringBuilder`、`StringBuffer`……）。`String.join(",", 1, 2)` 编译不过，报的是 varargs 不匹配：装箱也救不了，`Integer` 不是 `CharSequence`。先转字符串：`map(String::valueOf)`，或者逐个 `String.valueOf(...)`。

`Iterable<? extends CharSequence>` 的通配符是有用的：`List<StringBuilder>`、`List<StringBuffer>` 都能直接传进去。

**和 StringJoiner、Collectors.joining 的关系**

`String.join` 内部就是 `StringJoiner`。流式数据用不上它（`Stream` 不是 `Iterable`），改用 `Collectors.joining(分隔符)`，结果一样；手上已经有一个 `List` 时 `String.join` 更直接，不必多建一次中间集合。

元素只有两三个时，`a + "," + b` 更短，也不必绕一层方法调用。

### 可变参数版本

**String.join(CharSequence, CharSequence...)**

<span id="join-CharSequence-CharSequence"></span>

```java
public static String join(CharSequence delimiter, CharSequence... elements)
```

把 `elements` 逐个连起来，中间插 `delimiter`。可以直接传若干字符串，也可以传一个 `String[]`（可变参数就是数组）。

### Iterable 版本

**String.join(CharSequence, Iterable<? extends CharSequence>)**

<span id="join-CharSequence-Iterable"></span>

```java
public static String join(CharSequence delimiter, Iterable<? extends CharSequence> elements)
```

拼接行为与上一个完全相同，只是参数形态不同：收 `Iterable`，所以能直接传 `List`、`Set`、`Deque`，不必先 `toArray()`。方法只遍历一次，不预先复制集合。

## 参数

<dl class="api-list">
<dt><code>delimiter</code></dt>
<dd>插在相邻元素之间的分隔符，不能为 <code>null</code>；可以是空串。</dd>
<dt><code>elements</code></dt>
<dd>要拼接的元素，类型为 <code>CharSequence</code>。可变参数版本可传若干元素或一个 <code>CharSequence[]</code>；Iterable 版本接受 <code>Iterable&lt;? extends CharSequence&gt;</code>（<code>List</code>、<code>Set</code>、<code>Deque</code> 等）。元素可以为 <code>null</code>（输出文本 <code>"null"</code>）；集合本身不能为 <code>null</code>，空集合合法。</dd>
</dl>

## 返回值

两个重载都返回用 `delimiter` 连起来的新字符串（每次调用都新建）：没有元素时返回空串 `""`，只有一个元素时内容等于那个元素（但仍是新对象，`join("-", s) == s` 为 `false`）；`null` 元素输出文本 `"null"`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `delimiter` 为 `null` | `NullPointerException` |
| 两个重载的 `elements` 为 `null` | `NullPointerException` |

## 示例

**String.join(CharSequence, CharSequence...)**

<!-- doctest java/lang/String/StaticFactory.java#join-varargs -->
```java
System.out.println("三个元素   -> " + String.join("-", "a", "b", "c"));
// => 三个元素   -> a-b-c
System.out.println("传数组     -> " + String.join("-", new String[]{"a", "b"}));
// => 传数组     -> a-b
System.out.println("空分隔符   -> " + String.join("", "a", "b"));
// => 空分隔符   -> ab
System.out.println("含 null    -> " + String.join(",", "a", null, "b"));
// => 含 null    -> a,null,b
System.out.println("没有元素   -> [" + String.join(",") + "]");
// => 没有元素   -> []
try {
    String.join(null, "a", "b");
} catch (NullPointerException e) {
    System.out.println("分隔符 null -> NullPointerException");
// => 分隔符 null -> NullPointerException
}
```
<!-- /doctest -->

**String.join(CharSequence, Iterable<? extends CharSequence>)**

<!-- doctest java/lang/String/StaticFactory.java#join-iterable -->
```java
List<String> names = Arrays.asList("a", "b", "c");
System.out.println("List      -> " + String.join(", ", names));
// => List      -> a, b, c
System.out.println("空集合    -> [" + String.join(", ", Collections.<String>emptyList()) + "]");
// => 空集合    -> []
System.out.println("含 null   -> " + String.join("|", Arrays.asList("x", null)));
// => 含 null   -> x|null
Set<String> ordered = new LinkedHashSet<>(Arrays.asList("a", "b"));
System.out.println("Set       -> " + String.join("+", ordered));
// => Set       -> a+b
```
<!-- /doctest -->

<!-- doctest java/lang/String/StaticFactory.java#join-iterable-null -->
```java
try {
    String.join(",", (Iterable<CharSequence>) null);
} catch (NullPointerException e) {
    System.out.println("elements 为 null -> NullPointerException");
// => elements 为 null -> NullPointerException
}
List<StringBuilder> builders = new ArrayList<>();
builders.add(new StringBuilder("x"));
builders.add(new StringBuilder("y"));
System.out.println("元素是 StringBuilder -> " + String.join("-", builders));
// => 元素是 StringBuilder -> x-y
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#join-CharSequence-CharSequence, java.lang.String#join-CharSequence-Iterable}}

## 参见

- {{Jref java.lang.String#split-String}} —— 反方向：按正则把一个字符串切成数组
- {{Jref java.lang.String#format-String-Object}} —— 需要宽度、精度或占位符顺序时用它
- {{Jref java.lang.String#concat}} —— 两个字符串直接相接
