---
title: Integer
compat: java.lang.Integer
---

# Integer

**`Integer`** 是基本类型 `int` 的包装类：把 `int` 装箱成对象（缓存 `-128 ~ 127`），也是 `parseInt`、进制转换和整套位运算工具的宿主。

## 描述

`Integer` 是 8 个包装类里最常打交道的一个。除了 5 个字段和 2 个构造器，40 多个方法分四类角色：

- **装箱与拆箱**：`valueOf` / `intValue` 系列撑起自动装箱，`equals` / `compareTo` / `hashCode` 让 `Integer` 能进集合。**两个构造器从 JDK 9 起废弃**，装箱永远走 `valueOf`。
- **解析与转换**：`parseInt` 把文本变成 `int`，`decode` 认 `0x` / `#` / 前导 `0` 三种进制记号，`toString(int, radix)` 与 `toHexString` 一族反着走；数值转换由继承自 `Number` 的 `byteValue` ~ `doubleValue` 承担。
- **位运算工具箱**：`bitCount`、`highestOneBit`、`rotateLeft`、`reverse`、`signum`……这些静态方法就是 `int` 的 32 个比特位的"操作面板"，JDK 里的 `HashMap`、`Arrays.sort` 都靠它们。
- **无符号算术**：`int` 本身没有无符号类型，JDK 1.8 起用 `compareUnsigned` / `divideUnsigned` / `toUnsignedLong` 这一组把 `int` 的 32 位**当无符号数**解释。

### 装箱缓存：-128 ~ 127

