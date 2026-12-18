---
title: VerifyError
compat: java.lang.VerifyError
---

# VerifyError

**`VerifyError`** 在虚拟机（“verifier”）检测到 class 文件虽然格式合法，但存在内部不一致或安全问题时抛出。

```java
public class VerifyError extends LinkageError
```

## 描述

javadoc 的说明是：当「校验器」（verifier）发现某个 class 文件虽然格式完整（well formed），却包含某种内部不一致或安全问题时，抛出此错误。

虚拟机在链接一个类时，会先由字节码校验器检查每个方法的字节码是否满足类型安全约束：操作数栈上的值类型与指令要求是否一致、局部变量的类型在控制流汇合处是否相容、栈深度是否匹配、每条指令是否可达、`return` 指令的返回类型与方法声明是否一致、异常处理器表是否合法等。校验通过后才允许该类进入初始化阶段。

「格式完整但内部不一致」正是它与 `ClassFormatError` 的分界：class 文件的二进制结构没有坏，但字节码的语义经不起校验。常见触发情形：

| 情形 | 说明 |
|---|---|
| 字节码生成工具出错 | 自定义类加载器、动态代理、AOP、插桩（instrumentation）、Mock 框架或覆盖率工具生成了不合法的字节码 |
| 工具与运行时规则不匹配 | 生成器按较新版本的规则写入栈映射帧或指令，当前虚拟机无法通过校验 |
| 依赖版本冲突 | 类路径上同一个库出现多个版本，部分类被一个版本的生成器改写，与另一些类不匹配 |
| 文件被篡改或损坏 | class 文件在传输或打包过程中局部损坏 |

典型消息包括 `Bad type on operand stack`、`Expecting a stackmap frame at branch target`、`Bad return type in method` 等。

**与相邻错误的关系。**

| 类型 | 触发条件 |
|---|---|
| `VerifyError` | 字节码格式正确，但语义校验失败 |
| `ClassFormatError` | 直接父类；class 文件二进制格式畸形或无法解释 |
| `UnsupportedClassVersionError` | `ClassFormatError` 的子类；版本号不受当前虚拟机支持 |
| `NoSuchMethodError` / `NoSuchFieldError` | 校验通过后，链接阶段找不到被引用的成员 |

**非受检。** 它继承自 `LinkageError`，属于 `Error` 分支，不需要声明 `throws`；`catch (Exception e)` 接不住它。

**怎么处理。** 校验失败说明加载到的字节码本身有问题，而不是业务数据有问题。应检查类路径上的依赖版本是否冲突、是否混入了不兼容版本的生成代码，以及代理、插桩类库与运行环境是否匹配。不要靠关闭校验来绕过：那会让类型安全问题延迟到运行期以更隐蔽的方式出现。

**构造对象。** 它有两个构造器：无参构造器和 `VerifyError(String)`，详见 [`VerifyError(...)`](constructors/)。实际运行中由虚拟机抛出；下面示例手工构造实例，用来观察类型层级与消息行为。

## 示例

**类型层级：是 `LinkageError`，不是 `Exception`**

<!-- doctest java/lang/VerifyError/VerifyErrorJob106.java#hierarchy -->
```java
VerifyError noArg = new VerifyError();
System.out.println("getMessage() -> " + noArg.getMessage());
// => getMessage() -> null
System.out.println("是 LinkageError -> " + (noArg instanceof LinkageError));
// => 是 LinkageError -> true
System.out.println("是 Error -> " + (noArg instanceof Error));
// => 是 Error -> true
Object asObject = noArg;
System.out.println("是 Exception -> " + (asObject instanceof Exception));
// => 是 Exception -> false
```
<!-- /doctest -->

**带消息构造**

<!-- doctest java/lang/VerifyError/VerifyErrorJob106.java#with-message -->
```java
VerifyError withMessage = new VerifyError("Expecting a stackmap frame at branch target 12");
System.out.println("getMessage() -> " + withMessage.getMessage());
// => getMessage() -> Expecting a stackmap frame at branch target 12
System.out.println("toString()   -> " + withMessage);
// => toString()   -> java.lang.VerifyError: Expecting a stackmap frame at branch target 12
```
<!-- /doctest -->

**手工抛出并按 `LinkageError` 捕获**

<!-- doctest java/lang/VerifyError/VerifyErrorJob106.java#throw-and-catch -->
```java
try {
    throw new VerifyError("字节码校验失败");
} catch (LinkageError e) {
    System.out.println("按 LinkageError 捕获 -> " + e.getClass().getName());
// => 按 LinkageError 捕获 -> java.lang.VerifyError
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> 字节码校验失败
}
```
<!-- /doctest -->

{{Members java.lang.VerifyError}}

## 版本兼容性

{{Compat java.lang.VerifyError}}

{{MemberCompat java.lang.VerifyError}}

## 参见

- [`VerifyError(...)`](constructors/) —— 两个构造器的用法与参数
- [`LinkageError`](../LinkageError/index.md) —— 直接父类
- [`ClassFormatError`](../ClassFormatError/index.md) —— 格式非法时的兄弟类
- [`UnsupportedClassVersionError`](../UnsupportedClassVersionError/index.md) —— 版本号不受支持时的子类
- [`java.lang`](../index.md) —— 本包全部类型
