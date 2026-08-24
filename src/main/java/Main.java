//Практическое задание - Stream API - генерация чисел
//        Предположим, у нас есть список заказов, и каждый заказ представляет собой продукт и его стоимость. Задача состоит в использовании Stream API и коллекторов для решения следующих задач:
//
//        Создайте список заказов с разными продуктами и их стоимостями.
//        Группируйте заказы по продуктам.
//        Для каждого продукта найдите общую стоимость всех заказов.
//        Отсортируйте продукты по убыванию общей стоимости.
//        Выберите три самых дорогих продукта.
//        Выведите результат: список трех самых дорогих продуктов и их общая стоимость




import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Order {
    private String product;
    private double cost;

    public Order(String product, double cost) {
        this.product = product;
        this.cost = cost;
    }

    public String getProduct() {
        return product;
    }

    public double getCost() {
        return cost;
    }
}

public class Main {
    public static void main(String[] args) {
        List<Order> orders = List.of(
                new Order("Laptop", 1200.0),
                new Order("Smartphone", 800.0),
                new Order("Laptop", 1500.0),
                new Order("Tablet", 500.0),
                new Order("Smartphone", 900.0),
                new Order("Headphones", 150.0)   // добавил свой заказ
        );
        Map<String, Double> productSales = orders.stream()         // Шаги 2 и 3. Группировка по продуктам и считаю общую стоимость каждого продукта
                .collect(Collectors.groupingBy(                     // этот Collectors.groupingBy коллектор группирует мои продукты по 2м критериям
                        Order::getProduct,                        //первый аргумент группировки.Разложит все заказы по коробкам, ключом коробки (в Map) будет имя продукта»
                        Collectors.summingDouble(Order::getCost)  //второй (вложенный) аргумент.После раскладывания, залезу в каждый заказ, возьму его цену (getCost) и сложу их вместе».
                ));

        System.out.println("Промежуточный результат:");
        System.out.println(productSales);                                            // результат после шага 2 и 3
        System.out.println("------------------------------------------------------");
        System.out.println("--- Топ-3 самых дорогих продукта ---");

        productSales.entrySet().stream()                                           // Сорт по убыванию стоимости в Map(нельзя напрямую вызвать стрим так как не наследуется от Collection)
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())   //поэтому использую entrySet()(будет множество обьектов пар у которых вызову стрим и там будут .getKey() и .getValue().)
                .limit(3)                                                  // Entry- элемент стрима(ключ+значение), comparingByValue() — это компаратор, указывет что сортировать нужно по стоимости (значениям)
                .map(para -> para.getKey() + ": Р" + para.getValue())      // превращаю пары Map.Entry в String
                .forEach(System.out::println);
    }
}
