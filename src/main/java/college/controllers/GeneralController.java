package college.controllers;


import com.college.entities.Product;
import com.college.responses.BasicResponse;
import com.college.responses.CategoriesResponse;
import com.college.responses.ProductsResponse;
import com.college.utils.DbUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;


@RestController
public class GeneralController {

    @Autowired
    private DbUtils dbUtils;

    private List<Product> products = new ArrayList<>();

    @RequestMapping ("/get-products-list")
    public ProductsResponse getProducts () {
        return new ProductsResponse(true, null, dbUtils.fetchAllProducts());
    }

    @RequestMapping("/category-products")
    public ProductsResponse getProductsByCategory (int categoryId) {
        return new ProductsResponse(true, null, dbUtils.fetchProductsByCategory(categoryId));
    }

    @RequestMapping("/categories")
    public CategoriesResponse getCategories () {
        return new CategoriesResponse(true, null, dbUtils.getALlCategories());
    }


    @RequestMapping ("/save-product")
    public BasicResponse saveNewProduct (String name, int price, int amount) {
        Product product = new Product(name, price, amount);
        dbUtils.saveProduct(product);
        return new BasicResponse(true, null);
    }



}
