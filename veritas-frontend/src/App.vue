<template>
  <v-app>
    <v-navigation-drawer v-model="drawer" app>
      <v-list dense>
        <v-list-item link to="/">
          <template v-slot:prepend>
            <v-icon>mdi-home</v-icon>
          </template>
          <v-list-item-title>Home</v-list-item-title>
        </v-list-item>

        <template v-if="isStudent">
          <v-list-item link to="/my-grades">
            <template v-slot:prepend>
              <v-icon>mdi-school</v-icon>
            </template>
            <v-list-item-title>Notele Mele</v-list-item-title>
          </v-list-item>
          </template>

        <template v-if="isProfessor">
          <v-list-item link to="/admin">
            <template v-slot:prepend>
              <v-icon>mdi-account-tie</v-icon>
            </template>
            <v-list-item-title>Panou Admin</v-list-item-title>
          </v-list-item>
        </template>

      </v-list>
    </v-navigation-drawer>

    <v-app-bar app color="primary">
      <v-app-bar-nav-icon @click="drawer = !drawer"></v-app-bar-nav-icon>
      <v-toolbar-title>Veritas Platform</v-toolbar-title>
      <v-spacer></v-spacer>

      <div v-if="!currentUser">
        <v-btn text to="/login">Login</v-btn>
        <v-btn text to="/register">Register</v-btn>
      </div>
      <div v-else>
        <span class="mr-2">Salut, {{ currentUser.name }}</span>
        <v-btn text @click="handleLogout">Log Out</v-btn>
      </div>
    </v-app-bar>

    <v-main>
      <v-container>
        <router-view /> </v-container>
    </v-main>
  </v-app>
</template>

<script>
import AuthService from './services/auth.service';

export default {
  data: () => ({
    drawer: false, // Meniul lateral e închis inițial
    currentUser: null,
  }),
  computed: {
    isStudent() {
      return this.currentUser && this.currentUser.role === 'STUDENT';
    },
    isProfessor() {
      return this.currentUser && this.currentUser.role === 'PROFESSOR';
    },
  },
  methods: {
    handleLogout() {
      AuthService.logout();
      this.currentUser = null;
      this.$router.push('/login');
    },
    updateUser() {
      this.currentUser = AuthService.getCurrentUser();
    }
  },
  mounted() {
    this.updateUser();
    // Ascultă evenimente (ex: după login) pentru a actualiza UI-ul
    this.$router.afterEach(() => {
      this.updateUser();
    });
  }
};
</script>