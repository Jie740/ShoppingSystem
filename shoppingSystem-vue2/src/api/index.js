import request from '../utils/request';

//登录相关
const LOGIN_URLS = {
    LOGININ: '/login',
    LOGINOUT: '/loginOut',
};
// 用户相关
const USER_URLS = {
    REGISTER: '/user/register',
    INFO: '/user/info',
    UPDATE_AVATAR:'/user/updateAvatar',
    UPDATE_NICKNAME:'/user/updateNickname',
    UPDATE_PHONE:'/user/updatePhone',
    UPDATE_EMAIL:'/user/updateEmail',
};

//商家相关
const MERCHANT_URLS={
    REGISTER:'/merchant/register',
    INFO:'/merchant/info',
    UPDATE_AVATAR:'/merchant/updateAvatar',
    UPDATE_SHOPNAME:'/merchant/updateShopName',
    UPDATE_PHONE:'/merchant/updatePhone',
}

//管理员相关
const ADMIN_URLS={

}


const api = {
    // 登录相关
    login(data) {
      return request({ url: LOGIN_URLS.LOGININ, method: 'post', data });
    },
    loginOut() {
      return request({ url: LOGIN_URLS.LOGINOUT, method: 'post' });
    },
  
    // 用户相关
    userRegister(data) {
      return request({ url: USER_URLS.REGISTER, method: 'post', data });
    },
    getUserInfo() {
      return request({ url: USER_URLS.INFO, method: 'get' });
    },
    userUpdateAvatar(data) {
      return request({ url: USER_URLS.UPDATE_AVATAR, method: 'post', data });
    },
    userUpdateNickname(data) {
      return request({ url: USER_URLS.UPDATE_NICKNAME, method: 'post', data });
    },
    userUpdatePhone(data) {
      return request({ url: USER_URLS.UPDATE_PHONE, method: 'post', data });
    },
    userUpdateEmail(data) {
      return request({ url: USER_URLS.UPDATE_EMAIL, method: 'post', data });
    },
  
    // 商家相关
    merchantRegister(data) {
      return request({ url: MERCHANT_URLS.REGISTER, method: 'post', data });
    },
    getMerchantInfo() {
      return request({ url: MERCHANT_URLS.INFO, method: 'get' });
    },
    merchantUpdateAvatar(data) {
      return request({ url: MERCHANT_URLS.UPDATE_AVATAR, method: 'post', data });
    },
    merchantUpdateShopName(data) {
      return request({ url: MERCHANT_URLS.UPDATE_SHOPNAME, method: 'post', data });
    },
    merchantUpdatePhone(data) {
      return request({ url: MERCHANT_URLS.UPDATE_PHONE, method: 'post', data });
    },
  };
  

export default api;