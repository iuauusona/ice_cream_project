package icecream.icecream.controller;

import icecream.icecream.model.CategoryEntity;
import icecream.icecream.model.ProductEntity;
import icecream.icecream.services.CloudinaryService;
import icecream.icecream.services.FirebaseServices;
import icecream.icecream.services.modul.FileConverter;
import icecream.icecream.services.modul.ThymleafUIModul;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@Controller
public class MainAdminController {
    private FirebaseServices categoryFirebase = new FirebaseServices("ice_cream/categories");
    private FirebaseServices productFirebase = new FirebaseServices("ice_cream/products");
    private ThymleafUIModul thymleafUIModul;

    @GetMapping("/categoryAdmin")
    public String getMain(Model model) {
        thymleafUIModul = new ThymleafUIModul(model);
        thymleafUIModul.showCategories(categoryFirebase);
        return "categoryAdmin";
    }

    @GetMapping("/productAdmin")
    public String getProducts(Model model) {
        thymleafUIModul = new ThymleafUIModul(model);
        thymleafUIModul.showProducts(productFirebase);
        thymleafUIModul.showCategories(productFirebase);
        return "productAdmin";
    }

    @PostMapping("/categoryAdmin")
    public String postCategory(
            @RequestParam(defaultValue = "none") String type,
            @RequestParam("categoryName") String categoryName,
            @RequestParam(value = "categoryImage", required = false) MultipartFile categoryImage,
            @RequestParam(value = "oldCategoryImage", required = false) String oldCategoryImage,
            Model model)
            throws IOException {

        thymleafUIModul = new ThymleafUIModul(model);
        thymleafUIModul.showCategories(categoryFirebase);
        List<String> categoryList = (List<String>) model.getAttribute("categoryList");
        if(categoryList.contains(categoryName)) {
            model.addAttribute("errorMessage", "Категория с таким именем уже существует!");
            return "categoryAdmin";
        }
        CloudinaryService cloudinaryService = new CloudinaryService();

        String imageLinkOfCategory;

        if (categoryImage != null && !categoryImage.isEmpty()) {
            imageLinkOfCategory = cloudinaryService.uploadCloudinary(FileConverter.convertMultipartFileToFile(categoryImage));
        } else {
            imageLinkOfCategory = oldCategoryImage;
        }

        CategoryEntity categoryEntity = new CategoryEntity(categoryName, imageLinkOfCategory);

        if (type.equals("none")) {
            categoryFirebase.saveCategory(categoryEntity);
        } else {
            categoryEntity.setKey(type); // Убедитесь, что ключ установлен в сущности
            categoryFirebase.updateCategoryByKey(type, categoryEntity); // Передайте ключ при обновлении
        }

        thymleafUIModul = new ThymleafUIModul(model);
        thymleafUIModul.showCategories(categoryFirebase);
        return "categoryAdmin";
    }

    @PostMapping("/productAdmin")
    public String postProducts(
            @RequestParam(defaultValue = "none1") String type,
            @RequestParam("productName") String productName,
            @RequestParam("productCategory") String productCategory,
            @RequestParam(value = "productImage", required = false) MultipartFile productImage,
            @RequestParam(value = "oldProductImage", required = false) String oldProductImage,
            @RequestParam("productPrice") Double productPrice,
            @RequestParam("productDescription") String productDescription,
            Model model)
            throws IOException {

        thymleafUIModul = new ThymleafUIModul(model);
        thymleafUIModul.showProducts(productFirebase);
        List<String> productList = (List<String>) model.getAttribute("nameOfProductList");
        if(productList.contains(productName)) {
            model.addAttribute("errorMessage", "Продукт с таким именем уже существует!");
            return "productAdmin";
        }

        CloudinaryService cloudinaryService = new CloudinaryService();

        String imageLinkOfProduct;

        // Если файл загружен, загружаем его в Cloudinary, иначе используем старый URL
        if (productImage != null && !productImage.isEmpty()) {
            imageLinkOfProduct = cloudinaryService.uploadCloudinary(FileConverter.convertMultipartFileToFile(productImage));
        } else {
            imageLinkOfProduct = oldProductImage; // Используем старое изображение
        }

        ProductEntity productEntity = new ProductEntity(productName, productCategory, imageLinkOfProduct, productPrice, productDescription);
        System.out.println(type);

        if (type.equals("none1")) {
            productFirebase.saveProduct(productEntity);
        } else {
            productEntity.setKey(type);
            productFirebase.updateProductByKey(type, productEntity);
        }

        thymleafUIModul = new ThymleafUIModul(model);
        thymleafUIModul.showProducts(productFirebase);
        thymleafUIModul.showCategories(productFirebase);
        return "productAdmin";
    }


    @PostMapping("/updateCategory")
    public String updateCategory(@RequestParam("updateCategory_key") String updateKeyCategory, Model model) {
        thymleafUIModul = new ThymleafUIModul(model);
        thymleafUIModul.updateShowCategory(categoryFirebase, updateKeyCategory);
        return "categoryAdmin";
    }


    @PostMapping("/deleteCategory")
    public String deleteCategory(@RequestParam("deleteCategory_key") String deleteKeyCategory) {
        try {
            CompletableFuture<String> futureName =
                    categoryFirebase.getCategoryNameByKey(deleteKeyCategory);
            String categoryName = futureName.get(5, TimeUnit.SECONDS);

            if (categoryName == null) {
                throw new RuntimeException("Категория с ключом " + deleteKeyCategory + " не найдена");
            }else{
                System.out.println("Category: " + categoryName);
            }
            categoryFirebase.deleteCategoryByKey(deleteKeyCategory);
            productFirebase.deleteProductsByCategory(categoryName);

        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            throw new RuntimeException("Ошибка при удалении категории: " + e.getMessage());
        }
        return "redirect:/categoryAdmin";
    }


    @PostMapping("/updateProduct")
    public String updateProduct(@RequestParam("updateProduct_key") String updateKeyProduct, Model model) {
        thymleafUIModul = new ThymleafUIModul(model);
        thymleafUIModul.showCategories(productFirebase);
        thymleafUIModul.updateShowProduct(productFirebase, updateKeyProduct);
        return "productAdmin";
    }

    @PostMapping("/deleteProduct")
    public String deleteProduct(@RequestParam("deleteProduct_key") String deleteKeyProduct) {
        productFirebase.deleteProductByKey(deleteKeyProduct);
        return "redirect:/productAdmin";
    }




    @GetMapping("/checker")
    public String getMainCh(@RequestParam () String value) {
        return "redirect:/Tastes";
    }
}