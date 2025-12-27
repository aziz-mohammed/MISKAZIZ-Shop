export interface User {
  id?: number;
  username: string;
  email: string;
}

export interface LoginRequest {
  username: string;
  password: string;
}

export interface RegisterRequest {
  username: string;
  nom: string;
  prenom: string;
  email: string;
  password: string;
}

export interface AuthResponse {
  token: string;
}

export interface Product {
  id: string; // MongoDB ID is string usually
  libelle: string;
  description: string;
  prix: number;
  quantite: number;
  image: string;
}

export interface Order {
  id?: number;
  productId: string;
  quantity: number;
}
