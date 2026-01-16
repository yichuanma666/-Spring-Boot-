import Vue from 'vue'
import VueRouter from 'vue-router'

Vue.use(VueRouter)

const routes = [
  {
    path: '/',
    redirect: '/home'
  },
  {
    path: '/home',
    name: 'Home',
    component: () => import('@/views/consumer/Home.vue')
  },
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/consumer/Login.vue')
  },
  {
    path: '/register',
    name: 'Register',
    component: () => import('@/views/consumer/Register.vue')
  },
  {
    path: '/merchant/:id',
    name: 'MerchantDetail',
    component: () => import('@/views/consumer/MerchantDetail.vue')
  },
  {
    path: '/cart',
    name: 'Cart',
    component: () => import('@/views/consumer/Cart.vue')
  },
  {
    path: '/orders',
    name: 'Orders',
    component: () => import('@/views/consumer/Orders.vue')
  },
  {
    path: '/merchant/login',
    name: 'MerchantLogin',
    component: () => import('@/views/merchant/Login.vue')
  },
  {
    path: '/merchant/dashboard',
    name: 'MerchantDashboard',
    component: () => import('@/views/merchant/Dashboard.vue')
  }
]

const router = new VueRouter({
  mode: 'history',
  base: process.env.BASE_URL,
  routes
})

export default router
