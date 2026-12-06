package com.college.utils;

import com.college.entities.Category;
import com.college.entities.Product;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Component
public class DbUtils {
    private Connection connection;

    @PostConstruct
    public void connect() throws SQLException {
        connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/ash", "root", "1234");
        System.out.println("Database connection established successfully.");
    }


    public List<Product> fetchAllProducts () {
        List<Product> fromDb = new ArrayList<>();
        try {
            PreparedStatement preparedStatement =
                    this.connection.prepareStatement("SELECT name, price, amount FROM products");
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Product product = new Product(resultSet.getString("name"),
                        resultSet.getInt("price"),
                        resultSet.getInt("amount"));
                fromDb.add(product);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return fromDb;
    }

    public List<Category> getALlCategories () {
        List<Category> categories = new ArrayList<>();
        try {
            PreparedStatement preparedStatement = this.connection
                    .prepareStatement("SELECT id, title FROM categories");
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Category category = new Category(resultSet.getInt("id"),resultSet.getString("title"));
                categories.add(category);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return categories;
    }

    public void saveProduct (Product product) {
        try {
            PreparedStatement preparedStatement = this.connection.prepareStatement(
                    "INSERT INTO products (name, price, amount) " +
                    "VALUES (?, ?, ?)");
            preparedStatement.setString(1, product.getName());
            preparedStatement.setInt(2, product.getPrice());
            preparedStatement.setInt(3, product.getAmount());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Product> fetchProductsByCategory (int categoryId) {
        List<Product> fromDb = new ArrayList<>();
        try {
            PreparedStatement preparedStatement =
                    this.connection.prepareStatement(
                            "SELECT name, price, amount " +
                                    "FROM products " +
                                    "WHERE category_id = ?");
            preparedStatement.setInt(1, categoryId);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Product product = new Product(resultSet.getString("name"),
                        resultSet.getInt("price"),
                        resultSet.getInt("amount"));
                fromDb.add(product);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return fromDb;
    }


}
