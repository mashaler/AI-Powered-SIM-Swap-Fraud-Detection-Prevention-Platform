import { CommonModule } from '@angular/common';import { inject } from '@angular/core';
import { Router, ActivatedRouteSnapshot, RouterStateSnapshot } from '@angular/router';
import { AuthService } from '../services/auth.service';

export const adminGuard = (route: ActivatedRouteSnapshot, state: RouterStateSnapshot) => {
  const authService = inject(AuthService);
  const router = inject(Router);
  
  const currentUser = authService.currentUserValue;
  
  // In a real app, you would check if the user has admin role
  // For demo purposes, we'll assume users with username containing 'admin' are admins
  if (currentUser && currentUser.token && currentUser.username.includes('admin')) {
    return true;
  }
  
  router.navigate(['/dashboard']);
  return false;
};