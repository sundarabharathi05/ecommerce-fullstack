import React, { useState, useEffect } from 'react';
import ProductCard from './ProductCard';

interface Product {
  id: number;
  name: string;
  description: string;
  price: number;
  stock: number;
  imageUrl?: string;
}

const ProductGrid: React.FC = () => {
  const [products, setProducts] = useState<Product[]>([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetchProducts();
  }, []);

  const fetchProducts = async () => {
    try {
      const response = await fetch('http://localhost:8080/api/products');
      if (response.ok) {
        const data = await response.json();
        setProducts(data);
      }
    } catch (error) {
      console.error('Error fetching products:', error);
      // Sample data for demo
      setProducts([
        {
          id: 1,
          name: 'Wireless Headphones',
          description: 'High-quality wireless headphones with noise cancellation',
          price: 99.99,
          stock: 15,
          imageUrl: 'https://via.placeholder.com/300'
        },
        {
          id: 2,
          name: 'Smart Watch',
          description: 'Feature-rich smartwatch with health tracking',
          price: 199.99,
          stock: 8,
          imageUrl: 'https://via.placeholder.com/300'
        },
        {
          id: 3,
          name: 'Laptop Backpack',
          description: 'Durable backpack designed for laptops and accessories',
          price: 49.99,
          stock: 25,
          imageUrl: 'https://via.placeholder.com/300'
        },
        {
          id: 4,
          name: 'Bluetooth Speaker',
          description: 'Portable bluetooth speaker with excellent sound quality',
          price: 79.99,
          stock: 12,
          imageUrl: 'https://via.placeholder.com/300'
        },
        {
          id: 5,
          name: 'USB-C Cable',
          description: 'Fast charging USB-C cable for all your devices',
          price: 19.99,
          stock: 50,
          imageUrl: 'https://via.placeholder.com/300'
        },
        {
          id: 6,
          name: 'Wireless Mouse',
          description: 'Ergonomic wireless mouse with long battery life',
          price: 39.99,
          stock: 30,
          imageUrl: 'https://via.placeholder.com/300'
        }
      ]);
    } finally {
      setLoading(false);
    }
  };

  if (loading) {
    return (
      <div className="flex justify-center items-center h-64">
        <div className="text-lg text-gray-600">Loading products...</div>
      </div>
    );
  }

  return (
    <div className="container mx-auto px-4 py-8">
      <h2 className="text-3xl font-bold text-gray-800 mb-8">Featured Products</h2>
      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 xl:grid-cols-4 gap-6">
        {products.map(product => (
          <ProductCard key={product.id} product={product} />
        ))}
      </div>
    </div>
  );
};

export default ProductGrid;