package college.responses;

import com.college.entities.Product;
import com.college.responses.BasicResponse;

import java.util.List;

public class ProductsResponse extends BasicResponse {
    List<Product> products;

    public ProductsResponse(List<Product> products) {
        this.products = products;
    }

    public ProductsResponse(boolean success, Integer errorCode, List<Product> products) {
        super(success, errorCode);
        this.products = products;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }
}
