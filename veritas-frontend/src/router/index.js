import { createRouter, createWebHistory } from 'vue-router';
import HomeView from '../views/HomeView.vue';
import LoginView from '../views/LoginView.vue';
import RegisterView from '../views/RegisterView.vue';
import MyGradesView from '../views/MyGradesView.vue';
import AdminView from '../views/AdminView.vue';
import SubmissionFormView from '../views/SubmissionFormView.vue'; // <-- Import nou

const routes = [
  {
    path: '/',
    name: 'home',
    component: HomeView,
  },
  {
    path: '/login',
    name: 'login',
    component: LoginView,
  },
  {
    path: '/register',
    name: 'register',
    component: RegisterView,
  },
  {
    path: '/my-grades',
    name: 'my-grades',
    component: MyGradesView,
    meta: { requiresAuth: true, role: 'STUDENT' }, // Protejăm ruta
  },
  {
    // Rută nouă pentru formularul de trimitere
    path: '/trimite-tema',
    name: 'submit-assignment',
    component: SubmissionFormView,
    meta: { requiresAuth: true, role: 'STUDENT' },
  },
  {
    path: '/admin',
    name: 'admin',
    component: AdminView,
    meta: { requiresAuth: true, role: 'PROFESSOR' }, // Protejăm ruta
  },
];

const router = createRouter({
  history: createWebHistory(process.env.BASE_URL),
  routes,
});

// Navigation Guard: Verifică permisiunile la fiecare navigare
router.beforeEach((to, from, next) => {
  const loggedInUser = JSON.parse(localStorage.getItem('user'));
  const requiresAuth = to.matched.some((record) => record.meta.requiresAuth);

  if (requiresAuth && !loggedInUser) {
    // Dacă ruta necesită auth și nu e logat, redirect la login
    next('/login');
  } else if (requiresAuth && loggedInUser) {
    // Dacă e logat și ruta necesită un rol
    if (to.meta.role && to.meta.role !== loggedInUser.role) {
      // Rol incorect, redirect la home
      next('/');
    } else {
      // Totul e ok
      next();
    }
  } else {
    // Rută publică
    next();
  }
});

export default router;