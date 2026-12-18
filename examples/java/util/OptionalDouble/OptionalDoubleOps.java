import java.util.NoSuchElementException;
import java.util.OptionalDouble;
import java.util.function.DoubleSupplier;

/** OptionalDouble 的成员示例：创建、判断、取值、默认值、异常与比较 */
public class OptionalDoubleOps {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("overview");
        OptionalDouble temperature = OptionalDouble.of(36.5);
        System.out.println("有值: isPresent=" + temperature.isPresent() + "，getAsDouble=" + temperature.getAsDouble());
        OptionalDouble missing = OptionalDouble.empty();
        System.out.println("空值: isPresent=" + missing.isPresent() + "，orElse=" + missing.orElse(-1.0));
        final StringBuilder overviewSeen = new StringBuilder();
        temperature.ifPresent(v -> overviewSeen.append(v));
        missing.ifPresent(v -> overviewSeen.append("不该执行"));
        System.out.println("ifPresent 收到: " + overviewSeen);

        section("empty");
        OptionalDouble emptyA = OptionalDouble.empty();
        OptionalDouble emptyB = OptionalDouble.empty();
        System.out.println("isPresent: " + emptyA.isPresent());
        System.out.println("两个 empty 用 equals 比较: " + emptyA.equals(emptyB));
        String gotEmpty;
        try {
            gotEmpty = "getAsDouble: " + emptyA.getAsDouble();
        } catch (NoSuchElementException e) {
            gotEmpty = "getAsDouble 抛 " + e.getClass().getSimpleName() + "，消息: " + e.getMessage();
        }
        System.out.println(gotEmpty);

        section("of");
        OptionalDouble ofValue = OptionalDouble.of(2.5);
        System.out.println("isPresent: " + ofValue.isPresent() + "，值: " + ofValue.getAsDouble());
        OptionalDouble zero = OptionalDouble.of(0.0);
        System.out.println("0.0 也是「有值」: " + zero.isPresent() + "，getAsDouble: " + zero.getAsDouble());
        OptionalDouble nan = OptionalDouble.of(Double.NaN);
        System.out.println("NaN 也是「有值」: " + nan.isPresent() + "，getAsDouble: " + nan.getAsDouble());

        section("is-present");
        OptionalDouble ispPresent = OptionalDouble.of(1.0);
        OptionalDouble ispAbsent = OptionalDouble.empty();
        System.out.println("of(1.0).isPresent() -> " + ispPresent.isPresent());
        System.out.println("empty().isPresent() -> " + ispAbsent.isPresent());
        System.out.println("能安全取值吗: " + (ispPresent.isPresent() ? "可以" : "不可以"));

        section("get-as-double");
        OptionalDouble getPresent = OptionalDouble.of(3.25);
        System.out.println("有值: " + getPresent.getAsDouble());
        OptionalDouble getMissing = OptionalDouble.empty();
        String gotGet;
        try {
            gotGet = "返回: " + getMissing.getAsDouble();
        } catch (NoSuchElementException e) {
            gotGet = "空时抛 " + e.getClass().getName() + "，消息: " + e.getMessage();
        }
        System.out.println(gotGet);

        section("if-present");
        OptionalDouble ifpPresent = OptionalDouble.of(2.5);
        final StringBuilder ifpSeen = new StringBuilder();
        ifpPresent.ifPresent(v -> ifpSeen.append(v));
        System.out.println("有值: 回调收到 " + ifpSeen);
        OptionalDouble ifpEmpty = OptionalDouble.empty();
        ifpEmpty.ifPresent(v -> ifpSeen.append("不该执行"));
        System.out.println("空值: 回调后的内容仍是 " + ifpSeen);
        String ifpNullGot = "没有抛异常";
        try {
            ifpPresent.ifPresent(null);
        } catch (NullPointerException e) {
            ifpNullGot = "抛 " + e.getClass().getSimpleName();
        }
        System.out.println("有值时传 null consumer: " + ifpNullGot);
        String ifpEmptyNull = "没有抛异常";
        try {
            ifpEmpty.ifPresent(null);
        } catch (NullPointerException e) {
            ifpEmptyNull = "抛 " + e.getClass().getSimpleName();
        }
        System.out.println("空值时传 null consumer: " + ifpEmptyNull);

        section("or-else");
        OptionalDouble orPresent = OptionalDouble.of(7.5);
        OptionalDouble orAbsent = OptionalDouble.empty();
        System.out.println("有值: " + orPresent.orElse(0.0));
        System.out.println("空值: " + orAbsent.orElse(0.0));
        System.out.println("空值时换一个默认值: " + orAbsent.orElse(-1.0));

