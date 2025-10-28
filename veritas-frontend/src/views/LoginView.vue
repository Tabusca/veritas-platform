<template>
  <v-container>
    <v-row justify="center">
      <v-col cols="12" sm="8" md="4">
        <v-card>
          <v-card-title class="text-center">Login</v-card-title>
          <v-card-text>
            <v-form @submit.prevent="handleLogin">
              <v-text-field
                v-model="email"
                label="Email"
                type="email"
                required
              ></v-text-field>
              <v-text-field
                v-model="password"
                label="Parolă"
                type="password"
                required
              ></v-text-field>
              <v-btn type="submit" color="primary" block>Login</v-btn>
              <v-alert v-if="message" type="error" class="mt-4">{{ message }}</v-alert>
            </v-form>
          </v-card-text>
        </v-card>
      </v-col>
    </v-row>
  </v-container>
</template>

<script>
import AuthService from '../services/auth.service';

export default {
  data() {
    return {
      email: '',
      password: '',
      message: '',
    };
  },
  methods: {
    handleLogin() {
      AuthService.login(this.email, this.password).then(
        () => {
          // Redirect la pagina principală
          this.$router.push('/');
        },
        (error) => {
          this.message = error.response?.data?.message || 'Email sau parolă incorecte.';
        }
      );
    },
  },
};
</script>