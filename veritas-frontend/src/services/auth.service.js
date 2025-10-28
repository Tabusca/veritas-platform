import apiClient from './api';

class AuthService {
  login(email, password) {
    return apiClient.post('/auth/login', {
      email,
      password,
    }).then(response => {
      if (response.data.token) {
        // Stochează datele utilizatorului și token-ul
        localStorage.setItem('user', JSON.stringify(response.data));
      }
      return response.data;
    });
  }

  logout() {
    localStorage.removeItem('user');
  }

  register(name, email, password, role, studentGroup) {
    return apiClient.post('/auth/register', {
      name,
      email,
      password,
      role,
      studentGroup,
    });
  }

  getCurrentUser() {
    return JSON.parse(localStorage.getItem('user'));
  }
}

export default new AuthService();