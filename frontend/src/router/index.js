import { createRouter, createWebHistory } from 'vue-router'
import Registro from '@/views/Registro.vue'
import Principal from '@/views/Principal.vue'
import EstadoMembresia from '@/views/EstadoMembresia.vue'

const routes = [
  {
    path: '/',
    redirect: '/principal',
  },
  {
    path: '/principal',
    name: 'Principal',
    component: Principal
  },
  {
    path: '/registro',
    name: 'Registro',
    component: Registro
  },
  {
    path:'/EstadoMembresia',
    name:'EstadoMembresia',
    component: EstadoMembresia,
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router
