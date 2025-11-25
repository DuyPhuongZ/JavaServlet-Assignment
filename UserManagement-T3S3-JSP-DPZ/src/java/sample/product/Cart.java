/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sample.product;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author Duy
 */
public class Cart {

    private Map<String, ProductDTO> cart;

    public Cart(Map<String, ProductDTO> cart) {
        this.cart = cart;
    }

    public Cart() {
    }

    public Map<String, ProductDTO> getCart() {
        return cart;
    }

    public void setCart(Map<String, ProductDTO> cart) {
        this.cart = cart;
    }

    public boolean add(ProductDTO product) {
        boolean check = false;
        try {
            if (this.cart == null) {
                this.cart = new HashMap<String, ProductDTO>();
            }
            if (this.getCart().containsKey(product.getId())) {
                int currentQuantity = this.getCart().get(product.getId()).getQuantity();
                product.setQuantity(currentQuantity + product.getQuantity());
            }
            this.cart.put(product.getId(), product);
            check = true;
        } catch (Exception e) {
        } finally {
        }
        return check;
    }

    public boolean edit(String productID, int newQuantity) {
        boolean result = false;
        try {
            if (this.cart != null && !this.cart.isEmpty()) {
                if (this.cart.containsKey(productID)) {
                    this.cart.get(productID).setQuantity(newQuantity);
                    result = true;
                }
            }
        } catch (Exception e) {
        }
        return result;
    }

    public boolean remove(String productID) {
        boolean result = false;
        try {
            if (this.cart != null && this.getCart().containsKey(productID)) {
                this.getCart().remove(productID);
                result = true;
            }
        } catch (Exception e) {
        }
        return result;
    }

}
