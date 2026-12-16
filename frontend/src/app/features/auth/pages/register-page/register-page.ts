import { Component, DestroyRef, inject, signal } from "@angular/core";
import { ReactiveFormsModule, NonNullableFormBuilder, Validators } from "@angular/forms";
import { Router, RouterLink } from "@angular/router";
import { AuthApiService } from "../../services/auth-api.service";
import { finalize } from "rxjs/internal/operators/finalize";
import { takeUntilDestroyed } from "@angular/core/rxjs-interop";


@Component({
    selector: 'app-register-page',
    imports: [RouterLink,ReactiveFormsModule],
    templateUrl: './register-page.html'
})
export class RegisterPageComponent {
    private readonly fb = inject(NonNullableFormBuilder);
    private readonly authApi = inject(AuthApiService);
    private readonly router = inject(Router);
    private readonly destroyRef = inject(DestroyRef);

    readonly loading = signal(false);
    readonly errorMessage = signal<string | null>(null);

    readonly form = this.fb.group({
        nombre: ['', [Validators.required]],
        email: ['', [Validators.required, Validators.email]],
        password: ['', [Validators.required, Validators.minLength(6)]]
    });

    onSubmit(): void {
        if(this.form.invalid) {
            this.form.markAllAsTouched();
            return;
        }
        this.loading.set(true);
        this.errorMessage.set(null);
        
        this.authApi.register(this.form.getRawValue())
            .pipe(
                finalize(() => this.loading.set(false)),
                takeUntilDestroyed(this.destroyRef)
            )
            .subscribe({
                next: () => {
                    void this.router.navigate(['/auth/login']);
                },
                error: (error) => {
                    this.errorMessage.set('Error al registrar el usuario');
                }
            });
    }


}
