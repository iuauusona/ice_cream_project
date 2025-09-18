package icecream.icecream.services.modul;

import icecream.icecream.services.FirebaseServices;
import org.springframework.ui.Model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class ThymleafUIModul {
    private Model model;

    public ThymleafUIModul(Model model) {
        this.model = model;
    }


    public void showCategories(FirebaseServices firebaseServices) {
        CompletableFuture<List<String>> categoriesFuture = firebaseServices.getCategoriesFromFirebase();

        try {
            List<String> categories = categoriesFuture.get();

            List<String> keyListCategories = new ArrayList<>();
            List<String> categoryList = new ArrayList<>();
            List<String> imageOfCategoryList = new ArrayList<>();

            for (int i = 0; i < categories.size(); i++) {
                switch (i % 3) {
                    case 0:
                        keyListCategories.add(categories.get(i));
                        break;
                    case 1:
                        categoryList.add(categories.get(i));
                        break;
                    case 2:
                        imageOfCategoryList.add(categories.get(i));
                        break;
                }

            }
            model.addAttribute("keyListCategories", keyListCategories);
            model.addAttribute("categoryList", categoryList);
            model.addAttribute("imageOfCategoryList", imageOfCategoryList);

            List<String> uniqueCategoriesList = new ArrayList<>(new HashSet<>(categoryList));
            model.addAttribute("uniqueCategoriesList", uniqueCategoriesList);
        } catch (InterruptedException | ExecutionException e) {
            throw new RuntimeException(e);
        }
    }

    public void showProducts(FirebaseServices firebaseServices) {
        CompletableFuture<List<String>> productsFuture = firebaseServices.getProductsFromFirebase();

        try {
            List<String> products = productsFuture.get();

            List<String> keyListProducts = new ArrayList<>();
            List<String> nameOfProductList = new ArrayList<>();
            List<String> categoryOfProductList = new ArrayList<>();
            List<String> imageOfProductList = new ArrayList<>();
            List<String> descriptionList = new ArrayList<>();
            List<String> priceList = new ArrayList<>();

            for (int i = 0; i < products.size(); i++) {
                switch (i % 6) {
                    case 0:
                        keyListProducts.add(products.get(i));
                        break;
                    case 1:
                        nameOfProductList.add(products.get(i));
                        break;
                    case 2:
                        categoryOfProductList.add(products.get(i));
                        break;
                    case 3:
                        imageOfProductList.add(products.get(i));
                        break;
                    case 4:
                        descriptionList.add(products.get(i));
                        break;
                    case 5:
                        priceList.add(products.get(i));
                        break;
                }
            }

            model.addAttribute("keyListProducts", keyListProducts);
            model.addAttribute("nameOfProductList", nameOfProductList);
            model.addAttribute("categoryOfProductList", categoryOfProductList);
            model.addAttribute("imageOfProductList", imageOfProductList);
            model.addAttribute("descriptionList", descriptionList);
            model.addAttribute("priceList", priceList);

        } catch (InterruptedException | ExecutionException e) {
            throw new RuntimeException(e);
        }
    }

    public void showProductsByCategory(FirebaseServices firebaseServices, String category) {
        CompletableFuture<List<String>> productsFuture = firebaseServices.getProductsFromFirebase();

        try {
            List<String> products = productsFuture.get();

            // Списки для хранения каждого поля
            List<String> productNames = new ArrayList<>();
            List<String> productImages = new ArrayList<>();
            List<String> productCategories = new ArrayList<>();
            List<Double> productPrices = new ArrayList<>();
            List<String> productDescriptions = new ArrayList<>();

            // Заполняем списки
            for (int i = 0; i < products.size(); i += 6) {
                if (products.get(i + 2).equals(category)) { // Проверяем категорию
                    productNames.add(products.get(i + 1));   // Название товара
                    productImages.add(products.get(i + 3));  // Изображение товара
                    productCategories.add(products.get(i + 2)); // Категория товара
                    productPrices.add(Double.valueOf(products.get(i + 5))); // Цена товара
                    productDescriptions.add(products.get(i + 4));
                }
            }

            // Передаем все списки в модель
            model.addAttribute("productName", productNames);
            model.addAttribute("productImage", productImages);
            model.addAttribute("productCategory", productCategories);
            model.addAttribute("productPrice", productPrices);
            model.addAttribute("productDescriptions", productDescriptions);

        } catch (InterruptedException | ExecutionException e) {
            throw new RuntimeException(e);
        }
    }

    public void showProductByName(FirebaseServices firebaseServices, String productName) {
        CompletableFuture<List<String>> productsFuture = firebaseServices.getProductsFromFirebase();

        try {
            List<String> products = productsFuture.get();

            for (int i = 0; i < products.size(); i += 6) {
                if (products.get(i + 1).equalsIgnoreCase(productName)) { // Проверяем название товара
                    model.addAttribute("productName", products.get(i + 1));
                    model.addAttribute("productImage", products.get(i + 3));
                    model.addAttribute("productCategory", products.get(i + 2));
                    model.addAttribute("productPrice", Double.valueOf(products.get(i + 5)));
                    model.addAttribute("productDescriptions", products.get(i + 4));
                    return; // Выход из метода после нахождения продукта
                }
            }

            // Если продукт не найден, можно добавить атрибут с null или сообщением
            model.addAttribute("productName", "Продукт не найден");
            model.addAttribute("productImage", "");
            model.addAttribute("productCategory", "");
            model.addAttribute("productPrice", 0.0);
            model.addAttribute("productDescriptions", "");
        } catch (InterruptedException | ExecutionException e) {
            throw new RuntimeException(e);
        }
    }


    public void updateShowCategory(FirebaseServices firebaseServices, String updateKeyCategory) {
        CompletableFuture<List<String>> categoriesFuture = firebaseServices.getCategoriesFromFirebase();

        try {
            List<String> categories = categoriesFuture.get();

            List<String> keyListCategories = new ArrayList<>();
            List<String> categoryList = new ArrayList<>();
            List<String> imageOfCategoryList = new ArrayList<>();

            for (int i = 0; i < categories.size(); i++) {
                switch (i % 3) {
                    case 0:
                        keyListCategories.add(categories.get(i));
                        break;
                    case 1:
                        categoryList.add(categories.get(i));
                        break;
                    case 2:
                        imageOfCategoryList.add(categories.get(i));
                        break;
                }
            }

            for (int i = 0; i < keyListCategories.size(); i++) {
                if (updateKeyCategory.equals(keyListCategories.get(i))) {
                    model.addAttribute("keyCategory", keyListCategories.get(i));
                    model.addAttribute("categoryName", categoryList.get(i));
                    model.addAttribute("categoryImage", imageOfCategoryList.get(i));
                    break;
                }
            }

            model.addAttribute("keyListCategories", keyListCategories);
            model.addAttribute("categoryList", categoryList);
            model.addAttribute("imageOfCategoryList", imageOfCategoryList);

            List<String> uniqueCategoriesList = new ArrayList<>(new HashSet<>(categoryList));
            model.addAttribute("uniqueCategoriesList", uniqueCategoriesList);

        } catch (InterruptedException | ExecutionException e) {
            throw new RuntimeException(e);
        }
    }

    public void updateShowProduct(FirebaseServices firebaseServices, String updateKeyProduct) {
        CompletableFuture<List<String>> productsFuture = firebaseServices.getProductsFromFirebase();

        try {
            List<String> products = productsFuture.get();

            List<String> keyListProducts = new ArrayList<>();
            List<String> nameOfProductList = new ArrayList<>();
            List<String> categoryOfProductList = new ArrayList<>();
            List<String> imageOfProductList = new ArrayList<>();
            List<String> descriptionList = new ArrayList<>();
            List<String> priceList = new ArrayList<>();

            for (int i = 0; i < products.size(); i++) {
                switch (i % 6) {
                    case 0:
                        keyListProducts.add(products.get(i));
                        break;
                    case 1:
                        nameOfProductList.add(products.get(i));
                        break;
                    case 2:
                        categoryOfProductList.add(products.get(i));
                        break;
                    case 3:
                        imageOfProductList.add(products.get(i));
                        break;
                    case 4:
                        descriptionList.add(products.get(i));
                        break;
                    case 5:
                        priceList.add(products.get(i));
                        break;
                }
            }

            for (int i = 0; i < keyListProducts.size(); i++) {
                if (updateKeyProduct.equals(keyListProducts.get(i))) {
                    model.addAttribute("keyProduct", keyListProducts.get(i));
                    model.addAttribute("productName", nameOfProductList.get(i));
                    model.addAttribute("categoryOfProducts", categoryOfProductList.get(i));
                    model.addAttribute("productImage", imageOfProductList.get(i));
                    model.addAttribute("productDescription", descriptionList.get(i));
                    model.addAttribute("productPrice", priceList.get(i));
                    break;
                }
            }

            model.addAttribute("keyListProducts", keyListProducts);
            model.addAttribute("nameOfProductList", nameOfProductList);
            model.addAttribute("categoryOfProductList", categoryOfProductList);
            model.addAttribute("imageOfProductList", imageOfProductList);
            model.addAttribute("descriptionList", descriptionList);
            model.addAttribute("priceList", priceList);

        } catch (InterruptedException | ExecutionException e) {
            throw new RuntimeException(e);
        }
    }
}