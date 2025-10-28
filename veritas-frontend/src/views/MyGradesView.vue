<template>
  <v-card>
    <v-card-title>Notele Mele</v-card-title>
    <v-card-text>
      <v-progress-linear v-if="loading" indeterminate></v-progress-linear>
      <v-list v-else>
         <v-list-item
          v-for="sub in submissions"
          :key="sub.id"
          :title="sub.course.title"
          :subtitle="`Trimis la: ${new Date(sub.submissionDate).toLocaleString()}`"
        >
          </v-list-item>
      </v-list>
    </v-card-text>
  </v-card>
</template>

<script>
import apiClient from '../services/api'; // Folosește noul apiClient

export default {
  data() {
    return {
      submissions: [],
      loading: false,
    };
  },
  mounted() {
    this.fetchMySubmissions();
  },
  methods: {
    fetchMySubmissions() {
      this.loading = true;
      // Endpoint-ul nou, care știe cine ești din token
      apiClient.get('/submissions/me') 
        .then(res => { this.submissions = res.data; })
        .catch(err => console.error(err))
        .finally(() => { this.loading = false; });
    },
  },
};
</script>