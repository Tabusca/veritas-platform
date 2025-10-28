<template>
  <v-container>
    <div v-if="currentUser">
      <h1>Bun venit, {{ currentUser.name }}!</h1>
      <p>Rolul tău este: {{ currentUser.role }}</p>

      <div v-if="isStudent" class="mt-4">
        <v-btn color="primary" to="/trimite-tema" large>
          <v-icon left>mdi-upload</v-icon>
          Trimite o temă nouă
        </v-btn>

        <h2 class="mt-6">Contractează cursuri</h2>
        <v-card class="mt-2">
          <v-card-title>Cursuri Disponibile</v-card-title>
          <v-card-text>
            <v-alert v-if="message" :type="messageType" class="mb-4" closable>
              {{ message }}
            </v-alert>
            <v-progress-linear v-if="loading" indeterminate></v-progress-linear>
            <v-list v-else>
              <v-list-item
                v-for="course in courses"
                :key="course.id"
                :title="course.title"
                :subtitle="course.professorName"
              >
                <template v-slot:append>
                  <v-btn
                    color="success"
                    variant="tonal"
                    @click="enroll(course.id)"
                  >
                    Înscrie-te
                  </v-btn>
                </template>
              </v-list-item>
            </v-list>
          </v-card-text>
        </v-card>
      </div>

      <div v-if="isProfessor" class="mt-4">
        <v-btn color="primary" to="/admin" large>
          <v-icon left>mdi-view-dashboard</v-icon>
          Vezi Panoul de Administrare
        </v-btn>
      </div>
    </div>
  </v-container>
</template>

<script>
import AuthService from '../services/auth.service';
import apiClient from '../services/api';

export default {
  name: 'HomeView',
  data() {
    return {
      currentUser: null,
      isStudent: false,
      isProfessor: false,
      courses: [],
      loading: false,
      message: '',
      messageType: 'success',
    };
  },
  created() {
    this.currentUser = AuthService.getCurrentUser();
    if (this.currentUser) {
      this.isStudent = this.currentUser.role === 'STUDENT';
      this.isProfessor = this.currentUser.role === 'PROFESSOR';

      if (this.isStudent) {
        this.fetchCourses();
      }
    }
  },
  methods: {
    fetchCourses() {
      this.loading = true;
      apiClient
        .get('/courses')
        .then((res) => {
          this.courses = res.data;
        })
        .catch((err) => console.error(err))
        .finally(() => (this.loading = false));
    },
    enroll(courseId) {
      this.message = '';
      apiClient
        .post(`/enrollments/course/${courseId}`)
        .then(() => {
          this.messageType = 'success';
          this.message =
            'Cerere de înscriere trimisă! Așteaptă aprobarea profesorului.';
        })
        .catch((err) => {
          this.messageType = 'error';
          this.message =
            err.response?.data?.message ||
            'Eroare la înscriere (poate ești deja înscris).';
        });
    },
  },
};
</script>