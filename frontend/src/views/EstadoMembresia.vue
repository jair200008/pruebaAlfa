<template>
  <div class="container">
    <h2>Mi Membresía</h2>

    <div v-if="membresia">
      <div class="card">
        <h3>{{ membresia.tipo }}</h3>
        <p><strong>Estado:</strong> <span :class="membresia.estado ? 'activa' : 'inactiva'">
          {{ membresia.estado ? "Activa" : "Inactiva" }}
        </span></p>
        <p><strong>Fecha inicio:</strong> {{ membresia.fechaInicio }}</p>

        <div class="acciones">
          <button @click="cambiarPlan">Cambiar de Plan</button>
          <button @click="cambiarEstado(false)" v-if="membresia.estado">Cancelar</button>
          <button @click="cambiarEstado(true)" v-if="!membresia.estado">Reactivar</button>
          <button @click="salir">Cerrar Sesión</button>
        </div>
      </div>
    </div>

    <div v-else>
      <div class="card">
        <p>No tienes membresía activa</p>
        <button @click="irAPlanes">Ver Planes</button>
        <button @click="salir">Cerrar Sesión</button>
      </div>
    </div>
  </div>
</template>

<script>
import api from "@/services/api.service";

export default {
  name: 'EstadoMembresia',
  data() {
    return {
      membresia: null,
      usuario: null
    };
  },

  async mounted() {
    const usuarioData = localStorage.getItem("usuario");
    if (usuarioData) {
      this.usuario = JSON.parse(usuarioData);
      await this.cargarMembresia();
    } else {
      this.$router.push({ name: "Registro" });
    }
  },

  methods: {
    async cargarMembresia() {
      try {
        const response = await api.getAll("/membresias");
        const membresias = response.data || response;
        
        this.membresia = membresias.find(m => {
          if (m.usuarioId) return m.usuarioId == this.usuario.id;
          if (m.userId) return m.userId == this.usuario.id;
          return false;
        });
      } catch (error) {
        console.error("Error:", error);
      }
    },

    cambiarPlan() {
      this.$router.push({ name: "Principal" });
    },

    irAPlanes() {
      this.$router.push({ name: "Principal" });
    },

    async cambiarEstado(activar) {
      if (!confirm(activar ? "¿Reactivar?" : "¿Cancelar?")) return;
      
      try {
        await api.update("/membresias", this.membresia.id, {
          ...this.membresia,
          estado: activar
        });

        this.membresia.estado = activar;
        alert(activar ? "Membresía reactivada" : "Membresía cancelada");
        
        if (!activar && confirm("¿Ver otros planes?")) {
          this.$router.push({ name: "Principal" });
        }
      } catch (error) {
        console.error("Error:", error);
        alert("Error al cambiar estado");
      }
    },

    salir() {
      if (confirm("¿Cerrar sesión?")) {
        localStorage.removeItem("usuario");
        this.$router.push({ name: "Registro" });
      }
    }
  }
};
</script>

<style scoped>
.container {
  max-width: 400px;
  margin: 50px auto;
  padding: 20px;
}

h2 {
  color: white;
  text-align: center;
  margin-bottom: 20px;
}

.card {
  background: #1e2a3a;
  padding: 20px;
  border-radius: 5px;
}

p {
  color: #cfd8dc;
  margin-bottom: 10px;
}

.activa {
  color: #4caf50;
  font-weight: bold;
}

.inactiva {
  color: #f44336;
  font-weight: bold;
}

.acciones {
  display: flex;
  flex-direction: column;
  gap: 10px;
  margin-top: 20px;
}

button {
  padding: 10px;
  background: #3949ab;
  color: white;
  border: none;
  border-radius: 3px;
  cursor: pointer;
}

button:hover {
  background: #303f9f;
}
</style>