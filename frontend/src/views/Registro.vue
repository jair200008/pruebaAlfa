<template>
  <div class="container">
    <h2>{{ esLogin ? 'Iniciar Sesión' : 'Registro' }}</h2>

    <form @submit.prevent="esLogin ? handleLogin() : handleRegister()">
      <div>
        <label>Email:</label>
        <input type="email" v-model="usuario.email" required />
      </div>

      <div>
        <label>Password:</label>
        <input type="password" v-model="usuario.password" required />
      </div>

      <div v-if="!esLogin">
        <label>Nombre:</label>
        <input type="text" v-model="usuario.nombre" required />
      </div>

      <button type="submit" :disabled="procesando">
        {{ procesando ? 'Procesando...' : (esLogin ? 'Iniciar Sesión' : 'Registrarse') }}
      </button>
    </form>

    <div>
      <button @click="toggleForm">
        {{ esLogin ? '¿No tienes cuenta? Regístrate' : '¿Ya tienes cuenta? Inicia sesión' }}
      </button>
    </div>
  </div>
</template>

<script>
import api from "@/services/api.service";

export default {
  name: 'Registro',
  data() {
    return {
      usuario: { email: "", nombre: "", password: "" },
      procesando: false,
      esLogin: false
    };
  },
  
  mounted() {
    if (this.$route.query.plan) {
      alert(`Para activar el plan ${this.$route.query.plan}, primero necesitas ${this.esLogin ? 'iniciar sesión' : 'registrarte'}`);
    }
  },
  
  methods: {
    toggleForm() {
      this.esLogin = !this.esLogin;
    },
    
    async handleLogin() {
      this.procesando = true;
      
      try {
        const response = await api.getAll("/usuarios");
        const usuarios = response.data || response;
        
        const usuarioEncontrado = usuarios.find(u => 
          u.email === this.usuario.email && u.password === this.usuario.password
        );
        
        if (usuarioEncontrado) {
          localStorage.setItem("usuario", JSON.stringify(usuarioEncontrado));
          alert("¡Sesión iniciada correctamente!");
          
          if (this.$route.query.plan) {
            localStorage.setItem("planPendiente", this.$route.query.plan);
          }
          this.$router.push({ name: "Principal" });
        } else {
          alert("Email o contraseña incorrectos");
        }
      } catch (error) {
        console.error("Error en login:", error);
        alert("Error al iniciar sesión");
      } finally {
        this.procesando = false;
      }
    },
    
    async handleRegister() {
      this.procesando = true;
      
      try {
        const response = await api.create("/usuarios", this.usuario);
        const usuarioRegistrado = response.data;
        
        localStorage.setItem("usuario", JSON.stringify(usuarioRegistrado));
        alert(`¡Registro exitoso! Bienvenido ${usuarioRegistrado.nombre}`);
        
        if (this.$route.query.plan) {
          localStorage.setItem("planPendiente", this.$route.query.plan);
        }
        this.$router.push({ name: "Principal" });
        
      } catch (error) {
        console.error("Error en registro:", error);
        
        if (error.response?.status === 409) {
          alert("Este email ya está registrado. Inicia sesión.");
          this.esLogin = true;
        } else {
          alert("Error al registrar usuario");
        }
      } finally {
        this.procesando = false;
      }
    }
  }
};
</script>

<style scoped>
.container {
  max-width: 300px;
  margin: 50px auto;
  padding: 20px;
  background: #1e2a3a;
  border-radius: 5px;
}

h2 {
  color: white;
  text-align: center;
  margin-bottom: 20px;
}

div {
  margin-bottom: 15px;
}

label {
  display: block;
  color: #cfd8dc;
  margin-bottom: 5px;
}

input {
  width: 100%;
  padding: 8px;
  border: 1px solid #3949ab;
  border-radius: 3px;
  background: #2c3e50;
  color: white;
}

button {
  width: 100%;
  padding: 10px;
  background: #4caf50;
  color: white;
  border: none;
  border-radius: 3px;
  cursor: pointer;
  margin-top: 10px;
}

button:hover:not(:disabled) {
  background: #45a049;
}

button:disabled {
  background: #666;
  cursor: not-allowed;
}
</style>