---
title: valueOf()
compat: java.lang.String#valueOf
---

# valueOf()

```java
// 基本类型：每个重载对应一个包装类的 toString
public static String valueOf(boolean value)
public static String valueOf(char character)
public static String valueOf(int value)
public static String valueOf(long value)
public static String valueOf(float value)
public static String valueOf(double value)

// 任意对象：null 返回字符串 "null"
public static String valueOf(Object object)

// 字符数组：整个数组，或其中一段
public static String valueOf(char[] data)
public static String valueOf(char[] data, int offset, int count)
```

## 描述

`String` 的 **`valueOf()`** 有 9 个签名，按参数分成三组：六种基本类型、任意对象、字符数组。它们做的是同一件事——把参数转成字符串——所以放在一页里。

相对于 `object.toString()`，它的价值只有两点：`object` 可以是基本类型（不必自己装箱），`object` 为 `null` 时不崩（对象版本返回 `"null"`）。要控制宽度、精度、进制，别看它，用 {{Jref java.lang.String#format-String-Object}}。

**重载由参数的静态类型决定**

编译器只看 `x` 的声明类型，不看运行时的内容：

| 调用 | 选中的重载 | 结果 |
|---|---|---|
| `char c = 'a'; valueOf(c)` | `valueOf(char)` | `a` |
| `int i = 'a'; valueOf(i)` | `valueOf(int)` | `97` |
| `byte b = 42; valueOf(b)` | `valueOf(int)`（拓宽） | `42` |
| `String s = "a"; valueOf(s)` | `valueOf(Object)`（没有 `String` 重载） | `s` 本身 |

最后一行不是笔误：`String` 没有专门的重载，它走 `Object` 版本，而 `String.toString()` 返回 `this`，所以 `String.valueOf((Object) s) == s` 为 `true`。

**null：只有 Object 重载是安全的**

| 传入 | 选中的重载 | 结果 |
|---|---|---|
| `(Object) null` | `valueOf(Object)` | 字符串 `"null"` |
| `(String) null` | `valueOf(Object)` | `"null"` |
| `null` 字面量 | `valueOf(char[])` | 运行时 `NullPointerException` |
| `(char[]) null` | `valueOf(char[])` | `NullPointerException` |

原因是重载解析：字面量 `null` 同时匹配 `Object` 和 `char[]`，`char[]` 更具体，编译器选了数组版本。**`String.valueOf(null)` 能编过、会崩**，要 `"null"` 文本必须显式写成 `(Object) null`。这是这一族方法最常踩的坑。

`valueOf(Object)` 里还有一层细节：它返回 `object.toString()` 的结果，如果某个 `toString()` 自己返回了 `null`，这里也直接返回 `null` 引用，不会替换成 `"null"`。

**数组不会展开**

`valueOf((Object) arr)` 和字符串拼接 `"x" + arr` 都走 `Object.toString()`，输出 `[I@1b6d3586` 这种「类型 + 哈希」，哈希每次运行都不同。`char[]` 只有在参数的静态类型是 `char[]` 时才被当作字符内容，一转型就退回「打印数组对象」。要看数组内容用 `Arrays.toString(arr)`。

**返回的都是新对象**

即便看起来是「现成的」结果也不在字符串池里：`String.valueOf(1) == "1"` 为 `false`，比较一律用 `equals`。`char[]` 版本还会复制数组，调用后改数组不影响已返回的字符串。

**与 `+`、`toString()`、`format()` 的分工**

- `"v=" + object`：转换规则与 `valueOf(Object)` 一致（JLS 15.18.1），实现上会额外建一个 `StringBuilder`。
- `object.toString()`：语义相同，少一层 `null` 保护，`object` 为 `null` 直接崩。
- `String.format(...)`：需要宽度、精度、千分位、十六进制时用它；`valueOf` 只给「最短的正确表示」，浮点数会出 `1.0E7` 这种科学计数法。

### String.valueOf(Object)

<span id="valueOf-Object"></span>

```java
public static String valueOf(Object object)
```

`object` 为 `null` 时返回字符串 `"null"`；否则返回 `object.toString()`。日志、错误信息、拼接用户数据这类「不能因为一个 null 就崩」的场合用它，这也是它比 `object.toString()` 多出来的全部价值。

注意别和字面量 `null` 搞混：`valueOf(null)` 选的不是这一版，见上面的 null 表。

### String.valueOf(boolean)

<span id="valueOf-boolean"></span>

```java
public static String valueOf(boolean value)
```

这一节代表六个基本类型重载，其余五种（`char`、`int`、`long`、`float`、`double`）同理：签名只差类型，实现各自委托对应的包装类 `Boolean.toString`、`Character.toString`、`Integer.toString` 等，没有字符集、没有格式化。

两个坑：同一个 `'a'`，声明成 `char` 得到 `a`、声明成 `int` 得到 `97`（见上面的重载表）；浮点输出**不是格式化结果**，`0.1F` 打印 `0.1` 但 `1e7` 打印 `1.0E7`，要固定小数位得交给 `format`。

### String.valueOf(char[])

<span id="valueOf-char"></span>

```java
public static String valueOf(char[] data)
```

整个数组拷贝成字符串，长度等于 `data.length`，等价于 `new String(data)`，也等价于 {{Jref java.lang.String#copyValueOf-char}}——三个写法内容逐字符相同。

`data` 为 `null` 抛 `NullPointerException`，空数组返回 `""`。因为内部做了拷贝，之后改数组不会影响返回值。

### String.valueOf(char[], int, int)

<span id="valueOf-char-int-int"></span>

```java
public static String valueOf(char[] data, int offset, int count)
```

取 `[offset, offset + count)`。三个参数：`data` 不能为 `null`；`offset` 是起点下标（含）；`count` 是**长度**，不是结束下标。

这个参数形状和 `String` 里最常用的切片写法相反——`substring(begin, end)`、`getChars(sourceBegin, sourceEnd, ...)` 都是「起点 + 终点」。把 `substring` 的习惯搬过来写 `valueOf(data, 1, 4)` 不会报错（只要不越界），只是多拿一个字符，编译器帮不上忙。

`count` 为 0 返回空串。`offset < 0`、`count < 0`、`offset + count > data.length` 抛 `StringIndexOutOfBoundsException`；`data` 为 `null` 抛 `NullPointerException`。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>仅 <code>valueOf(Object)</code> 有：任意对象；为 <code>null</code> 时返回字符串 <code>"null"</code>，否则返回 <code>object.toString()</code>。</dd>
<dt><code>value</code></dt>
<dd><code>boolean</code>、<code>int</code>、<code>long</code>、<code>float</code>、<code>double</code> 重载的参数：待转成字符串的基本类型值。</dd>
<dt><code>character</code></dt>
<dd>仅 <code>valueOf(char)</code> 有：待转成字符串的单个字符。</dd>
<dt><code>data</code></dt>
<dd><code>char[]</code> 重载的参数：字符数组，不能为 <code>null</code>；空数组返回 <code>""</code>。</dd>
<dt><code>offset</code></dt>
<dd>仅 <code>valueOf(char[], int, int)</code> 有：起始下标（含），从 0 开始；不能为负。</dd>
<dt><code>count</code></dt>
<dd>仅 <code>valueOf(char[], int, int)</code> 有：要复制的字符数（长度，不是结束下标）；区间为 <code>[offset, offset + count)</code>。</dd>
</dl>

## 返回值

返回参数转换后的 `String`；`object` 为 `null` 时返回 `"null"`，`char[]` 重载返回复制出的字符串。

- `valueOf(boolean)` 等六个基本类型重载：`boolean` → `"true"` / `"false"`；`char` → 含该字符的单字符字符串；`int`、`long` → 十进制文本；`float`、`double` → 最短的、能唯一还原该值的文本，可能是 `1.0E7` 这种科学计数法，`NaN`、`Infinity`、`-Infinity` 也照样输出。
- `valueOf(Object)`：`object` 为 `null` 时返回 `"null"`；否则返回 `object.toString()` 的结果（若某个 `toString()` 自己返回了 `null`，这里也直接返回 `null` 引用）。
- `valueOf(char[])`：整个字符数组拷贝出的字符串。
- `valueOf(char[], int, int)`：`data` 中 `[offset, offset + count)` 这一段拷贝出的字符串。

## 示例

**Object 重载与 null**

<!-- doctest java/lang/String/StaticFactory.java#valueOf-object -->
```java
System.out.println("valueOf((Object) null) -> " + String.valueOf((Object) null));
// => valueOf((Object) null) -> null
String nil = null;
System.out.println("拼接 null -> " + ("v=" + nil));
// => 拼接 null -> v=null
List<String> list = Arrays.asList("a", "b");
System.out.println("valueOf(list) -> " + String.valueOf((Object) list));
// => valueOf(list) -> [a, b]
```
<!-- /doctest -->

**null 字面量选中 char[] 重载**

<!-- doctest java/lang/String/StaticFactory.java#valueOf-null-overload -->
```java
String viaNullLiteral;
try {
    viaNullLiteral = String.valueOf(null);
} catch (NullPointerException e) {
    viaNullLiteral = "抛了 NullPointerException";
}
System.out.println("String.valueOf(null)          -> " + viaNullLiteral);
// => String.valueOf(null)          -> 抛了 NullPointerException
System.out.println("String.valueOf((Object) null) -> " + String.valueOf((Object) null));
// => String.valueOf((Object) null) -> null
```
<!-- /doctest -->

**基本类型重载**

<!-- doctest java/lang/String/StaticFactory.java#valueOf-primitive -->
```java
System.out.println("boolean -> " + String.valueOf(true));
// => boolean -> true
System.out.println("char    -> " + String.valueOf('a'));
// => char    -> a
System.out.println("int     -> " + String.valueOf(42));
// => int     -> 42
System.out.println("long    -> " + String.valueOf(1234567890123L));
// => long    -> 1234567890123
System.out.println("float   -> " + String.valueOf(0.1F));
// => float   -> 0.1
System.out.println("double  -> " + String.valueOf(1.0E20));
// => double  -> 1.0E20
```
<!-- /doctest -->

**浮点输出与对象身份**

<!-- doctest java/lang/String/StaticFactory.java#valueOf-primitive-format -->
```java
System.out.println("double 1e-3  -> " + String.valueOf(1e-3));
// => double 1e-3  -> 0.001
System.out.println("double 1e7   -> " + String.valueOf(1e7));
// => double 1e7   -> 1.0E7
System.out.println("double 0.1   -> " + String.valueOf(0.1));
// => double 0.1   -> 0.1
System.out.println("valueOf(1) == \"1\" -> " + (String.valueOf(1) == "1"));
// => valueOf(1) == "1" -> false
```
<!-- /doctest -->

**char[] 拷贝**

<!-- doctest java/lang/String/StaticFactory.java#valueOf-char-array -->
```java
char[] data = {'j', 'a', 'v', 'a'};
String made = String.valueOf(data);
data[0] = 'J';
System.out.println("valueOf(char[])       -> " + made);
// => valueOf(char[])       -> java
System.out.println("改数组后 made         -> " + made);
// => 改数组后 made         -> java
System.out.println("改数组后 data         -> " + Arrays.toString(data));
// => 改数组后 data         -> [J, a, v, a]
System.out.println("valueOf((Object) data) -> " + String.valueOf((Object) data).startsWith("[C@"));
// => valueOf((Object) data) -> true
```
<!-- /doctest -->

**char[] 的 null 与空数组**

<!-- doctest java/lang/String/StaticFactory.java#valueOf-char-array-null -->
```java
try {
    String.valueOf((char[]) null);
} catch (NullPointerException e) {
    System.out.println("valueOf((char[]) null) -> NullPointerException");
// => valueOf((char[]) null) -> NullPointerException
}
System.out.println("空数组                 -> [" + String.valueOf(new char[0]) + "]");
// => 空数组                 -> []
```
<!-- /doctest -->

**char[] 区间**

<!-- doctest java/lang/String/StaticFactory.java#valueOf-char-range -->
```java
char[] data2 = "hello".toCharArray();
System.out.println("offset 1, count 3 -> " + String.valueOf(data2, 1, 3));
// => offset 1, count 3 -> ell
System.out.println("count 0           -> [" + String.valueOf(data2, 5, 0) + "]");
// => count 0           -> []
System.out.println("offset 0, count 5 -> " + String.valueOf(data2, 0, 5));
// => offset 0, count 5 -> hello
```
<!-- /doctest -->

**char[] 区间越界**

<!-- doctest java/lang/String/StaticFactory.java#valueOf-char-range-bounds -->
```java
char[] data3 = "hello".toCharArray();
try { String.valueOf(data3, 3, 3); } catch (StringIndexOutOfBoundsException e) {
    System.out.println("offset+count>length -> StringIndexOutOfBoundsException");
// => offset+count>length -> StringIndexOutOfBoundsException
}
try { String.valueOf(data3, -1, 2); } catch (StringIndexOutOfBoundsException e) {
    System.out.println("offset<0            -> StringIndexOutOfBoundsException");
// => offset<0            -> StringIndexOutOfBoundsException
}
try { String.valueOf((char[]) null, 0, 1); } catch (NullPointerException e) {
    System.out.println("data 为 null        -> NullPointerException");
// => data 为 null        -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#valueOf-Object, java.lang.String#valueOf-boolean, java.lang.String#valueOf-char, java.lang.String#valueOf-char-2, java.lang.String#valueOf-char-int-int, java.lang.String#valueOf-double, java.lang.String#valueOf-float, java.lang.String#valueOf-int, java.lang.String#valueOf-long}}

## 参见

- {{Jref java.lang.String#copyValueOf-char}} —— 与 `valueOf(char[])` 完全等价的老名字
- {{Jref java.lang.String#toString}} —— 实例方法，返回自身；在 `null` 上调用会抛异常
- {{Jref java.lang.String#format-String-Object}} —— 需要宽度、精度、千分位时用它
- {{Jref java.lang.String#String-char}} —— 构造器写法 `new String(char[])`
