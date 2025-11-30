import { defineConfig } from 'vite'
import react from '@vitejs/plugin-react'

// https://vite.dev/config/
export default defineConfig({
  plugins: [react()],
  server: {
      // serwer deweloperski będzie nasłuchiwał na 5173
      port: 5173,
      // Frontend (5173) wyśle żądanie na '/api' (np. /api/users)
      proxy: {
        '/api': {
          // przekieruj to żądanie do Backendu (8080)
          target: 'http://localhost:8080',
          changeOrigin: true,
          // usuwa '/api' ze ścieżki przed przekazaniem do Springa
          // (np. /api/users staje się /users na Backenda)
          rewrite: (path) => path.replace(/^\/api/, ''),
        },
      },
    },
})
