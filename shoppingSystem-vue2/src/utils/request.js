import axios from 'axios';
import { Message } from 'element-ui';

const service = axios.create({
  baseURL: 'http://localhost:8888',
  timeout: 5000,
});

// 请求拦截器：添加 Token
service.interceptors.request.use(
  config => {
    const token = localStorage.getItem('token');
    if (token) {
      config.headers['Authorization'] = `Bearer ${token}`;
    }
    return config;
  },
  error => {
    console.error(error);
    return Promise.reject(error);
  }
);

// 响应拦截器：处理新 Token 和错误
service.interceptors.response.use(
  response => {
    // 检查响应头中的 New-Token
    const newToken = response.headers['new-token'];
    if (newToken) {
      localStorage.setItem('token', newToken);
    }
    return response.data;
  },
  error => {
    const { status, message } = error.response;
    Message.error(`请求错误: ${status} ${message}`);
    return Promise.reject(error);
  }
);

export default service;