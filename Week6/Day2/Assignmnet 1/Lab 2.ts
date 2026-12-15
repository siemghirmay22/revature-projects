export {};

interface Product {
  id: number;
  name: string;
  price: number;
  category: string;
}

type ProductKeys = keyof Product; // "id" | "name" | "price" | "category"

const laptop: Product = { id: 1, name: "Laptop", price: 55000, category: "Electronics" };

function displayProductProperty(product: Product, key: ProductKeys): void {
  console.log(`Product Property: ${key}`);
  console.log(`Value: ${product[key]}`);
}

displayProductProperty(laptop, "name");
console.log();
displayProductProperty(laptop, "price");
// displayProductProperty(laptop, "brand"); // Error: '"brand"' is not assignable to 'keyof Product'