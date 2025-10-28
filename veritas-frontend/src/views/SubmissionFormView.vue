<template>
  <v-container>
    <v-row justify="center">
      <v-col cols="12" md="8">
        <v-card elevation="2">
          <v-card-title>Trimite o Temă Nouă</v-card-title>
          <v-card-text>
            <v-form @submit.prevent="submitForm">
              <v-select
                v-model="submission.courseId"
                :items="courses"
                item-title="title"
                item-value="id"
                label="Selectează Cursul"
                :loading="loading.courses"
                required
              ></v-select>

              <v-textarea
                v-model="submission.contentText"
                label="Conținutul Temei"
                rows="10"
                required
              ></v-textarea>

              <v-btn
                type="submit"
                color="primary"
                :loading="loading.submit"
              >
                Trimite Tema
              </v-btn>
            </v-form>

            <v-alert v-if="successMessage" type="success" class="mt-4" closable>
              {{ successMessage }}
            </v-alert>
          </v-card-text>
        </v-card>
      </v-col>
    </v-row>
  </v-container>
</template>

<script>
import apiClient from '../services/api';

export default {
  name: 'SubmissionFormView',
  data() {
    return {
      submission: {
        courseId: null,
        contentText: '',
      },
      courses: [],
      loading: {
        courses: false,
        submit: false,
      },
      successMessage: '',
    };
  },
  mounted() {
    this.fetchCourses();
  },
  methods: {
    fetchCourses() {
      this.loading.courses = true;
      apiClient
        .get('/courses')
        .then((res) => {
          this.courses = res.data;
        })
        .catch((err) => console.error(err))
        .finally(() => {
          this.loading.courses = false;
        });
    },
    submitForm() {
      this.loading.submit = true;
      this.successMessage = '';

      apiClient
        .post('/submissions', this.submission)
        .then((response) => {
          this.successMessage = `Temă trimisă cu succes! (ID: ${response.data.id})`;
          this.submission.contentText = '';
        })
        .catch((error) => {
          console.error('Eroare la trimiterea temei:', error);
          this.successMessage = 'Eroare la trimitere. Încearcă din nou.';
        })
        .finally(() => {
          this.loading.submit = false;
        });
    },
  },
};
</script>