<template>
  <v-container>
    <h1>Panou Administrare (Profesor)</h1>

    <v-card class="mt-4">
      <v-card-title>Creează un Curs Nou</v-card-title>
      <v-card-text>
        <v-form @submit.prevent="handleCreateCourse">
          <v-text-field
            v-model="newCourse.title"
            label="Titlul Cursului"
            required
          ></v-text-field>
          <v-textarea
            v-model="newCourse.description"
            label="Descriere"
            rows="3"
            required
          ></v-textarea>
          <v-btn type="submit" color="primary" :loading="loading.createCourse">
            Creează Curs
          </v-btn>
          <v-alert v-if="message" :type="messageType" class="mt-4" closable>
            {{ message }}
          </v-alert>
        </v-form>
      </v-card-text>
    </v-card>
    <v-card class="mt-4">
      <v-card-title>Cereri de Înscriere în Așteptare</v-card-title>
      </v-card>
  </v-container>
</template>

<script>
import apiClient from '../services/api';

export default {
  name: 'AdminView',
  data() {
    return {
      pendingEnrollments: [],
      loading: {
        pending: false,
        createCourse: false, // Flag nou de încărcare
      },
      // Date noi pentru formular
      newCourse: {
        title: '',
        description: '',
      },
      message: '',
      messageType: 'success',
    };
  },
  mounted() {
    this.fetchPending();
  },
  methods: {
    fetchPending() {
      // ... (metoda ta 'fetchPending' existentă rămâne neschimbată)
      this.loading.pending = true;
      apiClient
        .get('/enrollments/pending')
        .then((res) => {
          this.pendingEnrollments = res.data;
        })
        .catch((err) => console.error(err))
        .finally(() => (this.loading.pending = false));
    },
    approve(id) {
      // ... (metoda 'approve' rămâne neschimbată)
      apiClient.post(`/enrollments/${id}/approve`).then(() => {
        this.fetchPending(); 
      });
    },
    reject(id) {
      // ... (metoda 'reject' rămâne neschimbată)
      apiClient.post(`/enrollments/${id}/reject`).then(() => {
        this.fetchPending(); 
      });
    },
    
    // ### METODĂ NOUĂ: Adaugă această metodă ###
    handleCreateCourse() {
      this.loading.createCourse = true;
      this.message = '';
      apiClient
        .post('/courses', this.newCourse)
        .then(() => {
          this.messageType = 'success';
          this.message = 'Cursul a fost creat cu succes!';
          // Golește formularul
          this.newCourse.title = '';
          this.newCourse.description = '';
        })
        .catch((err) => {
          this.messageType = 'error';
          this.message = err.response?.data?.message || 'Eroare la crearea cursului.';
        })
        .finally(() => {
          this.loading.createCourse = false;
        });
    },
  },
};
</script>