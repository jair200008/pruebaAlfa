<template>
  <div class="container">
    <div class="header">
      <h1>Tiendas Alfa</h1>
      <div v-if="usuario">
        <span>Hola, {{ usuario.nombre }}</span>
        <button @click="logout">Salir</button>
      </div>
    </div>

    <h2>Nuestras Membresías</h2>

    <div v-if="usuario">
      <button @click="$router.push({ name: 'EstadoMembresia' })">
        Ver Mi Membresía
      </button>
    </div>

    <div class="cards">
      <div class="card" v-for="plan in planes" :key="plan.tipo">
        <h3>{{ plan.tipo }}</h3>
        <p class="precio">{{ plan.precio }}</p>
        <p class="descripcion">{{ plan.descripcion }}</p>

        <ul>
          <li v-for="beneficio in beneficiosGlobales" :key="beneficio">
            <span :class="plan.incluye.includes(beneficio) ? 'check' : 'cross'">
              {{ plan.incluye.includes(beneficio) ? "✔" : "✖" }}
            </span>
            {{ beneficio }}
          </li>
        </ul>

        <button @click="elegirPlan(plan.tipo)">{{ usuario ? 'Cambiar Plan' : 'Elegir Plan' }}</button>
      </div>
    </div>

    <dialog ref="dialogPlan">
      <div>
        <p v-if="tieneMembresia">¿Cambiar a plan <b>{{ planPendiente }}</b>?</p>
        <p v-else>¿Activar plan <b>{{ planPendiente }}</b>?</p>
        
        <div class="dialog-buttons">
          <button @click="procesarPlan">{{ tieneMembresia ? 'Cambiar' : 'Activar' }}</button>
          <button @click="cerrarDialog" style="background: #f44336;">Cancelar</button>
        </div>
      </div>
    </dialog>
  </div>
</template>

<script>
import api from "@/services/api.service";

export default {
  name: 'Principal',
  data() {
    return {
      usuario: null,
      planPendiente: null,
      tieneMembresia: false,
      membresiaActual: null,
      beneficiosGlobales: [
        "Descuentos exclusivos", "Envíos gratis", "Atención personalizada",
        "Acceso anticipado a ofertas", "Soporte prioritario"
      ],
      planes: [
        { tipo: "Plata", precio: "$157", descripcion: "Para comenzar", incluye: ["Descuentos exclusivos"] },
        { tipo: "Oro", precio: "$257", descripcion: "Más popular", incluye: ["Descuentos exclusivos", "Envíos gratis"] },
        { tipo: "Platino", precio: "$497", descripcion: "Experiencia premium", incluye: ["Descuentos exclusivos", "Envíos gratis", "Atención personalizada", "Acceso anticipado a ofertas", "Soporte prioritario"] }
      ]
    };
  },

  async mounted() {
    const usuarioData = localStorage.getItem("usuario");
    if (usuarioData) {
      this.usuario = JSON.parse(usuarioData);
      await this.verificarMembresia();
    }
    
    this.planPendiente = localStorage.getItem("planPendiente");
    if (this.usuario && this.planPendiente) {
      this.$nextTick(() => this.$refs.dialogPlan.showModal());
    }
  },

  methods: {
    async verificarMembresia() {
      try {
        if (!this.usuario) return;
        
        const response = await api.getAll("/membresias");
        const membresias = response.data || response;
        
        this.membresiaActual = membresias.find(m => {
          if (m.usuarioId) return m.usuarioId == this.usuario.id;
          if (m.userId) return m.userId == this.usuario.id;
          return false;
        });
        
        this.tieneMembresia = !!this.membresiaActual;
        
      } catch (error) {
        console.error("Error:", error);
      }
    },

    logout() {
      if (confirm("¿Cerrar sesión?")) {
        localStorage.removeItem("usuario");
        this.usuario = null;
      }
    },

    async elegirPlan(tipo) {
      localStorage.setItem("planPendiente", tipo);
      this.planPendiente = tipo;

      if (this.usuario) {
        await this.verificarMembresia();
        this.$refs.dialogPlan.showModal();
      } else {
        this.$router.push({ name: "Registro", query: { plan: tipo } });
      }
    },

    async procesarPlan() {
      try {
        if (this.tieneMembresia && this.membresiaActual) {
          await api.update("/membresias", this.membresiaActual.id, {
            ...this.membresiaActual,
            tipo: this.planPendiente,
            estado: true
          });
          alert(`¡Plan cambiado a ${this.planPendiente}!`);
        } else {
          await api.create("/membresias", {
            userId: this.usuario.id,
            tipo: this.planPendiente,
            estado: true,
            fechaInicio: new Date().toISOString().split("T")[0]
          });
          alert(`¡Plan ${this.planPendiente} activado!`);
        }
        
        localStorage.removeItem("planPendiente");
        this.$refs.dialogPlan.close();
        this.$router.push({ name: "EstadoMembresia" });
        
      } catch (error) {
        console.error("Error:", error);
        alert("Error al procesar plan");
      }
    },

    cerrarDialog() {
      localStorage.removeItem("planPendiente");
      this.$refs.dialogPlan.close();
    }
  }
};
</script>

<style scoped>
.container { 
  max-width: 800px; 
  margin: auto; 
  padding: 20px; 
}

.header { 
  display: flex; 
  justify-content: space-between; 
  margin-bottom: 20px; 
}

h1 { color: white; }
h2 { color: #cfd8dc; margin-bottom: 20px; }

.cards {
  display: flex;
  gap: 20px;
  justify-content: center;
}

.card {
  background: #1e2a3a;
  border-radius: 5px;
  padding: 15px;
  width: 250px;
}

.card h3 { color: white; }
.precio { color: white; font-weight: bold; }
.descripcion { color: #cfd8dc; }

ul {
  list-style: none;
  padding: 0;
  margin: 15px 0;
}

li {
  color: #cfd8dc;
  margin-bottom: 5px;
}

.check { color: #4caf50; }
.cross { color: #f44336; }

button {
  width: 100%;
  padding: 8px;
  background: #3949ab;
  color: white;
  border: none;
  border-radius: 3px;
  cursor: pointer;
  margin-top: 10px;
}

button:hover { background: #303f9f; }

dialog {
  border: none;
  border-radius: 5px;
  background: #1e2a3a;
  color: white;
  padding: 20px;
}

.dialog-buttons { 
  display: flex; 
  gap: 10px; 
  margin-top: 15px; 
}
</style>