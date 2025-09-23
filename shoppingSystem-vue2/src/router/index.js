import Index from "@/views/Index.vue";
import Vue from "vue";
import VueRouter from "vue-router";
import UserLayout from "@/views/user/UserLayout.vue";
import UserRegister from "@/views/user/UserRegister.vue";
import UserInfo from "@/views/user/UserInfo.vue";
import AdminLogin from "@/views/admin/AdminLogin.vue";
import AdminLayOut from "@/views/admin/AdminLayOut.vue";
import MerchantLayOut from "@/views/merchant/MerchantLayOut.vue";
import MerchantRegister from "@/views/merchant/MerchantRegister.vue";
import MerchantShop from "@/views/merchant/MerchantShop.vue";
import Login from "@/views/login.vue";

Vue.use(VueRouter);
const  routes = [
  {
    path: '/',
    redirect: '/index'
  },
  {
    path: '/index',
    component: Index

  },
  {
    path:'/login',
    component:Login
  },
  {
    path:'/user',
    component: UserLayout,
    children:[
      {
        path:'register',
        component:UserRegister
      },
      {
        path:'info',
        component:UserInfo
      }
    ]
  },
  {
    path:'/merchant',
    component:MerchantLayOut,
    children:[
      {
        path:'register',
        component:MerchantRegister
      },
      {
        path:'shop',
        component:MerchantShop
      },
    ]
  },
  {
    path:'/admin',
    component:AdminLayOut,
    children:[
      {
        path:'login',
        component:AdminLogin
      }
    ]
  }
];
const router=new VueRouter({
  routes,
  mode:'history'
});
export default router