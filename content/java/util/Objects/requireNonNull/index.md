---
title: requireNonNull()
compat: java.util.Objects#requireNonNull
---

# requireNonNull()

```java
public static T requireNonNull(T object)
public static T requireNonNull(T object, String message)
public static T requireNonNull(T object, java.util.function.Supplier<java.lang.String> messageSupplier)
```

## 描述

`Objects` 的 **`requireNonNull`** 是参数校验的一行写法：不是 `null` 就原样返回，是 `null` 就抛 `NullPointerException`（可以带上自定义消息）。

三个重载只在 `null` 时的报错信息上不同：

- `requireNonNull(T object)`：抛出的 `NullPointerException` 不带自定义消息。
- `requireNonNull(T object, String message)`：把 `message` 作为异常消息。
- `requireNonNull(T object, Supplier<String> messageSupplier)`：只在真的要抛异常时才调用 `messageSupplier` 生成异常消息。

它**返回参数本身**这一点是关键，所以能直接嵌进赋值和构造器：

```java
this.name = Objects.requireNonNull(name, "name 不能为空");
```

好处是错误**在入口处**就暴露：调用方立刻知道是自己传错了参数；否则一个 `null` 会一路往下传，最后在完全无关的地方炸掉，堆栈还指不出真凶。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要检查的对象引用。非 <code>null</code> 时被原样返回。</dd>
<dt><code>message</code></dt>
<dd>抛异常时写进异常消息的文本。异常类型仍是 <code>NullPointerException</code>，不走 <code>IllegalArgumentException</code>。</dd>
<dt><code>messageSupplier</code></dt>
<dd>消息的延迟生产函数：只有真的要抛异常时才调用它。拼消息代价高（要查别的状态、格式化）时用它。</dd>
</dl>

## 返回值

返回 `object` 本身（所以泛型 `<T>` 会原样保留：传 `String` 出来还是 `String`，不用强转）。`object` 为 `null` 时**不返回**，直接抛。

## 异常

| 情况 | 抛出的异常 | 消息 |
|---|---|---|
| `object` 为 `null`（无参消息版） | `NullPointerException` | `null` |
| `object` 为 `null` 且给了 `message` | `NullPointerException` | 就是 `message` 的内容 |
| `object` 为 `null` 且给了 `messageSupplier` | `NullPointerException` | 调用 supplier 得到的字符串 |

## 示例

**没给消息**

<!-- doctest java/util/Objects/Utility.java#require-non-null -->
```java
String ok = Objects.requireNonNull("合法的");
System.out.println("非 null 原样返回: " + ok);
// => 非 null 原样返回: 合法的
try {
    Objects.requireNonNull(null);
} catch (NullPointerException e) {
    System.out.println("null 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => null 抛: NullPointerException，消息 null
}
```
<!-- /doctest -->

非 `null` 时原样返回；`null` 时抛异常，消息是 `null`（也就是没有消息）。

**带固定消息**

<!-- doctest java/util/Objects/Utility.java#require-non-null-message -->
```java
try {
    Objects.requireNonNull(null, "name 不能为空");
} catch (NullPointerException e) {
    System.out.println("带消息: " + e.getMessage());
// => 带消息: name 不能为空
}
```
<!-- /doctest -->

`name 不能为空` 会原封不动出现在异常消息里，排查时一眼看出是哪个参数。

**用 Supplier 延迟拼消息**

<!-- doctest java/util/Objects/Utility.java#require-non-null-supplier -->
```java
final int[] calls = {0};
String present = Objects.requireNonNull("有值", () -> {
    calls[0]++;
    return "不该被调用";
});
System.out.println("非 null 时 supplier 没被调用: " + (calls[0] == 0) + "，原样返回 " + present);
// => 非 null 时 supplier 没被调用: true，原样返回 有值
try {
    Objects.requireNonNull(null, () -> {
        calls[0]++;
        return "延迟拼出来的消息";
    });
} catch (NullPointerException e) {
    System.out.println("null 时才拼消息: " + e.getMessage() + "，supplier 共调用 " + calls[0] + " 次");
// => null 时才拼消息: 延迟拼出来的消息，supplier 共调用 1 次
}
```
<!-- /doctest -->

打印出 `非 null 时 supplier 没被调用: true` 说明它一点没被触发；第二次才真的调用了一次去拼消息。

## 版本兼容性

{{Compat java.util.Objects#requireNonNull-T, java.util.Objects#requireNonNull-T-String, java.util.Objects#requireNonNull-T-Supplier}}

## 参见

- {{Jref java.util.Objects#isNull}} / {{Jref java.util.Objects#nonNull}} —— 只想判断，不想抛
- {{Jref java.util.Objects#toString}} —— 把 `null` 变成一个可见的默认值
- {{Jref java.util.Objects#equals}} —— 参数校验之后的比较
