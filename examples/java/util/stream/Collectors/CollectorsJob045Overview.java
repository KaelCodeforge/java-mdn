import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.stream.Collectors;

// Collectors 类页总览示例
public class CollectorsJob045Overview {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static class Employee {
        final String name;
        final String department;
        final int salary;

        Employee(String name, String department, int salary) {
            this.name = name;
            this.department = department;
            this.salary = salary;
        }
    }

    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee("张三", "研发", 20000),
                new Employee("李四", "研发", 25000),
                new Employee("王五", "产品", 18000),
                new Employee("赵六", "产品", 15000),
                new Employee("钱七", "运营", 12000));

        section("overview-collect");
        List<String> names = employees.stream()
                .map(e -> e.name)
                .collect(Collectors.toList());
        System.out.println("收集名字 = " + names);

        Set<String> sortedDepartments = employees.stream()
                .map(e -> e.department)
                .collect(Collectors.toCollection(TreeSet::new));
        System.out.println("部门集合 = " + sortedDepartments);

        String joined = employees.stream()
                .map(e -> e.name)
                .collect(Collectors.joining(", ", "[", "]"));
        System.out.println("拼接名字 = " + joined);

        int totalSalary = employees.stream()
                .collect(Collectors.summingInt(e -> e.salary));
        System.out.println("工资总和 = " + totalSalary);

        Map<String, List<Employee>> byDepartment = employees.stream()
                .collect(Collectors.groupingBy(e -> e.department, TreeMap::new, Collectors.toList()));
        System.out.println("按部门分组 = " + byDepartment.keySet()
                + "，研发人数 = " + byDepartment.get("研发").size());

        Map<String, Integer> salaryByDepartment = employees.stream()
                .collect(Collectors.groupingBy(e -> e.department, TreeMap::new,
                        Collectors.summingInt(e -> e.salary)));
        System.out.println("按部门统计工资 = " + salaryByDepartment);

        Map<Boolean, List<String>> highSalary = employees.stream()
                .collect(Collectors.partitioningBy(e -> e.salary >= 20000,
                        Collectors.mapping(e -> e.name, Collectors.toList())));
        System.out.println("高薪 = " + highSalary.get(true) + "，其余 = " + highSalary.get(false));

        section("overview-summarize");
        Map<String, Double> avgSalaryByDepartment = employees.stream()
                .collect(Collectors.groupingBy(e -> e.department, TreeMap::new,
                        Collectors.averagingInt(e -> e.salary)));
        System.out.println("按部门平均工资 = " + avgSalaryByDepartment);
        System.out.println("工资统计 = " + employees.stream()
                .collect(Collectors.summarizingInt(e -> e.salary)));
    }
}
