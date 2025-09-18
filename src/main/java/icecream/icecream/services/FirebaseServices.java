package icecream.icecream.services;

import com.google.firebase.database.*;
import com.google.firebase.internal.NonNull;
import icecream.icecream.config.FirebaseConfig;
import icecream.icecream.model.CategoryEntity;
import icecream.icecream.model.DegreeEntity;
import icecream.icecream.model.ProductEntity;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class FirebaseServices extends FirebaseConfig {
    private DatabaseReference database;

    public FirebaseServices(String path) {
        FirebaseDatabase firebaseDatabase = FirebaseDatabase.getInstance();
        database = firebaseDatabase.getReference(path);
    }

    public void saveProduct(ProductEntity productEntity) {
        productEntity.setKey(database.push().getKey());
        database.child(productEntity.getKey()).setValueAsync(productEntity);
    }

    public void saveCategory(CategoryEntity categoryEntity) {
        categoryEntity.setKey(database.push().getKey());
        database.child(categoryEntity.getKey()).setValueAsync(categoryEntity);
    }
    public void saveDegree(DegreeEntity degreeEntity) {
        database.child("Angle").setValueAsync(degreeEntity);
    }
    //    public void saveDegree(DegreeEntity degreeEntity) {
//        degreeEntity.setKey(database.push().getKey());
//        database.child(degreeEntity.getKey()).setValueAsync(degreeEntity);
//    }
    public CompletableFuture<List<String>> getCategoriesFromFirebase() {
        CompletableFuture<List<String>> future = new CompletableFuture<>();
        List<String> categories = new ArrayList<>();

        DatabaseReference database = FirebaseDatabase.getInstance().getReference("ice_cream/categories");

        database.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                for (DataSnapshot snapshot : dataSnapshot.getChildren()) {
                    String key = snapshot.child("key").getValue(String.class);
                    String nameOfCategory = snapshot.child("nameOfCategory").getValue(String.class);
                    String imageOfCategory = snapshot.child("imageOfCategory").getValue(String.class);

                    categories.add(key);
                    categories.add(nameOfCategory);
                    categories.add(imageOfCategory);
                }
                future.complete(categories);
            }

            @Override
            public void onCancelled(DatabaseError databaseError) {
                future.completeExceptionally(databaseError.toException());
            }
        });

        return future;
    }

    public CompletableFuture<List<String>> getProductsFromFirebase() {
        CompletableFuture<List<String>> future = new CompletableFuture<>();
        List<String> products = new ArrayList<>();

        DatabaseReference database = FirebaseDatabase.getInstance().getReference("ice_cream/products");

        database.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                for (DataSnapshot snapshot : dataSnapshot.getChildren()) {
                    String key = snapshot.child("key").getValue(String.class);
                    String productName = snapshot.child("productName").getValue(String.class);
                    String productCategory = snapshot.child("productCategory").getValue(String.class);
                    String productImage = snapshot.child("productImage").getValue(String.class);
                    String productDescription = snapshot.child("productDescription").getValue(String.class);
                    String productPrice = String.valueOf(snapshot.child("productPrice").getValue(Integer.class));

                    products.add(key);
                    products.add(productName);
                    products.add(productCategory);
                    products.add(productImage);
                    products.add(productDescription);
                    products.add(productPrice);
                }
                future.complete(products);
            }

            @Override
            public void onCancelled(DatabaseError databaseError) {
                future.completeExceptionally(databaseError.toException());
            }
        });

        return future;
    }

    public CompletableFuture<String> getCategoryNameByKey(String targetKey) {
        CompletableFuture<String> future = new CompletableFuture<>();

        DatabaseReference database = FirebaseDatabase.getInstance().getReference("ice_cream/categories");

        database.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                for (DataSnapshot categorySnapshot : dataSnapshot.getChildren()) {
                    String key = categorySnapshot.child("key").getValue(String.class);

                    // Если ключ категории совпадает с искомым
                    if (targetKey.equals(key)) {
                        String name = categorySnapshot.child("nameOfCategory").getValue(String.class);
                        future.complete(name);
                        return;
                    }
                }
                // Если категория не найдена
                future.complete(null);
            }

            @Override
            public void onCancelled(DatabaseError databaseError) {
                future.completeExceptionally(databaseError.toException());
            }
        });

        return future;
    }


    public void deleteCategoryByKey(String key) {
        database.child(key).removeValue((databaseError, databaseReference) -> {
            if (databaseError != null) {
                System.err.println("Error deleting data: " + databaseError.getMessage());
            } else {
                System.out.println("Data deleted successfully.");
            }
        });
    }

    public void updateCategoryByKey(String key, CategoryEntity updatedCategoryEntity) {
        database.child(key).setValue(updatedCategoryEntity, (databaseError, databaseReference) -> {
            if (databaseError != null) {
                System.err.println("Error updating data: " + databaseError.getMessage());
            } else {
                System.out.println("Data updated successfully.");
            }
        });
    }

    public void deleteProductByKey(String key) {
        database.child(key).removeValue((databaseError, databaseReference) -> {
            if (databaseError != null) {
                System.err.println("Error deleting data: " + databaseError.getMessage());
            } else {
                System.out.println("Data deleted successfully.");
            }
        });
    }

    public void updateProductByKey(String key, ProductEntity updatedProductEntity) {
        database.child(key).setValue(updatedProductEntity, (databaseError, databaseReference) -> {
            if (databaseError != null) {
                System.err.println("Error updating data: " + databaseError.getMessage());
            } else {
                System.out.println("Data updated successfully.");
            }
        });
    }

    public void deleteProductsByCategory(String categoryName) {
        DatabaseReference productsRef = FirebaseDatabase.getInstance()
                .getReference("ice_cream/products");

        Query query = productsRef.orderByChild("productCategory").equalTo(categoryName);

        query.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                for (DataSnapshot productSnapshot : dataSnapshot.getChildren()) {
                    productSnapshot.getRef().removeValue(new DatabaseReference.CompletionListener() {
                        @Override
                        public void onComplete(DatabaseError databaseError, DatabaseReference ref) {
                            if (databaseError != null) {
                                System.err.println("Ошибка удаления продукта: " + databaseError.getMessage());
                            }
                        }
                    });
                }
                System.out.println("Найдено продуктов для удаления: " + dataSnapshot.getChildrenCount());
            }

            @Override
            public void onCancelled(DatabaseError databaseError) {
                System.err.println("Ошибка чтения данных: " + databaseError.getMessage());
            }
        });
    }
}