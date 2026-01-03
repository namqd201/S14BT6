import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

// ===== Custom Exception =====
class InvalidQuantityException extends Exception {
    public InvalidQuantityException(String message) {
        super(message);
    }
}

class ProductNotFoundException extends Exception {
    public ProductNotFoundException(String message) {
        super(message);
    }
}

// ===== Product =====
class Product {
    private String id;
    private String name;
    private double price;

    public Product(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }

    public void setId(String id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        return id + " | " + name + " | Gia: " + price;
    }
}

// ===== CartItem =====
class CartItem {
    private Product product;
    private int quantity;

    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() { return product; }
    public int getQuantity() { return quantity; }

    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getTotalPrice() {
        return product.getPrice() * quantity;
    }
}

// ===== ShoppingCart =====
class ShoppingCart {
    private List<CartItem> items = new ArrayList<>();

    public void addToCart(Product product, int quantity) throws InvalidQuantityException {
        if (quantity <= 0) {
            throw new InvalidQuantityException("Loi: So luong khong hop le!");
        }

        for (CartItem item : items) {
            if (item.getProduct().getId().equals(product.getId())) {
                item.setQuantity(item.getQuantity() + quantity);
                return;
            }
        }

        items.add(new CartItem(product, quantity));
    }

    public void removeFromCart(String productId) throws ProductNotFoundException {
        for (CartItem item : items) {
            if (item.getProduct().getId().equals(productId)) {
                items.remove(item);
                return;
            }
        }
        throw new ProductNotFoundException("Loi: Khong tim thay san pham trong gio hang!");
    }

    public void displayCart() {
        if (items.isEmpty()) {
            System.out.println("Gio hang rong.");
            return;
        }

        for (CartItem item : items) {
            System.out.println(
                    item.getProduct().getName() +
                            " | So luong: " + item.getQuantity() +
                            " | Thanh tien: " + item.getTotalPrice()
            );
        }
    }

    public void checkout() {
        double total = 0;
        for (CartItem item : items) {
            total += item.getTotalPrice();
        }
        System.out.println("Tong tien can thanh toan: " + total);
    }
}

// ===== Main =====
public class ShoppingCartProgram {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Danh sach san pham co san
        List<Product> products = new ArrayList<>();
        products.add(new Product("P01", "Ao thun", 120_000));
        products.add(new Product("P02", "Quan jean", 350_000));
        products.add(new Product("P03", "Giay the thao", 800_000));

        ShoppingCart cart = new ShoppingCart();

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Xem danh sach san pham");
            System.out.println("2. Them san pham vao gio");
            System.out.println("3. Xoa san pham khoi gio");
            System.out.println("4. Xem gio hang");
            System.out.println("5. Thanh toan");
            System.out.println("0. Thoat");
            System.out.print("Chon: ");

            try {
                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        for (Product p : products) {
                            System.out.println(p);
                        }
                        break;

                    case 2:
                        System.out.print("Nhap ma san pham: ");
                        String id = scanner.nextLine();

                        Product selected = null;
                        for (Product p : products) {
                            if (p.getId().equals(id)) {
                                selected = p;
                                break;
                            }
                        }

                        if (selected == null) {
                            System.out.println("San pham khong ton tai!");
                            break;
                        }

                        System.out.print("Nhap so luong: ");
                        int qty = scanner.nextInt();

                        cart.addToCart(selected, qty);
                        System.out.println("Them vao gio hang thanh cong!");
                        break;

                    case 3:
                        System.out.print("Nhap ma san pham can xoa: ");
                        String removeId = scanner.nextLine();
                        cart.removeFromCart(removeId);
                        System.out.println("Xoa san pham thanh cong!");
                        break;

                    case 4:
                        cart.displayCart();
                        break;

                    case 5:
                        cart.checkout();
                        break;

                    case 0:
                        System.out.println("Thoat chuong trinh.");
                        scanner.close();
                        return;

                    default:
                        System.out.println("Lua chon khong hop le!");
                }

            } catch (InputMismatchException e) {
                System.out.println("Loi: Vui long nhap dung kieu du lieu!");
                scanner.nextLine();
            } catch (InvalidQuantityException | ProductNotFoundException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
