---
title: Scanner
compat: java.util.Scanner
---

# Scanner

**`Scanner`** 是一个简单的文本扫描器：用正则表达式把输入切成 token，再按需把 token 解析成原始类型或字符串。

## 描述

`Scanner` 使用分隔符模式把输入拆成 token，默认分隔符匹配空白字符；得到的 token 可以用各种 `next` 方法转换成不同类型的值。例如从 `System.in` 读取一个整数只需 `new Scanner(System.in).nextInt()`；下面示例展示自定义分隔符、用一次正则取出多个分组以及像读文件那样循环读取。

```java
public final class Scanner implements java.util.Iterator<java.lang.String>, java.io.Closeable
```

**默认空白分隔符**

默认空白分隔符按 `Character.isWhitespace` 识别。`reset` 方法会把分隔符恢复为默认空白分隔符，不论之前是否修改过。

**分词与扫描**

`next`、`hasNext` 以及它们针对原始类型的配套方法（如 `nextInt`、`hasNextInt`）会先跳过匹配分隔符模式的输入，再尝试返回下一个 token。`hasNext` 和 `next` 都可能阻塞等待更多输入；`hasNext` 是否阻塞与对应的 `next` 方法是否阻塞没有必然联系。扫描操作也可能在等待输入时阻塞。

`findInLine`、`findWithinHorizon` 和 `skip` 则独立于分隔符模式工作：它们不考虑输入中的分隔符，直接用指定模式匹配，适合分隔符无关的特殊场景，同样可能阻塞等待输入。

**匹配失败与空 token**

当扫描器抛出 `InputMismatchException` 时，它不会越过导致异常的 token，因此这个 token 仍可通过其他方法取回或跳过。

视分隔符模式而定，可能返回空 token：例如模式 `\\s+` 会一次匹配多个分隔符实例，不会返回空 token；而模式 `\\s` 每次只跳过一个空白字符，可能产生空 token。

**输入来源与 I/O**

扫描器可以从任何实现 `Readable` 接口的对象读取文本。如果底层 `Readable` 的 `read` 方法抛出 `IOException`，扫描器会认为已经到达输入末尾；最近一次由底层来源抛出的 `IOException` 可以通过 `ioException` 方法获取。

关闭 `Scanner` 时，如果输入来源实现了 `Closeable`，来源也会被关闭。扫描器**不是线程安全的**，多线程共享时需要外部同步。除特别说明外，向任何方法传入 `null` 参数都会抛出 `NullPointerException`。

**进制**

扫描器默认按十进制解释数字，除非通过 `useRadix` 设置了其他进制；`reset` 会把进制恢复为默认的 10。

### 本地化数字

`Scanner` 既能识别标准格式的数字，也能识别扫描器所在区域设置（locale）的数字格式。初始区域设置是 `Locale.getDefault(Locale.Category.FORMAT)` 的返回值，可用 `useLocale` 修改；`reset` 会把它恢复为初始区域设置。

本地化格式由该区域的 `DecimalFormat` 及其 `DecimalFormatSymbols` 决定，涉及的参数包括：分组分隔符（`LocalGroupSeparator`）、小数分隔符（`LocalDecimalSeparator`）、正数前缀与后缀（`LocalPositivePrefix`、`LocalPositiveSuffix`）、负数前缀与后缀（`LocalNegativePrefix`、`LocalNegativeSuffix`）、`NaN` 的本地化写法（`LocalNaN`）以及无穷大的本地化写法（`LocalInfinity`）。

数字语法可以用下列正则语法描述，其中 `Rmax` 是所用进制的最大数字（十进制下为 9），`NonAsciiDigit` 是满足 `Character.isDigit` 的非 ASCII 字符，空白在这些正则表达式中不具意义：

- `Digit`：`[0-Rmax]` 或非 ASCII 数字；`Non0Digit`：`[1-Rmax]` 或非 ASCII 数字。
- `GroupedNumeral`：`Non0Digit` 加 0 到 2 个 `Digit`，后面可跟若干组「`LocalGroupSeparator` 加 3 个 `Digit`」。
- `Numeral`：若干 `Digit`，或者 `GroupedNumeral`。
- `Integer`：可选正负号加 `Numeral`，或者本地化正数前缀加 `Numeral` 加正数后缀，或者本地化负数前缀加 `Numeral` 加负数后缀。
- `DecimalNumeral`：`Numeral`，或者 `Numeral` 加 `LocalDecimalSeparator` 加若干 `Digit`，或者 `LocalDecimalSeparator` 加至少一个 `Digit`。
- `Exponent`：`[eE]` 加可选正负号加至少一个 `Digit`。
- `Decimal`：可选正负号加 `DecimalNumeral` 加可选 `Exponent`，或者带本地化正负前后缀的对应形式。
- `HexFloat`：`[-+]?0[xX][0-9a-fA-F]*\.[0-9a-fA-F]+([pP][-+]?[0-9]+)?`。
- `NonNumber`：`NaN`、`LocalNan`、`Infinity` 或 `LocalInfinity`；`SignedNonNumber` 允许前面带正负号或套上本地化正负前后缀。
- `Float`：`Decimal`、`HexFloat` 或 `SignedNonNumber` 的组合。

## 示例

**自定义分隔符**

<!-- doctest java/util/Scanner/ScannerJob027.java#class-basic -->
```java
Scanner sc = new Scanner("1 fish 2 fish red fish blue fish").useDelimiter("\\s*fish\\s*");
System.out.println(sc.nextInt());
// => 1
System.out.println(sc.nextInt());
// => 2
System.out.println(sc.next());
// => red
System.out.println(sc.next());
// => blue
sc.close();
```
<!-- /doctest -->

**用一次正则匹配取出多个分组**

<!-- doctest java/util/Scanner/ScannerJob027.java#class-find -->
```java
Scanner finder = new Scanner("1 fish 2 fish red fish blue fish");
finder.findInLine("(\\d+) fish (\\d+) fish (\\w+) fish (\\w+)");
MatchResult found = finder.match();
System.out.println(found.group(1));
// => 1
System.out.println(found.group(2));
// => 2
System.out.println(found.group(3));
// => red
System.out.println(found.group(4));
// => blue
finder.close();
```
<!-- /doctest -->

**像读文件那样循环读取**

<!-- doctest java/util/Scanner/ScannerJob027.java#class-file-loop -->
```java
Scanner numbers = new Scanner("10 20 30");
long total = 0;
while (numbers.hasNextLong()) {
    total += numbers.nextLong();
}
System.out.println("文件式循环求和: " + total);
// => 文件式循环求和: 60
numbers.close();
```
<!-- /doctest -->

{{Members java.util.Scanner}}

## 版本兼容性

{{Compat java.util.Scanner}}

{{MemberCompat java.util.Scanner}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`Iterator`](../Iterator/index.md) —— `Scanner` 实现了 `Iterator<String>`，但 `remove` 会抛 `UnsupportedOperationException`
- `java.io.Closeable` —— `Scanner` 实现 `Closeable`，关闭时会关闭底层来源
