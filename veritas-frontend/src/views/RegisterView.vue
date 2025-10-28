<template>
  <v-container>
    <v-row justify="center">
      <v-col cols="12" sm="8" md="6">
        <v-card>
          <v-card-title class="text-center">Creare Cont</v-card-title>
          <v-card-text>
            <v-form @submit.prevent="handleRegister">
              <v-text-field
                v-model="user.name"
                label="Nume complet"
                prepend-icon="mdi-account"
                required
              ></v-text-field>

              <v-text-field
                v-model="user.email"
                label="Email"
                type="email"
                prepend-icon="mdi-email"
                required
              ></v-text-field>

              <v-text-field
                v-model="user.password"
                label="Parolă"
                type="password"
                prepend-icon="mdi-lock"
                required
              ></v-text-field>

              <v-radio-group v-model="user.role" inline label="Tip cont">
                <v-radio label="Student" value="STUDENT"></v-radio>
                <v-radio label="Profesor" value="PROFESSOR"></v-radio>
              </v-radio-group>

              <v-text-field
                v-if="user.role === 'STUDENT'"
                v-model="user.studentGroup"
                label="Grupă"
                prepend-icon="mdi-account-group"
                required
              ></v-text-field>

              <v-btn
                type="submit"
                color="primary"
                block
                :loading="loading"
                class="mt-4"
              >
                Înregistrare
              </v-btn>

              <v-alert
                v-if="message"
                :type="successful ? 'success' : 'error'"
                class="mt-4"
                closable
              >
                {{ message }}
              </v-alert>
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
  name: 'RegisterView',
  data() {
    return {
      user: {
        name: '',
        email: '',
        password: '',
        role: 'STUDENT', // Rolul implicit
        studentGroup: '',
      },
      loading: false,
      successful: false,
      message: '',
    };
  },
  methods: {
    handleRegister() {
      this.loading = true;
      this.successful = false;
      this.message = '';

      // Asigură-te că studentGroup e null dacă rolul e Profesor
      const group =
        this.user.role === 'STUDENT' ? this.user.studentGroup : null;

      AuthService.register(
        this.user.name,
        this.user.email,
        this.user.password,
        this.user.role,
        group
      ).then(
        () => {
          this.message = 'Cont creat cu succes! Veți fi redirecționat...';
          this.successful = true;
          this.loading = false;

          // Redirecționează automat la login după 2 secunde
          setTimeout(() => {
            this.$router.push('/login');
          }, 2000);
        },
        (error) => {
          this.message =
            error.response?.data?.message ||
            'A apărut o eroare. (Ex: Emailul este deja folosit)';
          this.successful = false;
          this.loading = false;
        }
      );
    },
  },
};
</script>