import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Store {

//    Создать класс Магазин, поля:
//● Список товаров (изначально пустой)
//Методы:
//● добавить товар(принимает объект товара и добавляет его в список
//товаров). При попытке добавить товар с id уже существующем в списке,
//вставка производится не должна
//● получить все товары(метод возвращает список всех товаров в
//магазине)
//● удалить товар (метод принимает id товара и удаляет из списка товар с
//соответствующим id)
//● редактировать товар(найти уже существующий товар по id и заменить его на новые объект товара)
//
//Обратите внимание что id товара и индекс товара в списке — это разные вещи,
//не перепутайте. Id товара — это поле вашего объекта, вы при его создании его
//задаете. А индекс товара в списке товаров, это по сути его порядковый номер в
//списке(начинается с 0).

    private List<Product> products;

    public Store() {
        this.products = new ArrayList<>();
    }

    public void AddProduct(Product product) {
        for (Product p : products) {
            if (p.getId() == product.getId()) {
                System.out.println("Такой товар уже есть" + product.getId());
                return;
            }
        }
        products.add(product);
        System.out.println("Товар " + product + " добавлен в корзину");
    }

    public List<Product> getAllProducts() {
        return products;
    }

    public void removeProduct(int id) {
        Iterator<Product> iterator = products.iterator();
        while (iterator.hasNext()) {
            Product p = iterator.next();
            if (p.getId() == id)
                iterator.remove();
            System.out.println("Товар с id " + id + " удален");
            return;
        }

    }

}
