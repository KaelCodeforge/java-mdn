---
title: isCompatibleWith()
compat: java.lang.Package#isCompatibleWith
---

# isCompatibleWith()

```java
public boolean isCompatibleWith(String desired)
```

## 描述

把本包的**规范版本**（specification version）与期望版本 `desired` 比较：本包版本**大于或等于** `desired` 时返回 `true`，说明实现满足该规范版本的要求。

版本号由点号分隔的非负十进制整数组成（例如 `2.0`、`1.2.3.4`），比较时按段从左到右依次进行：

1. 取出期望版本和规范版本对应的下一段，各自按十进制整数解析；
2. 本包的值更大就返回 `true`，更小就返回 `false`；
3. 相等则跳过点号继续比较下一段；某一边没有更多段时按 `0` 参与比较；
4. 所有段都相等时返回 `true`。

所以 `2.3` 满足 `2.1`、`2.3`、`2.3.0`，但不满足 `2.3.1` 或 `2.4`。

如果包本身没有规范版本（值为 `null` 或空串），无法比较，直接抛出 `NumberFormatException`（消息为 `Empty version string`），而不是返回 `false`。

## 参数

<dl class="api-list">
<dt><code>desired</code></dt>
<dd>期望的规范版本字符串，要求是点号分隔的非负十进制整数，例如 <code>2.1</code>。前导零允许出现。传入 <code>null</code> 会在内部拆分字符串时抛出 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

返回 `boolean`：本包的规范版本号大于或等于 `desired` 时为 `true`，否则为 `false`。当本包规范版本与期望版本逐段相等，或本包多出的低位段全为 `0` 时，也返回 `true`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 本包没有规范版本（`null` 或空串） | `NumberFormatException` |
| `desired` 为空串、含非数字分量或负数等不符合点分格式 | `NumberFormatException` |
| `desired` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/lang/Package/PackageJob052.java#isCompatibleWith-basic -->
```java
Package spec23 = manifestPackage("2.3", false);
System.out.println("规范 2.3 满足 2.1: " + spec23.isCompatibleWith("2.1"));
// => 规范 2.3 满足 2.1: true
System.out.println("规范 2.3 满足 2.3: " + spec23.isCompatibleWith("2.3"));
// => 规范 2.3 满足 2.3: true
System.out.println("规范 2.3 满足 2.3.0: " + spec23.isCompatibleWith("2.3.0"));
// => 规范 2.3 满足 2.3.0: true
System.out.println("规范 2.3 不满足 2.3.1: " + spec23.isCompatibleWith("2.3.1"));
// => 规范 2.3 不满足 2.3.1: false
System.out.println("规范 2.3 不满足 2.4: " + spec23.isCompatibleWith("2.4"));
// => 规范 2.3 不满足 2.4: false
System.out.println("规范 2.3 不满足 3: " + spec23.isCompatibleWith("3"));
// => 规范 2.3 不满足 3: false
```
<!-- /doctest -->

规范版本为 `2.3` 的包：期望 `2.1`、`2.3` 或 `2.3.0` 都满足；期望 `2.3.1`、`2.4`、`3` 则不满足。

<!-- doctest java/lang/Package/PackageJob052.java#isCompatibleWith-exception -->
```java
Package spec23b = manifestPackage("2.3", false);
Package noSpec = annotatedPackage();
try {
    noSpec.isCompatibleWith("1.0");
} catch (NumberFormatException e) {
    System.out.println("包没有规范版本: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => 包没有规范版本: NumberFormatException，消息: Empty version string
}
try {
    spec23b.isCompatibleWith("");
} catch (NumberFormatException e) {
    System.out.println("desired 为空串: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => desired 为空串: NumberFormatException，消息: For input string: ""
}
try {
    spec23b.isCompatibleWith("2.x");
} catch (NumberFormatException e) {
    System.out.println("desired 含非数字分量: " + e.getClass().getSimpleName());
// => desired 含非数字分量: NumberFormatException
}
try {
    spec23b.isCompatibleWith(null);
} catch (NullPointerException e) {
    System.out.println("desired 为 null 抛: " + e.getClass().getSimpleName());
// => desired 为 null 抛: NullPointerException
}
```
<!-- /doctest -->

没有规范版本、期望版本格式不对、期望版本为 `null`，是三种不同的失败方式。

## 版本兼容性

{{Compat java.lang.Package#isCompatibleWith}}

## 参见

- [`Package`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Package#getSpecificationVersion}} —— 参与比较的本包规范版本
- {{Jref java.lang.Package#getSpecificationTitle}} —— 规范标题
