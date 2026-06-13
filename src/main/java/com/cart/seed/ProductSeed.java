package com.cart.seed;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.cart.entity.Product;
import com.cart.repository.ProductRepository;

@Component
public class ProductSeed implements CommandLineRunner{

	@Autowired
	private ProductRepository productRepository;
	
	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		if (productRepository.count() == 0) {
			List<Product> demoProducts =List.of(new Product(null,"Apple iphone 15",799.0,"Smartphone with a16 chip","phones",4.8,"Amazon",5,List.of("/products/1.png")),
					new Product(null,"Samsung Galaxy s24",699.0,"flagship Android phone ","phones",4.7,"Flipkart",10,List.of("/products/2.png")),
					new Product(null,"Mustang Airpods",349.99,"Noise-cancellation headphones","Audio",4.6,"Reliance Degital",6,List.of("/products/3.png")),
					new Product(null,"Dell Latitude",999.99,"Ultrabook with intel i7","Laptop",4.5,"Amazon",8,List.of("/products/4.png")),
					new Product(null,"Nike",129.99,"Running shoes with air cushioning","Shoes",4.4,"Nike Store",9,List.of("/products/5.png")),
					new Product(null,"Sharon Woods",249.99,"Solid wood desk ","Furniture",4.3,"Urban Ladder",12,List.of("/products/6.png")),
					new Product(null,"Logi-Tech",49.99,"RGB mouse with high DPI ","Elctronics",4.7,"Amazon",30,List.of("/products/7.png")),
					new Product(null,"U.S Polo",19.99,"Cotton shirt for daily wear ","Fashion",4.2,"Myntra",50,List.of("/products/8.png")),
					new Product(null,"Foot Prints",299.99,"Non-slip mat for workouts ","Daily use",4.5,"Decathlon",40,List.of("/products/9.png")),
					new Product(null,"Bajaj",139.99,"Warm light ","Electronics",4.8,"Amazon",6,List.of("/products/10.png"))
					);
			
			productRepository.saveAll(demoProducts);
			System.out.println("Seeded Demo Products");
		}
		
		else {
			System.out.println("Products already exists! skipping seed");
		}
		
	}

}
