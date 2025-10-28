import { createApp } from 'vue'
import App from './App.vue'
import router from './router' // Importă router-ul
import vuetify from './plugins/vuetify'
import { loadFonts } from './plugins/webfontloader'
import '@mdi/font/css/materialdesignicons.css' // Importă iconițele

loadFonts()

createApp(App)
  .use(router) // Folosește router-ul
  .use(vuetify)
  .mount('#app')