        section("or-else-get");
        final int[] ogCalls = {0};
        DoubleSupplier supplier = () -> {
            ogCalls[0]++;
            return -1.0;
        };
        OptionalDouble ogPresent = OptionalDouble.of(5.0);
        OptionalDouble ogAbsent = OptionalDouble.empty();
        double ogGotPresent = ogPresent.orElseGet(supplier);
        System.out.println("有值: 结果 " + ogGotPresent + "，supplier 调用 " + ogCalls[0] + " 次");
        double ogGotAbsent = ogAbsent.orElseGet(supplier);
        System.out.println("空值: 结果 " + ogGotAbsent + "，supplier 调用 " + ogCalls[0] + " 次");
        String ogGotNull;
        try {
            ogGotNull = "结果 " + ogAbsent.orElseGet(null);
        } catch (NullPointerException e) {
            ogGotNull = "空值传 null supplier 抛 " + e.getClass().getSimpleName();
        }
        System.out.println(ogGotNull);
        OptionalDouble ogPresentNull = OptionalDouble.of(8.0);
        String ogWithNull = "没有抛异常";
        try {
            ogWithNull = "结果 " + ogPresentNull.orElseGet(null);
        } catch (NullPointerException e) {
            ogWithNull = "抛 " + e.getClass().getSimpleName();
        }
        System.out.println("有值传 null supplier: " + ogWithNull);

        section("or-else-throw");
        OptionalDouble otPresent = OptionalDouble.of(9.0);
        System.out.println("有值: " + otPresent.orElseThrow(IllegalStateException::new));
        OptionalDouble otAbsent = OptionalDouble.empty();
        String otMsg;
        try {
            otAbsent.orElseThrow(() -> new IllegalStateException("缺少温度值"));
            otMsg = "没有抛异常";
        } catch (IllegalStateException e) {
            otMsg = "空值抛 " + e.getClass().getSimpleName() + "，消息: " + e.getMessage();
        }
        System.out.println(otMsg);
        String otNullMsg;
        try {
            otAbsent.orElseThrow(null);
            otNullMsg = "没有抛异常";
        } catch (NullPointerException e) {
            otNullMsg = "空值传 null supplier 抛 " + e.getClass().getSimpleName();
        }
        System.out.println(otNullMsg);

        section("equals");
        OptionalDouble eqAbsent1 = OptionalDouble.empty();
        OptionalDouble eqAbsent2 = OptionalDouble.empty();
        System.out.println("两个空值: " + eqAbsent1.equals(eqAbsent2));
        OptionalDouble eqPresent1 = OptionalDouble.of(1.5);
        OptionalDouble eqPresent2 = OptionalDouble.of(1.5);
        System.out.println("相同值: " + eqPresent1.equals(eqPresent2));
        System.out.println("有值与空值: " + eqPresent1.equals(eqAbsent1));
        System.out.println("与其他类型: " + eqPresent1.equals(Double.valueOf(1.5)));
        System.out.println("与 null: " + eqPresent1.equals(null));
        OptionalDouble eqNaN1 = OptionalDouble.of(Double.NaN);
        OptionalDouble eqNaN2 = OptionalDouble.of(Double.NaN);
        System.out.println("两个 NaN（Double.compare 相等）: " + eqNaN1.equals(eqNaN2));
        OptionalDouble eqZeroPos = OptionalDouble.of(0.0);
        OptionalDouble eqZeroNeg = OptionalDouble.of(-0.0);
        System.out.println("0.0 与 -0.0（Double.compare 不相等）: " + eqZeroPos.equals(eqZeroNeg));

        section("hash-code");
        OptionalDouble hcPresent = OptionalDouble.of(1.5);
        System.out.println("有值: " + hcPresent.hashCode() + "，与 Double.hashCode(1.5) 相同: " + (hcPresent.hashCode() == Double.hashCode(1.5)));
        System.out.println("相同值的两个实例哈希一致: " + (hcPresent.hashCode() == OptionalDouble.of(1.5).hashCode()));
        OptionalDouble hcAbsent = OptionalDouble.empty();
        System.out.println("空值: " + hcAbsent.hashCode());

        section("to-string");
        OptionalDouble tsPresent = OptionalDouble.of(1.5);
        OptionalDouble tsAbsent = OptionalDouble.empty();
        System.out.println("有值: " + tsPresent);
        System.out.println("空值: " + tsAbsent);
        System.out.println("都不为空串: " + (!tsPresent.toString().isEmpty() && !tsAbsent.toString().isEmpty()));
        System.out.println("两者不同: " + !tsPresent.toString().equals(tsAbsent.toString()));
    }
}
