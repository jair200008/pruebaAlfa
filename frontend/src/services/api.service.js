import axios from 'axios';

const api = axios.create({
  baseURL: 'http://localhost:8080/', // Ajusta según tu backend
  headers: {
    'Content-Type': 'application/json',
  },
});

export default {
  getAll(endpoint) {
    return api.get(endpoint);
  },

  getById(endpoint, id) {
    return api.get(`${endpoint}/${id}`);
  },

  create(endpoint, data) {
    return api.post(endpoint, data);
  },

  update(endpoint, id, data) {
    return api.put(`${endpoint}/${id}`, data);
  },

  delete(endpoint, id) {
    return api.delete(`${endpoint}/${id}`);
  }
};