// src/plugins/vuetify.js

// Importă stilurile (CSS)
import 'vuetify/styles'

// Importă funcția de creare
import { createVuetify } from 'vuetify'

// Importă toate componentele și directivele (ușor pentru început)
import * as components from 'vuetify/components'
import * as directives from 'vuetify/directives'

// Exportă instanța Vuetify configurată
export default createVuetify({
  components,
  directives,
})