---
title: Currency
compat: java.util.Currency
---

# Currency

**`Currency`** 表示一种货币，按 ISO 4217 货币代码标识（例如 `USD`、`EUR`、`JPY`），提供货币代码、数值代码、默认小数位数、符号和本地化显示名。

## 描述

`Currency` 代表一种货币，每种货币由 ISO 4217 货币代码唯一标识。某个货币代码在整个运行时里**最多只有一个 `Currency` 实例**：类没有公开构造器，必须通过 `getInstance` 工厂方法取得，因此可以直接用 `==` 比较两个 `Currency`。

```java
public final class Currency implements java.io.Serializable
```

常用成员一览：

| 场景 | 成员 | 说明 |
|---|---|---|
| 取得实例 | {{Jref java.util.Currency#getInstance}} | 按 ISO 4217 代码或 `Locale` 的国家取得单例 |
| 查看全部可用货币 | {{Jref java.util.Currency#getAvailableCurrencies}} | 返回可用货币集合的副本，可能包含已废止的代码 |
| 读取基本信息 | {{Jref java.util.Currency#getCurrencyCode}}、{{Jref java.util.Currency#getNumericCode}} | 字母代码与数字代码 |
| 小数位与符号 | {{Jref java.util.Currency#getDefaultFractionDigits}}、{{Jref java.util.Currency#getSymbol}} | 格式化金额时用到的位数与符号 |
| 本地化名称 | {{Jref java.util.Currency#getDisplayName}} | 面向用户展示的货币名称 |
| 字符串表示 | {{Jref java.util.Currency#toString}} | 就是 ISO 4217 货币代码 |

运行时的货币数据可以用系统属性 `java.util.currency.data` 覆盖：属性值是某个 properties 文件的位置，文件内容是“ISO 3166 国家代码 = ISO 4217 货币数据”的键值对。值由三个 ISO 4217 字段组成（字母代码、数字代码、小数位数），用逗号分隔；以 `#` 开头的行是注释。每条记录末尾还可以再跟一个可选的 UTC 时间戳（同样用逗号分隔），表示新数据从何时起生效，格式为 ISO 8601 的 `yyyy-MM-dd'T'HH:mm:ss`。如果时间戳格式正确，那么只有当 `Currency` 类加载时的当前 UTC 日期晚于该时刻，运行时才采用新数据。语法不合法的条目会被忽略，文件里的其余条目照常处理；出现重复国家代码时，该货币信息的行为未定义，其余条目仍会继续处理。

官方给出了两份示例。第一份直接把日本的货币数据替换为 `JPZ`：

```properties
# 示例货币属性
JP=JPZ,999,0
```

第二份为日本货币数据带上切换时间戳：

```properties
# 带切换日期的示例货币属性
JP=JPZ,999,0,2014-01-01T00:00:00
```

只有当 `Currency` 类在 2014 年 1 月 1 日 00:00:00 GMT 之后加载时，后一份才会替换日本的货币数据。更多信息可参考 ISO 网站上的 ISO 4217 货币代码说明。

## 示例

<!-- doctest java/util/Currency/CurrencyJob079.java#class-overview -->
```java
Currency overview = Currency.getInstance("USD");
System.out.println("代码: " + overview.getCurrencyCode());
// => 代码: USD
System.out.println("符号 (Locale.US): " + overview.getSymbol(Locale.US));
// => 符号 (Locale.US): $
System.out.println("名称 (Locale.JAPAN): " + overview.getDisplayName(Locale.JAPAN));
// => 名称 (Locale.JAPAN): 米ドル
System.out.println("是否同一实例: " + (overview == Currency.getInstance(Locale.US)));
// => 是否同一实例: true
```
<!-- /doctest -->

{{Members java.util.Currency}}

## 版本兼容性

{{Compat java.util.Currency}}

{{MemberCompat java.util.Currency}}

## 参见

- [`java.util`](../index.md)：本包全部类型
- [`Locale`](../Locale/index.md)：`getInstance(Locale)` 按 `Locale` 的国家代码确定货币
