import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ProductService } from '../../services/product.service';
import { OrderService } from '../../services/order.service';
import { AuthService } from '../../services/auth.service';
import { Product } from '../../models/models';
import { Router } from '@angular/router';

@Component({
    selector: 'app-product-list',
    standalone: true,
    imports: [CommonModule, FormsModule],
    templateUrl: './product-list.component.html',
    styleUrl: './product-list.component.css'
})
export class ProductListComponent implements OnInit {
    products: Product[] = [];
    quantities: { [key: string]: number } = {};
    message = '';
    showSuccessModal: boolean = false; // Modal state

    constructor(
        private productService: ProductService,
        private orderService: OrderService,
        private authService: AuthService,
        private router: Router
    ) { }

    ngOnInit() {
        this.loadProducts();
    }

    loadProducts() {
        this.productService.getProducts().subscribe({
            next: (data) => {
                this.products = data;
                this.products.forEach(p => this.quantities[p.id] = 1);
            },
            error: (err) => {
                console.error('Error loading products', err);
                this.message = 'Erreur de chargement des produits: ' + (err.statusText || err.message);
            }
        });
    }

    order(product: Product) {
        const qty = this.quantities[product.id];
        if (qty > product.quantite) {
            alert('Stock insuffisant');
            return;
        }

        // Backend expects CommandeRequest with list of items and user info
        // Get user info from token
        const token = this.authService.getToken();
        let userNom = 'Utilisateur';
        let userPrenom = '';
        let userEmail = '';

        if (token) {
            const decoded = this.parseJwt(token);
            if (decoded) {
                userNom = decoded.nom || decoded.sub; // Fallback to username (sub)
                userPrenom = decoded.prenom || '';
                userEmail = decoded.email || '';
            }
        }

        const orderPayload = {
            articleLigneCommandeDtoList: [
                {
                    idArticle: product.id,
                    skucode: product.id,
                    quantité: qty,
                    prix: product.prix
                }
            ],
            nom: userNom,
            prenom: userPrenom,
            email: userEmail
        };

        this.orderService.createOrder(orderPayload).subscribe({
            next: () => {
                // Show Success Modal instead of alert
                this.showSuccessModal = true;
                this.loadProducts(); // Refresh stock
            },
            error: (err) => {
                console.error('Order failed', err);
                const errorMsg = err.error ? (typeof err.error === 'object' ? JSON.stringify(err.error) : err.error) : err.message;
                this.message = 'Erreur lors de la commande: ' + errorMsg;
            }
        });
    }

    closeModal() {
        this.showSuccessModal = false;
    }

    logout() {
        this.authService.logout();
        this.router.navigate(['/login']);
    }

    private parseJwt(token: string) {
        try {
            const base64Url = token.split('.')[1];
            const base64 = base64Url.replace(/-/g, '+').replace(/_/g, '/');
            const jsonPayload = decodeURIComponent(window.atob(base64).split('').map(function (c) {
                return '%' + ('00' + c.charCodeAt(0).toString(16)).slice(-2);
            }).join(''));

            return JSON.parse(jsonPayload);
        } catch (e) {
            console.error('Error parsing JWT', e);
            return null;
        }
    }
}
