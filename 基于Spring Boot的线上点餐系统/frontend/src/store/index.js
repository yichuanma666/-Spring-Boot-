import Vue from 'vue'
import Vuex from 'vuex'

Vue.use(Vuex)

export default new Vuex.Store({
  state: {
    token: localStorage.getItem('token') || '',
    user: null,
    userType: null
  },
  mutations: {
    SET_TOKEN(state, token) {
      state.token = token
      localStorage.setItem('token', token)
    },
    SET_USER(state, user) {
      state.user = user
    },
    SET_USER_TYPE(state, userType) {
      state.userType = userType
    },
    CLEAR_AUTH(state) {
      state.token = ''
      state.user = null
      state.userType = null
      localStorage.removeItem('token')
    }
  },
  actions: {
    login({ commit }, { token, user, userType }) {
      commit('SET_TOKEN', token)
      commit('SET_USER', user)
      commit('SET_USER_TYPE', userType)
    },
    logout({ commit }) {
      commit('CLEAR_AUTH')
    }
  }
})
