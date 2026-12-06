package college.responses;

import com.college.entities.Category;
import com.college.responses.BasicResponse;

import java.util.List;

public class CategoriesResponse extends BasicResponse {
    private List<Category> categoryList;

    public CategoriesResponse(List<Category> categoryList) {
        this.categoryList = categoryList;
    }

    public CategoriesResponse(boolean success, Integer errorCode, List<Category> categoryList) {
        super(success, errorCode);
        this.categoryList = categoryList;
    }

    public List<Category> getCategoryList() {
        return categoryList;
    }

    public void setCategoryList(List<Category> categoryList) {
        this.categoryList = categoryList;
    }
}