`valueOf(int)` 不一定新建对象：`-128 ~ 127` 落在 JVM 启动时就建好的缓存数组里，**同一数值返回同一个对象**，所以 `Integer.valueOf(127) == Integer.valueOf(127)` 是 `true`，超出这个范围就是两个对象。这是包装类比较必须用 `equals` 的根本原因（见 [valueOf()](#valueOf)）。

### int 的边界：回绕而非异常

`int` 是 32 位补码，`MAX_VALUE + 1` 回绕成 `MIN_VALUE`，不抛任何异常；`Math.abs(MIN_VALUE)` 没有对应的正数，结果还是它自己（见 [MAX_VALUE](#MAX_VALUE) / [MIN_VALUE](#MIN_VALUE)）。跨边界的比较要避开减法溢出，用 [compare](#compare)。

{{Members java.lang.Integer}}

## 字段 {#group-fields}

### BYTES {#BYTES}

常量：一个 `int` 占用的字节数，恒为 `4`（`SIZE / 8`）。JDK 1.8 起提供，写数组长度、算缓冲大小时比手写 `4` 自觉。

```java
public static final int BYTES
```

<!-- doctest java/lang/Integer/IntegerBasics.java#field-bytes -->
```java
System.out.println("一个 int 占 " + Integer.BYTES + " 字节，正好是 SIZE / 8");
// => 一个 int 占 4 字节，正好是 SIZE / 8
```
<!-- /doctest -->

### MAX_VALUE {#MAX_VALUE}

`int` 能表示的最大值 `2147483647`（2³¹ − 1）。补码表示下"最大值 + 1"回绕成最小值，没有异常。

```java
public static final int MAX_VALUE
```

<!-- doctest java/lang/Integer/IntegerBasics.java#field-max -->
```java
System.out.println("MAX_VALUE = " + Integer.MAX_VALUE);
// => MAX_VALUE = 2147483647
System.out.println("再加 1 就回绕成：" + (Integer.MAX_VALUE + 1));
// => 再加 1 就回绕成：-2147483648
```
<!-- /doctest -->

### MIN_VALUE {#MIN_VALUE}

`int` 能表示的最小值 `-2147483648`（−2³¹）。注意 `Math.abs(MIN_VALUE)` 仍是负数——补码里没有对应它的正数。

```java
public static final int MIN_VALUE
```

<!-- doctest java/lang/Integer/IntegerBasics.java#field-min -->
```java
System.out.println("MIN_VALUE = " + Integer.MIN_VALUE);
// => MIN_VALUE = -2147483648
System.out.println("取绝对值还是它自己（没有对应的正数）：" + (Math.abs(Integer.MIN_VALUE) == Integer.MIN_VALUE));
// => 取绝对值还是它自己（没有对应的正数）：true
```
<!-- /doctest -->

### SIZE {#SIZE}

常量：`int` 的二进制位数，恒为 `32`。JDK 1.5 起提供，比 `BYTES` 早一个版本。

```java
public static final int SIZE
```

<!-- doctest java/lang/Integer/IntegerBasics.java#field-size -->
```java
System.out.println("SIZE = " + Integer.SIZE);
// => SIZE = 32
System.out.println("MAX_VALUE 的二进制正好 31 位：" + Integer.toBinaryString(Integer.MAX_VALUE).length());
// => MAX_VALUE 的二进制正好 31 位：31
```
<!-- /doctest -->

### TYPE {#TYPE}

`int` 这个基本类型自己的 `Class` 对象，即 `int.class`。反射里判断"参数是不是 int"就靠它（`Integer.TYPE == int.class`，而 `Integer.class` 是包装类自己）。

```java
public static final Class<Integer> TYPE
```

<!-- doctest java/lang/Integer/IntegerBasics.java#field-type -->
```java
System.out.println("TYPE 就是 int.class：" + (Integer.TYPE == int.class));
// => TYPE 就是 int.class：true
System.out.println("它的名字：" + Integer.TYPE.getName());
// => 它的名字：int
```
<!-- /doctest -->

## 构造函数 {#group-constructors}

### Integer(...) {#constructors}

两个构造器：接 `int` 或数字字符串。**JDK 9 起两者都废弃**（构建新实例一律用 [valueOf()](#valueOf)，走缓存）；新的代码永远不该写 `new Integer(...)`。

```java
@Deprecated(since = "9")
public Integer(int value)

@Deprecated(since = "9")
public Integer(String s) throws NumberFormatException
```

**参数**

- `value` —— 装箱的数值
- `s` —— 待解析的十进制字符串，规则与 `parseInt(String)` 一致，非法时抛 `NumberFormatException`

构造器**不走装箱缓存**：`new Integer(42)` 每次都建新对象，这也是它被废弃的理由之一。两个 `new` 出来的对象即使同值，`==` 也是 `false`：

<!-- doctest java/lang/Integer/IntegerBasics.java#ctor -->
```java
Integer a = new Integer(42);
Integer b = new Integer("42");
System.out.println("new Integer(42) -> " + a + "，new Integer(\"42\") -> " + b);
// => new Integer(42) -> 42，new Integer("42") -> 42
System.out.println("两个对象用 == 比是 false：" + (a == b));
// => 两个对象用 == 比是 false：false
System.out.println("但 equals 是 true：" + a.equals(b));
// => 但 equals 是 true：true
```
<!-- /doctest -->

## 实例方法 {#group-methods}

### bitCount() {#bitCount}

静态工具：数一个 `int` 二进制补码表示里**有多少个 1**。JDK 1.5 起，内部是位运算巧妙实现（不是逐位循环）。`HashMap` 的 `hash` 扰动、`Arrays.binarySearch` 的分支都受它影响。

```java
public static int bitCount(int i)
```

**参数**：`i` —— 待计数的数。**返回**：1 的个数。负数按补码全 32 位计数，`-1` 全是 1，得 32。

<!-- doctest java/lang/Integer/IntegerBits.java#bit-count -->
```java
System.out.println("bitCount(0xFF) = " + Integer.bitCount(0xFF));
// => bitCount(0xFF) = 8
System.out.println("bitCount(-1) = " + Integer.bitCount(-1));
// => bitCount(-1) = 32
```
<!-- /doctest -->

### byteValue() {#byteValue}

继承自 `Number`：把包装的数值**窄化成 `byte`**。高 24 位直接截断，不做范围检查、不抛异常——300 变 44、65535 变 -1，全看截断后的 8 位补码。

```java
public byte byteValue()
```

**返回**：截断到 8 位后的值。

<!-- doctest java/lang/Integer/IntegerBasics.java#bytevalue -->
```java
System.out.println("300 截成 byte：" + Integer.valueOf(300).byteValue());
// => 300 截成 byte：44
System.out.println("-1 截成 byte：" + Integer.valueOf(-1).byteValue());
// => -1 截成 byte：-1
```
<!-- /doctest -->

**参见**：[shortValue()](#shortValue) / [intValue()](#intValue) —— 同族窄化，位数不同

### compare() {#compare}

静态工具：数值比较两个 `int`，返回 `-1` / `0` / `1`。与 `x - y` 的差值不同，它**不溢出**——`MAX_VALUE` 和 `-1` 相减会回绕成正数，`compare` 不会。JDK 1.7 起。

```java
public static int compare(int x, int y)
```

**参数**：`x`、`y` —— 两个待比较的数。**返回**：`x < y` 为负数、相等为 `0`、`x > y` 为正数。

<!-- doctest java/lang/Integer/IntegerBasics.java#compare -->
```java
System.out.println("compare(1, 2) = " + Integer.compare(1, 2));
// => compare(1, 2) = -1
System.out.println("compare(2, 2) = " + Integer.compare(2, 2));
// => compare(2, 2) = 0
System.out.println("compare(3, 2) = " + Integer.compare(3, 2));
// => compare(3, 2) = 1
System.out.println("MAX_VALUE 减 -1 会溢出，compare 不会：" + Integer.compare(Integer.MAX_VALUE, -1));
// => MAX_VALUE 减 -1 会溢出，compare 不会：1
```
<!-- /doctest -->

### compareTo() {#compareTo}

实现 `Comparable<Integer>`：按数值比较两个 `Integer` 对象。排序、`TreeMap` 的键都靠它。null 参数抛 `NullPointerException`。JDK 1.2 起（接口方法）。

```java
public int compareTo(Integer anotherInteger)
```

**参数**：`anotherInteger` —— 待比较的对象，不能为 `null`。**返回**：`-1` / `0` / `1`。

<!-- doctest java/lang/Integer/IntegerBasics.java#compareto -->
```java
System.out.println("5 比 9：" + Integer.valueOf(5).compareTo(Integer.valueOf(9)));
// => 5 比 9：-1
System.out.println("9 比 5：" + Integer.valueOf(9).compareTo(Integer.valueOf(5)));
// => 9 比 5：1
System.out.println("7 比 7：" + Integer.valueOf(7).compareTo(Integer.valueOf(7)));
// => 7 比 7：0
```
<!-- /doctest -->

**参见**：[compare()](#compare) —— 不装箱、不判空，纯数值版本

### compareUnsigned() {#compareUnsigned}

把两个 `int` 的 32 位**当无符号数**比较。`-1` 的位模式按无符号解释是 4294967295，比 1 大。JDK 1.8 起。

```java
public static int compareUnsigned(int x, int y)
```

**返回**：按无符号解释后 `x < y` 为负数、相等为 `0`、`x > y` 为正数。

<!-- doctest java/lang/Integer/IntegerArith.java#compare-unsigned -->
```java
System.out.println("有符号比较 -1 < 1：" + Integer.compare(-1, 1));
// => 有符号比较 -1 < 1：-1
System.out.println("无符号比较把 -1 当 4294967295 > 1：" + Integer.compareUnsigned(-1, 1));
// => 无符号比较把 -1 当 4294967295 > 1：1
```
<!-- /doctest -->

### decode() {#decode}

把字符串解码成 `Integer`，比 `parseInt` 多认三种进制**记号**：`0x` / `0X` 前缀是十六进制、`#` 前缀也是十六进制、前导 `0` 是八进制，没记号按十进制。适合解析用户输入的"带前缀"写法（`#1f` 这种常见于配置文件）。JDK 1.0 起。

```java
public static Integer decode(String nm) throws NumberFormatException
```

**参数**：`nm` —— 待解码字符串，可带正负号。**返回**：包装对象。`"31"`、`"0x1f"`、`"#1f"`、`"037"` 得到同一个数 31。

<!-- doctest java/lang/Integer/IntegerParse.java#decode -->
```java
System.out.println("decode(\"31\") = " + Integer.decode("31"));
// => decode("31") = 31
System.out.println("decode(\"0x1f\") = " + Integer.decode("0x1f"));
// => decode("0x1f") = 31
System.out.println("decode(\"#1f\") = " + Integer.decode("#1f"));
// => decode("#1f") = 31
System.out.println("decode(\"037\")（前导 0 是八进制）= " + Integer.decode("037"));
// => decode("037")（前导 0 是八进制）= 31
System.out.println("decode(\"-0x10\") = " + Integer.decode("-0x10"));
// => decode("-0x10") = -16
```
<!-- /doctest -->

**参见**：[parseInt()](#parseInt) —— 只认纯数字（可带符号），进制由参数显式给

### divideUnsigned() {#divideUnsigned}

把两个 `int` 当 32 位**无符号数**做除法。有符号除法 `-1 / 2` 得 0（往零取整），无符号解释下 `-1` 是 4294967295，除以 2 得 2147483647。除数为 0 抛 `ArithmeticException`。JDK 1.8 起。

```java
public static int divideUnsigned(int dividend, int divisor)
```

**返回值**：无符号商，类型仍是 `int`——结果超过 2³¹−1 时位模式看起来像负数（`divideUnsigned(-1, 2)` 得 2147483647）。除数为 `0` 抛 `ArithmeticException`。

<!-- doctest java/lang/Integer/IntegerArith.java#divide-unsigned -->
```java
System.out.println("-1 / 2 = " + (-1 / 2));
// => -1 / 2 = 0
System.out.println("divideUnsigned(-1, 2) = " + Integer.divideUnsigned(-1, 2));
// => divideUnsigned(-1, 2) = 2147483647
```
<!-- /doctest -->

**参见**：[remainderUnsigned()](#remainderUnsigned) —— 对应的无符号取余

### doubleValue() {#doubleValue}

继承自 `Number`：把数值放大成 `double`。`double` 有 53 位尾数，**任何 `int` 都能精确表示**——这是 8 个窄化方法里唯一"无损"的方向。

```java
public double doubleValue()
```

**返回值**：同一个数值的 `double`，任何 `int` 都能精确表示，不损失精度。

<!-- doctest java/lang/Integer/IntegerBasics.java#doublevalue -->
```java
System.out.println("16777217 转 double 仍然精确：" + Integer.valueOf(16777217).doubleValue());
// => 16777217 转 double 仍然精确：1.6777217E7
```
<!-- /doctest -->

### equals() {#equals}

覆写 `Object.equals`：**按数值比较**（拆箱后 `==`），类型不同（哪怕值相等）或 `null` 都返回 `false`。包装类 `==` 比的是对象身份，受装箱缓存影响时真时假，比较一律用 `equals`。

```java
public boolean equals(Object obj)
```

**参数**：`obj` —— 待比较对象。**返回**：`obj` 是 `Integer` 且数值相等时 `true`。`Integer.valueOf(42).equals(42L)` 是 `false`——`Long` 不是 `Integer`。

<!-- doctest java/lang/Integer/IntegerBasics.java#equals -->
```java
Integer x = Integer.valueOf(42);
System.out.println("同值 Integer：" + x.equals(Integer.valueOf(42)));
// => 同值 Integer：true
System.out.println("同值 Long（类型不同）：" + x.equals(42L));
// => 同值 Long（类型不同）：false
System.out.println("和 null：" + x.equals(null));
// => 和 null：false
```
<!-- /doctest -->

**参见**：{{Jref java.lang.Object#equals}} —— 通用契约：`equals` / `hashCode` / `toString` 一起覆写

### floatValue() {#floatValue}

继承自 `Number`：把数值转 `float`。**`float` 尾数只有 24 位，16777217（2²⁴+1）就存不准了**，会舍入到 16777216——钱数、ID 转成 `float` 必然踩坑。

```java
public float floatValue()
```

**返回值**：同一个数值的 `float`，超过 2²⁴ 的部分会被舍入（16777217 变成 1.6777216E7）。

<!-- doctest java/lang/Integer/IntegerBasics.java#floatvalue -->
```java
System.out.println("16777217 转 float：" + Integer.valueOf(16777217).floatValue());
// => 16777217 转 float：1.6777216E7
```
<!-- /doctest -->

### getInteger() {#getInteger}

读**系统属性**里的整数值，有三个重载：只有名字、带 `int` 默认值、带 `Integer` 默认值。属性不存在或不是数字时按默认值走（无默认版返回 `null`）。JDK 1.0 起。

```java
public static Integer getInteger(String nm)
public static Integer getInteger(String nm, int val)
public static Integer getInteger(String nm, Integer val)
```

**参数**：`nm` —— 属性名；`val` —— 属性缺省或解析失败时返回的默认值。

**返回值**：属性值对应的 `Integer`；属性不存在或不是合法十进制数时，返回你传入的默认值（无默认值的重载返回 `null`）。

它读的是 `System.getProperties()` 里的数，**只认十进制**，属性值是 `0x1f` 也不认（这不是 `decode`）：

<!-- doctest java/lang/Integer/IntegerParse.java#getinteger -->
```java
System.setProperty("java-mdn.port", "2048");
System.setProperty("java-mdn.bad", "八零端口");
System.out.println("读存在的属性：" + Integer.getInteger("java-mdn.port"));
// => 读存在的属性：2048
System.out.println("读不存在的属性：" + Integer.getInteger("java-mdn.nope"));
// => 读不存在的属性：null
System.out.println("属性不是数字：" + Integer.getInteger("java-mdn.bad"));
// => 属性不是数字：null
System.out.println("不存在时用 int 默认值：" + Integer.getInteger("java-mdn.nope", 80));
// => 不存在时用 int 默认值：80
System.out.println("不是数字时用 Integer 默认值：" + Integer.getInteger("java-mdn.bad", Integer.valueOf(81)));
// => 不是数字时用 Integer 默认值：81
```
<!-- /doctest -->

### hashCode() {#hashCode}

两个重载：实例版返回**被包装的值本身**（`42` 的 `hashCode` 就是 42）；静态版（JDK 1.8 起）是同一规则对裸 `int` 的提取，写 `hash(Object)` 时用得上。

```java
public int hashCode()
public static int hashCode(int value)
```

**返回值**：实例版返回被包装的值本身（`42` 的 `hashCode` 是 42）；静态版对裸 `int` 是同一规则。

<!-- doctest java/lang/Integer/IntegerBasics.java#hashcode -->
```java
Integer y = Integer.valueOf(42);
System.out.println("hashCode() 直接就是值：" + y.hashCode());
// => hashCode() 直接就是值：42
System.out.println("静态 hashCode(int) 一样：" + Integer.hashCode(42));
// => 静态 hashCode(int) 一样：42
```
<!-- /doctest -->

### highestOneBit() {#highestOneBit}

静态位工具：只保留**最高位的 1**，其余位清零（100 = `1100100₂` → 64）。`x == highestOneBit(x) << 1` 恒成立时可判断 x 是 2 的幂。`0` 得 `0`。JDK 1.5 起。

```java
public static int highestOneBit(int i)
```

**返回值**：只保留最高位 1 的 `int`，其余位清零；参数为 `0` 时返回 `0`。

<!-- doctest java/lang/Integer/IntegerBits.java#highest-one-bit -->
```java
System.out.println("highestOneBit(100) = " + Integer.highestOneBit(100));
// => highestOneBit(100) = 64
System.out.println("highestOneBit(0) = " + Integer.highestOneBit(0));
// => highestOneBit(0) = 0
```
<!-- /doctest -->

**参见**：[lowestOneBit()](#lowestOneBit) —— 对称的"只留最低位"

### intValue() {#intValue}

继承自 `Number` 的核心方法：**拆箱**，原样返回被包装的 `int`。自动拆箱（`Integer n; int x = n;`）编译后就调用它，`null` 引用拆箱抛 `NullPointerException`。

```java
public int intValue()
```

**返回值**：被包装的值本身——拆箱就是调它，不会创建新对象。

<!-- doctest java/lang/Integer/IntegerBasics.java#intvalue -->
```java
Integer v = Integer.valueOf(-7);
System.out.println("intValue() 原样返回：" + v.intValue());
// => intValue() 原样返回：-7
```
<!-- /doctest -->

### longValue() {#longValue}

继承自 `Number`：**符号扩展**成 `long`。`long` 能装下所有 `int`，方向无损；负数扩展后高 32 位全是 1。

```java
public long longValue()
```

**返回值**：符号扩展后的 `long`，数值与原 `int` 相同（负数的高 32 位全是 1）。

<!-- doctest java/lang/Integer/IntegerBasics.java#longvalue -->
```java
System.out.println("-1 符号扩展成 long：" + Integer.valueOf(-1).longValue());
// => -1 符号扩展成 long：-1
```
<!-- /doctest -->

### lowestOneBit() {#lowestOneBit}

静态位工具：只保留**最低位的 1**（100 → 4），等价于老 trick `i & -i`（补码性质：`-i` 是 `i` 按位取反加一）。`0` 得 `0`。JDK 1.5 起。

```java
public static int lowestOneBit(int i)
```

**返回值**：只保留最低位 1 的 `int`；参数为 `0` 时返回 `0`。

<!-- doctest java/lang/Integer/IntegerBits.java#lowest-one-bit -->
```java
System.out.println("lowestOneBit(100) = " + Integer.lowestOneBit(100));
// => lowestOneBit(100) = 4
System.out.println("lowestOneBit(0) = " + Integer.lowestOneBit(0));
// => lowestOneBit(0) = 0
```
<!-- /doctest -->

### max() {#max}

静态工具：返回两者中较大的。语义与 `Math.max(int, int)` 完全一致，为了配合 Java 8 的函数式 API（`Integer::max` 直接当 `BinaryOperator` 用）而加入。JDK 1.8 起。

```java
public static int max(int a, int b)
```

**返回值**：两者中较大的 `int`；相等时返回第一个参数 `a`。

<!-- doctest java/lang/Integer/IntegerArith.java#max -->
```java
System.out.println("max(-5, 5) = " + Integer.max(-5, 5));
// => max(-5, 5) = 5
```
<!-- /doctest -->

**参见**：[min()](#min) / [sum()](#sum) —— 同批加入的同族方法

### min() {#min}

静态工具：返回两者中较小的。语义与 `Math.min(int, int)` 一致。JDK 1.8 起。

```java
public static int min(int a, int b)
```

**返回值**：两者中较小的 `int`；相等时返回第一个参数 `a`。

<!-- doctest java/lang/Integer/IntegerArith.java#min -->
```java
System.out.println("min(-5, 5) = " + Integer.min(-5, 5));
// => min(-5, 5) = -5
```
<!-- /doctest -->

### numberOfLeadingZeros() {#numberOfLeadingZeros}

静态位工具：数**最高位 1 前面**有几个 0（`1` 得 31）。`HashMap` 用它把哈希值折算成桶下标，`32 - numberOfLeadingZeros(x - 1)` 就是"向上取整到 2 的幂"的经典写法。`0` 得 32。JDK 1.5 起。

```java
public static int numberOfLeadingZeros(int i)
```

**返回值**：最高位 1 前面 0 的个数（`1` 得 31）；参数为 `0` 时返回 `32`。

<!-- doctest java/lang/Integer/IntegerBits.java#leading-zeros -->
```java
System.out.println("numberOfLeadingZeros(1) = " + Integer.numberOfLeadingZeros(1));
// => numberOfLeadingZeros(1) = 31
System.out.println("numberOfLeadingZeros(0) = " + Integer.numberOfLeadingZeros(0));
// => numberOfLeadingZeros(0) = 32
```
<!-- /doctest -->

**参见**：[numberOfTrailingZeros()](#numberOfTrailingZeros) —— 数最低位 1 后面的 0

### numberOfTrailingZeros() {#numberOfTrailingZeros}

静态位工具：数**最低位 1 后面**有几个 0（`8 = 1000₂` 得 3），等价于 `Integer.log2(i)` 的整数部分。`0` 得 32。JDK 1.5 起。

```java
public static int numberOfTrailingZeros(int i)
```

**返回值**：最低位 1 后面 0 的个数（`8` 得 3）；参数为 `0` 时返回 `32`。

<!-- doctest java/lang/Integer/IntegerBits.java#trailing-zeros -->
```java
System.out.println("numberOfTrailingZeros(8) = " + Integer.numberOfTrailingZeros(8));
// => numberOfTrailingZeros(8) = 3
System.out.println("numberOfTrailingZeros(0) = " + Integer.numberOfTrailingZeros(0));
// => numberOfTrailingZeros(0) = 32
```
<!-- /doctest -->

### parseInt() {#parseInt}

把字符串解析成 `int`，两个重载：纯十进制版本和显式进制版本。数字符串解析的**正统入口**，JDK 1.0 起。

```java
public static int parseInt(String s) throws NumberFormatException
public static int parseInt(String s, int radix) throws NumberFormatException
```

**参数**：`s` —— 待解析字符串，可带正负号，**不允许首尾空白**；`radix` —— 进制，2 ~ 36。**返回**：解析出的 `int`。

**所有非法输入一律 `NumberFormatException`**（运行时异常，不必显式捕获声明）：首尾空白、非法字符、超出 `int` 范围。要"宽松解析"先自己 `trim`：

<!-- doctest java/lang/Integer/IntegerParse.java#parse-int -->
```java
System.out.println("parseInt(\"42\") = " + Integer.parseInt("42"));
// => parseInt("42") = 42
System.out.println("parseInt(\"-42\") = " + Integer.parseInt("-42"));
// => parseInt("-42") = -42
System.out.println("parseInt(\"+7\") = " + Integer.parseInt("+7"));
// => parseInt("+7") = 7
System.out.println("parseInt(\"ff\", 16) = " + Integer.parseInt("ff", 16));
// => parseInt("ff", 16) = 255
try {
    Integer.parseInt(" 42");
} catch (NumberFormatException e) {
    System.out.println("前后带空格不认，抛 NumberFormatException");
// => 前后带空格不认，抛 NumberFormatException
}
try {
    Integer.parseInt("2147483648");
} catch (NumberFormatException e) {
    System.out.println("2147483648 超出 int 范围，抛 NumberFormatException");
// => 2147483648 超出 int 范围，抛 NumberFormatException
}
```
<!-- /doctest -->

**参见**：[decode()](#decode) —— 认 `0x` / `#` / 前导 0 记号；[valueOf()](#valueOf) —— 解析结果装箱版（结果相同，返回对象）

### parseUnsignedInt() {#parseUnsignedInt}

把字符串**当 32 位无符号数**解析，两个重载。文本范围因此扩到 `4294967295`，返回值仍是普通 `int`——4294967295 的位模式就是 `-1`。超出无符号范围抛 `NumberFormatException`。JDK 1.8 起。

```java
public static int parseUnsignedInt(String s) throws NumberFormatException
public static int parseUnsignedInt(String s, int radix) throws NumberFormatException
```

**返回值**：解析出的 `int`——按无符号解释，`4294967295` 的返回值和 `-1` 位模式相同。

<!-- doctest java/lang/Integer/IntegerParse.java#parse-unsigned -->
```java
System.out.println("parseUnsignedInt(\"4294967295\") = " + Integer.parseUnsignedInt("4294967295"));
// => parseUnsignedInt("4294967295") = -1
System.out.println("它的位模式和 -1 完全一样：" + (Integer.parseUnsignedInt("4294967295") == -1));
// => 它的位模式和 -1 完全一样：true
System.out.println("按 16 进制解析 ffffffff = " + Integer.parseUnsignedInt("ffffffff", 16));
// => 按 16 进制解析 ffffffff = -1
try {
    Integer.parseUnsignedInt("4294967296");
} catch (NumberFormatException e) {
    System.out.println("4294967296 超出 32 位无符号范围，抛 NumberFormatException");
// => 4294967296 超出 32 位无符号范围，抛 NumberFormatException
}
```
<!-- /doctest -->

**参见**：[toUnsignedLong()](#toUnsignedLong) —— 要"看到"真正的无符号值，先转 `long`

### remainderUnsigned() {#remainderUnsigned}

把两个 `int` 当 32 位**无符号数**取余。有符号 `-1 % 10` 得 `-1`，无符号解释下 `-1` 是 4294967295，除以 10 余 5。除数为 0 抛 `ArithmeticException`。JDK 1.8 起。

```java
public static int remainderUnsigned(int dividend, int divisor)
```

**返回值**：无符号余数，类型仍是 `int`（`remainderUnsigned(-1, 10)` 得 5）。除数为 `0` 抛 `ArithmeticException`。

<!-- doctest java/lang/Integer/IntegerArith.java#remainder-unsigned -->
```java
System.out.println("-1 % 10 = " + (-1 % 10));
// => -1 % 10 = -1
System.out.println("remainderUnsigned(-1, 10) = " + Integer.remainderUnsigned(-1, 10));
// => remainderUnsigned(-1, 10) = 5
```
<!-- /doctest -->

### reverse() {#reverse}

静态位工具：把 32 个比特位**整体镜像翻转**——第 0 位换到第 31 位，第 1 位换到第 30 位……JDK 1.5 起。

```java
public static int reverse(int i)
```

**返回值**：32 个比特位镜像翻转后的 `int`。

<!-- doctest java/lang/Integer/IntegerBits.java#reverse -->
```java
System.out.println("reverse(0x12345678) = " + Integer.toHexString(Integer.reverse(0x12345678)));
// => reverse(0x12345678) = 1e6a2c48
```
<!-- /doctest -->

**参见**：[reverseBytes()](#reverseBytes) —— 只按字节反转，保序更快

### reverseBytes() {#reverseBytes}

静态位工具：把 32 位**按 8 位一组反转**（大端 ↔ 小端）。`0x12345678` → `0x78563412`。读网络字节序、文件二进制格式时的标准操作。JDK 1.5 起。

```java
public static int reverseBytes(int i)
```

**返回值**：按字节反转后的 `int`（`0x12345678` → `0x78563412`）。

<!-- doctest java/lang/Integer/IntegerBits.java#reverse-bytes -->
```java
System.out.println("reverseBytes(0x12345678) = " + Integer.toHexString(Integer.reverseBytes(0x12345678)));
// => reverseBytes(0x12345678) = 78563412
```
<!-- /doctest -->

### rotateLeft() {#rotateLeft}

静态位工具：**循环左移**——移出的高位从最低位绕回来，不丢位。移位数按 33 取模（`rotateLeft(x, 33) == rotateLeft(x, 1)`），负移位数等于反向旋。对比普通 `<<`：最高位直接丢。JDK 1.5 起。

```java
public static int rotateLeft(int i, int distance)
```

**参数**：`i` —— 待旋转的数；`distance` —— 左旋位数，可负。

**返回值**：循环左移后的 `int`，位数移出多少就从另一头补回多少，不丢位。

<!-- doctest java/lang/Integer/IntegerBits.java#rotate-left -->
```java
int top = 0x80000001;
System.out.println("0x80000001 循环左移 1 位：" + Integer.toHexString(Integer.rotateLeft(top, 1)));
// => 0x80000001 循环左移 1 位：3
System.out.println("同样的数普通左移会丢掉最高位：" + Integer.toHexString(top << 1));
// => 同样的数普通左移会丢掉最高位：2
System.out.println("旋 33 位等于旋 1 位：" + Integer.toHexString(Integer.rotateLeft(top, 33)));
// => 旋 33 位等于旋 1 位：3
```
<!-- /doctest -->

**参见**：[rotateRight()](#rotateRight) —— 反方向

### rotateRight() {#rotateRight}

静态位工具：**循环右移**——低位绕回高位。与 [rotateLeft()](#rotateLeft) 互逆：`rotateRight(rotateLeft(x, d), d) == x`。JDK 1.5 起。

```java
public static int rotateRight(int i, int distance)
```

**返回值**：循环右移后的 `int`，与 `rotateLeft(i, -distance)` 等价。

<!-- doctest java/lang/Integer/IntegerBits.java#rotate-right -->
```java
System.out.println("3 循环右移 1 位：" + Integer.toHexString(Integer.rotateRight(3, 1)));
// => 3 循环右移 1 位：80000001
System.out.println("3 普通右移 1 位：" + Integer.toHexString(3 >>> 1));
// => 3 普通右移 1 位：1
```
<!-- /doctest -->

### shortValue() {#shortValue}

继承自 `Number`：把数值窄化成 `short`。高 16 位截断、不检查范围——65537 变 1。与 `byteValue` 一样是"看补码"而不是"看数值"。

```java
public short shortValue()
```

**返回值**：截断到 16 位后的 `short`，超出范围时不抛异常、直接回绕。

<!-- doctest java/lang/Integer/IntegerBasics.java#shortvalue -->
```java
System.out.println("300 截成 short：" + Integer.valueOf(300).shortValue());
// => 300 截成 short：300
System.out.println("65537 截成 short：" + Integer.valueOf(65537).shortValue());
// => 65537 截成 short：1
```
<!-- /doctest -->

### signum() {#signum}

静态工具：返回参数的**符号**——负数 `-1`、零 `0`、正数 `1`。比 `(x > 0) - (x < 0)` 写起来直观。JDK 1.5 起。

```java
public static int signum(int i)
```

**返回值**：符号值：负数 `-1`、零 `0`、正数 `1`。

<!-- doctest java/lang/Integer/IntegerBits.java#signum -->
```java
System.out.println("signum(-5) = " + Integer.signum(-5));
// => signum(-5) = -1
System.out.println("signum(0) = " + Integer.signum(0));
// => signum(0) = 0
System.out.println("signum(9) = " + Integer.signum(9));
// => signum(9) = 1
```
<!-- /doctest -->

### sum() {#sum}

静态工具：两数相加，等价于 `+`。为函数式 API（`Integer::sum` 当 `BinaryOperator`）而加入，**不做溢出保护**——`sum(MAX_VALUE, 1)` 回绕成负数。要防溢出用 `Math.addExact`。JDK 1.8 起。

```java
public static int sum(int a, int b)
```

**返回值**：两数之和，类型 `int`；溢出时回绕，不做检查。

<!-- doctest java/lang/Integer/IntegerArith.java#sum -->
```java
System.out.println("sum(MAX_VALUE, 1) 回绕成：" + Integer.sum(Integer.MAX_VALUE, 1));
// => sum(MAX_VALUE, 1) 回绕成：-2147483648
```
<!-- /doctest -->

### toBinaryString() {#toBinaryString}

静态工具：转**二进制字符串**，不带前缀、不看符号——负数直接是 32 位补码全貌。JDK 1.0.2 起。

```java
public static String toBinaryString(int i)
```

**返回**：无符号二进制文本，最高位的 0 略去（正数通常不满 32 位）。

<!-- doctest java/lang/Integer/IntegerBits.java#binary-string -->
```java
System.out.println("5 的二进制：" + Integer.toBinaryString(5));
// => 5 的二进制：101
System.out.println("-1 的二进制正好 32 位：" + Integer.toBinaryString(-1).length());
// => -1 的二进制正好 32 位：32
```
<!-- /doctest -->

**参见**：[toHexString()](#toHexString) / [toOctalString()](#toOctalString) —— 同族，进制不同；[toString(int, int)](#toString) —— 要符号时用它

### toHexString() {#toHexString}

静态工具：转**十六进制字符串**。负数按补码全 32 位输出（`-1` → `ffffffff`），没有负号。JDK 1.0.2 起。

```java
public static String toHexString(int i)
```

**返回值**：十六进制文本（小写、无 `0x` 前缀）；负数按补码给满 8 位，**不带负号**。

<!-- doctest java/lang/Integer/IntegerBits.java#hex-string -->
```java
System.out.println("255 的十六进制：" + Integer.toHexString(255));
// => 255 的十六进制：ff
System.out.println("-1 的十六进制是 8 位全 f：" + Integer.toHexString(-1));
// => -1 的十六进制是 8 位全 f：ffffffff
```
<!-- /doctest -->

### toOctalString() {#toOctalString}

静态工具：转**八进制字符串**。负数同样按补码全 32 位输出（`-1` → 37777777777）。JDK 1.0.2 起。

```java
public static String toOctalString(int i)
```

**返回值**：八进制文本；负数按补码给满 11 位，**不带负号**。

<!-- doctest java/lang/Integer/IntegerBits.java#octal-string -->
```java
System.out.println("255 的八进制：" + Integer.toOctalString(255));
// => 255 的八进制：377
System.out.println("-1 的八进制：" + Integer.toOctalString(-1));
// => -1 的八进制：37777777777
```
<!-- /doctest -->

### toString() {#toString}

三个重载：实例版转十进制、静态版（`toString(int)`）同样十进制、带进制版（`toString(int, radix)`）转 2 ~ 36 进制。合并成一个小节：**进制版带负号，`toXxxString` 一族不带**——这是两族方法最实质的区别。

```java
public String toString()
public static String toString(int i)
public static String toString(int i, int radix)
```

**参数**：`i` —— 待转换的数；`radix` —— 目标进制，2 ~ 36。

**返回值**：三个重载都返回 `String`：前两个是十进制、负数带负号；进制版按 `radix` 输出，同样带负号。

**实例版与静态版**（静态版 JDK 1.0 起就有，实例版随类本身）：

<!-- doctest java/lang/Integer/IntegerBasics.java#tostring -->
```java
Integer z = Integer.valueOf(42);
System.out.println(z.toString());
// => 42
System.out.println("拼字符串时自动调用：" + ("值=" + z));
// => 拼字符串时自动调用：值=42
```
<!-- /doctest -->

`toString(int)` 与实例版结果一致，通常直接用静态版（不必装箱）：

<!-- doctest java/lang/Integer/IntegerBasics.java#tostring-int -->
```java
System.out.println(Integer.toString(255));
// => 255
System.out.println(Integer.toString(-255));
// => -255
```
<!-- /doctest -->

**带进制的版本**（JDK 1.0 起）：负数带负号，这是它和 [toHexString()](#toHexString) 一族的本质差异。**radix 越界不出异常，静默退回十进制**——这是 javadoc 明文写的行为，写错了不会有任何提示：

<!-- doctest java/lang/Integer/IntegerBasics.java#tostring-radix -->
```java
System.out.println("255 的十六进制：" + Integer.toString(255, 16));
// => 255 的十六进制：ff
System.out.println("-255 的十六进制带负号：" + Integer.toString(-255, 16));
// => -255 的十六进制带负号：-ff
System.out.println("5 的二进制：" + Integer.toString(5, 2));
// => 5 的二进制：101
System.out.println("进制越界不出异常，退回十进制：" + Integer.toString(5, 37));
// => 进制越界不出异常，退回十进制：5
```
<!-- /doctest -->

### toUnsignedLong() {#toUnsignedLong}

把 `int` 的 32 位**当无符号数**放大成 `long`（零扩展而不是符号扩展）。`-1` 因此变成 4294967295，`MIN_VALUE` 变成 2147483648——`long` 装得下全部 32 位无符号值。JDK 1.8 起。

```java
public static long toUnsignedLong(int x)
```

**返回值**：零扩展后的 `long`，范围 `0 ~ 4294967295`，符号位当成数值的一部分。

<!-- doctest java/lang/Integer/IntegerArith.java#unsigned-long -->
```java
System.out.println("toUnsignedLong(-1) = " + Integer.toUnsignedLong(-1));
// => toUnsignedLong(-1) = 4294967295
System.out.println("toUnsignedLong(MIN_VALUE) = " + Integer.toUnsignedLong(Integer.MIN_VALUE));
// => toUnsignedLong(MIN_VALUE) = 2147483648
```
<!-- /doctest -->

### toUnsignedString() {#toUnsignedString}

两个重载：把 `int` 当无符号数转**十进制**或**指定进制**字符串。与 [toUnsignedLong()](#toUnsignedLong) 同一套解释规则。JDK 1.8 起。

```java
public static String toUnsignedString(int i)
public static String toUnsignedString(int i, int radix)
```

**返回值**：按无符号解释的字符串，**不带负号**（`-1` → `4294967295`）；进制版同规则但换进制。

<!-- doctest java/lang/Integer/IntegerBits.java#unsigned-string -->
```java
System.out.println("把 -1 当无符号数转十进制：" + Integer.toUnsignedString(-1));
// => 把 -1 当无符号数转十进制：4294967295
System.out.println("和 toUnsignedLong 的结果一致：" + (Long.parseLong(Integer.toUnsignedString(-1)) == Integer.toUnsignedLong(-1)));
// => 和 toUnsignedLong 的结果一致：true
```
<!-- /doctest -->

带进制的版本同样负数无符号化：

<!-- doctest java/lang/Integer/IntegerBits.java#unsigned-string-radix -->
```java
System.out.println("-1 的无符号十六进制：" + Integer.toUnsignedString(-1, 16));
// => -1 的无符号十六进制：ffffffff
System.out.println("-1 的无符号二进制长度：" + Integer.toUnsignedString(-1, 2).length());
// => -1 的无符号二进制长度：32
```
<!-- /doctest -->

### valueOf() {#valueOf}

三个重载：`valueOf(int)`（JDK 1.5 起，自动装箱走的就是它）、`valueOf(String)` 与 `valueOf(String, int)`（JDK 1.0 起，解析规则同 `parseInt`）。**装箱永远走它，不走构造器**。

```java
public static Integer valueOf(int i)
public static Integer valueOf(String s) throws NumberFormatException
public static Integer valueOf(String s, int radix) throws NumberFormatException
```

**参数**：`i` —— 待装箱的值；`s` —— 数字字符串；`radix` —— 解析进制（`valueOf("ff", 16)` 得 255）。

**返回值**：装箱后的 `Integer`：`-128 ~ 127` 从缓存取（同值同对象），范围外每次新建；字符串重载等价于 `parseInt` 再装箱。

`valueOf(int)` 的核心价值是**装箱缓存**：`-128 ~ 127` 落在启动时建好的缓存数组里，同值同对象；范围外每次新建。这就是 `==` 比较时真时假的根源——**比较永远用 `equals`**：

<!-- doctest java/lang/Integer/IntegerBasics.java#valueof -->
```java
Integer c1 = Integer.valueOf(127);
Integer c2 = Integer.valueOf(127);
System.out.println("127 两次装箱同一个对象：" + (c1 == c2));
// => 127 两次装箱同一个对象：true
Integer d1 = Integer.valueOf(1000);
Integer d2 = Integer.valueOf(1000);
System.out.println("1000 两次装箱是两个对象：" + (d1 == d2));
// => 1000 两次装箱是两个对象：false
System.out.println("valueOf(\"ff\", 16) = " + Integer.valueOf("ff", 16));
// => valueOf("ff", 16) = 255
```
<!-- /doctest -->

**参见**：[parseInt()](#parseInt) —— 只要 `int` 不要对象时，少一层装箱

## 版本兼容性

`Integer` 从 JDK 1.0 就有，54 个成员里最晚加入的是 JDK 1.8 的无符号算术与 `BYTES` / `sum` / `max` / `min` / `hashCode(int)` 一批；三个进制字符串方法细标为 1.0.2。构造器两个重载自 JDK 9 起废弃：

{{Compat java.lang.Integer}}

{{MemberCompat java.lang.Integer}}

## 参见

- [valueOf()](#valueOf) / [equals()](#equals) —— 装箱缓存与 `==` 陷阱
- [parseInt()](#parseInt) / [decode()](#decode) / [toString()](#toString) —— 文本 ↔ 数值互转
- {{Jref java.lang.String#format-String-Object}} —— 要宽度、千分位等格式控制时，从 int 到字符串的另一条路
- [Object](../Object/index.md) —— `equals` / `hashCode` / `toString` 的通用契约
- [`java.lang`](../index.md) —— 本包全部类型
