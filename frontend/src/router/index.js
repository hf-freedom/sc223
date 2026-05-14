import Vue from 'vue'
import Router from 'vue-router'
import Home from '../views/Home.vue'
import PackageIn from '../views/PackageIn.vue'
import PickUp from '../views/PickUp.vue'
import PackageList from '../views/PackageList.vue'
import ExceptionPackage from '../views/ExceptionPackage.vue'
import ReturnPackage from '../views/ReturnPackage.vue'
import Statistics from '../views/Statistics.vue'

Vue.use(Router)

export default new Router({
  routes: [
    {
      path: '/',
      name: 'Home',
      component: Home
    },
    {
      path: '/package-in',
      name: 'PackageIn',
      component: PackageIn
    },
    {
      path: '/pickup',
      name: 'PickUp',
      component: PickUp
    },
    {
      path: '/package-list',
      name: 'PackageList',
      component: PackageList
    },
    {
      path: '/exception',
      name: 'ExceptionPackage',
      component: ExceptionPackage
    },
    {
      path: '/return',
      name: 'ReturnPackage',
      component: ReturnPackage
    },
    {
      path: '/statistics',
      name: 'Statistics',
      component: Statistics
    }
  ]
})
