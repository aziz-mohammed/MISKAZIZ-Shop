import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, RouterModule } from '@angular/router';
import { AuthService } from '../../services/auth.service';
import { RegisterRequest } from '../../models/models';

@Component({
    selector: 'app-register',
    standalone: true,
    imports: [CommonModule, FormsModule, RouterModule],
    templateUrl: './register.component.html',
    styleUrl: './register.component.css'
})
export class RegisterComponent {
    registerRequest: RegisterRequest = { username: '', nom: '', prenom: '', email: '', password: '' };
    error = '';

    constructor(private authService: AuthService, private router: Router) { }

    onSubmit() {
        this.authService.register(this.registerRequest).subscribe({
            next: () => {
                this.router.navigate(['/login']);
            },
            error: (err) => {
                this.error = 'Registration failed: ' + (err.error || err.statusText || 'Unknown error');
                console.error(err);
            }
        });
    }
}
